package com.google.android.gms.internal.vision;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zziv<E> extends zzfc<E> implements RandomAccess {
    private static final zziv<Object> zzaaf;
    private int size;
    private E[] zzmh;

    static {
        zziv<Object> zzivVar = new zziv<>(new Object[0], 0);
        zzaaf = zzivVar;
        zzivVar.zzdq();
    }

    zziv() {
        this(new Object[10], 0);
    }

    private final void zzaf(int i11) {
        if (i11 < 0 || i11 >= this.size) {
            throw new IndexOutOfBoundsException(zzag(i11));
        }
    }

    private final String zzag(int i11) {
        int i12 = this.size;
        StringBuilder sb2 = new StringBuilder(35);
        sb2.append("Index:");
        sb2.append(i11);
        sb2.append(", Size:");
        sb2.append(i12);
        return sb2.toString();
    }

    public static <E> zziv<E> zzhs() {
        return (zziv<E>) zzaaf;
    }

    @Override // com.google.android.gms.internal.vision.zzfc, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e11) {
        zzdr();
        int i11 = this.size;
        E[] eArr = this.zzmh;
        if (i11 == eArr.length) {
            this.zzmh = (E[]) Arrays.copyOf(eArr, ((i11 * 3) / 2) + 1);
        }
        E[] eArr2 = this.zzmh;
        int i12 = this.size;
        this.size = i12 + 1;
        eArr2[i12] = e11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i11) {
        zzaf(i11);
        return this.zzmh[i11];
    }

    @Override // com.google.android.gms.internal.vision.zzfc, java.util.AbstractList, java.util.List
    public final E remove(int i11) {
        zzdr();
        zzaf(i11);
        E[] eArr = this.zzmh;
        E e11 = eArr[i11];
        if (i11 < this.size - 1) {
            System.arraycopy(eArr, i11 + 1, eArr, i11, (r2 - i11) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // com.google.android.gms.internal.vision.zzfc, java.util.AbstractList, java.util.List
    public final E set(int i11, E e11) {
        zzdr();
        zzaf(i11);
        E[] eArr = this.zzmh;
        E e12 = eArr[i11];
        eArr[i11] = e11;
        ((AbstractList) this).modCount++;
        return e12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.size;
    }

    @Override // com.google.android.gms.internal.vision.zzhe
    public final /* synthetic */ zzhe zzah(int i11) {
        if (i11 >= this.size) {
            return new zziv(Arrays.copyOf(this.zzmh, i11), this.size);
        }
        throw new IllegalArgumentException();
    }

    private zziv(E[] eArr, int i11) {
        this.zzmh = eArr;
        this.size = i11;
    }

    @Override // com.google.android.gms.internal.vision.zzfc, java.util.AbstractList, java.util.List
    public final void add(int i11, E e11) {
        int i12;
        zzdr();
        if (i11 >= 0 && i11 <= (i12 = this.size)) {
            E[] eArr = this.zzmh;
            if (i12 < eArr.length) {
                System.arraycopy(eArr, i11, eArr, i11 + 1, i12 - i11);
            } else {
                E[] eArr2 = (E[]) new Object[((i12 * 3) / 2) + 1];
                System.arraycopy(eArr, 0, eArr2, 0, i11);
                System.arraycopy(this.zzmh, i11, eArr2, i11 + 1, this.size - i11);
                this.zzmh = eArr2;
            }
            this.zzmh[i11] = e11;
            this.size++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(zzag(i11));
    }
}
