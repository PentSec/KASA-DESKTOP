package com.google.android.gms.internal.vision;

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

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
class zzjb<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    private final int zzaak;
    private List<zzjg> zzaal;
    private Map<K, V> zzaam;
    private volatile zzji zzaan;
    private Map<K, V> zzaao;
    private volatile zzjc zzaap;
    private boolean zztr;

    private zzjb(int i11) {
        this.zzaak = i11;
        this.zzaal = Collections.emptyList();
        this.zzaam = Collections.emptyMap();
        this.zzaao = Collections.emptyMap();
    }

    static <FieldDescriptorType extends zzgp<FieldDescriptorType>> zzjb<FieldDescriptorType, Object> zzbu(int i11) {
        return new zzja(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V zzbw(int i11) {
        zzib();
        V v11 = (V) this.zzaal.remove(i11).getValue();
        if (!this.zzaam.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = zzic().entrySet().iterator();
            this.zzaal.add(new zzjg(this, it.next()));
            it.remove();
        }
        return v11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzib() {
        if (this.zztr) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap<K, V> zzic() {
        zzib();
        if (this.zzaam.isEmpty() && !(this.zzaam instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.zzaam = treeMap;
            this.zzaao = treeMap.descendingMap();
        }
        return (SortedMap) this.zzaam;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        zzib();
        if (!this.zzaal.isEmpty()) {
            this.zzaal.clear();
        }
        if (this.zzaam.isEmpty()) {
            return;
        }
        this.zzaam.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return zza(comparable) >= 0 || this.zzaam.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.zzaan == null) {
            this.zzaan = new zzji(this, null);
        }
        return this.zzaan;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzjb)) {
            return super.equals(obj);
        }
        zzjb zzjbVar = (zzjb) obj;
        int size = size();
        if (size != zzjbVar.size()) {
            return false;
        }
        int iZzhy = zzhy();
        if (iZzhy != zzjbVar.zzhy()) {
            return entrySet().equals(zzjbVar.entrySet());
        }
        for (int i11 = 0; i11 < iZzhy; i11++) {
            if (!zzbv(i11).equals(zzjbVar.zzbv(i11))) {
                return false;
            }
        }
        if (iZzhy != size) {
            return this.zzaam.equals(zzjbVar.zzaam);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iZza = zza(comparable);
        return iZza >= 0 ? (V) this.zzaal.get(iZza).getValue() : this.zzaam.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iZzhy = zzhy();
        int iHashCode = 0;
        for (int i11 = 0; i11 < iZzhy; i11++) {
            iHashCode += this.zzaal.get(i11).hashCode();
        }
        return this.zzaam.size() > 0 ? iHashCode + this.zzaam.hashCode() : iHashCode;
    }

    public final boolean isImmutable() {
        return this.zztr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        zzib();
        Comparable comparable = (Comparable) obj;
        int iZza = zza(comparable);
        if (iZza >= 0) {
            return zzbw(iZza);
        }
        if (this.zzaam.isEmpty()) {
            return null;
        }
        return this.zzaam.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.zzaal.size() + this.zzaam.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final V put(K k11, V v11) {
        zzib();
        int iZza = zza(k11);
        if (iZza >= 0) {
            return (V) this.zzaal.get(iZza).setValue(v11);
        }
        zzib();
        if (this.zzaal.isEmpty() && !(this.zzaal instanceof ArrayList)) {
            this.zzaal = new ArrayList(this.zzaak);
        }
        int i11 = -(iZza + 1);
        if (i11 >= this.zzaak) {
            return zzic().put(k11, v11);
        }
        int size = this.zzaal.size();
        int i12 = this.zzaak;
        if (size == i12) {
            zzjg zzjgVarRemove = this.zzaal.remove(i12 - 1);
            zzic().put((Comparable) zzjgVarRemove.getKey(), zzjgVarRemove.getValue());
        }
        this.zzaal.add(i11, new zzjg(this, k11, v11));
        return null;
    }

    public final Map.Entry<K, V> zzbv(int i11) {
        return this.zzaal.get(i11);
    }

    public void zzdq() {
        if (this.zztr) {
            return;
        }
        this.zzaam = this.zzaam.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.zzaam);
        this.zzaao = this.zzaao.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.zzaao);
        this.zztr = true;
    }

    public final int zzhy() {
        return this.zzaal.size();
    }

    public final Iterable<Map.Entry<K, V>> zzhz() {
        return this.zzaam.isEmpty() ? zzjf.zzie() : this.zzaam.entrySet();
    }

    final Set<Map.Entry<K, V>> zzia() {
        if (this.zzaap == null) {
            this.zzaap = new zzjc(this, null);
        }
        return this.zzaap;
    }

    /* synthetic */ zzjb(int i11, zzja zzjaVar) {
        this(i11);
    }

    private final int zza(K k11) {
        int size = this.zzaal.size() - 1;
        if (size >= 0) {
            int iCompareTo = k11.compareTo((Comparable) this.zzaal.get(size).getKey());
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
            int iCompareTo2 = k11.compareTo((Comparable) this.zzaal.get(i12).getKey());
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
