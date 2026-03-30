package com.mchange.v2.cmdline;

/* JADX INFO: loaded from: classes3.dex */
public class UnexpectedSwitchException extends BadCommandLineException {

    /* JADX INFO: renamed from: sw, reason: collision with root package name */
    String f10115sw;

    UnexpectedSwitchException(String str, String str2) {
        super(str);
        this.f10115sw = str2;
    }

    public String getUnexpectedSwitch() {
        return this.f10115sw;
    }
}
