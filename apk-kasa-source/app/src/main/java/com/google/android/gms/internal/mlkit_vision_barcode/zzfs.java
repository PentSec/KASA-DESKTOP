package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.mlkit_vision_barcode.zzfu;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfs<T extends zzfu<T>> {
    private static final zzfs zzd = new zzfs(true);
    final zzic<T, Object> zza;
    private boolean zzb;
    private boolean zzc;

    private zzfs() {
        this.zza = zzic.zza(16);
    }

    public static <T extends zzfu<T>> zzfs<T> zza() {
        return zzd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzfs zzfsVar = new zzfs();
        for (int i11 = 0; i11 < this.zza.zzc(); i11++) {
            Map.Entry<K, Object> entryZzb = this.zza.zzb(i11);
            zzfsVar.zzb((zzfu) entryZzb.getKey(), entryZzb.getValue());
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzfsVar.zzb((zzfu) entry.getKey(), entry.getValue());
        }
        zzfsVar.zzc = this.zzc;
        return zzfsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzfs) {
            return this.zza.equals(((zzfs) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        this.zza.zza();
        this.zzb = true;
    }

    public final boolean zzc() {
        return this.zzb;
    }

    public final Iterator<Map.Entry<T, Object>> zzd() {
        return this.zzc ? new zzgq(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    final Iterator<Map.Entry<T, Object>> zze() {
        return this.zzc ? new zzgq(this.zza.zze().iterator()) : this.zza.zze().iterator();
    }

    public final boolean zzf() {
        for (int i11 = 0; i11 < this.zza.zzc(); i11++) {
            if (!zza((Map.Entry) this.zza.zzb(i11))) {
                return false;
            }
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            if (!zza((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int zzg() {
        int iZzc = 0;
        for (int i11 = 0; i11 < this.zza.zzc(); i11++) {
            iZzc += zzc(this.zza.zzb(i11));
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            iZzc += zzc((Map.Entry) it.next());
        }
        return iZzc;
    }

    private final Object zza(T t11) {
        Object obj = this.zza.get(t11);
        if (!(obj instanceof zzgp)) {
            return obj;
        }
        return zzgp.zza();
    }

    private static int zzc(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.zzc() != zzjk.MESSAGE || key.zzd() || key.zze()) ? zza((zzfu<?>) key, value) : value instanceof zzgp ? zzfn.zzb(entry.getKey().zza(), (zzgp) value) : zzfn.zzb(entry.getKey().zza(), (zzhk) value);
    }

    private zzfs(boolean z11) {
        this(zzic.zza(0));
        zzb();
    }

    private final void zzb(T t11, Object obj) {
        if (t11.zzd()) {
            if (obj instanceof List) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((List) obj);
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    zza(t11.zzb(), obj2);
                }
                obj = arrayList;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        } else {
            zza(t11.zzb(), obj);
        }
        if (obj instanceof zzgp) {
            this.zzc = true;
        }
        this.zza.put(t11, obj);
    }

    private zzfs(zzic<T, Object> zzicVar) {
        this.zza = zzicVar;
        zzb();
    }

    private static void zza(zzjh zzjhVar, Object obj) {
        zzgc.zza(obj);
        boolean z11 = true;
        switch (zzfv.zza[zzjhVar.zza().ordinal()]) {
            case 1:
                z11 = obj instanceof Integer;
                break;
            case 2:
                z11 = obj instanceof Long;
                break;
            case 3:
                z11 = obj instanceof Float;
                break;
            case 4:
                z11 = obj instanceof Double;
                break;
            case 5:
                z11 = obj instanceof Boolean;
                break;
            case 6:
                z11 = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof zzew) && !(obj instanceof byte[])) {
                    z11 = false;
                }
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof zzgf)) {
                    z11 = false;
                }
                break;
            case 9:
                if (!(obj instanceof zzhk) && !(obj instanceof zzgp)) {
                    z11 = false;
                }
                break;
            default:
                z11 = false;
                break;
        }
        if (!z11) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    private final void zzb(Map.Entry<T, Object> entry) {
        zzhk zzhkVarZzg;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzgp) {
            value = zzgp.zza();
        }
        if (key.zzd()) {
            Object objZza = zza((zzfu) key);
            if (objZza == null) {
                objZza = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objZza).add(zza(it.next()));
            }
            this.zza.put(key, objZza);
            return;
        }
        if (key.zzc() == zzjk.MESSAGE) {
            Object objZza2 = zza((zzfu) key);
            if (objZza2 == null) {
                this.zza.put(key, zza(value));
                return;
            }
            if (objZza2 instanceof zzhq) {
                zzhkVarZzg = key.zza((zzhq) objZza2, (zzhq) value);
            } else {
                zzhkVarZzg = key.zza(((zzhk) objZza2).zzn(), (zzhk) value).zzg();
            }
            this.zza.put(key, zzhkVarZzg);
            return;
        }
        this.zza.put(key, zza(value));
    }

    private static <T extends zzfu<T>> boolean zza(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() == zzjk.MESSAGE) {
            if (key.zzd()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzhk) it.next()).zzi()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof zzhk) {
                    if (!((zzhk) value).zzi()) {
                        return false;
                    }
                } else {
                    if (value instanceof zzgp) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    public final void zza(zzfs<T> zzfsVar) {
        for (int i11 = 0; i11 < zzfsVar.zza.zzc(); i11++) {
            zzb(zzfsVar.zza.zzb(i11));
        }
        Iterator it = zzfsVar.zza.zzd().iterator();
        while (it.hasNext()) {
            zzb((Map.Entry) it.next());
        }
    }

    private static Object zza(Object obj) {
        if (obj instanceof zzhq) {
            return ((zzhq) obj).clone();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int zzb(zzjh zzjhVar, Object obj) {
        switch (zzfv.zzb[zzjhVar.ordinal()]) {
            case 1:
                return zzfn.zzb(((Double) obj).doubleValue());
            case 2:
                return zzfn.zzb(((Float) obj).floatValue());
            case 3:
                return zzfn.zzd(((Long) obj).longValue());
            case 4:
                return zzfn.zze(((Long) obj).longValue());
            case 5:
                return zzfn.zzf(((Integer) obj).intValue());
            case 6:
                return zzfn.zzg(((Long) obj).longValue());
            case 7:
                return zzfn.zzi(((Integer) obj).intValue());
            case 8:
                return zzfn.zzb(((Boolean) obj).booleanValue());
            case 9:
                return zzfn.zzc((zzhk) obj);
            case 10:
                if (obj instanceof zzgp) {
                    return zzfn.zza((zzgp) obj);
                }
                return zzfn.zzb((zzhk) obj);
            case 11:
                if (obj instanceof zzew) {
                    return zzfn.zzb((zzew) obj);
                }
                return zzfn.zzb((String) obj);
            case 12:
                if (obj instanceof zzew) {
                    return zzfn.zzb((zzew) obj);
                }
                return zzfn.zzb((byte[]) obj);
            case 13:
                return zzfn.zzg(((Integer) obj).intValue());
            case 14:
                return zzfn.zzj(((Integer) obj).intValue());
            case 15:
                return zzfn.zzh(((Long) obj).longValue());
            case 16:
                return zzfn.zzh(((Integer) obj).intValue());
            case 17:
                return zzfn.zzf(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzgf) {
                    return zzfn.zzk(((zzgf) obj).zza());
                }
                return zzfn.zzk(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    static void zza(zzfn zzfnVar, zzjh zzjhVar, int i11, Object obj) throws IOException {
        if (zzjhVar == zzjh.zzj) {
            zzhk zzhkVar = (zzhk) obj;
            zzgc.zza(zzhkVar);
            zzfnVar.zza(i11, 3);
            zzhkVar.zza(zzfnVar);
            zzfnVar.zza(i11, 4);
        }
        zzfnVar.zza(i11, zzjhVar.zzb());
        switch (zzfv.zzb[zzjhVar.ordinal()]) {
            case 1:
                zzfnVar.zza(((Double) obj).doubleValue());
                break;
            case 2:
                zzfnVar.zza(((Float) obj).floatValue());
                break;
            case 3:
                zzfnVar.zza(((Long) obj).longValue());
                break;
            case 4:
                zzfnVar.zza(((Long) obj).longValue());
                break;
            case 5:
                zzfnVar.zza(((Integer) obj).intValue());
                break;
            case 6:
                zzfnVar.zzc(((Long) obj).longValue());
                break;
            case 7:
                zzfnVar.zzd(((Integer) obj).intValue());
                break;
            case 8:
                zzfnVar.zza(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzhk) obj).zza(zzfnVar);
                break;
            case 10:
                zzfnVar.zza((zzhk) obj);
                break;
            case 11:
                if (obj instanceof zzew) {
                    zzfnVar.zza((zzew) obj);
                } else {
                    zzfnVar.zza((String) obj);
                }
                break;
            case 12:
                if (obj instanceof zzew) {
                    zzfnVar.zza((zzew) obj);
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzfnVar.zzb(bArr, 0, bArr.length);
                }
                break;
            case 13:
                zzfnVar.zzb(((Integer) obj).intValue());
                break;
            case 14:
                zzfnVar.zzd(((Integer) obj).intValue());
                break;
            case 15:
                zzfnVar.zzc(((Long) obj).longValue());
                break;
            case 16:
                zzfnVar.zzc(((Integer) obj).intValue());
                break;
            case 17:
                zzfnVar.zzb(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof zzgf) {
                    zzfnVar.zza(((zzgf) obj).zza());
                } else {
                    zzfnVar.zza(((Integer) obj).intValue());
                }
                break;
        }
    }

    static int zza(zzjh zzjhVar, int i11, Object obj) {
        int iZze = zzfn.zze(i11);
        if (zzjhVar == zzjh.zzj) {
            zzgc.zza((zzhk) obj);
            iZze <<= 1;
        }
        return iZze + zzb(zzjhVar, obj);
    }

    public static int zza(zzfu<?> zzfuVar, Object obj) {
        zzjh zzjhVarZzb = zzfuVar.zzb();
        int iZza = zzfuVar.zza();
        if (zzfuVar.zzd()) {
            int iZza2 = 0;
            if (zzfuVar.zze()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iZza2 += zzb(zzjhVarZzb, it.next());
                }
                return zzfn.zze(iZza) + iZza2 + zzfn.zzl(iZza2);
            }
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iZza2 += zza(zzjhVarZzb, iZza, it2.next());
            }
            return iZza2;
        }
        return zza(zzjhVarZzb, iZza, obj);
    }
}
