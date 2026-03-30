package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhz<E> extends zzev<E> implements RandomAccess {
    private static final zzhz<Object> zza;
    private E[] zzb;
    private int zzc;

    static {
        zzhz<Object> zzhzVar = new zzhz<>(new Object[0], 0);
        zza = zzhzVar;
        zzhzVar.zzb();
    }

    zzhz() {
        this(new Object[10], 0);
    }

    private final void zzb(int i11) {
        if (i11 < 0 || i11 >= this.zzc) {
            throw new IndexOutOfBoundsException(zzc(i11));
        }
    }

    private final String zzc(int i11) {
        int i12 = this.zzc;
        StringBuilder sb2 = new StringBuilder(35);
        sb2.append("Index:");
        sb2.append(i11);
        sb2.append(", Size:");
        sb2.append(i12);
        return sb2.toString();
    }

    public static <E> zzhz<E> zzd() {
        return (zzhz<E>) zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e11) {
        zzc();
        int i11 = this.zzc;
        E[] eArr = this.zzb;
        if (i11 == eArr.length) {
            this.zzb = (E[]) Arrays.copyOf(eArr, ((i11 * 3) / 2) + 1);
        }
        E[] eArr2 = this.zzb;
        int i12 = this.zzc;
        this.zzc = i12 + 1;
        eArr2[i12] = e11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i11) {
        zzb(i11);
        return this.zzb[i11];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractList, java.util.List
    public final E remove(int i11) {
        zzc();
        zzb(i11);
        E[] eArr = this.zzb;
        E e11 = eArr[i11];
        if (i11 < this.zzc - 1) {
            System.arraycopy(eArr, i11 + 1, eArr, i11, (r2 - i11) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractList, java.util.List
    public final E set(int i11, E e11) {
        zzc();
        zzb(i11);
        E[] eArr = this.zzb;
        E e12 = eArr[i11];
        eArr[i11] = e11;
        ((AbstractList) this).modCount++;
        return e12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzgl
    public final /* synthetic */ zzgl zza(int i11) {
        if (i11 >= this.zzc) {
            return new zzhz(Arrays.copyOf(this.zzb, i11), this.zzc);
        }
        throw new IllegalArgumentException();
    }

    private zzhz(E[] eArr, int i11) {
        this.zzb = eArr;
        this.zzc = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractList, java.util.List
    public final void add(int i11, E e11) {
        int i12;
        zzc();
        if (i11 >= 0 && i11 <= (i12 = this.zzc)) {
            E[] eArr = this.zzb;
            if (i12 < eArr.length) {
                System.arraycopy(eArr, i11, eArr, i11 + 1, i12 - i11);
            } else {
                E[] eArr2 = (E[]) new Object[((i12 * 3) / 2) + 1];
                System.arraycopy(eArr, 0, eArr2, 0, i11);
                System.arraycopy(this.zzb, i11, eArr2, i11 + 1, this.zzc - i11);
                this.zzb = eArr2;
            }
            this.zzb[i11] = e11;
            this.zzc++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(zzc(i11));
    }
}
