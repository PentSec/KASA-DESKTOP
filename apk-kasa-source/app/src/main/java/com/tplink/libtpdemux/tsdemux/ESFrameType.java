package com.tplink.libtpdemux.tsdemux;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum ESFrameType {
    ES_FRAME_TYPE_INVALID(-1),
    H264_NALUTYPE_NONIDR(1),
    H264_NALUTYPE_PARA(2),
    H264_NALUTYPE_PARB(3),
    H264_NALUTYPE_PARC(4),
    H264_NALUTYPE_IDR(5),
    H264_NALUTYPE_SEI(6),
    H264_NALUTYPE_SPS(7),
    H264_NALUTYPE_PPS(8),
    H264_NALUTYPE_DELIMITER(9),
    H264_NALUTYPE_EOSEQ(10),
    H264_NALUTYPE_EOSTRM(11),
    H264_NALUTYPE_FILLER(12),
    H265_NALUTYPE_VPS(32),
    H265_NALUTYPE_SPS(33),
    H265_NALUTYPE_PPS(34),
    H265_NALUTYPE_IDR(19),
    H265_NALUTYPE_IDR_N_LP(20),
    H265_NALUTYPE_BLA(16),
    H265_NALUTYPE_RSV_IRAP_VCL23(23),
    H265_NALUTYPE_SLICEN(1000),
    H265_NALUTYPE_SLICER(1001);

    private static final Map<Integer, ESFrameType> map = new HashMap();
    int value;

    static {
        for (ESFrameType eSFrameType : values()) {
            map.put(Integer.valueOf(eSFrameType.getValue()), eSFrameType);
        }
    }

    ESFrameType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public static ESFrameType valueOf(int value) {
        return map.get(Integer.valueOf(value));
    }
}
