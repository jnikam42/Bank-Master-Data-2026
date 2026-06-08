package com.sarvatra.masterdataservice.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = SmtBankMaster.SMT_BANK_MASTER)
public class SmtBankMaster extends RestResponse {
	private static final String BANK_ID = "bank_id";

	private static final String BANK_CODE = "bank_code";

	private static final String NAME2 = "name";

	static final String SMT_BANK_MASTER = "smt_bank_master";

	private static final String MWVERSION = "mw_version";

	private static final String PINMODE = "pin_mode";

	private static final String REGISTRATION_DATE = "REGISTRATION_DATE";

	private static final String ACC_NO_LENGTH = "ACC_NO_LENGTH";

	private static final String ALLOW_SAV_ACC_TO_KCC = "ALLOW_SAV_ACC_TO_KCC";

	private static final String ALLOW_DEBIT_CARD = "ALLOW_DEBIT_CARD";

	private static final String ALLOW_KCC_CARD = "ALLOW_KCC_CARD";

	private static final String ALLOW_ATM_CARD = "ALLOW_ATM_CARD";

	private static final String ALLOW_DEBIT_EMV = "ALLOW_DEBIT_EMV";

	private static final String ALLOW_KCC_EMV = "ALLOW_KCC_EMV";

	private static final String ALLOW_PMJDY = "ALLOW_PMJDY";

	private static final String TRAN_FEES_SKIP_ACQ = "TRAN_FEES_SKIP_ACQ";

	private static final String ACQ_ID = "ACQ_ID";

	private static final String CONTACT_PERSON = "CONTACT_PERSON";

	private static final String ADDRESS = "ADDRESS";

	private static final String SYSTEM_ALERTS = "SYSTEM_ALERTS";

	private static final String TRANSACTION_ALERTS = "TRANSACTION_ALERTS";

	private static final String TRANSACTION_FEES = "TRANSACTION_FEES";

	private static final String FORMAT_TYPE = "FORMAT_TYPE";

	private static final String NPCI_SHORT_NAME = "NPCI_SHORT_NAME";

	private static final String ECOM_AUTH_PAGE_ID = "ECOM_AUTH_PAGE_ID";

	private static final String CARD_TYPE = "CARD_TYPE";

	private static final String CARDING_FILE_STRUCTURE = "CARDING_FILE_STRUCTURE";

	private static final String CHAR = "char";

	static final String BIN = "bin";

	private static final String SHORT_NAME2 = "short_name";

	private static final String SECURITY_EMAIL_ID = "SECURITY_EMAIL_ID";

	private static final String STATUS_CHANGED_DATE = "STATUS_CHANGED_DATE";

	private static final String STATUS = "STATUS";

	private static final String DEBIT_CARD_TYPE = "DEBIT_CARD_TYPE";

	private static final String DEBIT_EMV_CARD_TYPE = "DEBIT_EMV_CARD_TYPE";

	private static final String KCC_EMV_CARD_TYPE = "KCC_EMV_CARD_TYPE";

	private static final String KCC_CARD_TYPE = "KCC_CARD_TYPE";

	private static final String PMJDY_CARD_TYPE = "PMJDY_CARD_TYPE";

	private static final String PIN_TRIES = "PIN_TRIES";

	private static final String SOFT_LAUNCH_DATE = "SOFT_LAUNCH_DATE";
	private static final String DISABLED_DATE = "DISABLED_DATE";

