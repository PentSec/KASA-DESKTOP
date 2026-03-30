package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
public final class PriorityTaskManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f6576a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityQueue<Integer> f6577b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6578c = Integer.MIN_VALUE;

    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int priority, int highestPriority) {
            StringBuilder sb2 = new StringBuilder(60);
            sb2.append("Priority too low [priority=");
            sb2.append(priority);
            sb2.append(", highest=");
            sb2.append(highestPriority);
            sb2.append("]");
            super(sb2.toString());
        }
    }

    public void a(int priority) {
        synchronized (this.f6576a) {
            this.f6577b.add(Integer.valueOf(priority));
            this.f6578c = Math.max(this.f6578c, priority);
        }
    }

    public void b(int priority) throws PriorityTooLowException {
        synchronized (this.f6576a) {
            if (this.f6578c != priority) {
                throw new PriorityTooLowException(priority, this.f6578c);
            }
        }
    }

    public void c(int priority) {
        synchronized (this.f6576a) {
            this.f6577b.remove(Integer.valueOf(priority));
            this.f6578c = this.f6577b.isEmpty() ? Integer.MIN_VALUE : ((Integer) s0.j(this.f6577b.peek())).intValue();
            this.f6576a.notifyAll();
        }
    }
}
