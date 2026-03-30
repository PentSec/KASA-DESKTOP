package com.tplink.libtpnetwork.serialize;

import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.c;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.common.DeviceState;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import w10.d;

/* JADX INFO: loaded from: classes6.dex */
public class KasaSerializeUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f71095a = "KasaSerializeUtils";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Gson f71096b = new Gson();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Gson f71097c = new c().d(DeviceState.class, new g<DeviceState>() { // from class: com.tplink.libtpnetwork.serialize.KasaSerializeUtils.1
        @Override // com.google.gson.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceState deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            j jVarF = hVar.f();
            if (jVarF == null) {
                return (DeviceState) fVar.b(hVar, type);
            }
            Class<?> cls = null;
            String strJ = jVarF.v("typeUri") ? jVarF.s("typeUri").j() : null;
            if (TextUtils.a(strJ)) {
                return (DeviceState) fVar.b(hVar, type);
            }
            try {
                cls = Class.forName(strJ);
            } catch (ClassNotFoundException e11) {
                qb0.a.f(KasaSerializeUtils.f71095a, Log.getStackTraceString(e11));
            }
            if (cls == null) {
                cls = DeviceState.class;
            }
            Object objB = fVar.b(hVar, cls);
            return objB instanceof DeviceState ? (DeviceState) objB : (DeviceState) fVar.b(hVar, type);
        }
    }).b();

    public static <T> List<T> b(String str, String str2, String str3, Class<T> cls) {
        Object objC = d.c(str, str2, str3);
        if (objC instanceof String) {
            try {
                return (List) f71097c.m((String) objC, new a(new Class[]{cls}));
            } catch (JsonSyntaxException e11) {
                qb0.a.e(e11.toString());
            }
        }
        return new ArrayList();
    }

    public static void c(String str, Object obj, String str2, String str3) {
        d.l(str, f71096b.u(obj), str2, str3);
    }
}
