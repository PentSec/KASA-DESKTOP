package com.mchange.net;

/* JADX INFO: loaded from: classes2.dex */
public class SmtpException extends ProtocolException {
    int resp_num;

    public SmtpException() {
    }

    public int getSmtpResponseNumber() {
        return this.resp_num;
    }

    public SmtpException(String str) {
        super(str);
    }

    public SmtpException(int i11, String str) {
        this(str);
        this.resp_num = i11;
    }
}
