package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzdu extends zzdk<Object> {
    private final transient int offset;
    private final transient int size;
    private final transient Object[] zzmk;

    zzdu(Object[] objArr, int i11, int i12) {
        this.zzmk = objArr;
        this.offset = i11;
        this.size = i12;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        zzcy.zzd(i11, this.size);
        return this.zzmk[(i11 * 2) + this.offset];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.size;
    }
}
