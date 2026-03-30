package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.protobuf.GeneratedMessage;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzid {
    private static final Class<?> zza = zzd();
    private static final zzit<?, ?> zzb = zza(false);
    private static final zzit<?, ?> zzc = zza(true);
    private static final zzit<?, ?> zzd = new zziv();

    public static void zza(Class<?> cls) {
        Class<?> cls2;
        if (!zzga.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zzb(int i11, List<Float> list, zzjn zzjnVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zzf(i11, list, z11);
    }

    public static void zzc(int i11, List<Long> list, zzjn zzjnVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zzc(i11, list, z11);
    }

    public static void zzd(int i11, List<Long> list, zzjn zzjnVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zzd(i11, list, z11);
    }

    public static void zze(int i11, List<Long> list, zzjn zzjnVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zzn(i11, list, z11);
    }

    public static void zzf(int i11, List<Long> list, zzjn zzjnVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zze(i11, list, z11);
    }

    public static void zzg(int i11, List<Long> list, zzjn zzjnVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zzl(i11, list, z11);
    }

    public static void zzh(int i11, List<Integer> list, zzjn zzjnVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zza(i11, list, z11);
    }

    public static void zzi(int i11, List<Integer> list, zzjn zzjnVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zzj(i11, list, z11);
    }

    public static void zzj(int i11, List<Integer> list, zzjn zzjnVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zzm(i11, list, z11);
    }

    public static void zzk(int i11, List<Integer> list, zzjn zzjnVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zzb(i11, list, z11);
    }

    public static void zzl(int i11, List<Integer> list, zzjn zzjnVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zzk(i11, list, z11);
    }

    public static void zzm(int i11, List<Integer> list, zzjn zzjnVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zzh(i11, list, z11);
    }

    public static void zzn(int i11, List<Boolean> list, zzjn zzjnVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zzi(i11, list, z11);
    }

    public static void zzb(int i11, List<zzew> list, zzjn zzjnVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zzb(i11, list);
    }

    static int zzc(List<Long> list) {
        int iZzf;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgy) {
            zzgy zzgyVar = (zzgy) list;
            iZzf = 0;
            while (i11 < size) {
                iZzf += zzfn.zzf(zzgyVar.zzb(i11));
                i11++;
            }
        } else {
            iZzf = 0;
            while (i11 < size) {
                iZzf += zzfn.zzf(list.get(i11).longValue());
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
        if (list instanceof zzgd) {
            zzgd zzgdVar = (zzgd) list;
            iZzk = 0;
            while (i11 < size) {
                iZzk += zzfn.zzk(zzgdVar.zzc(i11));
                i11++;
            }
        } else {
            iZzk = 0;
            while (i11 < size) {
                iZzk += zzfn.zzk(list.get(i11).intValue());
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
        if (list instanceof zzgd) {
            zzgd zzgdVar = (zzgd) list;
            iZzf = 0;
            while (i11 < size) {
                iZzf += zzfn.zzf(zzgdVar.zzc(i11));
                i11++;
            }
        } else {
            iZzf = 0;
            while (i11 < size) {
                iZzf += zzfn.zzf(list.get(i11).intValue());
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
        if (list instanceof zzgd) {
            zzgd zzgdVar = (zzgd) list;
            iZzg = 0;
            while (i11 < size) {
                iZzg += zzfn.zzg(zzgdVar.zzc(i11));
                i11++;
            }
        } else {
            iZzg = 0;
            while (i11 < size) {
                iZzg += zzfn.zzg(list.get(i11).intValue());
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
        if (list instanceof zzgd) {
            zzgd zzgdVar = (zzgd) list;
            iZzh = 0;
            while (i11 < size) {
                iZzh += zzfn.zzh(zzgdVar.zzc(i11));
                i11++;
            }
        } else {
            iZzh = 0;
            while (i11 < size) {
                iZzh += zzfn.zzh(list.get(i11).intValue());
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

    public static void zza(int i11, List<Double> list, zzjn zzjnVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zzg(i11, list, z11);
    }

    static int zzh(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzfn.zzi(i11, 0);
    }

    static int zzi(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzfn.zzg(i11, 0L);
    }

    static int zzj(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzfn.zzb(i11, true);
    }

    public static void zzb(int i11, List<?> list, zzjn zzjnVar, zzib zzibVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zzb(i11, list, zzibVar);
    }

    public static void zza(int i11, List<String> list, zzjn zzjnVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zza(i11, list);
    }

    static int zzb(List<Long> list) {
        int iZze;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgy) {
            zzgy zzgyVar = (zzgy) list;
            iZze = 0;
            while (i11 < size) {
                iZze += zzfn.zze(zzgyVar.zzb(i11));
                i11++;
            }
        } else {
            iZze = 0;
            while (i11 < size) {
                iZze += zzfn.zze(list.get(i11).longValue());
                i11++;
            }
        }
        return iZze;
    }

    public static void zza(int i11, List<?> list, zzjn zzjnVar, zzib zzibVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjnVar.zza(i11, list, zzibVar);
    }

    static int zzc(int i11, List<Long> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzc(list) + (size * zzfn.zze(i11));
    }

    static int zzd(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzfn.zze(i11));
    }

    static int zze(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzfn.zze(i11));
    }

    static int zzf(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzf(list) + (size * zzfn.zze(i11));
    }

    static int zzg(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzfn.zze(i11));
    }

    static int zza(List<Long> list) {
        int iZzd;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgy) {
            zzgy zzgyVar = (zzgy) list;
            iZzd = 0;
            while (i11 < size) {
                iZzd += zzfn.zzd(zzgyVar.zzb(i11));
                i11++;
            }
        } else {
            iZzd = 0;
            while (i11 < size) {
                iZzd += zzfn.zzd(list.get(i11).longValue());
                i11++;
            }
        }
        return iZzd;
    }

    public static zzit<?, ?> zzc() {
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
        return zzb(list) + (size * zzfn.zze(i11));
    }

    static int zza(int i11, List<Long> list, boolean z11) {
        if (list.size() == 0) {
            return 0;
        }
        return zza(list) + (list.size() * zzfn.zze(i11));
    }

    static int zzb(int i11, List<zzew> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = size * zzfn.zze(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZze += zzfn.zzb(list.get(i12));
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
        int iZze = zzfn.zze(i11) * size;
        if (list instanceof zzgv) {
            zzgv zzgvVar = (zzgv) list;
            while (i12 < size) {
                Object objZzb = zzgvVar.zzb(i12);
                if (objZzb instanceof zzew) {
                    iZzb2 = zzfn.zzb((zzew) objZzb);
                } else {
                    iZzb2 = zzfn.zzb((String) objZzb);
                }
                iZze += iZzb2;
                i12++;
            }
        } else {
            while (i12 < size) {
                Object obj = list.get(i12);
                if (obj instanceof zzew) {
                    iZzb = zzfn.zzb((zzew) obj);
                } else {
                    iZzb = zzfn.zzb((String) obj);
                }
                iZze += iZzb;
                i12++;
            }
        }
        return iZze;
    }

    static int zzb(int i11, List<zzhk> list, zzib zzibVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i12 = 0; i12 < size; i12++) {
            iZzc += zzfn.zzc(i11, list.get(i12), zzibVar);
        }
        return iZzc;
    }

    public static zzit<?, ?> zzb() {
        return zzc;
    }

    static int zza(int i11, Object obj, zzib zzibVar) {
        if (obj instanceof zzgt) {
            return zzfn.zza(i11, (zzgt) obj);
        }
        return zzfn.zzb(i11, (zzhk) obj, zzibVar);
    }

    static int zza(int i11, List<?> list, zzib zzibVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = zzfn.zze(i11) * size;
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            if (obj instanceof zzgt) {
                iZza = zzfn.zza((zzgt) obj);
            } else {
                iZza = zzfn.zza((zzhk) obj, zzibVar);
            }
            iZze += iZza;
        }
        return iZze;
    }

    public static zzit<?, ?> zza() {
        return zzb;
    }

    private static zzit<?, ?> zza(boolean z11) {
        try {
            Class<?> clsZze = zze();
            if (clsZze == null) {
                return null;
            }
            return (zzit) clsZze.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z11));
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

    static <T> void zza(zzhh zzhhVar, T t11, T t12, long j11) {
        zziz.zza(t11, j11, zzhhVar.zza(zziz.zzf(t11, j11), zziz.zzf(t12, j11)));
    }

    static <T, FT extends zzfu<FT>> void zza(zzfr<FT> zzfrVar, T t11, T t12) {
        zzfs<T> zzfsVarZza = zzfrVar.zza(t12);
        if (zzfsVarZza.zza.isEmpty()) {
            return;
        }
        zzfrVar.zzb(t11).zza((zzfs) zzfsVarZza);
    }

    static <T, UT, UB> void zza(zzit<UT, UB> zzitVar, T t11, T t12) {
        zzitVar.zza(t11, zzitVar.zzb(zzitVar.zza(t11), zzitVar.zza(t12)));
    }
}
