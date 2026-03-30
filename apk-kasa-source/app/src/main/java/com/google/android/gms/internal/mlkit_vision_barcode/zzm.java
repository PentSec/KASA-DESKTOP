package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzm implements Iterator {
    private final Iterator zza;

    @NullableDecl
    private Collection zzb;
    private final /* synthetic */ zzk zzc;

    zzm(zzk zzkVar) {
        this.zzc = zzkVar;
        this.zza = zzkVar.zza.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.zza.next();
        this.zzb = (Collection) entry.getValue();
        zzk zzkVar = this.zzc;
        Object key = entry.getKey();
        return new zzam(key, zzkVar.zzb.zza(key, (Collection) entry.getValue()));
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzh.zza(this.zzb != null, "no calls to next() since the last call to remove()");
        this.zza.remove();
        zzl.zzb(this.zzc.zzb, this.zzb.size());
        this.zzb.clear();
        this.zzb = null;
    }
}
