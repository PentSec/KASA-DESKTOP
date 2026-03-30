package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzaa<K, V> extends AbstractMap<K, V> implements Serializable {
    private static final Object zzd = new Object();

    @NullableDecl
    transient int[] zza;

    @NullableDecl
    transient Object[] zzb;

    @NullableDecl
    transient Object[] zzc;

    @NullableDecl
    private transient Object zze;
    private transient int zzf;
    private transient int zzg;

    @NullableDecl
    private transient Set<K> zzh;

    @NullableDecl
    private transient Set<Map.Entry<K, V>> zzi;

    @NullableDecl
    private transient Collection<V> zzj;

    zzaa() {
        zzb(3);
    }

    static int zzb(int i11, int i12) {
        return i11 - 1;
    }

    private final void zzc(int i11) {
        this.zzf = zzal.zza(this.zzf, 32 - Integer.numberOfLeadingZeros(i11), 31);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzi() {
        return (1 << (this.zzf & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (zza()) {
            return;
        }
        zzc();
        Map<K, V> mapZzb = zzb();
        if (mapZzb != null) {
            this.zzf = zzbj.zza(size(), 3, 1073741823);
            mapZzb.clear();
            this.zze = null;
            this.zzg = 0;
            return;
        }
        Arrays.fill(this.zzb, 0, this.zzg, (Object) null);
        Arrays.fill(this.zzc, 0, this.zzg, (Object) null);
        Object obj = this.zze;
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(this.zza, 0, this.zzg, 0);
        this.zzg = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(@NullableDecl Object obj) {
        Map<K, V> mapZzb = zzb();
        return mapZzb != null ? mapZzb.containsKey(obj) : zza(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(@NullableDecl Object obj) {
        Map<K, V> mapZzb = zzb();
        if (mapZzb != null) {
            return mapZzb.containsValue(obj);
        }
        for (int i11 = 0; i11 < this.zzg; i11++) {
            if (zze.zza(obj, this.zzc[i11])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.zzi;
        if (set != null) {
            return set;
        }
        zzae zzaeVar = new zzae(this);
        this.zzi = zzaeVar;
        return zzaeVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(@NullableDecl Object obj) {
        Map<K, V> mapZzb = zzb();
        if (mapZzb != null) {
            return mapZzb.get(obj);
        }
        int iZza = zza(obj);
        if (iZza == -1) {
            return null;
        }
        return (V) this.zzc[iZza];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        Set<K> set = this.zzh;
        if (set != null) {
            return set;
        }
        zzag zzagVar = new zzag(this);
        this.zzh = zzagVar;
        return zzagVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    @NullableDecl
    public final V put(@NullableDecl K k11, @NullableDecl V v11) {
        int iMin;
        if (zza()) {
            zzh.zza(zza(), "Arrays already allocated");
            int i11 = this.zzf;
            int iMax = Math.max(i11 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            int iMax2 = Math.max(4, (iMax <= ((int) (((double) iHighestOneBit) * 1.0d)) || (iHighestOneBit = iHighestOneBit << 1) > 0) ? iHighestOneBit : 1073741824);
            this.zze = zzal.zza(iMax2);
            zzc(iMax2 - 1);
            this.zza = new int[i11];
            this.zzb = new Object[i11];
            this.zzc = new Object[i11];
        }
        Map<K, V> mapZzb = zzb();
        if (mapZzb != null) {
            return mapZzb.put(k11, v11);
        }
        int[] iArr = this.zza;
        Object[] objArr = this.zzb;
        Object[] objArr2 = this.zzc;
        int i12 = this.zzg;
        int i13 = i12 + 1;
        int iZza = zzak.zza(k11);
        int iZzi = zzi();
        int i14 = iZza & iZzi;
        int iZza2 = zzal.zza(this.zze, i14);
        if (iZza2 != 0) {
            int i15 = ~iZzi;
            int i16 = iZza & i15;
            int i17 = 0;
            while (true) {
                int i18 = iZza2 - 1;
                int i19 = iArr[i18];
                if ((i19 & i15) == i16 && zze.zza(k11, objArr[i18])) {
                    V v12 = (V) objArr2[i18];
                    objArr2[i18] = v11;
                    return v12;
                }
                int i21 = i19 & iZzi;
                Object[] objArr3 = objArr;
                int i22 = i17 + 1;
                if (i21 != 0) {
                    i17 = i22;
                    iZza2 = i21;
                    objArr = objArr3;
                } else {
                    if (i22 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(zzi() + 1, 1.0f);
                        int iZzd = zzd();
                        while (iZzd >= 0) {
                            linkedHashMap.put(this.zzb[iZzd], this.zzc[iZzd]);
                            iZzd = zza(iZzd);
                        }
                        this.zze = linkedHashMap;
                        this.zza = null;
                        this.zzb = null;
                        this.zzc = null;
                        zzc();
                        return (V) linkedHashMap.put(k11, v11);
                    }
                    if (i13 > iZzi) {
                        iZzi = zza(iZzi, zzal.zzb(iZzi), iZza, i12);
                    } else {
                        iArr[i18] = zzal.zza(i19, i13, iZzi);
                    }
                }
            }
        } else if (i13 > iZzi) {
            iZzi = zza(iZzi, zzal.zzb(iZzi), iZza, i12);
        } else {
            zzal.zza(this.zze, i14, i13);
        }
        int length = this.zza.length;
        if (i13 > length && (iMin = Math.min(1073741823, 1 | (Math.max(1, length >>> 1) + length))) != length) {
            this.zza = Arrays.copyOf(this.zza, iMin);
            this.zzb = Arrays.copyOf(this.zzb, iMin);
            this.zzc = Arrays.copyOf(this.zzc, iMin);
        }
        this.zza[i12] = zzal.zza(iZza, 0, iZzi);
        this.zzb[i12] = k11;
        this.zzc[i12] = v11;
        this.zzg = i13;
        zzc();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @NullableDecl
    public final V remove(@NullableDecl Object obj) {
        Map<K, V> mapZzb = zzb();
        if (mapZzb != null) {
            return mapZzb.remove(obj);
        }
        V v11 = (V) zzb(obj);
        if (v11 == zzd) {
            return null;
        }
        return v11;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map<K, V> mapZzb = zzb();
        return mapZzb != null ? mapZzb.size() : this.zzg;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        Collection<V> collection = this.zzj;
        if (collection != null) {
            return collection;
        }
        zzai zzaiVar = new zzai(this);
        this.zzj = zzaiVar;
        return zzaiVar;
    }

    final boolean zza() {
        return this.zze == null;
    }

    final int zzd() {
        return isEmpty() ? -1 : 0;
    }

    final Iterator<K> zze() {
        Map<K, V> mapZzb = zzb();
        return mapZzb != null ? mapZzb.keySet().iterator() : new zzad(this);
    }

    final Iterator<Map.Entry<K, V>> zzf() {
        Map<K, V> mapZzb = zzb();
        return mapZzb != null ? mapZzb.entrySet().iterator() : new zzac(this);
    }

    final Iterator<V> zzg() {
        Map<K, V> mapZzb = zzb();
        return mapZzb != null ? mapZzb.values().iterator() : new zzaf(this);
    }

    private final int zza(int i11, int i12, int i13, int i14) {
        Object objZza = zzal.zza(i12);
        int i15 = i12 - 1;
        if (i14 != 0) {
            zzal.zza(objZza, i13 & i15, i14 + 1);
        }
        Object obj = this.zze;
        int[] iArr = this.zza;
        for (int i16 = 0; i16 <= i11; i16++) {
            int iZza = zzal.zza(obj, i16);
            while (iZza != 0) {
                int i17 = iZza - 1;
                int i18 = iArr[i17];
                int i19 = ((~i11) & i18) | i16;
                int i21 = i19 & i15;
                int iZza2 = zzal.zza(objZza, i21);
                zzal.zza(objZza, i21, iZza);
                iArr[i17] = zzal.zza(i19, iZza2, i15);
                iZza = i18 & i11;
            }
        }
        this.zze = objZza;
        zzc(i15);
        return i15;
    }

    private final void zzb(int i11) {
        if (!(i11 >= 0)) {
            throw new IllegalArgumentException("Expected size must be >= 0");
        }
        this.zzf = zzbj.zza(i11, 1, 1073741823);
    }

    static /* synthetic */ int zzd(zzaa zzaaVar) {
        int i11 = zzaaVar.zzg;
        zzaaVar.zzg = i11 - 1;
        return i11;
    }

    zzaa(int i11) {
        zzb(12);
    }

    @NullableDecl
    final Map<K, V> zzb() {
        Object obj = this.zze;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    final void zzc() {
        this.zzf += 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NullableDecl
    public final Object zzb(@NullableDecl Object obj) {
        if (zza()) {
            return zzd;
        }
        int iZzi = zzi();
        int iZza = zzal.zza(obj, null, iZzi, this.zze, this.zza, this.zzb, null);
        if (iZza == -1) {
            return zzd;
        }
        Object obj2 = this.zzc[iZza];
        zza(iZza, iZzi);
        this.zzg--;
        zzc();
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zza(@NullableDecl Object obj) {
        if (zza()) {
            return -1;
        }
        int iZza = zzak.zza(obj);
        int iZzi = zzi();
        int iZza2 = zzal.zza(this.zze, iZza & iZzi);
        if (iZza2 == 0) {
            return -1;
        }
        int i11 = ~iZzi;
        int i12 = iZza & i11;
        do {
            int i13 = iZza2 - 1;
            int i14 = this.zza[i13];
            if ((i14 & i11) == i12 && zze.zza(obj, this.zzb[i13])) {
                return i13;
            }
            iZza2 = i14 & iZzi;
        } while (iZza2 != 0);
        return -1;
    }

    final void zza(int i11, int i12) {
        int size = size() - 1;
        if (i11 < size) {
            Object[] objArr = this.zzb;
            Object obj = objArr[size];
            objArr[i11] = obj;
            Object[] objArr2 = this.zzc;
            objArr2[i11] = objArr2[size];
            objArr[size] = null;
            objArr2[size] = null;
            int[] iArr = this.zza;
            iArr[i11] = iArr[size];
            iArr[size] = 0;
            int iZza = zzak.zza(obj) & i12;
            int iZza2 = zzal.zza(this.zze, iZza);
            int i13 = size + 1;
            if (iZza2 == i13) {
                zzal.zza(this.zze, iZza, i11 + 1);
                return;
            }
            while (true) {
                int i14 = iZza2 - 1;
                int[] iArr2 = this.zza;
                int i15 = iArr2[i14];
                int i16 = i15 & i12;
                if (i16 == i13) {
                    iArr2[i14] = zzal.zza(i15, i11 + 1, i12);
                    return;
                }
                iZza2 = i16;
            }
        } else {
            this.zzb[i11] = null;
            this.zzc[i11] = null;
            this.zza[i11] = 0;
        }
    }

    final int zza(int i11) {
        int i12 = i11 + 1;
        if (i12 < this.zzg) {
            return i12;
        }
        return -1;
    }
}
