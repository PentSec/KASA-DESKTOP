package io.netty.util;

/* JADX INFO: loaded from: classes7.dex */
public interface Timeout {
    boolean cancel();

    boolean isCancelled();

    boolean isExpired();

    TimerTask task();

    Timer timer();
}
