package com.tplinkra.iot.events;

import com.google.gson.i;
import com.google.gson.l;
import com.tplinkra.common.utils.Utils;
import java.util.HashMap;
import java.util.Map;
import w4.b;
import w4.d;
import w4.e;

/* JADX INFO: loaded from: classes7.dex */
public class EPath {
    private static final Map<String, String> DEFAULTS;
    private b document;

    static {
        HashMap map = new HashMap();
        DEFAULTS = map;
        map.put("$.serviceContext.iotContext.deviceContext.deviceAlias", "Device");
    }

    public EPath(Message message) {
        this.document = d.b(Utils.A0(message));
    }

    private String expand(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("$.");
        String[] strArrSplit = str.split("\\.");
        int i11 = 0;
        for (String str2 : strArrSplit) {
            sb2.append(str2);
            i11++;
            if (i11 < strArrSplit.length) {
                sb2.append(".");
            }
        }
        return sb2.toString();
    }

    public Object eval(String str) {
        String strExpand = expand(str);
        Object objA = this.document.a(strExpand, new e[0]);
        if (objA == null || (objA instanceof i)) {
            String str2 = DEFAULTS.get(strExpand);
            return Utils.h0(str2) ? "" : str2;
        }
        if (objA instanceof l) {
            l lVar = (l) objA;
            if (lVar.s()) {
                return lVar.j();
            }
            if (lVar.r()) {
                return Long.valueOf(lVar.h());
            }
            if (lVar.p()) {
                return Boolean.valueOf(lVar.a());
            }
        }
        return "";
    }
}
