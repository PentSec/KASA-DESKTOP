package io.reactivex.internal.util;

/* JADX INFO: compiled from: BlockingHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static void a() {
        if (if0.a.j()) {
            if ((Thread.currentThread() instanceof io.reactivex.internal.schedulers.g) || if0.a.p()) {
                throw new IllegalStateException("Attempt to block on a Scheduler " + Thread.currentThread().getName() + " that doesn't support blocking operators as they may lead to deadlock");
            }
        }
    }
}
