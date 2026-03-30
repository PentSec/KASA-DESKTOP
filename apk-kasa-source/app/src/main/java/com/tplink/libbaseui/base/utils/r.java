package com.tplink.libbaseui.base.utils;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TPCareBus.java */
/* JADX INFO: loaded from: classes6.dex */
public class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static r f64265b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<a> f64266a = new ArrayList();

    /* JADX INFO: compiled from: TPCareBus.java */
    @FunctionalInterface
    public interface a {
        void z8();
    }

    public static r a() {
        if (f64265b == null) {
            synchronized (r.class) {
                if (f64265b == null) {
                    f64265b = new r();
                }
            }
        }
        return f64265b;
    }

    public void b() {
        if (this.f64266a.isEmpty()) {
            return;
        }
        for (a aVar : this.f64266a) {
            if (aVar != null) {
                aVar.z8();
            }
        }
    }

    public void c(a aVar) {
        if (aVar != null) {
            this.f64266a.add(aVar);
        }
    }

    public void d(a aVar) {
        if (aVar != null) {
            this.f64266a.remove(aVar);
        }
    }
}
