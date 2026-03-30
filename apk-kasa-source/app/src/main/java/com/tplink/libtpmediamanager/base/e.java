package com.tplink.libtpmediamanager.base;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: MediaRepositoryStore.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, b> f69931a = new HashMap<>();

    public final void a() {
        Iterator<b> it = this.f69931a.values().iterator();
        while (it.hasNext()) {
            it.next().onCleared();
        }
        this.f69931a.clear();
    }

    final b b(String key) {
        return this.f69931a.get(key);
    }

    final void c(String key, b repository) {
        this.f69931a.put(key, repository);
    }
}
