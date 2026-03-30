package com.tplinkra.iot;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public enum IOTResponseStatus {
    SUCCESS(0),
    ERROR(1),
    PROGRESS(2),
    FAILED(3),
    CANCELLED(4),
    UNAUTHORIZED(5),
    FORBIDDEN(6),
    TIMEOUT(7);

    private static Map<Integer, IOTResponseStatus> code2ValueMap;
    private int code;

    static {
        IOTResponseStatus iOTResponseStatus = SUCCESS;
        IOTResponseStatus iOTResponseStatus2 = ERROR;
        IOTResponseStatus iOTResponseStatus3 = PROGRESS;
        IOTResponseStatus iOTResponseStatus4 = FAILED;
        IOTResponseStatus iOTResponseStatus5 = CANCELLED;
        IOTResponseStatus iOTResponseStatus6 = UNAUTHORIZED;
        IOTResponseStatus iOTResponseStatus7 = FORBIDDEN;
        IOTResponseStatus iOTResponseStatus8 = TIMEOUT;
        HashMap map = new HashMap();
        code2ValueMap = map;
        map.put(0, iOTResponseStatus);
        code2ValueMap.put(1, iOTResponseStatus2);
        code2ValueMap.put(2, iOTResponseStatus3);
        code2ValueMap.put(3, iOTResponseStatus4);
        code2ValueMap.put(4, iOTResponseStatus5);
        code2ValueMap.put(5, iOTResponseStatus6);
        code2ValueMap.put(6, iOTResponseStatus7);
        code2ValueMap.put(7, iOTResponseStatus8);
    }

    IOTResponseStatus(int i11) {
        this.code = i11;
    }

    public int getCode() {
        return this.code;
    }

    public static IOTResponseStatus valueOf(int i11) {
        return code2ValueMap.get(Integer.valueOf(i11));
    }
}
