package com.google.android.gms.internal.vision;

import com.google.protobuf.GeneratedMessage;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zziy {
    private static final Class<?> zzaag = zzhw();
    private static final zzjo<?, ?> zzaah = zzn(false);
    private static final zzjo<?, ?> zzaai = zzn(true);
    private static final zzjo<?, ?> zzaaj = new zzjq();

    public static void zza(int i11, List<Double> list, zzkl zzklVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zzg(i11, list, z11);
    }

    public static void zzb(int i11, List<Float> list, zzkl zzklVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zzf(i11, list, z11);
    }

    public static void zzc(int i11, List<Long> list, zzkl zzklVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zzc(i11, list, z11);
    }

    public static void zzd(int i11, List<Long> list, zzkl zzklVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zzd(i11, list, z11);
    }

    public static void zze(int i11, List<Long> list, zzkl zzklVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zzn(i11, list, z11);
    }

    public static void zzf(int i11, List<Long> list, zzkl zzklVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zze(i11, list, z11);
    }

    public static void zzg(Class<?> cls) {
        Class<?> cls2;
        if (!zzgx.class.isAssignableFrom(cls) && (cls2 = zzaag) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zzh(int i11, List<Integer> list, zzkl zzklVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zza(i11, list, z11);
    }

    public static zzjo<?, ?> zzht() {
        return zzaah;
    }

    public static zzjo<?, ?> zzhu() {
        return zzaai;
    }

    public static zzjo<?, ?> zzhv() {
        return zzaaj;
    }

    private static Class<?> zzhw() {
        try {
            int i11 = GeneratedMessage.f8750a;
            return GeneratedMessage.class;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzhx() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void zzi(int i11, List<Integer> list, zzkl zzklVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zzj(i11, list, z11);
    }

    public static void zzj(int i11, List<Integer> list, zzkl zzklVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zzm(i11, list, z11);
    }

    public static void zzk(int i11, List<Integer> list, zzkl zzklVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zzb(i11, list, z11);
    }

    public static void zzl(int i11, List<Integer> list, zzkl zzklVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zzk(i11, list, z11);
    }

    public static void zzm(int i11, List<Integer> list, zzkl zzklVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zzh(i11, list, z11);
    }

    public static void zzn(int i11, List<Boolean> list, zzkl zzklVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zzi(i11, list, z11);
    }

    static int zzo(int i11, List<Long> list, boolean z11) {
        if (list.size() == 0) {
            return 0;
        }
        return zzq(list) + (list.size() * zzgf.zzbb(i11));
    }

    static int zzp(int i11, List<Long> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzr(list) + (size * zzgf.zzbb(i11));
    }

    static int zzq(List<Long> list) {
        int iZzv;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhv) {
            zzhv zzhvVar = (zzhv) list;
            iZzv = 0;
            while (i11 < size) {
                iZzv += zzgf.zzv(zzhvVar.getLong(i11));
                i11++;
            }
        } else {
            iZzv = 0;
            while (i11 < size) {
                iZzv += zzgf.zzv(list.get(i11).longValue());
                i11++;
            }
        }
        return iZzv;
    }

    static int zzr(List<Long> list) {
        int iZzw;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhv) {
            zzhv zzhvVar = (zzhv) list;
            iZzw = 0;
            while (i11 < size) {
                iZzw += zzgf.zzw(zzhvVar.getLong(i11));
                i11++;
            }
        } else {
            iZzw = 0;
            while (i11 < size) {
                iZzw += zzgf.zzw(list.get(i11).longValue());
                i11++;
            }
        }
        return iZzw;
    }

    static int zzs(List<Long> list) {
        int iZzx;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzhv) {
            zzhv zzhvVar = (zzhv) list;
            iZzx = 0;
            while (i11 < size) {
                iZzx += zzgf.zzx(zzhvVar.getLong(i11));
                i11++;
            }
        } else {
            iZzx = 0;
            while (i11 < size) {
                iZzx += zzgf.zzx(list.get(i11).longValue());
                i11++;
            }
        }
        return iZzx;
    }

    static int zzt(List<Integer> list) {
        int iZzbh;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgz) {
            zzgz zzgzVar = (zzgz) list;
            iZzbh = 0;
            while (i11 < size) {
                iZzbh += zzgf.zzbh(zzgzVar.getInt(i11));
                i11++;
            }
        } else {
            iZzbh = 0;
            while (i11 < size) {
                iZzbh += zzgf.zzbh(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzbh;
    }

    static int zzu(List<Integer> list) {
        int iZzbc;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgz) {
            zzgz zzgzVar = (zzgz) list;
            iZzbc = 0;
            while (i11 < size) {
                iZzbc += zzgf.zzbc(zzgzVar.getInt(i11));
                i11++;
            }
        } else {
            iZzbc = 0;
            while (i11 < size) {
                iZzbc += zzgf.zzbc(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzbc;
    }

    static int zzv(List<Integer> list) {
        int iZzbd;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgz) {
            zzgz zzgzVar = (zzgz) list;
            iZzbd = 0;
            while (i11 < size) {
                iZzbd += zzgf.zzbd(zzgzVar.getInt(i11));
                i11++;
            }
        } else {
            iZzbd = 0;
            while (i11 < size) {
                iZzbd += zzgf.zzbd(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzbd;
    }

    static int zzw(List<Integer> list) {
        int iZzbe;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgz) {
            zzgz zzgzVar = (zzgz) list;
            iZzbe = 0;
            while (i11 < size) {
                iZzbe += zzgf.zzbe(zzgzVar.getInt(i11));
                i11++;
            }
        } else {
            iZzbe = 0;
            while (i11 < size) {
                iZzbe += zzgf.zzbe(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzbe;
    }

    static int zzx(List<?> list) {
        return list.size() << 2;
    }

    static int zzy(List<?> list) {
        return list.size() << 3;
    }

    static int zzz(List<?> list) {
        return list.size();
    }

    static int zzx(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzgf.zzb(i11, true);
    }

    public static void zza(int i11, List<String> list, zzkl zzklVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zza(i11, list);
    }

    public static void zzb(int i11, List<zzfm> list, zzkl zzklVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zzb(i11, list);
    }

    static int zzc(int i11, List<?> list) {
        int iZzy;
        int iZzy2;
        int size = list.size();
        int i12 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzbb = zzgf.zzbb(i11) * size;
        if (list instanceof zzho) {
            zzho zzhoVar = (zzho) list;
            while (i12 < size) {
                Object raw = zzhoVar.getRaw(i12);
                if (raw instanceof zzfm) {
                    iZzy2 = zzgf.zzb((zzfm) raw);
                } else {
                    iZzy2 = zzgf.zzy((String) raw);
                }
                iZzbb += iZzy2;
                i12++;
            }
        } else {
            while (i12 < size) {
                Object obj = list.get(i12);
                if (obj instanceof zzfm) {
                    iZzy = zzgf.zzb((zzfm) obj);
                } else {
                    iZzy = zzgf.zzy((String) obj);
                }
                iZzbb += iZzy;
                i12++;
            }
        }
        return iZzbb;
    }

    static int zzd(int i11, List<zzfm> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzbb = size * zzgf.zzbb(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZzbb += zzgf.zzb(list.get(i12));
        }
        return iZzbb;
    }

    static boolean zze(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private static zzjo<?, ?> zzn(boolean z11) {
        try {
            Class<?> clsZzhx = zzhx();
            if (clsZzhx == null) {
                return null;
            }
            return (zzjo) clsZzhx.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z11));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void zzg(int i11, List<Long> list, zzkl zzklVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zzl(i11, list, z11);
    }

    public static void zza(int i11, List<?> list, zzkl zzklVar, zziw zziwVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zza(i11, list, zziwVar);
    }

    public static void zzb(int i11, List<?> list, zzkl zzklVar, zziw zziwVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzklVar.zzb(i11, list, zziwVar);
    }

    static int zzq(int i11, List<Long> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzs(list) + (size * zzgf.zzbb(i11));
    }

    static int zzr(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzt(list) + (size * zzgf.zzbb(i11));
    }

    static int zzs(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzu(list) + (size * zzgf.zzbb(i11));
    }

    static int zzt(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzv(list) + (size * zzgf.zzbb(i11));
    }

    static int zzu(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzw(list) + (size * zzgf.zzbb(i11));
    }

    static int zzv(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzgf.zzo(i11, 0);
    }

    static int zzw(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzgf.zzg(i11, 0L);
    }

    static <T> void zza(zzia zziaVar, T t11, T t12, long j11) {
        zzju.zza(t11, j11, zziaVar.zzc(zzju.zzp(t11, j11), zzju.zzp(t12, j11)));
    }

    static int zzd(int i11, List<zzih> list, zziw zziwVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i12 = 0; i12 < size; i12++) {
            iZzc += zzgf.zzc(i11, list.get(i12), zziwVar);
        }
        return iZzc;
    }

    static <T, FT extends zzgp<FT>> void zza(zzgk<FT> zzgkVar, T t11, T t12) {
        zzgn<T> zzgnVarZzf = zzgkVar.zzf(t12);
        if (zzgnVarZzf.zztq.isEmpty()) {
            return;
        }
        zzgkVar.zzg(t11).zza(zzgnVarZzf);
    }

    static <T, UT, UB> void zza(zzjo<UT, UB> zzjoVar, T t11, T t12) {
        zzjoVar.zzf(t11, zzjoVar.zzh(zzjoVar.zzw(t11), zzjoVar.zzw(t12)));
    }

    static int zzc(int i11, Object obj, zziw zziwVar) {
        if (obj instanceof zzhm) {
            return zzgf.zza(i11, (zzhm) obj);
        }
        return zzgf.zzb(i11, (zzih) obj, zziwVar);
    }

    static <UT, UB> UB zza(int i11, List<Integer> list, zzha<?> zzhaVar, UB ub2, zzjo<UT, UB> zzjoVar) {
        if (zzhaVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                int iIntValue = list.get(i13).intValue();
                if (zzhaVar.zzh(iIntValue) != null) {
                    if (i13 != i12) {
                        list.set(i12, Integer.valueOf(iIntValue));
                    }
                    i12++;
                } else {
                    ub2 = (UB) zza(i11, iIntValue, ub2, zzjoVar);
                }
            }
            if (i12 != size) {
                list.subList(i12, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (zzhaVar.zzh(iIntValue2) == null) {
                    ub2 = (UB) zza(i11, iIntValue2, ub2, zzjoVar);
                    it.remove();
                }
            }
        }
        return ub2;
    }

    static int zzc(int i11, List<?> list, zziw zziwVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzbb = zzgf.zzbb(i11) * size;
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            if (obj instanceof zzhm) {
                iZza = zzgf.zza((zzhm) obj);
            } else {
                iZza = zzgf.zza((zzih) obj, zziwVar);
            }
            iZzbb += iZza;
        }
        return iZzbb;
    }

    static <UT, UB> UB zza(int i11, List<Integer> list, zzhd zzhdVar, UB ub2, zzjo<UT, UB> zzjoVar) {
        if (zzhdVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                int iIntValue = list.get(i13).intValue();
                if (zzhdVar.zzg(iIntValue)) {
                    if (i13 != i12) {
                        list.set(i12, Integer.valueOf(iIntValue));
                    }
                    i12++;
                } else {
                    ub2 = (UB) zza(i11, iIntValue, ub2, zzjoVar);
                }
            }
            if (i12 != size) {
                list.subList(i12, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!zzhdVar.zzg(iIntValue2)) {
                    ub2 = (UB) zza(i11, iIntValue2, ub2, zzjoVar);
                    it.remove();
                }
            }
        }
        return ub2;
    }

    static <UT, UB> UB zza(int i11, int i12, UB ub2, zzjo<UT, UB> zzjoVar) {
        if (ub2 == null) {
            ub2 = zzjoVar.zzig();
        }
        zzjoVar.zza(ub2, i11, i12);
        return ub2;
    }
}
