package com.google.android.gms.internal.mlkit_vision_barcode;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
class zzic<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    private final int zza;
    private List<zzil> zzb;
    private Map<K, V> zzc;
    private boolean zzd;
    private volatile zzin zze;
    private Map<K, V> zzf;
    private volatile zzih zzg;

    private zzic(int i11) {
        this.zza = i11;
        this.zzb = Collections.emptyList();
        this.zzc = Collections.emptyMap();
        this.zzf = Collections.emptyMap();
    }

    static <FieldDescriptorType extends zzfu<FieldDescriptorType>> zzic<FieldDescriptorType, Object> zza(int i11) {
        return new zzif(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzf() {
        if (this.zzd) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap<K, V> zzg() {
        zzf();
        if (this.zzc.isEmpty() && !(this.zzc instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.zzc = treeMap;
            this.zzf = treeMap.descendingMap();
        }
        return (SortedMap) this.zzc;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        zzf();
        if (!this.zzb.isEmpty()) {
            this.zzb.clear();
        }
        if (this.zzc.isEmpty()) {
            return;
        }
        this.zzc.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return zza(comparable) >= 0 || this.zzc.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.zze == null) {
            this.zze = new zzin(this, null);
        }
        return this.zze;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzic)) {
            return super.equals(obj);
        }
        zzic zzicVar = (zzic) obj;
        int size = size();
        if (size != zzicVar.size()) {
            return false;
        }
        int iZzc = zzc();
        if (iZzc != zzicVar.zzc()) {
            return entrySet().equals(zzicVar.entrySet());
        }
        for (int i11 = 0; i11 < iZzc; i11++) {
            if (!zzb(i11).equals(zzicVar.zzb(i11))) {
                return false;
            }
        }
        if (iZzc != size) {
            return this.zzc.equals(zzicVar.zzc);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iZza = zza(comparable);
        return iZza >= 0 ? (V) this.zzb.get(iZza).getValue() : this.zzc.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iZzc = zzc();
        int iHashCode = 0;
        for (int i11 = 0; i11 < iZzc; i11++) {
            iHashCode += this.zzb.get(i11).hashCode();
        }
        return this.zzc.size() > 0 ? iHashCode + this.zzc.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        zzf();
        Comparable comparable = (Comparable) obj;
        int iZza = zza(comparable);
        if (iZza >= 0) {
            return zzc(iZza);
        }
        if (this.zzc.isEmpty()) {
            return null;
        }
        return this.zzc.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.zzb.size() + this.zzc.size();
    }

    public final boolean zzb() {
        return this.zzd;
    }

    public final int zzc() {
        return this.zzb.size();
    }

    public final Iterable<Map.Entry<K, V>> zzd() {
        return this.zzc.isEmpty() ? zzig.zza() : this.zzc.entrySet();
    }

    final Set<Map.Entry<K, V>> zze() {
        if (this.zzg == null) {
            this.zzg = new zzih(this, null);
        }
        return this.zzg;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V zzc(int i11) {
        zzf();
        V v11 = (V) this.zzb.remove(i11).getValue();
        if (!this.zzc.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = zzg().entrySet().iterator();
            this.zzb.add(new zzil(this, it.next()));
            it.remove();
        }
        return v11;
    }

    public void zza() {
        if (this.zzd) {
            return;
        }
        this.zzc = this.zzc.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.zzc);
        this.zzf = this.zzf.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.zzf);
        this.zzd = true;
    }

    public final Map.Entry<K, V> zzb(int i11) {
        return this.zzb.get(i11);
    }

    /* synthetic */ zzic(int i11, zzif zzifVar) {
        this(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final V put(K k11, V v11) {
        zzf();
        int iZza = zza(k11);
        if (iZza >= 0) {
            return (V) this.zzb.get(iZza).setValue(v11);
        }
        zzf();
        if (this.zzb.isEmpty() && !(this.zzb instanceof ArrayList)) {
            this.zzb = new ArrayList(this.zza);
        }
        int i11 = -(iZza + 1);
        if (i11 >= this.zza) {
            return zzg().put(k11, v11);
        }
        int size = this.zzb.size();
        int i12 = this.zza;
        if (size == i12) {
            zzil zzilVarRemove = this.zzb.remove(i12 - 1);
            zzg().put((Comparable) zzilVarRemove.getKey(), zzilVarRemove.getValue());
        }
        this.zzb.add(i11, new zzil(this, k11, v11));
        return null;
    }

    private final int zza(K k11) {
        int size = this.zzb.size() - 1;
        if (size >= 0) {
            int iCompareTo = k11.compareTo((Comparable) this.zzb.get(size).getKey());
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            int iCompareTo2 = k11.compareTo((Comparable) this.zzb.get(i12).getKey());
            if (iCompareTo2 < 0) {
                size = i12 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i12;
                }
                i11 = i12 + 1;
            }
        }
        return -(i11 + 1);
    }
}
