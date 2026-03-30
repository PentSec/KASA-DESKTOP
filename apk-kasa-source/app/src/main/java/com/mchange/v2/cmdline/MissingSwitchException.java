package com.mchange.v2.cmdline;

/* JADX INFO: loaded from: classes3.dex */
public class MissingSwitchException extends BadCommandLineException {

    /* JADX INFO: renamed from: sw, reason: collision with root package name */
    String f10113sw;

    MissingSwitchException(String str, String str2) {
        super(str);
        this.f10113sw = str2;
    }

    public String getMissingSwitch() {
        return this.f10113sw;
    }
}
