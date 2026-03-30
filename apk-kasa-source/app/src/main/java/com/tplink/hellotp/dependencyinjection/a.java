package com.tplink.hellotp.dependencyinjection;

import android.app.Application;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.lang.NotImplementedException;

/* JADX INFO: compiled from: AppDependencyInjector.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class, n1<?>> f10905a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Application f10906b;

    public a(Application application) {
        this.f10906b = application;
        b();
    }

    private <T> n1<T> a(Class<T> cls) {
        if (this.f10905a.containsKey(cls)) {
            return (n1) this.f10905a.get(cls);
        }
        throw new NotImplementedException("Please register provider to use type.");
    }

    private void b() {
        for (Map.Entry<Class, n1<?>> entry : AppDependencyRegistry.a(this.f10906b).entrySet()) {
            c(entry.getKey(), entry.getValue());
        }
    }

    private <T> void c(Class<T> cls, n1<T> n1Var) {
        this.f10905a.put(cls, n1Var);
    }

    @Override // com.tplink.hellotp.dependencyinjection.m1
    public <T> T get(Class<T> cls) {
        T tA = a(cls).a();
        if (tA != null) {
            return tA;
        }
        throw new NotImplementedException("Please register provider to use type.");
    }
}
