package com.tplink.hellotp.features.device.deviceavailability;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public enum EnumCountry {
    EU("EU"),
    US("US"),
    UK("UK"),
    JP("JP"),
    FR("FR"),
    AU("AU"),
    IT("IT");

    private static Map<String, EnumCountry> countryMap = new HashMap();
    private String name;

    static {
        for (EnumCountry enumCountry : values()) {
            countryMap.put(enumCountry.getName(), enumCountry);
        }
    }

    EnumCountry(String str) {
        this.name = str;
    }

    @Nullable
    public static EnumCountry fromSpecs(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return countryMap.get(str);
    }

    public static EnumCountry fromString(String str) {
        return countryMap.get(str);
    }

    public String getName() {
        return this.name;
    }

    @NonNull
    public static EnumCountry fromSpecs(@Nullable String str, @NonNull EnumCountry enumCountry) {
        EnumCountry enumCountry2;
        return (str == null || (enumCountry2 = countryMap.get(str)) == null) ? enumCountry : enumCountry2;
    }
}
