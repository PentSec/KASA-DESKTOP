package com.google.android.gms.internal.clearcut;

import com.google.protobuf.GeneratedMessage;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class zzeh {
    private static final Class<?> zzoh = zzdp();
    private static final zzex<?, ?> zzoi = zzd(false);
    private static final zzex<?, ?> zzoj = zzd(true);
    private static final zzex<?, ?> zzok = new zzez();

    static int zza(List<Long> list) {
        int iZze;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzdc) {
            zzdc zzdcVar = (zzdc) list;
            iZze = 0;
            while (i11 < size) {
                iZze += zzbn.zze(zzdcVar.getLong(i11));
                i11++;
            }
        } else {
            iZze = 0;
            while (i11 < size) {
                iZze += zzbn.zze(list.get(i11).longValue());
                i11++;
            }
        }
        return iZze;
    }

    static int zzb(List<Long> list) {
        int iZzf;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzdc) {
            zzdc zzdcVar = (zzdc) list;
            iZzf = 0;
            while (i11 < size) {
                iZzf += zzbn.zzf(zzdcVar.getLong(i11));
                i11++;
            }
        } else {
            iZzf = 0;
            while (i11 < size) {
                iZzf += zzbn.zzf(list.get(i11).longValue());
                i11++;
            }
        }
        return iZzf;
    }

    static int zzc(int i11, Object obj, zzef zzefVar) {
        return obj instanceof zzcv ? zzbn.zza(i11, (zzcv) obj) : zzbn.zzb(i11, (zzdo) obj, zzefVar);
    }

    static int zzd(int i11, List<zzbb> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzr = size * zzbn.zzr(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZzr += zzbn.zzb(list.get(i12));
        }
        return iZzr;
    }

    public static zzex<?, ?> zzdm() {
        return zzoi;
    }

    public static zzex<?, ?> zzdn() {
        return zzoj;
    }

    public static zzex<?, ?> zzdo() {
        return zzok;
    }

    private static Class<?> zzdp() {
        try {
            int i11 = GeneratedMessage.f8750a;
            return GeneratedMessage.class;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzdq() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static int zze(List<Integer> list) {
        int iZzs;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzch) {
            zzch zzchVar = (zzch) list;
            iZzs = 0;
            while (i11 < size) {
                iZzs += zzbn.zzs(zzchVar.getInt(i11));
                i11++;
            }
        } else {
            iZzs = 0;
            while (i11 < size) {
                iZzs += zzbn.zzs(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzs;
    }

    static int zzf(List<Integer> list) {
        int iZzt;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzch) {
            zzch zzchVar = (zzch) list;
            iZzt = 0;
            while (i11 < size) {
                iZzt += zzbn.zzt(zzchVar.getInt(i11));
                i11++;
            }
        } else {
            iZzt = 0;
            while (i11 < size) {
                iZzt += zzbn.zzt(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzt;
    }

    static int zzg(List<Integer> list) {
        int iZzu;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzch) {
            zzch zzchVar = (zzch) list;
            iZzu = 0;
            while (i11 < size) {
                iZzu += zzbn.zzu(zzchVar.getInt(i11));
                i11++;
            }
        } else {
            iZzu = 0;
            while (i11 < size) {
                iZzu += zzbn.zzu(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzu;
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

    public static void zzk(int i11, List<Integer> list, zzfr zzfrVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zzb(i11, list, z11);
    }

    public static void zzl(int i11, List<Integer> list, zzfr zzfrVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zzk(i11, list, z11);
    }

    public static void zzm(int i11, List<Integer> list, zzfr zzfrVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zzh(i11, list, z11);
    }

    public static void zzn(int i11, List<Boolean> list, zzfr zzfrVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zzi(i11, list, z11);
    }

    static int zzo(int i11, List<Long> list, boolean z11) {
        if (list.size() == 0) {
            return 0;
        }
        return zza(list) + (list.size() * zzbn.zzr(i11));
    }

    static int zzp(int i11, List<Long> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzb(list) + (size * zzbn.zzr(i11));
    }

    static int zzq(int i11, List<Long> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzc(list) + (size * zzbn.zzr(i11));
    }

    static int zzr(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzbn.zzr(i11));
    }

    static int zzs(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzbn.zzr(i11));
    }

    static int zzt(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzf(list) + (size * zzbn.zzr(i11));
    }

    static int zzu(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzbn.zzr(i11));
    }

    static int zzv(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzbn.zzj(i11, 0);
    }

    static int zzw(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzbn.zzg(i11, 0L);
    }

    static int zzx(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzbn.zzc(i11, true);
    }

    private static <UT, UB> UB zza(int i11, int i12, UB ub2, zzex<UT, UB> zzexVar) {
        if (ub2 == null) {
            ub2 = zzexVar.zzdz();
        }
        zzexVar.zza(ub2, i11, i12);
        return ub2;
    }

    public static void zzb(int i11, List<zzbb> list, zzfr zzfrVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zzb(i11, list);
    }

    static int zzc(int i11, List<?> list) {
        int size = list.size();
        int i12 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzr = zzbn.zzr(i11) * size;
        if (list instanceof zzcx) {
            zzcx zzcxVar = (zzcx) list;
            while (i12 < size) {
                Object raw = zzcxVar.getRaw(i12);
                iZzr += raw instanceof zzbb ? zzbn.zzb((zzbb) raw) : zzbn.zzh((String) raw);
                i12++;
            }
        } else {
            while (i12 < size) {
                Object obj = list.get(i12);
                iZzr += obj instanceof zzbb ? zzbn.zzb((zzbb) obj) : zzbn.zzh((String) obj);
                i12++;
            }
        }
        return iZzr;
    }

    static int zzd(int i11, List<zzdo> list, zzef zzefVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i12 = 0; i12 < size; i12++) {
            iZzc += zzbn.zzc(i11, list.get(i12), zzefVar);
        }
        return iZzc;
    }

    public static void zze(int i11, List<Long> list, zzfr zzfrVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zzn(i11, list, z11);
    }

    public static void zzf(int i11, List<Long> list, zzfr zzfrVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zze(i11, list, z11);
    }

    public static void zzg(int i11, List<Long> list, zzfr zzfrVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zzl(i11, list, z11);
    }

    public static void zzh(int i11, List<Integer> list, zzfr zzfrVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zza(i11, list, z11);
    }

    public static void zzi(int i11, List<Integer> list, zzfr zzfrVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zzj(i11, list, z11);
    }

    public static void zzj(int i11, List<Integer> list, zzfr zzfrVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zzm(i11, list, z11);
    }

    static <UT, UB> UB zza(int i11, List<Integer> list, zzck<?> zzckVar, UB ub2, zzex<UT, UB> zzexVar) {
        if (zzckVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                int iIntValue = list.get(i13).intValue();
                if (zzckVar.zzb(iIntValue) != null) {
                    if (i13 != i12) {
                        list.set(i12, Integer.valueOf(iIntValue));
                    }
                    i12++;
                } else {
                    ub2 = (UB) zza(i11, iIntValue, ub2, zzexVar);
                }
            }
            if (i12 != size) {
                list.subList(i12, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (zzckVar.zzb(iIntValue2) == null) {
                    ub2 = (UB) zza(i11, iIntValue2, ub2, zzexVar);
                    it.remove();
                }
            }
        }
        return ub2;
    }

    public static void zzb(int i11, List<?> list, zzfr zzfrVar, zzef zzefVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zzb(i11, list, zzefVar);
    }

    static int zzc(int i11, List<?> list, zzef zzefVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzr = zzbn.zzr(i11) * size;
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            iZzr += obj instanceof zzcv ? zzbn.zza((zzcv) obj) : zzbn.zzb((zzdo) obj, zzefVar);
        }
        return iZzr;
    }

    static int zzd(List<Integer> list) {
        int iZzx;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzch) {
            zzch zzchVar = (zzch) list;
            iZzx = 0;
            while (i11 < size) {
                iZzx += zzbn.zzx(zzchVar.getInt(i11));
                i11++;
            }
        } else {
            iZzx = 0;
            while (i11 < size) {
                iZzx += zzbn.zzx(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzx;
    }

    public static void zzf(Class<?> cls) {
        Class<?> cls2;
        if (!zzcg.class.isAssignableFrom(cls) && (cls2 = zzoh) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zza(int i11, List<String> list, zzfr zzfrVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zza(i11, list);
    }

    public static void zzb(int i11, List<Float> list, zzfr zzfrVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zzf(i11, list, z11);
    }

    static int zzc(List<Long> list) {
        int iZzg;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzdc) {
            zzdc zzdcVar = (zzdc) list;
            iZzg = 0;
            while (i11 < size) {
                iZzg += zzbn.zzg(zzdcVar.getLong(i11));
                i11++;
            }
        } else {
            iZzg = 0;
            while (i11 < size) {
                iZzg += zzbn.zzg(list.get(i11).longValue());
                i11++;
            }
        }
        return iZzg;
    }

    private static zzex<?, ?> zzd(boolean z11) {
        try {
            Class<?> clsZzdq = zzdq();
            if (clsZzdq == null) {
                return null;
            }
            return (zzex) clsZzdq.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z11));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void zza(int i11, List<?> list, zzfr zzfrVar, zzef zzefVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zza(i11, list, zzefVar);
    }

    public static void zzc(int i11, List<Long> list, zzfr zzfrVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zzc(i11, list, z11);
    }

    public static void zzd(int i11, List<Long> list, zzfr zzfrVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zzd(i11, list, z11);
    }

    public static void zza(int i11, List<Double> list, zzfr zzfrVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzfrVar.zzg(i11, list, z11);
    }

    public static boolean zzc(int i11, int i12, int i13) {
        if (i12 < 40) {
            return true;
        }
        long j11 = (((long) i12) - ((long) i11)) + 1;
        long j12 = i13;
        return j11 + 9 <= ((2 * j12) + 3) + ((j12 + 3) * 3);
    }

    static boolean zzd(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <T, FT extends zzca<FT>> void zza(zzbu<FT> zzbuVar, T t11, T t12) {
        zzby<T> zzbyVarZza = zzbuVar.zza(t12);
        if (zzbyVarZza.isEmpty()) {
            return;
        }
        zzbuVar.zzb(t11).zza(zzbyVarZza);
    }

    static <T> void zza(zzdj zzdjVar, T t11, T t12, long j11) {
        zzfd.zza(t11, j11, zzdjVar.zzb(zzfd.zzo(t11, j11), zzfd.zzo(t12, j11)));
    }

    static <T, UT, UB> void zza(zzex<UT, UB> zzexVar, T t11, T t12) {
        zzexVar.zze(t11, zzexVar.zzg(zzexVar.zzq(t11), zzexVar.zzq(t12)));
    }
}
