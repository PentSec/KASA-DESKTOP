package io.reactivex.parallel;

import df0.c;

/* JADX INFO: loaded from: classes4.dex */
public enum ParallelFailureHandling implements c<Long, Throwable, ParallelFailureHandling> {
    STOP,
    ERROR,
    SKIP,
    RETRY;

    @Override // df0.c
    public ParallelFailureHandling apply(Long l11, Throwable th2) {
        return this;
    }
}
