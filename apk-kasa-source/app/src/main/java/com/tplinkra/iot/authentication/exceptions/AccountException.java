package com.tplinkra.iot.authentication.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class AccountException extends AuthenticationException {
    public AccountException(Integer num, String str) {
        super(num, str);
    }

    public AccountException(Integer num, String str, Exception exc) {
        super(num, str, exc);
    }

    public AccountException(Integer num, Exception exc) {
        super(num, exc);
    }

    public AccountException(AccountException accountException, Long l11) {
        super(accountException.getErrorCode(), accountException.getMessage());
        setAccountId(l11);
    }
}
