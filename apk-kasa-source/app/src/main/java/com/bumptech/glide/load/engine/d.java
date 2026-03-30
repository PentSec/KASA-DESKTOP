package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import b0.a;
import java.io.File;

/* JADX INFO: compiled from: DataCacheWriter.java */
/* JADX INFO: loaded from: classes.dex */
class d<DataType> implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y.a<DataType> f2838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataType f2839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y.e f2840c;

    d(y.a<DataType> aVar, DataType datatype, y.e eVar) {
        this.f2838a = aVar;
        this.f2839b = datatype;
        this.f2840c = eVar;
    }

    @Override // b0.a.b
    public boolean a(@NonNull File file) {
        return this.f2838a.b(this.f2839b, file, this.f2840c);
    }
}
