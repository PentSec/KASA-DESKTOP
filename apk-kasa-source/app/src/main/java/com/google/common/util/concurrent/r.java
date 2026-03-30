package com.google.common.util.concurrent;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes2.dex */
final class r {
    static void a(Throwable t11) {
        com.google.common.base.l.r(t11);
        if (t11 instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }
}
