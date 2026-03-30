package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.gms.internal.mlkit_vision_common.zzeh;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzef<T extends zzeh<T>> {
    private static final zzef zzd = new zzef(true);
    final zzgn<T, Object> zza;
    private boolean zzb;
    private boolean zzc;

    private zzef() {
        this.zza = zzgn.zza(16);
    }

    public static <T extends zzeh<T>> zzef<T> zza() {
        return zzd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzef zzefVar = new zzef();
        for (int i11 = 0; i11 < this.zza.zzc(); i11++) {
            Map.Entry<K, Object> entryZzb = this.zza.zzb(i11);
            zzefVar.zzb((zzeh) entryZzb.getKey(), entryZzb.getValue());
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzefVar.zzb((zzeh) entry.getKey(), entry.getValue());
        }
        zzefVar.zzc = this.zzc;
        return zzefVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzef) {
            return this.zza.equals(((zzef) obj).zza);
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
        return this.zzc ? new zzfb(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    final Iterator<Map.Entry<T, Object>> zze() {
        return this.zzc ? new zzfb(this.zza.zze().iterator()) : this.zza.zze().iterator();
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
        if (!(obj instanceof zzew)) {
            return obj;
        }
        return zzew.zza();
    }

    private static int zzc(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.zzc() != zzhv.MESSAGE || key.zzd() || key.zze()) ? zza((zzeh<?>) key, value) : value instanceof zzew ? zzdw.zzb(entry.getKey().zza(), (zzew) value) : zzdw.zzb(entry.getKey().zza(), (zzfv) value);
    }

    private zzef(boolean z11) {
        this(zzgn.zza(0));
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
        if (obj instanceof zzew) {
            this.zzc = true;
        }
        this.zza.put(t11, obj);
    }

    private zzef(zzgn<T, Object> zzgnVar) {
        this.zza = zzgnVar;
        zzb();
    }

    private static void zza(zzho zzhoVar, Object obj) {
        zzem.zza(obj);
        boolean z11 = true;
        switch (zzee.zza[zzhoVar.zza().ordinal()]) {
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
                if (!(obj instanceof zzdj) && !(obj instanceof byte[])) {
                    z11 = false;
                }
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof zzep)) {
                    z11 = false;
                }
                break;
            case 9:
                if (!(obj instanceof zzfv) && !(obj instanceof zzew)) {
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
        zzfv zzfvVarZzg;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzew) {
            value = zzew.zza();
        }
        if (key.zzd()) {
            Object objZza = zza((zzeh) key);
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
        if (key.zzc() == zzhv.MESSAGE) {
            Object objZza2 = zza((zzeh) key);
            if (objZza2 == null) {
                this.zza.put(key, zza(value));
                return;
            }
            if (objZza2 instanceof zzgb) {
                zzfvVarZzg = key.zza((zzgb) objZza2, (zzgb) value);
            } else {
                zzfvVarZzg = key.zza(((zzfv) objZza2).zzm(), (zzfv) value).zzg();
            }
            this.zza.put(key, zzfvVarZzg);
            return;
        }
        this.zza.put(key, zza(value));
    }

    private static <T extends zzeh<T>> boolean zza(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() == zzhv.MESSAGE) {
            if (key.zzd()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzfv) it.next()).zzi()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof zzfv) {
                    if (!((zzfv) value).zzi()) {
                        return false;
                    }
                } else {
                    if (value instanceof zzew) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    public final void zza(zzef<T> zzefVar) {
        for (int i11 = 0; i11 < zzefVar.zza.zzc(); i11++) {
            zzb(zzefVar.zza.zzb(i11));
        }
        Iterator it = zzefVar.zza.zzd().iterator();
        while (it.hasNext()) {
            zzb((Map.Entry) it.next());
        }
    }

    private static Object zza(Object obj) {
        if (obj instanceof zzgb) {
            return ((zzgb) obj).clone();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int zzb(zzho zzhoVar, Object obj) {
        switch (zzee.zzb[zzhoVar.ordinal()]) {
            case 1:
                return zzdw.zzb(((Double) obj).doubleValue());
            case 2:
                return zzdw.zzb(((Float) obj).floatValue());
            case 3:
                return zzdw.zzd(((Long) obj).longValue());
            case 4:
                return zzdw.zze(((Long) obj).longValue());
            case 5:
                return zzdw.zzf(((Integer) obj).intValue());
            case 6:
                return zzdw.zzg(((Long) obj).longValue());
            case 7:
                return zzdw.zzi(((Integer) obj).intValue());
            case 8:
                return zzdw.zzb(((Boolean) obj).booleanValue());
            case 9:
                return zzdw.zzc((zzfv) obj);
            case 10:
                if (obj instanceof zzew) {
                    return zzdw.zza((zzew) obj);
                }
                return zzdw.zzb((zzfv) obj);
            case 11:
                if (obj instanceof zzdj) {
                    return zzdw.zzb((zzdj) obj);
                }
                return zzdw.zzb((String) obj);
            case 12:
                if (obj instanceof zzdj) {
                    return zzdw.zzb((zzdj) obj);
                }
                return zzdw.zzb((byte[]) obj);
            case 13:
                return zzdw.zzg(((Integer) obj).intValue());
            case 14:
                return zzdw.zzj(((Integer) obj).intValue());
            case 15:
                return zzdw.zzh(((Long) obj).longValue());
            case 16:
                return zzdw.zzh(((Integer) obj).intValue());
            case 17:
                return zzdw.zzf(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzep) {
                    return zzdw.zzk(((zzep) obj).zza());
                }
                return zzdw.zzk(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    static void zza(zzdw zzdwVar, zzho zzhoVar, int i11, Object obj) throws IOException {
        if (zzhoVar == zzho.zzj) {
            zzfv zzfvVar = (zzfv) obj;
            zzem.zza(zzfvVar);
            zzdwVar.zza(i11, 3);
            zzfvVar.zza(zzdwVar);
            zzdwVar.zza(i11, 4);
        }
        zzdwVar.zza(i11, zzhoVar.zzb());
        switch (zzee.zzb[zzhoVar.ordinal()]) {
            case 1:
                zzdwVar.zza(((Double) obj).doubleValue());
                break;
            case 2:
                zzdwVar.zza(((Float) obj).floatValue());
                break;
            case 3:
                zzdwVar.zza(((Long) obj).longValue());
                break;
            case 4:
                zzdwVar.zza(((Long) obj).longValue());
                break;
            case 5:
                zzdwVar.zza(((Integer) obj).intValue());
                break;
            case 6:
                zzdwVar.zzc(((Long) obj).longValue());
                break;
            case 7:
                zzdwVar.zzd(((Integer) obj).intValue());
                break;
            case 8:
                zzdwVar.zza(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzfv) obj).zza(zzdwVar);
                break;
            case 10:
                zzdwVar.zza((zzfv) obj);
                break;
            case 11:
                if (obj instanceof zzdj) {
                    zzdwVar.zza((zzdj) obj);
                } else {
                    zzdwVar.zza((String) obj);
                }
                break;
            case 12:
                if (obj instanceof zzdj) {
                    zzdwVar.zza((zzdj) obj);
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzdwVar.zzb(bArr, 0, bArr.length);
                }
                break;
            case 13:
                zzdwVar.zzb(((Integer) obj).intValue());
                break;
            case 14:
                zzdwVar.zzd(((Integer) obj).intValue());
                break;
            case 15:
                zzdwVar.zzc(((Long) obj).longValue());
                break;
            case 16:
                zzdwVar.zzc(((Integer) obj).intValue());
                break;
            case 17:
                zzdwVar.zzb(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof zzep) {
                    zzdwVar.zza(((zzep) obj).zza());
                } else {
                    zzdwVar.zza(((Integer) obj).intValue());
                }
                break;
        }
    }

    static int zza(zzho zzhoVar, int i11, Object obj) {
        int iZze = zzdw.zze(i11);
        if (zzhoVar == zzho.zzj) {
            zzem.zza((zzfv) obj);
            iZze <<= 1;
        }
        return iZze + zzb(zzhoVar, obj);
    }

    public static int zza(zzeh<?> zzehVar, Object obj) {
        zzho zzhoVarZzb = zzehVar.zzb();
        int iZza = zzehVar.zza();
        if (zzehVar.zzd()) {
            int iZza2 = 0;
            if (zzehVar.zze()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iZza2 += zzb(zzhoVarZzb, it.next());
                }
                return zzdw.zze(iZza) + iZza2 + zzdw.zzl(iZza2);
            }
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iZza2 += zza(zzhoVarZzb, iZza, it2.next());
            }
            return iZza2;
        }
        return zza(zzhoVarZzb, iZza, obj);
    }
}
