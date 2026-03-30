package com.mchange.v2.cmdline;

/* JADX INFO: loaded from: classes3.dex */
public class UnexpectedSwitchArgumentException extends BadCommandLineException {
    String arg;

    /* JADX INFO: renamed from: sw, reason: collision with root package name */
    String f10114sw;

    UnexpectedSwitchArgumentException(String str, String str2, String str3) {
        super(str);
        this.f10114sw = str2;
        this.arg = str3;
    }

    public String getSwitch() {
        return this.f10114sw;
    }

    public String getUnexpectedArgument() {
        return this.arg;
    }
}
