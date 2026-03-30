package com.tplink.iot.cloud.bean.common;

import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.google.gson.l;
import com.google.gson.m;
import com.google.gson.n;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MapJsonAdapter implements n<Map<String, Object>>, g<Map<String, Object>> {
    private Object read(h hVar) {
        if (hVar.k()) {
            ArrayList arrayList = new ArrayList();
            Iterator<h> it = hVar.e().iterator();
            while (it.hasNext()) {
                arrayList.add(read(it.next()));
            }
            return arrayList;
        }
        if (hVar.m()) {
            HashMap map = new HashMap();
            j jVarF = hVar.f();
            for (String str : jVarF.x()) {
                map.put(str, read(jVarF.s(str)));
            }
            return map;
        }
        if (!hVar.n()) {
            hVar.l();
            return null;
        }
        l lVarG = hVar.g();
        if (lVarG.s()) {
            return lVarG.j();
        }
        if (lVarG.p()) {
            return Boolean.valueOf(lVarG.a());
        }
        if (!lVarG.r()) {
            return null;
        }
        double dDoubleValue = lVarG.i().doubleValue();
        if (dDoubleValue > 9.223372036854776E18d) {
            return Double.valueOf(dDoubleValue);
        }
        long j11 = (long) dDoubleValue;
        return dDoubleValue == ((double) j11) ? Long.valueOf(j11) : Double.valueOf(dDoubleValue);
    }

    @Override // com.google.gson.g
    public Map<String, Object> deserialize(h hVar, Type type, f fVar) throws JsonParseException {
        if (!hVar.m()) {
            return (Map) fVar.b(hVar, type);
        }
        HashMap map = new HashMap();
        j jVarF = hVar.f();
        for (String str : jVarF.x()) {
            map.put(str, read(jVarF.s(str)));
        }
        return map;
    }

    @Override // com.google.gson.n
    public h serialize(Map<String, Object> map, Type type, m mVar) {
        return mVar.a(map, type);
    }
}
