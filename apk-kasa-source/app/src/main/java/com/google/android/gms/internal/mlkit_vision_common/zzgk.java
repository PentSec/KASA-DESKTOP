package com.google.android.gms.internal.mlkit_vision_common;

import com.google.protobuf.GeneratedMessage;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzgk {
    private static final Class<?> zza = zzd();
    private static final zzha<?, ?> zzb = zza(false);
    private static final zzha<?, ?> zzc = zza(true);
    private static final zzha<?, ?> zzd = new zzhc();

    public static void zza(Class<?> cls) {
        Class<?> cls2;
        if (!zzek.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zzb(int i11, List<Float> list, zzhu zzhuVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zzf(i11, list, z11);
    }

    public static void zzc(int i11, List<Long> list, zzhu zzhuVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zzc(i11, list, z11);
    }

    public static void zzd(int i11, List<Long> list, zzhu zzhuVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zzd(i11, list, z11);
    }

    public static void zze(int i11, List<Long> list, zzhu zzhuVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zzn(i11, list, z11);
    }

    public static void zzf(int i11, List<Long> list, zzhu zzhuVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zze(i11, list, z11);
    }

    public static void zzg(int i11, List<Long> list, zzhu zzhuVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zzl(i11, list, z11);
    }

    public static void zzh(int i11, List<Integer> list, zzhu zzhuVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zza(i11, list, z11);
    }

    public static void zzi(int i11, List<Integer> list, zzhu zzhuVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zzj(i11, list, z11);
    }

    public static void zzj(int i11, List<Integer> list, zzhu zzhuVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zzm(i11, list, z11);
    }

    public static void zzk(int i11, List<Integer> list, zzhu zzhuVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zzb(i11, list, z11);
    }

    public static void zzl(int i11, List<Integer> list, zzhu zzhuVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zzk(i11, list, z11);
    }

    public static void zzm(int i11, List<Integer> list, zzhu zzhuVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zzh(i11, list, z11);
    }

    public static void zzn(int i11, List<Boolean> list, zzhu zzhuVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zzi(i11, list, z11);
    }

    public static void zzb(int i11, List<zzdj> list, zzhu zzhuVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zzb(i11, list);
    }

    static int zzc(List<Long> list) {
        int iZzf;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfj) {
            zzfj zzfjVar = (zzfj) list;
            iZzf = 0;
            while (i11 < size) {
                iZzf += zzdw.zzf(zzfjVar.zza(i11));
                i11++;
            }
        } else {
            iZzf = 0;
            while (i11 < size) {
                iZzf += zzdw.zzf(list.get(i11).longValue());
                i11++;
            }
        }
        return iZzf;
    }

    static int zzd(List<Integer> list) {
        int iZzk;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzen) {
            zzen zzenVar = (zzen) list;
            iZzk = 0;
            while (i11 < size) {
                iZzk += zzdw.zzk(zzenVar.zza(i11));
                i11++;
            }
        } else {
            iZzk = 0;
            while (i11 < size) {
                iZzk += zzdw.zzk(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzk;
    }

    static int zze(List<Integer> list) {
        int iZzf;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzen) {
            zzen zzenVar = (zzen) list;
            iZzf = 0;
            while (i11 < size) {
                iZzf += zzdw.zzf(zzenVar.zza(i11));
                i11++;
            }
        } else {
            iZzf = 0;
            while (i11 < size) {
                iZzf += zzdw.zzf(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzf;
    }

    static int zzf(List<Integer> list) {
        int iZzg;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzen) {
            zzen zzenVar = (zzen) list;
            iZzg = 0;
            while (i11 < size) {
                iZzg += zzdw.zzg(zzenVar.zza(i11));
                i11++;
            }
        } else {
            iZzg = 0;
            while (i11 < size) {
                iZzg += zzdw.zzg(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzg;
    }

    static int zzg(List<Integer> list) {
        int iZzh;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzen) {
            zzen zzenVar = (zzen) list;
            iZzh = 0;
            while (i11 < size) {
                iZzh += zzdw.zzh(zzenVar.zza(i11));
                i11++;
            }
        } else {
            iZzh = 0;
            while (i11 < size) {
                iZzh += zzdw.zzh(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzh;
    }

    static int zzh(List<?> list) {
        return list.size() << 2;
    }

    static int zzi(List<?> list) {
        return list.size() << 3;
    }

    static int zzj(List<?> list) {
        return list.size();
    }

    public static void zza(int i11, List<Double> list, zzhu zzhuVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zzg(i11, list, z11);
    }

    static int zzh(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzdw.zzi(i11, 0);
    }

    static int zzi(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzdw.zzg(i11, 0L);
    }

    static int zzj(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzdw.zzb(i11, true);
    }

    public static void zzb(int i11, List<?> list, zzhu zzhuVar, zzgi zzgiVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zzb(i11, list, zzgiVar);
    }

    public static void zza(int i11, List<String> list, zzhu zzhuVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zza(i11, list);
    }

    static int zzb(List<Long> list) {
        int iZze;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfj) {
            zzfj zzfjVar = (zzfj) list;
            iZze = 0;
            while (i11 < size) {
                iZze += zzdw.zze(zzfjVar.zza(i11));
                i11++;
            }
        } else {
            iZze = 0;
            while (i11 < size) {
                iZze += zzdw.zze(list.get(i11).longValue());
                i11++;
            }
        }
        return iZze;
    }

    public static void zza(int i11, List<?> list, zzhu zzhuVar, zzgi zzgiVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzhuVar.zza(i11, list, zzgiVar);
    }

    static int zzc(int i11, List<Long> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzc(list) + (size * zzdw.zze(i11));
    }

    static int zzd(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzdw.zze(i11));
    }

    static int zze(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzdw.zze(i11));
    }

    static int zzf(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzf(list) + (size * zzdw.zze(i11));
    }

    static int zzg(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzdw.zze(i11));
    }

    static int zza(List<Long> list) {
        int iZzd;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfj) {
            zzfj zzfjVar = (zzfj) list;
            iZzd = 0;
            while (i11 < size) {
                iZzd += zzdw.zzd(zzfjVar.zza(i11));
                i11++;
            }
        } else {
            iZzd = 0;
            while (i11 < size) {
                iZzd += zzdw.zzd(list.get(i11).longValue());
                i11++;
            }
        }
        return iZzd;
    }

    public static zzha<?, ?> zzc() {
        return zzd;
    }

    private static Class<?> zzd() {
        try {
            int i11 = GeneratedMessage.f8750a;
            return GeneratedMessage.class;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zze() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static int zzb(int i11, List<Long> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzb(list) + (size * zzdw.zze(i11));
    }

    static int zza(int i11, List<Long> list, boolean z11) {
        if (list.size() == 0) {
            return 0;
        }
        return zza(list) + (list.size() * zzdw.zze(i11));
    }

    static int zzb(int i11, List<zzdj> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = size * zzdw.zze(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZze += zzdw.zzb(list.get(i12));
        }
        return iZze;
    }

    static int zza(int i11, List<?> list) {
        int iZzb;
        int iZzb2;
        int size = list.size();
        int i12 = 0;
        if (size == 0) {
            return 0;
        }
        int iZze = zzdw.zze(i11) * size;
        if (list instanceof zzfc) {
            zzfc zzfcVar = (zzfc) list;
            while (i12 < size) {
                Object objZza = zzfcVar.zza(i12);
                if (objZza instanceof zzdj) {
                    iZzb2 = zzdw.zzb((zzdj) objZza);
                } else {
                    iZzb2 = zzdw.zzb((String) objZza);
                }
                iZze += iZzb2;
                i12++;
            }
        } else {
            while (i12 < size) {
                Object obj = list.get(i12);
                if (obj instanceof zzdj) {
                    iZzb = zzdw.zzb((zzdj) obj);
                } else {
                    iZzb = zzdw.zzb((String) obj);
                }
                iZze += iZzb;
                i12++;
            }
        }
        return iZze;
    }

    static int zzb(int i11, List<zzfv> list, zzgi zzgiVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i12 = 0; i12 < size; i12++) {
            iZzc += zzdw.zzc(i11, list.get(i12), zzgiVar);
        }
        return iZzc;
    }

    public static zzha<?, ?> zzb() {
        return zzc;
    }

    static int zza(int i11, Object obj, zzgi zzgiVar) {
        if (obj instanceof zzfa) {
            return zzdw.zza(i11, (zzfa) obj);
        }
        return zzdw.zzb(i11, (zzfv) obj, zzgiVar);
    }

    static int zza(int i11, List<?> list, zzgi zzgiVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = zzdw.zze(i11) * size;
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            if (obj instanceof zzfa) {
                iZza = zzdw.zza((zzfa) obj);
            } else {
                iZza = zzdw.zza((zzfv) obj, zzgiVar);
            }
            iZze += iZza;
        }
        return iZze;
    }

    public static zzha<?, ?> zza() {
        return zzb;
    }

    private static zzha<?, ?> zza(boolean z11) {
        try {
            Class<?> clsZze = zze();
            if (clsZze == null) {
                return null;
            }
            return (zzha) clsZze.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z11));
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <T> void zza(zzfo zzfoVar, T t11, T t12, long j11) {
        zzhg.zza(t11, j11, zzfoVar.zza(zzhg.zzf(t11, j11), zzhg.zzf(t12, j11)));
    }

    static <T, FT extends zzeh<FT>> void zza(zzea<FT> zzeaVar, T t11, T t12) {
        zzef<T> zzefVarZza = zzeaVar.zza(t12);
        if (zzefVarZza.zza.isEmpty()) {
            return;
        }
        zzeaVar.zzb(t11).zza((zzef) zzefVarZza);
    }

    static <T, UT, UB> void zza(zzha<UT, UB> zzhaVar, T t11, T t12) {
        zzhaVar.zza(t11, zzhaVar.zzb(zzhaVar.zza(t11), zzhaVar.zza(t12)));
    }
}
