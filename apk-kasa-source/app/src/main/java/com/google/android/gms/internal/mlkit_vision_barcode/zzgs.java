package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzgs extends zzev<String> implements zzgv, RandomAccess {
    private static final zzgs zza;
    private static final zzgv zzb;
    private final List<Object> zzc;

    static {
        zzgs zzgsVar = new zzgs();
        zza = zzgsVar;
        zzgsVar.zzb();
        zzb = zzgsVar;
    }

    public zzgs() {
        this(10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i11, Object obj) {
        zzc();
        this.zzc.add(i11, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zzc();
        this.zzc.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i11) {
        Object obj = this.zzc.get(i11);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzew) {
            zzew zzewVar = (zzew) obj;
            String strZzb = zzewVar.zzb();
            if (zzewVar.zzc()) {
                this.zzc.set(i11, strZzb);
            }
            return strZzb;
        }
        byte[] bArr = (byte[]) obj;
        String strZzb2 = zzgc.zzb(bArr);
        if (zzgc.zza(bArr)) {
            this.zzc.set(i11, strZzb2);
        }
        return strZzb2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i11, Object obj) {
        zzc();
        return zza(this.zzc.set(i11, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc.size();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzgv
    public final void zza(zzew zzewVar) {
        zzc();
        this.zzc.add(zzewVar);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzgv
    public final Object zzb(int i11) {
        return this.zzc.get(i11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzgv
    public final List<?> zzd() {
        return Collections.unmodifiableList(this.zzc);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzgv
    public final zzgv zze() {
        return zza() ? new zziu(this) : this;
    }

    public zzgs(int i11) {
        this((ArrayList<Object>) new ArrayList(i11));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractList, java.util.List
    public final boolean addAll(int i11, Collection<? extends String> collection) {
        zzc();
        if (collection instanceof zzgv) {
            collection = ((zzgv) collection).zzd();
        }
        boolean zAddAll = this.zzc.addAll(i11, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i11) {
        zzc();
        Object objRemove = this.zzc.remove(i11);
        ((AbstractList) this).modCount++;
        return zza(objRemove);
    }

    private zzgs(ArrayList<Object> arrayList) {
        this.zzc = arrayList;
    }

    private static String zza(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzew) {
            return ((zzew) obj).zzb();
        }
        return zzgc.zzb((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzev, com.google.android.gms.internal.mlkit_vision_barcode.zzgl
    public final /* bridge */ /* synthetic */ boolean zza() {
        return super.zza();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzgl
    public final /* synthetic */ zzgl zza(int i11) {
        if (i11 >= size()) {
            ArrayList arrayList = new ArrayList(i11);
            arrayList.addAll(this.zzc);
            return new zzgs((ArrayList<Object>) arrayList);
        }
        throw new IllegalArgumentException();
    }
}
