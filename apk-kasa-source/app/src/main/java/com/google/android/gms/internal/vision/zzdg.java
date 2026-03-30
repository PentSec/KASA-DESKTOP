package com.google.android.gms.internal.vision;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzdg<E> extends zzdv<E> {
    private int position;
    private final int size;

    protected zzdg(int i11, int i12) {
        zzcy.zze(i12, i11);
        this.size = i11;
        this.position = i12;
    }

    protected abstract E get(int i11);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.position < this.size;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.position > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.position;
        this.position = i11 + 1;
        return get(i11);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.position;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.position - 1;
        this.position = i11;
        return get(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.position - 1;
    }
}
