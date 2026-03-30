package com.tplink.hellotp.features.onboarding.common.pager.navigation;

import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;

/* JADX INFO: compiled from: PageNavigationImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements PageNavigation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.common.pager.navigation.a f18682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.common.pager.navigation.a f18683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.common.pager.navigation.a f18684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.common.pager.navigation.a f18685d;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.common.pager.navigation.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PageNavigationImpl.java */
    public static final class C0317b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.tplink.hellotp.features.onboarding.common.pager.navigation.a f18687b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.tplink.hellotp.features.onboarding.common.pager.navigation.a f18689d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.tplink.hellotp.features.onboarding.common.pager.navigation.a f18686a = new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_FORWARD);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.tplink.hellotp.features.onboarding.common.pager.navigation.a f18688c = new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.NAVIGATE_BACKWARD);

        public b e() {
            return new b(this);
        }

        public C0317b f(com.tplink.hellotp.features.onboarding.common.pager.navigation.a aVar) {
            this.f18688c = aVar;
            return this;
        }

        public C0317b g(com.tplink.hellotp.features.onboarding.common.pager.navigation.a aVar) {
            this.f18689d = aVar;
            return this;
        }

        public C0317b h(com.tplink.hellotp.features.onboarding.common.pager.navigation.a aVar) {
            this.f18686a = aVar;
            return this;
        }

        public C0317b i(com.tplink.hellotp.features.onboarding.common.pager.navigation.a aVar) {
            this.f18687b = aVar;
            return this;
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation
    public com.tplink.hellotp.features.onboarding.common.pager.navigation.a a() {
        return this.f18682a;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation
    public com.tplink.hellotp.features.onboarding.common.pager.navigation.a b() {
        return this.f18683b;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation
    public com.tplink.hellotp.features.onboarding.common.pager.navigation.a c() {
        return this.f18685d;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation
    public com.tplink.hellotp.features.onboarding.common.pager.navigation.a d() {
        return this.f18684c;
    }

    private b(C0317b c0317b) {
        this.f18682a = c0317b.f18686a;
        this.f18683b = c0317b.f18687b;
        this.f18684c = c0317b.f18688c;
        this.f18685d = c0317b.f18689d;
    }
}
