package com.tplinkra.tpcommon.discovery.tdp;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.c;
import com.tplinkra.tpcommon.discovery.tdp.TDPDevice;

/* JADX INFO: loaded from: classes7.dex */
public class JsonPayloadParser<T extends TDPDevice> {
    private static final Gson UNIFIED_GSON = new c().c().b();
    private Class<T> mPayloadClazz;

    public JsonPayloadParser(Class<T> cls) {
        this.mPayloadClazz = cls;
    }

    public T parse(byte[] bArr) {
        try {
            TDPResult tDPResult = (TDPResult) UNIFIED_GSON.m(new String(bArr), new GsonParameterizedType(TDPResult.class, new Class[]{this.mPayloadClazz}, null));
            if (tDPResult.getErrorCode() == 0) {
                return (T) tDPResult.getResult();
            }
        } catch (JsonSyntaxException unused) {
        }
        return null;
    }
}
