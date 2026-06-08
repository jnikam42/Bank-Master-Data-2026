package com.sarvatra.masterdataservice.service.convertor;

import org.springframework.beans.BeanUtils;

public abstract class ConverterBase extends BeanUtils{
	public static void convert(Object source, Object target){
		copyProperties(source, target);
	}
}