	private static final String LIVE_DATE = "LIVE_DATE";
	private static final String JOINT_CARD_LIMIT = "JOINT_CARD_LIMIT";
	private static final String MAX_SMS_ALERTS_CONTACTS = "MAX_SMS_ALERTS_CONTACTS";
	private static final String BANK_TYPE = "BANK_TYPE";
	private static final String SECURE_IP = "secure_ip";
	private static final String BANK_SMS_CODE = "BANK_SMS_CODE";
	private static final String MMID_UPLOAD_FORMAT = "MMID_UPLOAD_FORMAT";
	private static final String LAST_INSTA_CARD_SEQ = "LAST_INSTA_CARD_SEQ";
	private static final String CARD_ISSUER = "CARD_ISSUER";
	private static final String PREPAID_ISSUING = "PREPAID_ISSUING";
	private static final String CONTACT_NO = "CONTACT_NO";
	private static final String PREPAID_SPONSOR_BANKID = "PREPAID_SPONSOR_BANKID";
	private static final String VIRTUAL_ACCOUNT_NUMBER = "VIRTUAL_ACCOUNT_NUMBER";
	private static final String IS_ON_CARDSARV = "IS_ON_CARDSARV";
	private static final String CARDSARV_MIG_DATE = "CARDSARV_MIG_DATE";
	private static final String OTP_WITHDRAWAL_ENABLED = "OTP_WITHDRAWAL_ENABLED";
	private static final String OTP_WITHDRAWAL_THRESHOLD = "OTP_WITHDRAWAL_THRESHOLD";

	@Id
	@Column(name = BANK_ID)
	private Integer id;

	@Column(name = BANK_CODE)
	private Integer bankCode;

	@Column(name = NAME2)
	private String name;

	@Column(name = MWVERSION, columnDefinition = CHAR, length = 1)
	private String mwVersion;

	@Column(name = PINMODE, columnDefinition = CHAR, length = 1)
	private String pinMode;

	@Column(name = BIN)
	private String bin;

	@Column(name = SHORT_NAME2)
	private String shortName;

	@Column(name = REGISTRATION_DATE)
	private Date registrationDate;

	@Column(name = ACC_NO_LENGTH)
	private Integer accNoLength;

	@Column(name = SECURITY_EMAIL_ID)
	private String securityEmailId;

	@Column(name = ALLOW_SAV_ACC_TO_KCC, columnDefinition = CHAR, length = 1)
	private String allowSavToKcc;

	@Column(name = ALLOW_DEBIT_CARD, columnDefinition = CHAR, length = 1)
	private String allowDebit;

	@Column(name = ALLOW_KCC_CARD, columnDefinition = CHAR, length = 1)
	private String allowKCC;

	@Column(name = ALLOW_ATM_CARD, columnDefinition = CHAR, length = 1)
	private String allowATM;

	@Column(name = ALLOW_DEBIT_EMV, columnDefinition = CHAR, length = 1)
	private String allowDebitEMV;

	@Column(name = ALLOW_KCC_EMV, columnDefinition = CHAR, length = 1)
	private String allowKCCEMV;

	@Column(name = ALLOW_PMJDY, columnDefinition = CHAR, length = 1)
	private String allowPMJDY;

	@Column(name = TRAN_FEES_SKIP_ACQ)
	private String tranFeesSkipAcq;

	@Column(name = MAX_SMS_ALERTS_CONTACTS)
	private Integer maxSmsAlertsContacts;

	@Column(name = ACQ_ID)
	private Integer acqId;

	@Column(name = CONTACT_PERSON)
	private String contactPerson;

	@Column(name = ADDRESS)
	private String address;

	@Column(name = SYSTEM_ALERTS, columnDefinition = CHAR, length = 1)
	private String systemAlerts;

	@Column(name = TRANSACTION_ALERTS, columnDefinition = CHAR, length = 1)
	private String txnAlerts;

	@Column(name = TRANSACTION_FEES, columnDefinition = CHAR, length = 1)
	private String txnFees;

	@Column(name = FORMAT_TYPE)
	private String formatType;

	@Column(name = BANK_TYPE)
	private String bankType;

	@Column(name = NPCI_SHORT_NAME)
	private String npciName;

	@Column(name = ECOM_AUTH_PAGE_ID)
	private String ecomAuthPageId;

	@Column(name = CARD_TYPE, columnDefinition = CHAR, length = 1)
	private String cardType;

