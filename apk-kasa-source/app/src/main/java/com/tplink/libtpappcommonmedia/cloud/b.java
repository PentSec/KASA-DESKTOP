package com.tplink.libtpappcommonmedia.cloud;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: HolderMediaAccountContext.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C0413b f68043b = new C0413b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f68044a = new f();

    /* JADX INFO: renamed from: com.tplink.libtpappcommonmedia.cloud.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HolderMediaAccountContext.java */
    static class C0413b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<c, b> f68045a;

        b a(c parentContext) {
            b bVar = this.f68045a.get(parentContext);
            if (bVar != null) {
                return bVar;
            }
            b bVar2 = new b();
            this.f68045a.put(parentContext, bVar2);
            return bVar2;
        }

        private C0413b() {
            this.f68045a = new HashMap();
        }
    }

    public static b b(c accountContext) {
        return f68043b.a(accountContext);
    }

    @Override // com.tplink.libtpappcommonmedia.cloud.g
    @NonNull
    public f a() {
        return this.f68044a;
    }
}
