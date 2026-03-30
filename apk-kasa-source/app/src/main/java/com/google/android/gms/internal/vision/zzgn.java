package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzgp;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzgn<T extends zzgp<T>> {
    private static final zzgn zztt = new zzgn(true);
    final zzjb<T, Object> zztq;
    private boolean zztr;
    private boolean zzts;

    private zzgn() {
        this.zztq = zzjb.zzbu(16);
    }

    private final void zzc(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzhi) {
            value = zzhi.zzgv();
        }
        if (key.zzfv()) {
            Object objZza = zza(key);
            if (objZza == null) {
                objZza = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objZza).add(zzi(it.next()));
            }
            this.zztq.put(key, objZza);
            return;
        }
        if (key.zzfu() != zzki.MESSAGE) {
            this.zztq.put(key, zzi(value));
            return;
        }
        Object objZza2 = zza(key);
        if (objZza2 == null) {
            this.zztq.put(key, zzi(value));
        } else {
            this.zztq.put(key, objZza2 instanceof zzim ? key.zza((zzim) objZza2, (zzim) value) : key.zza(((zzih) objZza2).zzgj(), (zzih) value).zzgd());
        }
    }

    private static int zzd(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.zzfu() != zzki.MESSAGE || key.zzfv() || key.zzfw()) ? zzc(key, value) : value instanceof zzhi ? zzgf.zzb(entry.getKey().zzah(), (zzhi) value) : zzgf.zzb(entry.getKey().zzah(), (zzih) value);
    }

    public static <T extends zzgp<T>> zzgn<T> zzfo() {
        return zztt;
    }

    private static Object zzi(Object obj) {
        if (obj instanceof zzim) {
            return ((zzim) obj).clone();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzgn zzgnVar = new zzgn();
        for (int i11 = 0; i11 < this.zztq.zzhy(); i11++) {
            Map.Entry<K, Object> entryZzbv = this.zztq.zzbv(i11);
            zzgnVar.zza((zzgp) entryZzbv.getKey(), entryZzbv.getValue());
        }
        Iterator it = this.zztq.zzhz().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzgnVar.zza((zzgp) entry.getKey(), entry.getValue());
        }
        zzgnVar.zzts = this.zzts;
        return zzgnVar;
    }

    final Iterator<Map.Entry<T, Object>> descendingIterator() {
        return this.zzts ? new zzhn(this.zztq.zzia().iterator()) : this.zztq.zzia().iterator();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzgn) {
            return this.zztq.equals(((zzgn) obj).zztq);
        }
        return false;
    }

    public final int hashCode() {
        return this.zztq.hashCode();
    }

    public final boolean isImmutable() {
        return this.zztr;
    }

    public final boolean isInitialized() {
        for (int i11 = 0; i11 < this.zztq.zzhy(); i11++) {
            if (!zzb(this.zztq.zzbv(i11))) {
                return false;
            }
        }
        Iterator it = this.zztq.zzhz().iterator();
        while (it.hasNext()) {
            if (!zzb((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Iterator<Map.Entry<T, Object>> iterator() {
        return this.zzts ? new zzhn(this.zztq.entrySet().iterator()) : this.zztq.entrySet().iterator();
    }

    public final Object zza(T t11) {
        Object obj = this.zztq.get(t11);
        if (!(obj instanceof zzhi)) {
            return obj;
        }
        return zzhi.zzgv();
    }

    public final void zzb(T t11, Object obj) {
        List arrayList;
        if (!t11.zzfv()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        zza(t11.zzft(), obj);
        Object objZza = zza(t11);
        if (objZza == null) {
            arrayList = new ArrayList();
            this.zztq.put(t11, arrayList);
        } else {
            arrayList = (List) objZza;
        }
        arrayList.add(obj);
    }

    public final void zzdq() {
        if (this.zztr) {
            return;
        }
        this.zztq.zzdq();
        this.zztr = true;
    }

    public final int zzfp() {
        int iZzd = 0;
        for (int i11 = 0; i11 < this.zztq.zzhy(); i11++) {
            iZzd += zzd(this.zztq.zzbv(i11));
        }
        Iterator it = this.zztq.zzhz().iterator();
        while (it.hasNext()) {
            iZzd += zzd((Map.Entry) it.next());
        }
        return iZzd;
    }

    private zzgn(boolean z11) {
        this(zzjb.zzbu(0));
        zzdq();
    }

    public final void zza(T t11, Object obj) {
        if (t11.zzfv()) {
            if (obj instanceof List) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((List) obj);
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    zza(t11.zzft(), obj2);
                }
                obj = arrayList;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        } else {
            zza(t11.zzft(), obj);
        }
        if (obj instanceof zzhi) {
            this.zzts = true;
        }
        this.zztq.put(t11, obj);
    }

    private zzgn(zzjb<T, Object> zzjbVar) {
        this.zztq = zzjbVar;
        zzdq();
    }

    private static <T extends zzgp<T>> boolean zzb(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzfu() == zzki.MESSAGE) {
            if (key.zzfv()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzih) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof zzih) {
                    if (!((zzih) value).isInitialized()) {
                        return false;
                    }
                } else {
                    if (value instanceof zzhi) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    private static void zza(zzkf zzkfVar, Object obj) {
        zzgy.checkNotNull(obj);
        boolean z11 = true;
        switch (zzgq.zztw[zzkfVar.zziq().ordinal()]) {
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
                if (!(obj instanceof zzfm) && !(obj instanceof byte[])) {
                    z11 = false;
                }
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof zzhb)) {
                    z11 = false;
                }
                break;
            case 9:
                if (!(obj instanceof zzih) && !(obj instanceof zzhi)) {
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

    private static int zzb(zzkf zzkfVar, Object obj) {
        switch (zzgq.zzsg[zzkfVar.ordinal()]) {
            case 1:
                return zzgf.zzb(((Double) obj).doubleValue());
            case 2:
                return zzgf.zzt(((Float) obj).floatValue());
            case 3:
                return zzgf.zzv(((Long) obj).longValue());
            case 4:
                return zzgf.zzw(((Long) obj).longValue());
            case 5:
                return zzgf.zzbc(((Integer) obj).intValue());
            case 6:
                return zzgf.zzy(((Long) obj).longValue());
            case 7:
                return zzgf.zzbf(((Integer) obj).intValue());
            case 8:
                return zzgf.zzl(((Boolean) obj).booleanValue());
            case 9:
                return zzgf.zzd((zzih) obj);
            case 10:
                if (obj instanceof zzhi) {
                    return zzgf.zza((zzhi) obj);
                }
                return zzgf.zzc((zzih) obj);
            case 11:
                if (obj instanceof zzfm) {
                    return zzgf.zzb((zzfm) obj);
                }
                return zzgf.zzy((String) obj);
            case 12:
                if (obj instanceof zzfm) {
                    return zzgf.zzb((zzfm) obj);
                }
                return zzgf.zzf((byte[]) obj);
            case 13:
                return zzgf.zzbd(((Integer) obj).intValue());
            case 14:
                return zzgf.zzbg(((Integer) obj).intValue());
            case 15:
                return zzgf.zzz(((Long) obj).longValue());
            case 16:
                return zzgf.zzbe(((Integer) obj).intValue());
            case 17:
                return zzgf.zzx(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzhb) {
                    return zzgf.zzbh(((zzhb) obj).zzah());
                }
                return zzgf.zzbh(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int zzc(zzgp<?> zzgpVar, Object obj) {
        zzkf zzkfVarZzft = zzgpVar.zzft();
        int iZzah = zzgpVar.zzah();
        if (zzgpVar.zzfv()) {
            int iZza = 0;
            if (zzgpVar.zzfw()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iZza += zzb(zzkfVarZzft, it.next());
                }
                return zzgf.zzbb(iZzah) + iZza + zzgf.zzbj(iZza);
            }
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iZza += zza(zzkfVarZzft, iZzah, it2.next());
            }
            return iZza;
        }
        return zza(zzkfVarZzft, iZzah, obj);
    }

    public final void zza(zzgn<T> zzgnVar) {
        for (int i11 = 0; i11 < zzgnVar.zztq.zzhy(); i11++) {
            zzc(zzgnVar.zztq.zzbv(i11));
        }
        Iterator it = zzgnVar.zztq.zzhz().iterator();
        while (it.hasNext()) {
            zzc((Map.Entry) it.next());
        }
    }

    static void zza(zzgf zzgfVar, zzkf zzkfVar, int i11, Object obj) throws IOException {
        if (zzkfVar == zzkf.zzack) {
            zzih zzihVar = (zzih) obj;
            zzgy.zzf(zzihVar);
            zzgfVar.writeTag(i11, 3);
            zzihVar.zzb(zzgfVar);
            zzgfVar.writeTag(i11, 4);
        }
        zzgfVar.writeTag(i11, zzkfVar.zzir());
        switch (zzgq.zzsg[zzkfVar.ordinal()]) {
            case 1:
                zzgfVar.zza(((Double) obj).doubleValue());
                break;
            case 2:
                zzgfVar.zzs(((Float) obj).floatValue());
                break;
            case 3:
                zzgfVar.zzs(((Long) obj).longValue());
                break;
            case 4:
                zzgfVar.zzs(((Long) obj).longValue());
                break;
            case 5:
                zzgfVar.zzax(((Integer) obj).intValue());
                break;
            case 6:
                zzgfVar.zzu(((Long) obj).longValue());
                break;
            case 7:
                zzgfVar.zzba(((Integer) obj).intValue());
                break;
            case 8:
                zzgfVar.zzk(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzih) obj).zzb(zzgfVar);
                break;
            case 10:
                zzgfVar.zzb((zzih) obj);
                break;
            case 11:
                if (obj instanceof zzfm) {
                    zzgfVar.zza((zzfm) obj);
                } else {
                    zzgfVar.zzx((String) obj);
                }
                break;
            case 12:
                if (obj instanceof zzfm) {
                    zzgfVar.zza((zzfm) obj);
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzgfVar.zze(bArr, 0, bArr.length);
                }
                break;
            case 13:
                zzgfVar.zzay(((Integer) obj).intValue());
                break;
            case 14:
                zzgfVar.zzba(((Integer) obj).intValue());
                break;
            case 15:
                zzgfVar.zzu(((Long) obj).longValue());
                break;
            case 16:
                zzgfVar.zzaz(((Integer) obj).intValue());
                break;
            case 17:
                zzgfVar.zzt(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof zzhb) {
                    zzgfVar.zzax(((zzhb) obj).zzah());
                } else {
                    zzgfVar.zzax(((Integer) obj).intValue());
                }
                break;
        }
    }

    static int zza(zzkf zzkfVar, int i11, Object obj) {
        int iZzbb = zzgf.zzbb(i11);
        if (zzkfVar == zzkf.zzack) {
            zzgy.zzf((zzih) obj);
            iZzbb <<= 1;
        }
        return iZzbb + zzb(zzkfVar, obj);
    }
}