	@Column(name = CARDING_FILE_STRUCTURE, columnDefinition = CHAR, length = 1)
	private String cardingFileStructure;

	@Column(name = STATUS_CHANGED_DATE)
	private Date statusChangeDate;

	@Column(name = STATUS, columnDefinition = CHAR, length = 1)
	private String status;

	@Column(name = DEBIT_CARD_TYPE, columnDefinition = CHAR, length = 1)
	private String debitCardType;

	@Column(name = DEBIT_EMV_CARD_TYPE, columnDefinition = CHAR, length = 1)
	private String debitEmvCardType;

	@Column(name = KCC_CARD_TYPE, columnDefinition = CHAR, length = 1)
	private String kccCardType;

	@Column(name = KCC_EMV_CARD_TYPE, columnDefinition = CHAR, length = 1)
	private String kccEmvCardType;

	@Column(name = PMJDY_CARD_TYPE, columnDefinition = CHAR, length = 1)
	private String pmjdyCardType;

	@Column(name = PIN_TRIES)
	private Integer pinTries;

	@Column(name = JOINT_CARD_LIMIT)
	private Integer jointCardLimit;

	@Column(name = SOFT_LAUNCH_DATE)
	private Date softLaunchDate;

	@Column(name = DISABLED_DATE)
	private Date disabledDate;

	@Column(name = LIVE_DATE)
	private Date liveDate;

	@Column(name = BANK_SMS_CODE)
	private String bankSmsCode;

	@Column(name = SECURE_IP)
	private String secureIp;

	@Column(name = MMID_UPLOAD_FORMAT)
	private String mmidUploadFormat;

	@Column(name = LAST_INSTA_CARD_SEQ)
	private Integer lastInstaCardSeq;

	@Column(name = CARD_ISSUER)
	private String cardIssuer;

	@Column(name = CONTACT_NO)
	private String contactNumber;

	@Column(name = PREPAID_ISSUING)
	private String prepaidIssuing;

	@Column(name = PREPAID_SPONSOR_BANKID)
	private Integer prepaidSponsorbankId;

	@Column(name = VIRTUAL_ACCOUNT_NUMBER)
	private String virtualAccountNumber;

	@Column(name = IS_ON_CARDSARV)
	private String isOncardSarv;

	@Column(name = CARDSARV_MIG_DATE)
	private Date cardsarvMigDate;

	@Column(name = OTP_WITHDRAWAL_ENABLED)
	private String isOtpWithdrawal;

	@Column(name = OTP_WITHDRAWAL_THRESHOLD)
	private Integer otpWithdrawalThreshold;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getBankCode() {
		return bankCode;
	}

