package com.tplink.iot.privacypolicy.network.bean.params;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class PrivacyCodeParams {
    private int[] privacyCodes;

    public int[] getPrivacyCodes() {
        return this.privacyCodes;
    }

    public void setPrivacyCodes(int[] iArr) {
        this.privacyCodes = iArr;
    }

    public String toString() {
        return "PrivacyCodeParams{privacyCodes=" + Arrays.toString(this.privacyCodes) + '}';
    }
}
