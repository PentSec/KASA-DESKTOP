package com.tplink.hellotp.service;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: JobServiceIdGenerator.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f21901a = new AtomicInteger(100);

    public static int a() {
        return f21901a.incrementAndGet();
    }
}
