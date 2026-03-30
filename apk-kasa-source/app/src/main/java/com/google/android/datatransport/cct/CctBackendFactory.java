package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import v1.f;
import v1.k;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class CctBackendFactory implements v1.c {
    @Override // v1.c
    public k create(f fVar) {
        return new d(fVar.b(), fVar.e(), fVar.d());
    }
}
