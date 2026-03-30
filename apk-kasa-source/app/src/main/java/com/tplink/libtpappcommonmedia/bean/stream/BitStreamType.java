package com.tplink.libtpappcommonmedia.bean.stream;

import com.tplink.libtpmediastatistics.SSLClient;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum BitStreamType {
    MINOR_VGA("VGA", "640*360"),
    MAIN_HD("HD", "1920*1080");

    private static Map<String, BitStreamType> dist = new HashMap();
    private String resolution;
    private String value;

    static {
        for (BitStreamType bitStreamType : values()) {
            dist.put(bitStreamType.value, bitStreamType);
        }
    }

    BitStreamType(String value, String resolution) {
        this.value = value;
        this.resolution = resolution;
    }

    public static BitStreamType fromString(String value) {
        if (value != null) {
            return dist.get(value);
        }
        return null;
    }

    public boolean equals(BitStreamType bitStreamType) {
        return this.value.equals(bitStreamType.value) && this.resolution.equals(bitStreamType.resolution);
    }

    public String getResolution() {
        return this.resolution;
    }

    public int getResolutionPixels() {
        try {
            String[] strArrSplit = getResolution().split("\\*");
            return Integer.parseInt(strArrSplit[0]) * Integer.parseInt(strArrSplit[1]);
        } catch (Exception unused) {
            return 0;
        }
    }

    public String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "BitStreamType(" + this.value + SSLClient.COMMA + this.resolution + ")";
    }
}
