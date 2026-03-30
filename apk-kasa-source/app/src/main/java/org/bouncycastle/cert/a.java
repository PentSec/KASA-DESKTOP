package org.bouncycastle.cert;

import ii0.q;

/* JADX INFO: loaded from: classes8.dex */
public class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final q f84984a;

    a(org.bouncycastle.asn1.q qVar) {
        this.f84984a = q.g(qVar);
    }

    public Object clone() {
        return new a((org.bouncycastle.asn1.q) this.f84984a.c());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return this.f84984a.equals(((a) obj).f84984a);
        }
        return false;
    }

    public int hashCode() {
        return this.f84984a.hashCode();
    }
}
