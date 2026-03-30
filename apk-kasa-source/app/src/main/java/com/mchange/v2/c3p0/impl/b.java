package com.mchange.v2.c3p0.impl;

/* JADX INFO: compiled from: AbstractIdentityTokenized.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements l {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return getIdentityToken().equals(((l) obj).getIdentityToken());
        }
        return false;
    }

    public int hashCode() {
        return ~getIdentityToken().hashCode();
    }
}
