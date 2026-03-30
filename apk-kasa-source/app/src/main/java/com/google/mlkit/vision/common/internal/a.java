package com.google.mlkit.vision.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.inject.Provider;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<Object>, Provider<Object>> f8394a = new HashMap();

    /* JADX INFO: renamed from: com.google.mlkit.vision.common.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    @KeepForSdk
    public static class C0169a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<Object> f8395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Provider<Object> f8396b;

        final Class<Object> a() {
            return this.f8395a;
        }

        final Provider<Object> b() {
            return this.f8396b;
        }
    }

    a(Set<C0169a> set) {
        for (C0169a c0169a : set) {
            this.f8394a.put(c0169a.a(), c0169a.b());
        }
    }
}
