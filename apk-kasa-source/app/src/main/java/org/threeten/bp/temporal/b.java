package org.threeten.bp.temporal;

/* JADX INFO: compiled from: TemporalAccessor.java */
/* JADX INFO: loaded from: classes8.dex */
public interface b {
    int get(f fVar);

    long getLong(f fVar);

    boolean isSupported(f fVar);

    <R> R query(h<R> hVar);

    ValueRange range(f fVar);
}
