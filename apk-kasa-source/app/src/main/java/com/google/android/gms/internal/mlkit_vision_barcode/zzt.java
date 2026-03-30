package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
class zzt implements Iterator {
    final Iterator zza;
    private final Collection zzb;
    private final /* synthetic */ zzq zzc;

    zzt(zzq zzqVar) {
        this.zzc = zzqVar;
        Collection collection = zzqVar.zzb;
        this.zzb = collection;
        this.zza = zzl.zzb(collection);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        zza();
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        zza();
        return this.zza.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.zza.remove();
        zzl.zzb(this.zzc.zzd);
        this.zzc.zzb();
    }

    final void zza() {
        this.zzc.zza();
        if (this.zzc.zzb != this.zzb) {
            throw new ConcurrentModificationException();
        }
    }

    zzt(zzq zzqVar, Iterator it) {
        this.zzc = zzqVar;
        this.zzb = zzqVar.zzb;
        this.zza = it;
    }
}
