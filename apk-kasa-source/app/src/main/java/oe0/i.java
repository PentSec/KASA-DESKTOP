package oe0;

import android.app.Application;

/* JADX INFO: compiled from: BLEManager.java */
/* JADX INFO: loaded from: classes4.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Application f84128a;

    /* JADX INFO: compiled from: BLEManager.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final i f84129a = new i();
    }

    i() {
    }

    public static i b() {
        return a.f84129a;
    }

    Application a() {
        return this.f84128a;
    }

    void c(Application application) {
        this.f84128a = application;
    }
}
