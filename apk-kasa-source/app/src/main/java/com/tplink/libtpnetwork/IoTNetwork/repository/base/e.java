package com.tplink.libtpnetwork.IoTNetwork.repository.base;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: IoTDeviceRepositoryStore.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, b> f70614a = new HashMap<>();

    public final void a() {
        Iterator<b> it = this.f70614a.values().iterator();
        while (it.hasNext()) {
            it.next().onCleared();
        }
        this.f70614a.clear();
    }

    final b b(String str) {
        return this.f70614a.get(str);
    }

    final void c(String str, b bVar) {
        this.f70614a.put(str, bVar);
    }
}
