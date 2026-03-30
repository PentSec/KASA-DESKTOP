package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
class zzs extends zzq implements List {
    final /* synthetic */ zzl zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzs(@NullableDecl zzl zzlVar, Object obj, @NullableDecl List list, zzq zzqVar) {
        super(zzlVar, obj, list, zzqVar);
        this.zzd = zzlVar;
    }

    @Override // java.util.List
    public void add(int i11, Object obj) {
        zza();
        boolean zIsEmpty = this.zzb.isEmpty();
        ((List) this.zzb).add(i11, obj);
        zzl.zzc(this.zzd);
        if (zIsEmpty) {
            zzc();
        }
    }

    @Override // java.util.List
    public boolean addAll(int i11, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.zzb).addAll(i11, collection);
        if (zAddAll) {
            zzl.zza(this.zzd, this.zzb.size() - size);
            if (size == 0) {
                zzc();
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public Object get(int i11) {
        zza();
        return ((List) this.zzb).get(i11);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        zza();
        return ((List) this.zzb).indexOf(obj);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        zza();
        return ((List) this.zzb).lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        zza();
        return new zzv(this);
    }

    @Override // java.util.List
    public Object remove(int i11) {
        zza();
        Object objRemove = ((List) this.zzb).remove(i11);
        zzl.zzb(this.zzd);
        zzb();
        return objRemove;
    }

    @Override // java.util.List
    public Object set(int i11, Object obj) {
        zza();
        return ((List) this.zzb).set(i11, obj);
    }

    @Override // java.util.List
    public List subList(int i11, int i12) {
        zza();
        zzl zzlVar = this.zzd;
        Object obj = this.zza;
        List listSubList = ((List) this.zzb).subList(i11, i12);
        zzq zzqVar = this.zzc;
        if (zzqVar == null) {
            zzqVar = this;
        }
        return zzlVar.zza(obj, listSubList, zzqVar);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i11) {
        zza();
        return new zzv(this, i11);
    }
}
