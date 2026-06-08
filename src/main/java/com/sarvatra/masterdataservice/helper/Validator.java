package com.sarvatra.masterdataservice.helper;

import java.lang.reflect.Field;
import java.util.regex.Pattern;

import com.sarvatra.masterdataservice.model.RestResponse;
import com.sarvatra.masterdataservice.model.RestStatus;

public interface Validator {
	public default RestResponse validate() {
        return validateFields(this);
    }

    default RestResponse validateFields(Object obj) {
        Class<?> clazz = obj.getClass();
        Field[] fields = clazz.getDeclaredFields();
        RestStatus status = new RestStatus();
        RestResponse response = new RestResponse();
        for (Field field : fields) {
            field.setAccessible(true);
            try {
                Object fieldValue = field.get(obj);
                if (fieldValue != null) {
                    if (!field.getType().isPrimitive() && Validator.class.isAssignableFrom(field.getType())) {
                        // If the field is an object implementing Validator, recursively validate it
                        validateFields(fieldValue);
                    } else if (field.isAnnotationPresent(Validate.class)) {
                        Validate validate = field.getAnnotation(Validate.class);
                        if (!Pattern.matches(validate.regex(), fieldValue.toString())) {
                            status.setResponseCode(validate.responseCode());
                            status.setResponseMessage(validate.responseMessage());
                            response.setResponseStatus(status);
                            return response;
                        }
                    }
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
		return null;
    }
}
