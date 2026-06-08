package com.sarvatra.masterdataservice.service;

import com.sarvatra.masterdataservice.controller.BankQueryResolver;
import com.sarvatra.masterdataservice.db.model.*;
import com.sarvatra.masterdataservice.helper.Constants;
import com.sarvatra.masterdataservice.model.*;
import com.sarvatra.masterdataservice.repository.*;
import com.sarvatra.masterdataservice.service.convertor.AccountTypeMasterConverter;
import com.sarvatra.masterdataservice.service.convertor.CardVendorMasterConverter;
import com.sarvatra.masterdataservice.service.convertor.DistrictCovertorUtil;
import com.sarvatra.masterdataservice.service.convertor.StateConverterUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class CommonQueryServiceImpl implements CommonQueryService {

    private enum ResponseType {
        CARD_VENDOR, ACCOUNT_TYPE, STATE, DISTRICT,CARD_TYPE
    }

    @Autowired
    private SmtCardVendorMasterRepo smtCardVendorMasterRepo;

    @Autowired
    private SmtAccountTypeMasterRepo smtAccountTypeMasterRepo;

    @Autowired
    private SmtStatesRepo smtStatesRepo;

    @Autowired
    private SmtDistrictRepo districtRepo;

    @Value("${KCC.CARD.TYPE}")
    private String KCC_CARD_TYPE;

    @Autowired
    private BankQueryResolver bankQueryResolver;

    @Autowired
    private SmtCardTypeMasterRepository smtCardTypeMasterRepo;

    @Override
    @Cacheable(value = Constants.CARD_VENDOR_CACHE_NAME)
    public CardVendorResponse getAllCardVendors() {
        List<SmtCardVendorMaster> allCardsVendorsDb = smtCardVendorMasterRepo.findAll();
        if (allCardsVendorsDb.isEmpty()) {
            return createErrorResponse("790", "Card Vendors Not Found", ResponseType.CARD_VENDOR);
        }
        List<CardVendorMaster> allCardsVendors = new ArrayList<>();
        CardVendorMasterConverter.copyStateFromDb(allCardsVendorsDb, allCardsVendors);
        return new CardVendorResponse(allCardsVendors);
    }

    @Override
    @Cacheable(value = Constants.ACCOUNT_CACHE_NAME)
    public AccountTypeMasterResponse getAllAccountTypes() {
        List<SmtAccountTypeMaster> allAccountTypesDb = smtAccountTypeMasterRepo.findAll();
        if (allAccountTypesDb.isEmpty()) {
            return createErrorResponse("791", "Account Types Not Found", ResponseType.ACCOUNT_TYPE);
        }
        List<AccountTypeMaster> allAccountTypes = new ArrayList<>();
        AccountTypeMasterConverter.copyStateFromDb(allAccountTypesDb, allAccountTypes);
        return new AccountTypeMasterResponse(allAccountTypes);
    }

    @Override
    @Cacheable(value = Constants.STATES_CACHE_NAME)
    public StateResponse getAllStates() {
        List<SmtState> allStatesDb = smtStatesRepo.findAll();
        if (allStatesDb.isEmpty()) {
            return createErrorResponse("791", "States Not Found", ResponseType.STATE);
        }
        List<State> allStates = new ArrayList<>();
        StateConverterUtil.copyStateFromDb(allStatesDb, allStates);
        return new StateResponse(allStates);
    }

    @Override
    @Cacheable(value = Constants.DISTRICT_CACHE_NAME, key = "#stateId")
    public DistrictResponse getDistrictByStateId(String stateId) {
        try {
            int id = Integer.parseInt(stateId);
            List<SmtDistrict> districtsDb = districtRepo.findByStateId(id);
            if (districtsDb == null || districtsDb.isEmpty()) {
                return createErrorResponse("792", "Districts not found for Given State", ResponseType.DISTRICT);
            }
            List<District> districts = new ArrayList<>();
            DistrictCovertorUtil.copyStateFromDb(districtsDb, districts);
            DistrictResponse districtResponse = new DistrictResponse();
            districtResponse.setDistricts(districts);
            districtResponse.setStateId(stateId);
            return districtResponse;
        } catch (NumberFormatException e) {
            return createErrorResponse("793", "Invalid State ID", ResponseType.DISTRICT);
        }
    }

    @SuppressWarnings("unchecked")
    private <T extends RestResponse> T createErrorResponse(String code, String message, ResponseType type) {
        RestStatus restStatus = new RestStatus(code, message, null);
        T response;
        switch (type) {
            case CARD_VENDOR -> response = (T) new CardVendorResponse(Collections.emptyList());
            case ACCOUNT_TYPE -> response = (T) new AccountTypeMasterResponse(Collections.emptyList());
            case STATE -> response = (T) new StateResponse(Collections.emptyList());
            case DISTRICT -> response = (T) new DistrictResponse();
            case CARD_TYPE -> response = (T) new CardTypeResponse(Collections.emptyList());
            default -> response = (T) new RestResponse();
        }
        response.setResponseStatus(restStatus);
        return response;
    }


    @Override
    public AccountTypeMasterResponse getAllAccountTypes(String client, String cardType) {
        SmtBankMaster bankByShortName = bankQueryResolver.getByShortName(client);
        List<AccountTypeMaster> accTypes = getAllAccountTypes().getAccTypes();
        List<SmtCardTypeMaster> cardTypes = getAllCardTypes().getCardTypes();
        Optional<SmtCardTypeMaster> matchedCardTypeOpt = cardTypes.stream().filter(cards -> cardType.equals(cards.getCardTypeShortCode())).findFirst();
        if (matchedCardTypeOpt.isEmpty()) {
            return createErrorResponse("791", "Account Types Not Found", ResponseType.ACCOUNT_TYPE);
        }
        SmtCardTypeMaster matchedCardType = matchedCardTypeOpt.get();
        String groupType = matchedCardType.getGroupType();
        if (!KCC_CARD_TYPE.equalsIgnoreCase(groupType)) {
            return new AccountTypeMasterResponse(accTypes);
        }
        boolean allowSaving = Constants.YES.equalsIgnoreCase(bankByShortName.getAllowSavToKcc());
        List<AccountTypeMaster> filtered = accTypes.stream().filter(accountType -> Constants.CC_ACCOUNT_TYPE.equals(accountType.getAccShortType()) || (allowSaving && Constants.SAVING_ACCOUNT_TYPE.equals(accountType.getAccShortType()))).toList();
        return new AccountTypeMasterResponse(filtered);
    }

    @Override
    @Cacheable(Constants.CARD_TYPE_CACHE_NAME)
    public CardTypeResponse getAllCardTypes() {
        List<SmtCardTypeMaster> allCardTypes = smtCardTypeMasterRepo.findAll();
        if(ObjectUtils.isEmpty(allCardTypes)){
            return createErrorResponse("794", "Card Types Not Found", ResponseType.CARD_TYPE);
        }
        return new CardTypeResponse(allCardTypes);
    }
}
