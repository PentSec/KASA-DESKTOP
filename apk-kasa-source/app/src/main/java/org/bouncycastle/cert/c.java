package org.bouncycastle.cert;

import ii0.l;
import ii0.p;
import ii0.x;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private x.b f84987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f84988b;

    c(x.b bVar, boolean z11, p pVar) {
        l lVarH;
        this.f84987a = bVar;
        this.f84988b = pVar;
        if (z11 && bVar.j() && (lVarH = bVar.g().h(l.f78512x)) != null) {
            this.f84988b = p.g(lVarH.k());
        }
    }

    public p a() {
        return this.f84988b;
    }
}
