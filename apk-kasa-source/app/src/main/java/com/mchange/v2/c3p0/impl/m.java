package com.mchange.v2.c3p0.impl;

/* JADX INFO: compiled from: IdentityTokenizedCoalesceChecker.java */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements e6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static m f10003a = new m();

    private m() {
    }

    @Override // e6.c
    public boolean a(Object obj, Object obj2) {
        String identityToken = ((l) obj).getIdentityToken();
        String identityToken2 = ((l) obj2).getIdentityToken();
        if (identityToken != null && identityToken2 != null) {
            return identityToken.equals(identityToken2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[c3p0 bug] An IdentityTokenized object has no identity token set?!?! ");
        if (identityToken != null) {
            identityToken = identityToken2;
        }
        sb2.append(identityToken);
        throw new NullPointerException(sb2.toString());
    }

    @Override // e6.c
    public int b(Object obj) {
        String identityToken = ((l) obj).getIdentityToken();
        if (identityToken != null) {
            return identityToken.hashCode();
        }
        return 0;
    }
}
