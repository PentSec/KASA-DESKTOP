package com.tplink.libtpappcommonmedia.cloud;

import java.util.HashMap;

/* JADX INFO: compiled from: MediaCloudRepositoryStore.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, a> f68050a = new HashMap<>();

    final a a(String key) {
        return this.f68050a.get(key);
    }

    final void b(String key, a cloudRepository) {
        this.f68050a.put(key, cloudRepository);
    }
}
