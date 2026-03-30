package com.tplinkra.common.json;

import com.google.gson.a;
import com.google.gson.b;
import com.tplinkra.common.pii.PII;

/* JADX INFO: loaded from: classes7.dex */
public class PIIAwareExclusionStrategy implements a {
    @Override // com.google.gson.a
    public boolean a(Class<?> cls) {
        return false;
    }

    @Override // com.google.gson.a
    public boolean b(b bVar) {
        if (((PII) bVar.a(PII.class)) != null) {
            return true;
        }
        return PIIExclusionKeys.a(bVar.c());
    }
}
