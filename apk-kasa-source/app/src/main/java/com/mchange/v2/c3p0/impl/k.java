package com.mchange.v2.c3p0.impl;

import java.io.ObjectStreamException;

/* JADX INFO: compiled from: IdentityTokenResolvable.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k extends b {
    public static Object doResolve(l lVar) {
        return com.mchange.v2.c3p0.b.j(lVar);
    }

    protected Object readResolve() throws ObjectStreamException {
        Object objDoResolve = doResolve(this);
        verifyResolve(objDoResolve);
        return objDoResolve;
    }

    protected void verifyResolve(Object obj) throws ObjectStreamException {
    }
}
