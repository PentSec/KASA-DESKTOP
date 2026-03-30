package com.tplink.cloud.define;

/* JADX INFO: loaded from: classes3.dex */
public enum EnumAccountStatus {
    ACCOUNT_STATUS_UNREGISTERED(0, "UNREGISTERED"),
    ACCOUNT_STATUS_NORMAL(1, "NORMAL"),
    ACCOUNT_STATUS_LOCKED(2, "LOCKED"),
    ACCOUNT_STATUS_UNACTIVATED(3, "UNACTIVATED");

    private String name;
    private int value;

    EnumAccountStatus(int i11, String str) {
        this.value = i11;
        this.name = str;
    }

    public static EnumAccountStatus getStatusByInt(int i11) {
        if (i11 == 0) {
            return ACCOUNT_STATUS_UNREGISTERED;
        }
        if (i11 == 1) {
            return ACCOUNT_STATUS_NORMAL;
        }
        if (i11 == 2) {
            return ACCOUNT_STATUS_LOCKED;
        }
        if (i11 != 3) {
            return null;
        }
        return ACCOUNT_STATUS_UNACTIVATED;
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }
}
