package org.threeten.bp.temporal;

import org.threeten.bp.Duration;

/* JADX INFO: compiled from: TemporalUnit.java */
/* JADX INFO: loaded from: classes8.dex */
public interface i {
    <R extends a> R addTo(R r11, long j11);

    long between(a aVar, a aVar2);

    Duration getDuration();

    boolean isDateBased();

    boolean isDurationEstimated();

    boolean isSupportedBy(a aVar);

    boolean isTimeBased();
}
