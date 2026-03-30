package org.apache.commons.collections4.keyvalue;

import java.util.Map;

/* JADX INFO: compiled from: DefaultMapEntry.java */
/* JADX INFO: loaded from: classes8.dex */
public final class d<K, V> extends b<K, V> {
    public d(Map.Entry<? extends K, ? extends V> entry) {
        super(entry.getKey(), entry.getValue());
    }
}
