package com.google.android.gms.internal.vision;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzjt extends AbstractList<String> implements zzho, RandomAccess {
    private final zzho zzabd;

    public zzjt(zzho zzhoVar) {
        this.zzabd = zzhoVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i11) {
        return (String) this.zzabd.get(i11);
    }

    @Override // com.google.android.gms.internal.vision.zzho
    public final Object getRaw(int i11) {
        return this.zzabd.getRaw(i11);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new zzjv(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i11) {
        return new zzjs(this, i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzabd.size();
    }

    @Override // com.google.android.gms.internal.vision.zzho
    public final void zzc(zzfm zzfmVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.vision.zzho
    public final List<?> zzgy() {
        return this.zzabd.zzgy();
    }

    @Override // com.google.android.gms.internal.vision.zzho
    public final zzho zzgz() {
        return this;
    }
}
