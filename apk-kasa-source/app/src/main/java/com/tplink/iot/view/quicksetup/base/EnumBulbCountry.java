package com.tplink.iot.view.quicksetup.base;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public enum EnumBulbCountry {
    EU("EU"),
    US("US"),
    JP("JP");

    private static Map<String, EnumBulbCountry> countryMap;
    private String name;

    static {
        EnumBulbCountry enumBulbCountry = EU;
        EnumBulbCountry enumBulbCountry2 = US;
        EnumBulbCountry enumBulbCountry3 = JP;
        HashMap map = new HashMap();
        countryMap = map;
        map.put("EN", enumBulbCountry);
        countryMap.put("JP", enumBulbCountry3);
        countryMap.put("US", enumBulbCountry2);
        countryMap.put("CA", enumBulbCountry2);
        countryMap.put("MX", enumBulbCountry2);
        countryMap.put("TW", enumBulbCountry2);
        countryMap.put("TH", enumBulbCountry2);
        countryMap.put("PH", enumBulbCountry2);
    }

    EnumBulbCountry(String str) {
        this.name = str;
    }

    public static EnumBulbCountry fromString(String str) {
        EnumBulbCountry enumBulbCountry = countryMap.get(str);
        return enumBulbCountry == null ? EU : enumBulbCountry;
    }

    public String getName() {
        return this.name;
    }
}
