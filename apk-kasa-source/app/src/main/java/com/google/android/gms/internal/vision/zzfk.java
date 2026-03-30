package com.google.android.gms.internal.vision;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfk extends zzfc<Boolean> implements zzit, RandomAccess {
    private static final zzfk zzsh;
    private int size;
    private boolean[] zzsi;

    static {
        zzfk zzfkVar = new zzfk(new boolean[0], 0);
        zzsh = zzfkVar;
        zzfkVar.zzdq();
    }

    zzfk() {
        this(new boolean[10], 0);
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

    @Override // com.google.android.gms.internal.vision.zzfc, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i11, Object obj) {
        int i12;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zzdr();
        if (i11 < 0 || i11 > (i12 = this.size)) {
            throw new IndexOutOfBoundsException(zzag(i11));
        }
        boolean[] zArr = this.zzsi;
        if (i12 < zArr.length) {
            System.arraycopy(zArr, i11, zArr, i11 + 1, i12 - i11);
        } else {
            boolean[] zArr2 = new boolean[((i12 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i11);
            System.arraycopy(this.zzsi, i11, zArr2, i11 + 1, this.size - i11);
            this.zzsi = zArr2;
        }
        this.zzsi[i11] = zBooleanValue;
        this.size++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.vision.zzfc, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        zzdr();
        zzgy.checkNotNull(collection);
        if (!(collection instanceof zzfk)) {
            return super.addAll(collection);
        }
        zzfk zzfkVar = (zzfk) collection;
        int i11 = zzfkVar.size;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.size;
        if (Integer.MAX_VALUE - i12 < i11) {
            throw new OutOfMemoryError();
        }
        int i13 = i12 + i11;
        boolean[] zArr = this.zzsi;
        if (i13 > zArr.length) {
            this.zzsi = Arrays.copyOf(zArr, i13);
        }
        System.arraycopy(zzfkVar.zzsi, 0, this.zzsi, this.size, zzfkVar.size);
        this.size = i13;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void addBoolean(boolean z11) {
        zzdr();
        int i11 = this.size;
        boolean[] zArr = this.zzsi;
        if (i11 == zArr.length) {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i11);
            this.zzsi = zArr2;
        }
        boolean[] zArr3 = this.zzsi;
        int i12 = this.size;
        this.size = i12 + 1;
        zArr3[i12] = z11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.vision.zzfc, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfk)) {
            return super.equals(obj);
        }
        zzfk zzfkVar = (zzfk) obj;
        if (this.size != zzfkVar.size) {
            return false;
        }
        boolean[] zArr = zzfkVar.zzsi;
        for (int i11 = 0; i11 < this.size; i11++) {
            if (this.zzsi[i11] != zArr[i11]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i11) {
        zzaf(i11);
        return Boolean.valueOf(this.zzsi[i11]);
    }

    @Override // com.google.android.gms.internal.vision.zzfc, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iZzm = 1;
        for (int i11 = 0; i11 < this.size; i11++) {
            iZzm = (iZzm * 31) + zzgy.zzm(this.zzsi[i11]);
        }
        return iZzm;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.zzsi[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.vision.zzfc, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        zzdr();
        for (int i11 = 0; i11 < this.size; i11++) {
            if (obj.equals(Boolean.valueOf(this.zzsi[i11]))) {
                boolean[] zArr = this.zzsi;
                System.arraycopy(zArr, i11 + 1, zArr, i11, (this.size - i11) - 1);
                this.size--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i11, int i12) {
        zzdr();
        if (i12 < i11) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.zzsi;
        System.arraycopy(zArr, i12, zArr, i11, this.size - i12);
        this.size -= i12 - i11;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.vision.zzfc, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i11, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zzdr();
        zzaf(i11);
        boolean[] zArr = this.zzsi;
        boolean z11 = zArr[i11];
        zArr[i11] = zBooleanValue;
        return Boolean.valueOf(z11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.size;
    }

    @Override // com.google.android.gms.internal.vision.zzhe
    public final /* synthetic */ zzhe zzah(int i11) {
        if (i11 >= this.size) {
            return new zzfk(Arrays.copyOf(this.zzsi, i11), this.size);
        }
        throw new IllegalArgumentException();
    }

    private zzfk(boolean[] zArr, int i11) {
        this.zzsi = zArr;
        this.size = i11;
    }

    @Override // com.google.android.gms.internal.vision.zzfc, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i11) {
        zzdr();
        zzaf(i11);
        boolean[] zArr = this.zzsi;
        boolean z11 = zArr[i11];
        if (i11 < this.size - 1) {
            System.arraycopy(zArr, i11 + 1, zArr, i11, (r2 - i11) - 1);
        }
        this.size--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z11);
    }

    @Override // com.google.android.gms.internal.vision.zzfc, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        addBoolean(((Boolean) obj).booleanValue());
        return true;
    }
}
