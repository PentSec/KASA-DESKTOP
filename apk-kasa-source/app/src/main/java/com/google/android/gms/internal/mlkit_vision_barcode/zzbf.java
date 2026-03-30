package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzbf<E> extends AbstractSet<E> {
    zzbf() {
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        zzh.zza(collection);
        if (collection instanceof zzba) {
            collection = ((zzba) collection).zza();
        }
        if (!(collection instanceof Set) || collection.size() <= size()) {
            return zzbc.zza(this, collection.iterator());
        }
        Iterator<E> it = iterator();
        zzh.zza(collection);
        boolean z11 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        return super.retainAll((Collection) zzh.zza(collection));
    }
}