	public void setBankCode(Integer bankCode) {
		this.bankCode = bankCode;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the mwVersion
	 */
	public String getMwVersion() {
		return mwVersion;
	}

	/**
	 * @param mwVersion the mwVersion to set
	 */
	public void setMwVersion(String mwVersion) {
		this.mwVersion = mwVersion;
	}

	/**
	 * @return the pinMode
	 */
	public String getPinMode() {
		return pinMode;
	}

	/**
	 * @param pinMode the pinMode to set
	 */
	public void setPinMode(String pinMode) {
		this.pinMode = pinMode;
	}

	public String getShortName() {
		return shortName;
	}

	public void setShortName(String shortName) {
		this.shortName = shortName;
	}

	public String getBin() {
		return bin;
	}

	public void setBin(String bin) {
		this.bin = bin;
	}

	public Date getRegistrationDate() {
		return registrationDate;
	}

	public void setRegistrationDate(Date registrationDate) {
		this.registrationDate = registrationDate;
	}

	public Integer getAccNoLength() {
		return accNoLength;
	}

	public void setAccNoLength(Integer accNoLength) {
		this.accNoLength = accNoLength;
	}

	public String getSecurityEmailId() {
		return securityEmailId;
	}

	public void setSecurityEmailId(String securityEmailId) {
		this.securityEmailId = securityEmailId;
	}

	public String getAllowSavToKcc() {
		return allowSavToKcc;
	}

	public void setAllowSavToKcc(String allowSavToKcc) {
		this.allowSavToKcc = allowSavToKcc;
	}

	public String getAllowDebit() {
		return allowDebit;
	}

	public void setAllowDebit(String allowDebit) {
		this.allowDebit = allowDebit;
	}

	public String getAllowKCC() {
		return allowKCC;
	}

	public void setAllowKCC(String allowKCC) {
		this.allowKCC = allowKCC;
	}

	public String getAllowATM() {
		return allowATM;
	}

	public void setAllowATM(String allowATM) {
		this.allowATM = allowATM;
	}

	public String getAllowDebitEMV() {
		return allowDebitEMV;
	}

	public void setAllowDebitEMV(String allowDebitEMV) {
		this.allowDebitEMV = allowDebitEMV;
	}

	public String getAllowKCCEMV() {
		return allowKCCEMV;
	}

	public void setAllowKCCEMV(String allowKCCEMV) {
		this.allowKCCEMV = allowKCCEMV;
	}

	public String getAllowPMJDY() {
		return allowPMJDY;
	}

	public void setAllowPMJDY(String allowPMJDY) {
		this.allowPMJDY = allowPMJDY;
	}

	public Integer getAcqId() {
		return acqId;
	}

	public void setAcqId(Integer acqId) {
		this.acqId = acqId;
	}

	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getSystemAlerts() {
		return systemAlerts;
	}

	public void setSystemAlerts(String systemAlerts) {
		this.systemAlerts = systemAlerts;
	}

	public String getTxnAlerts() {
		return txnAlerts;
	}

	public void setTxnAlerts(String txnAlerts) {
		this.txnAlerts = txnAlerts;
	}

	public String getTxnFees() {
		return txnFees;
	}

	public void setTxnFees(String txnFees) {
		this.txnFees = txnFees;
	}

	public String getFormatType() {
		return formatType;
	}

	public void setFormatType(String formatType) {
		this.formatType = formatType;
	}

	public String getBankType() {
		return bankType;
	}

	public void setBankType(String bankType) {
		this.bankType = bankType;
	}

	public String getNpciName() {
		return npciName;
	}

	public void setNpciName(String npciName) {
		this.npciName = npciName;
	}

	public String getCardType() {
		return cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	public String getCardingFileStructure() {
		return cardingFileStructure;
	}

	public void setCardingFileStructure(String cardingFileStructure) {
		this.cardingFileStructure = cardingFileStructure;
	}

	public Date getStatusChangeDate() {
		return statusChangeDate;
	}

	public void setStatusChangeDate(Date statusChangeDate) {
		this.statusChangeDate = statusChangeDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDebitCardType() {
		return debitCardType;
	}

	public void setDebitCardType(String debitCardType) {
		this.debitCardType = debitCardType;
	}

	public String getDebitEmvCardType() {
		return debitEmvCardType;
	}

	public void setDebitEmvCardType(String debitEmvCardType) {
		this.debitEmvCardType = debitEmvCardType;
	}

	public String getKccCardType() {
		return kccCardType;
	}

	public void setKccCardType(String kccCardType) {
		this.kccCardType = kccCardType;
	}

	public String getKccEmvCardType() {
		return kccEmvCardType;
	}

	public void setKccEmvCardType(String kccEmvCardType) {
		this.kccEmvCardType = kccEmvCardType;
	}

	public String getPmjdyCardType() {
		return pmjdyCardType;
	}

	public void setPmjdyCardType(String pmjdyCardType) {
		this.pmjdyCardType = pmjdyCardType;
	}

	public Integer getPinTries() {
		return pinTries;
	}

	public void setPinTries(Integer pinTries) {
		this.pinTries = pinTries;
	}

	public Integer getJointCardLimit() {
		return jointCardLimit;
	}

	public void setJointCardLimit(Integer jointCardLimit) {
		this.jointCardLimit = jointCardLimit;
	}

	public Date getSoftLaunchDate() {
		return softLaunchDate;
	}

	public void setSoftLaunchDate(Date softLaunchDate) {
		this.softLaunchDate = softLaunchDate;
	}

	public Date getLiveDate() {
		return liveDate;
	}

	public void setLiveDate(Date liveDate) {
		this.liveDate = liveDate;
	}

	public String getTranFeesSkipAcq() {
		return tranFeesSkipAcq;
	}

	public void setTranFeesSkipAcq(String tranFeesSkipAcq) {
		this.tranFeesSkipAcq = tranFeesSkipAcq;
	}

	public Integer getMaxSmsAlertsContacts() {
		return maxSmsAlertsContacts;
	}

	public void setMaxSmsAlertsContacts(Integer maxSmsAlertsContacts) {
		this.maxSmsAlertsContacts = maxSmsAlertsContacts;
	}

	public String getBankSmsCode() {
		return bankSmsCode;
	}

	public void setBankSmsCode(String bankSmsCode) {
		this.bankSmsCode = bankSmsCode;
	}

	public Date getDisabledDate() {
		return disabledDate;
	}

	public void setDisabledDate(Date disabledDate) {
		this.disabledDate = disabledDate;
	}

	public String getSecureIp() {
		return secureIp;
	}

	public void setSecureIp(String secureIp) {
		this.secureIp = secureIp;
	}

	public String getMmidUploadFormat() {
		return mmidUploadFormat;
	}

	public void setMmidUploadFormat(String mmidUploadFormat) {
		this.mmidUploadFormat = mmidUploadFormat;
	}

	public Integer getLastInstaCardSeq() {
		return lastInstaCardSeq;
	}

	public void setLastInstaCardSeq(Integer lastInstaCardSeq) {
		this.lastInstaCardSeq = lastInstaCardSeq;
	}

	public String getCardIssuer() {
		return cardIssuer;
	}

	public void setCardIssuer(String cardIssuer) {
		this.cardIssuer = cardIssuer;
	}

	public String getPrepaidIssuing() {
		return prepaidIssuing;
	}

	public void setPrepaidIssuing(String prepaidIssuing) {
		this.prepaidIssuing = prepaidIssuing;
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}

	public Integer getPrepaidSponsorbankId() {
		return prepaidSponsorbankId;
	}

	public void setPrepaidSponsorbankId(Integer prepaidSponsorbankId) {
		this.prepaidSponsorbankId = prepaidSponsorbankId;
	}

	public String getVirtualAccountNumber() {
		return virtualAccountNumber;
	}

	public void setVirtualAccountNumber(String virtualAccountNumber) {
		this.virtualAccountNumber = virtualAccountNumber;
	}

	public String getIsOncardSarv() {
		return isOncardSarv;
	}

	public void setIsOncardSarv(String isOncardSarv) {
		this.isOncardSarv = isOncardSarv;
	}

	public Date getCardsarvMigDate() {
		return cardsarvMigDate;
	}

	public void setCardsarvMigDate(Date cardsarvMigDate) {
		this.cardsarvMigDate = cardsarvMigDate;
	}

	public String getIsOtpWithdrawal() {
		return isOtpWithdrawal;
	}

	public void setIsOtpWithdrawal(String isOtpWithdrawal) {
		this.isOtpWithdrawal = isOtpWithdrawal;
	}

	public Integer getOtpWithdrawalThreshold() {
		return otpWithdrawalThreshold;
	}

	public void setOtpWithdrawalThreshold(Integer otpWithdrawalThreshold) {
		this.otpWithdrawalThreshold = otpWithdrawalThreshold;
	}

	public String getEcomAuthPageId() {
		return ecomAuthPageId;
	}

	public void setEcomAuthPageId(String ecomAuthPageId) {
		this.ecomAuthPageId = ecomAuthPageId;
	}

}