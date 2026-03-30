package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzdj<E> extends zzdg<E> {
    private final zzdk<E> zzlz;

    zzdj(zzdk<E> zzdkVar, int i11) {
        super(zzdkVar.size(), i11);
        this.zzlz = zzdkVar;
    }

    @Override // com.google.android.gms.internal.vision.zzdg
    protected final E get(int i11) {
        return this.zzlz.get(i11);
    }
}
