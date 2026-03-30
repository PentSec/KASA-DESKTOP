package com.google.common.collect;

import java.lang.Comparable;
import java.util.Map;

/* JADX INFO: compiled from: RangeMap.java */
/* JADX INFO: loaded from: classes2.dex */
public interface r0<K extends Comparable, V> {
    Map<Range<K>, V> asMapOfRanges();
}
