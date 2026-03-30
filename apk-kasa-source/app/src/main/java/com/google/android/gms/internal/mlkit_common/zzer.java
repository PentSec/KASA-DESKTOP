package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.internal.mlkit_common.zzet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzer<T extends zzet<T>> {
    private static final zzer zzd = new zzer(true);
    final zzgz<T, Object> zza;
    private boolean zzb;
    private boolean zzc;

    private zzer() {
        this.zza = zzgz.zza(16);
    }

    public static <T extends zzet<T>> zzer<T> zza() {
        return zzd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzer zzerVar = new zzer();
        for (int i11 = 0; i11 < this.zza.zzc(); i11++) {
            Map.Entry<K, Object> entryZzb = this.zza.zzb(i11);
            zzerVar.zzb((zzet) entryZzb.getKey(), entryZzb.getValue());
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzerVar.zzb((zzet) entry.getKey(), entry.getValue());
        }
        zzerVar.zzc = this.zzc;
        return zzerVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzer) {
            return this.zza.equals(((zzer) obj).zza);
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
        return this.zzc ? new zzfn(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    final Iterator<Map.Entry<T, Object>> zze() {
        return this.zzc ? new zzfn(this.zza.zze().iterator()) : this.zza.zze().iterator();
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
        if (!(obj instanceof zzfm)) {
            return obj;
        }
        return zzfm.zza();
    }

    private static int zzc(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.zzc() != zzih.MESSAGE || key.zzd() || key.zze()) ? zza((zzet<?>) key, value) : value instanceof zzfm ? zzem.zzb(entry.getKey().zza(), (zzfm) value) : zzem.zzb(entry.getKey().zza(), (zzgh) value);
    }

    private zzer(boolean z11) {
        this(zzgz.zza(0));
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
        if (obj instanceof zzfm) {
            this.zzc = true;
        }
        this.zza.put(t11, obj);
    }

    private zzer(zzgz<T, Object> zzgzVar) {
        this.zza = zzgzVar;
        zzb();
    }

    private static void zza(zzie zzieVar, Object obj) {
        zzfc.zza(obj);
        boolean z11 = true;
        switch (zzeu.zza[zzieVar.zza().ordinal()]) {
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
                if (!(obj instanceof zzdv) && !(obj instanceof byte[])) {
                    z11 = false;
                }
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof zzfb)) {
                    z11 = false;
                }
                break;
            case 9:
                if (!(obj instanceof zzgh) && !(obj instanceof zzfm)) {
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
        zzgh zzghVarZzh;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzfm) {
            value = zzfm.zza();
        }
        if (key.zzd()) {
            Object objZza = zza((zzet) key);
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
        if (key.zzc() == zzih.MESSAGE) {
            Object objZza2 = zza((zzet) key);
            if (objZza2 == null) {
                this.zza.put(key, zza(value));
                return;
            }
            if (objZza2 instanceof zzgn) {
                zzghVarZzh = key.zza((zzgn) objZza2, (zzgn) value);
            } else {
                zzghVarZzh = key.zza(((zzgh) objZza2).zzm(), (zzgh) value).zzh();
            }
            this.zza.put(key, zzghVarZzh);
            return;
        }
        this.zza.put(key, zza(value));
    }

    private static <T extends zzet<T>> boolean zza(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() == zzih.MESSAGE) {
            if (key.zzd()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzgh) it.next()).a_()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof zzgh) {
                    if (!((zzgh) value).a_()) {
                        return false;
                    }
                } else {
                    if (value instanceof zzfm) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    public final void zza(zzer<T> zzerVar) {
        for (int i11 = 0; i11 < zzerVar.zza.zzc(); i11++) {
            zzb(zzerVar.zza.zzb(i11));
        }
        Iterator it = zzerVar.zza.zzd().iterator();
        while (it.hasNext()) {
            zzb((Map.Entry) it.next());
        }
    }

    private static Object zza(Object obj) {
        if (obj instanceof zzgn) {
            return ((zzgn) obj).clone();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int zzb(zzie zzieVar, Object obj) {
        switch (zzeu.zzb[zzieVar.ordinal()]) {
            case 1:
                return zzem.zzb(((Double) obj).doubleValue());
            case 2:
                return zzem.zzb(((Float) obj).floatValue());
            case 3:
                return zzem.zzd(((Long) obj).longValue());
            case 4:
                return zzem.zze(((Long) obj).longValue());
            case 5:
                return zzem.zzf(((Integer) obj).intValue());
            case 6:
                return zzem.zzg(((Long) obj).longValue());
            case 7:
                return zzem.zzi(((Integer) obj).intValue());
            case 8:
                return zzem.zzb(((Boolean) obj).booleanValue());
            case 9:
                return zzem.zzc((zzgh) obj);
            case 10:
                if (obj instanceof zzfm) {
                    return zzem.zza((zzfm) obj);
                }
                return zzem.zzb((zzgh) obj);
            case 11:
                if (obj instanceof zzdv) {
                    return zzem.zzb((zzdv) obj);
                }
                return zzem.zzb((String) obj);
            case 12:
                if (obj instanceof zzdv) {
                    return zzem.zzb((zzdv) obj);
                }
                return zzem.zzb((byte[]) obj);
            case 13:
                return zzem.zzg(((Integer) obj).intValue());
            case 14:
                return zzem.zzj(((Integer) obj).intValue());
            case 15:
                return zzem.zzh(((Long) obj).longValue());
            case 16:
                return zzem.zzh(((Integer) obj).intValue());
            case 17:
                return zzem.zzf(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzfb) {
                    return zzem.zzk(((zzfb) obj).zza());
                }
                return zzem.zzk(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    static void zza(zzem zzemVar, zzie zzieVar, int i11, Object obj) throws IOException {
        if (zzieVar == zzie.zzj) {
            zzgh zzghVar = (zzgh) obj;
            zzfc.zza(zzghVar);
            zzemVar.zza(i11, 3);
            zzghVar.zza(zzemVar);
            zzemVar.zza(i11, 4);
        }
        zzemVar.zza(i11, zzieVar.zzb());
        switch (zzeu.zzb[zzieVar.ordinal()]) {
            case 1:
                zzemVar.zza(((Double) obj).doubleValue());
                break;
            case 2:
                zzemVar.zza(((Float) obj).floatValue());
                break;
            case 3:
                zzemVar.zza(((Long) obj).longValue());
                break;
            case 4:
                zzemVar.zza(((Long) obj).longValue());
                break;
            case 5:
                zzemVar.zza(((Integer) obj).intValue());
                break;
            case 6:
                zzemVar.zzc(((Long) obj).longValue());
                break;
            case 7:
                zzemVar.zzd(((Integer) obj).intValue());
                break;
            case 8:
                zzemVar.zza(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzgh) obj).zza(zzemVar);
                break;
            case 10:
                zzemVar.zza((zzgh) obj);
                break;
            case 11:
                if (obj instanceof zzdv) {
                    zzemVar.zza((zzdv) obj);
                } else {
                    zzemVar.zza((String) obj);
                }
                break;
            case 12:
                if (obj instanceof zzdv) {
                    zzemVar.zza((zzdv) obj);
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzemVar.zzb(bArr, 0, bArr.length);
                }
                break;
            case 13:
                zzemVar.zzb(((Integer) obj).intValue());
                break;
            case 14:
                zzemVar.zzd(((Integer) obj).intValue());
                break;
            case 15:
                zzemVar.zzc(((Long) obj).longValue());
                break;
            case 16:
                zzemVar.zzc(((Integer) obj).intValue());
                break;
            case 17:
                zzemVar.zzb(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof zzfb) {
                    zzemVar.zza(((zzfb) obj).zza());
                } else {
                    zzemVar.zza(((Integer) obj).intValue());
                }
                break;
        }
    }

    static int zza(zzie zzieVar, int i11, Object obj) {
        int iZze = zzem.zze(i11);
        if (zzieVar == zzie.zzj) {
            zzfc.zza((zzgh) obj);
            iZze <<= 1;
        }
        return iZze + zzb(zzieVar, obj);
    }

    public static int zza(zzet<?> zzetVar, Object obj) {
        zzie zzieVarZzb = zzetVar.zzb();
        int iZza = zzetVar.zza();
        if (zzetVar.zzd()) {
            int iZza2 = 0;
            if (zzetVar.zze()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iZza2 += zzb(zzieVarZzb, it.next());
                }
                return zzem.zze(iZza) + iZza2 + zzem.zzl(iZza2);
            }
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iZza2 += zza(zzieVarZzb, iZza, it2.next());
            }
            return iZza2;
        }
        return zza(zzieVarZzb, iZza, obj);
    }
}
