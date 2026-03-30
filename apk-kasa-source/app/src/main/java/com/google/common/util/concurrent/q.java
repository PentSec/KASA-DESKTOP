package com.google.common.util.concurrent;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: OverflowAvoidingLockSupport.java */
/* JADX INFO: loaded from: classes2.dex */
final class q {
    static void a(Object blocker, long nanos) {
        LockSupport.parkNanos(blocker, Math.min(nanos, 2147483647999999999L));
    }
}
