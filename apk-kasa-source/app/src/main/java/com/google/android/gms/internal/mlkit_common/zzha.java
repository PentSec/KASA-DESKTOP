package com.google.android.gms.internal.mlkit_common;

import com.google.protobuf.GeneratedMessage;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzha {
    private static final Class<?> zza = zzd();
    private static final zzhq<?, ?> zzb = zza(false);
    private static final zzhq<?, ?> zzc = zza(true);
    private static final zzhq<?, ?> zzd = new zzhs();

    public static void zza(Class<?> cls) {
        Class<?> cls2;
        if (!zzez.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zzb(int i11, List<Float> list, zzik zzikVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zzf(i11, list, z11);
    }

    public static void zzc(int i11, List<Long> list, zzik zzikVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zzc(i11, list, z11);
    }

    public static void zzd(int i11, List<Long> list, zzik zzikVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zzd(i11, list, z11);
    }

    public static void zze(int i11, List<Long> list, zzik zzikVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zzn(i11, list, z11);
    }

    public static void zzf(int i11, List<Long> list, zzik zzikVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zze(i11, list, z11);
    }

    public static void zzg(int i11, List<Long> list, zzik zzikVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zzl(i11, list, z11);
    }

    public static void zzh(int i11, List<Integer> list, zzik zzikVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zza(i11, list, z11);
    }

    public static void zzi(int i11, List<Integer> list, zzik zzikVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zzj(i11, list, z11);
    }

    public static void zzj(int i11, List<Integer> list, zzik zzikVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zzm(i11, list, z11);
    }

    public static void zzk(int i11, List<Integer> list, zzik zzikVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zzb(i11, list, z11);
    }

    public static void zzl(int i11, List<Integer> list, zzik zzikVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zzk(i11, list, z11);
    }

    public static void zzm(int i11, List<Integer> list, zzik zzikVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zzh(i11, list, z11);
    }

    public static void zzn(int i11, List<Boolean> list, zzik zzikVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zzi(i11, list, z11);
    }

    public static void zzb(int i11, List<zzdv> list, zzik zzikVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zzb(i11, list);
    }

    static int zzc(List<Long> list) {
        int iZzf;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfv) {
            zzfv zzfvVar = (zzfv) list;
            iZzf = 0;
            while (i11 < size) {
                iZzf += zzem.zzf(zzfvVar.zza(i11));
                i11++;
            }
        } else {
            iZzf = 0;
            while (i11 < size) {
                iZzf += zzem.zzf(list.get(i11).longValue());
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
        if (list instanceof zzfa) {
            zzfa zzfaVar = (zzfa) list;
            iZzk = 0;
            while (i11 < size) {
                iZzk += zzem.zzk(zzfaVar.zza(i11));
                i11++;
            }
        } else {
            iZzk = 0;
            while (i11 < size) {
                iZzk += zzem.zzk(list.get(i11).intValue());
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
        if (list instanceof zzfa) {
            zzfa zzfaVar = (zzfa) list;
            iZzf = 0;
            while (i11 < size) {
                iZzf += zzem.zzf(zzfaVar.zza(i11));
                i11++;
            }
        } else {
            iZzf = 0;
            while (i11 < size) {
                iZzf += zzem.zzf(list.get(i11).intValue());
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
        if (list instanceof zzfa) {
            zzfa zzfaVar = (zzfa) list;
            iZzg = 0;
            while (i11 < size) {
                iZzg += zzem.zzg(zzfaVar.zza(i11));
                i11++;
            }
        } else {
            iZzg = 0;
            while (i11 < size) {
                iZzg += zzem.zzg(list.get(i11).intValue());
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
        if (list instanceof zzfa) {
            zzfa zzfaVar = (zzfa) list;
            iZzh = 0;
            while (i11 < size) {
                iZzh += zzem.zzh(zzfaVar.zza(i11));
                i11++;
            }
        } else {
            iZzh = 0;
            while (i11 < size) {
                iZzh += zzem.zzh(list.get(i11).intValue());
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

    public static void zza(int i11, List<Double> list, zzik zzikVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zzg(i11, list, z11);
    }

    static int zzh(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzem.zzi(i11, 0);
    }

    static int zzi(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzem.zzg(i11, 0L);
    }

    static int zzj(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzem.zzb(i11, true);
    }

    public static void zzb(int i11, List<?> list, zzik zzikVar, zzgy zzgyVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zzb(i11, list, zzgyVar);
    }

    public static void zza(int i11, List<String> list, zzik zzikVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zza(i11, list);
    }

    static int zzb(List<Long> list) {
        int iZze;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfv) {
            zzfv zzfvVar = (zzfv) list;
            iZze = 0;
            while (i11 < size) {
                iZze += zzem.zze(zzfvVar.zza(i11));
                i11++;
            }
        } else {
            iZze = 0;
            while (i11 < size) {
                iZze += zzem.zze(list.get(i11).longValue());
                i11++;
            }
        }
        return iZze;
    }

    public static void zza(int i11, List<?> list, zzik zzikVar, zzgy zzgyVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzikVar.zza(i11, list, zzgyVar);
    }

    static int zzc(int i11, List<Long> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzc(list) + (size * zzem.zze(i11));
    }

    static int zzd(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzem.zze(i11));
    }

    static int zze(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzem.zze(i11));
    }

    static int zzf(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzf(list) + (size * zzem.zze(i11));
    }

    static int zzg(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzem.zze(i11));
    }

    static int zza(List<Long> list) {
        int iZzd;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfv) {
            zzfv zzfvVar = (zzfv) list;
            iZzd = 0;
            while (i11 < size) {
                iZzd += zzem.zzd(zzfvVar.zza(i11));
                i11++;
            }
        } else {
            iZzd = 0;
            while (i11 < size) {
                iZzd += zzem.zzd(list.get(i11).longValue());
                i11++;
            }
        }
        return iZzd;
    }

    public static zzhq<?, ?> zzc() {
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
        return zzb(list) + (size * zzem.zze(i11));
    }

    static int zza(int i11, List<Long> list, boolean z11) {
        if (list.size() == 0) {
            return 0;
        }
        return zza(list) + (list.size() * zzem.zze(i11));
    }

    static int zzb(int i11, List<zzdv> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = size * zzem.zze(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZze += zzem.zzb(list.get(i12));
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
        int iZze = zzem.zze(i11) * size;
        if (list instanceof zzfs) {
            zzfs zzfsVar = (zzfs) list;
            while (i12 < size) {
                Object objZza = zzfsVar.zza(i12);
                if (objZza instanceof zzdv) {
                    iZzb2 = zzem.zzb((zzdv) objZza);
                } else {
                    iZzb2 = zzem.zzb((String) objZza);
                }
                iZze += iZzb2;
                i12++;
            }
        } else {
            while (i12 < size) {
                Object obj = list.get(i12);
                if (obj instanceof zzdv) {
                    iZzb = zzem.zzb((zzdv) obj);
                } else {
                    iZzb = zzem.zzb((String) obj);
                }
                iZze += iZzb;
                i12++;
            }
        }
        return iZze;
    }

    static int zzb(int i11, List<zzgh> list, zzgy zzgyVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i12 = 0; i12 < size; i12++) {
            iZzc += zzem.zzc(i11, list.get(i12), zzgyVar);
        }
        return iZzc;
    }

    public static zzhq<?, ?> zzb() {
        return zzc;
    }

    static int zza(int i11, Object obj, zzgy zzgyVar) {
        if (obj instanceof zzfq) {
            return zzem.zza(i11, (zzfq) obj);
        }
        return zzem.zzb(i11, (zzgh) obj, zzgyVar);
    }

    static int zza(int i11, List<?> list, zzgy zzgyVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = zzem.zze(i11) * size;
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            if (obj instanceof zzfq) {
                iZza = zzem.zza((zzfq) obj);
            } else {
                iZza = zzem.zza((zzgh) obj, zzgyVar);
            }
            iZze += iZza;
        }
        return iZze;
    }

    public static zzhq<?, ?> zza() {
        return zzb;
    }

    private static zzhq<?, ?> zza(boolean z11) {
        try {
            Class<?> clsZze = zze();
            if (clsZze == null) {
                return null;
            }
            return (zzhq) clsZze.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z11));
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

    static <T> void zza(zzge zzgeVar, T t11, T t12, long j11) {
        zzhw.zza(t11, j11, zzgeVar.zza(zzhw.zzf(t11, j11), zzhw.zzf(t12, j11)));
    }

    static <T, FT extends zzet<FT>> void zza(zzeq<FT> zzeqVar, T t11, T t12) {
        zzer<T> zzerVarZza = zzeqVar.zza(t12);
        if (zzerVarZza.zza.isEmpty()) {
            return;
        }
        zzeqVar.zzb(t11).zza((zzer) zzerVarZza);
    }

    static <T, UT, UB> void zza(zzhq<UT, UB> zzhqVar, T t11, T t12) {
        zzhqVar.zza(t11, zzhqVar.zzb(zzhqVar.zza(t11), zzhqVar.zza(t12)));
    }
}
