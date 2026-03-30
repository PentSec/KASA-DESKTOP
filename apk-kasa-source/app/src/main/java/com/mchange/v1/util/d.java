package com.mchange.v1.util;

/* JADX INFO: compiled from: SimpleMapEntry.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f9800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f9801b;

    public d(Object obj, Object obj2) {
        this.f9800a = obj;
        this.f9801b = obj2;
    }

    @Override // com.mchange.v1.util.a, java.util.Map.Entry
    public Object getKey() {
        return this.f9800a;
    }

    @Override // com.mchange.v1.util.a, java.util.Map.Entry
    public Object getValue() {
        return this.f9801b;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        this.f9801b = obj;
        return obj;
    }
}
