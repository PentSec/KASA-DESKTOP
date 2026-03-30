package org.apache.commons.collections4.keyvalue;

import zg0.n;

/* JADX INFO: compiled from: AbstractKeyValue.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a<K, V> implements n<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private K f84352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V f84353b;

    protected a(K k11, V v11) {
        this.f84352a = k11;
        this.f84353b = v11;
    }

    @Override // zg0.n
    public K getKey() {
        return this.f84352a;
    }

    @Override // zg0.n
    public V getValue() {
        return this.f84353b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public V setValue(V v11) {
        V v12 = this.f84353b;
        this.f84353b = v11;
        return v12;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getKey());
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}
