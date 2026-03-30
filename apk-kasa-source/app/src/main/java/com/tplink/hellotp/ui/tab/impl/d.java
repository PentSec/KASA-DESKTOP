package com.tplink.hellotp.ui.tab.impl;

import com.tplink.hellotp.ui.tab.impl.b;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final b.f f22937a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f22938b = new c(null);

    /* JADX INFO: compiled from: ViewUtils.java */
    class a implements b.f {
        a() {
        }

        @Override // com.tplink.hellotp.ui.tab.impl.b.f
        public com.tplink.hellotp.ui.tab.impl.b createAnimator() {
            return new com.tplink.hellotp.ui.tab.impl.b(new com.tplink.hellotp.ui.tab.impl.c());
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    private interface b {
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    private static class c implements b {
        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    static com.tplink.hellotp.ui.tab.impl.b a() {
        return f22937a.createAnimator();
    }
}
