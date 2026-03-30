package org.threeten.bp.temporal;

import java.util.Map;
import org.threeten.bp.format.ResolverStyle;

/* JADX INFO: compiled from: TemporalField.java */
/* JADX INFO: loaded from: classes8.dex */
public interface f {
    <R extends a> R adjustInto(R r11, long j11);

    long getFrom(b bVar);

    boolean isDateBased();

    boolean isSupportedBy(b bVar);

    boolean isTimeBased();

    ValueRange range();

    ValueRange rangeRefinedBy(b bVar);

    b resolve(Map<f, Long> map, b bVar, ResolverStyle resolverStyle);
}
