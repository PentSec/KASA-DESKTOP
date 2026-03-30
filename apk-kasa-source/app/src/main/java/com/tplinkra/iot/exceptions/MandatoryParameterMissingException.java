package com.tplinkra.iot.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class MandatoryParameterMissingException extends InvalidRequestException {
    public MandatoryParameterMissingException(String str) {
        super("Mandatory parameter missing: " + str);
    }
}
