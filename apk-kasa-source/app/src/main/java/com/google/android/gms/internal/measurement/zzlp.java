package com.google.android.gms.internal.measurement;

import com.google.protobuf.GeneratedMessage;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzlp {
    private static final Class<?> zza;
    private static final zzmb<?, ?> zzb;
    private static final zzmb<?, ?> zzc;
    private static final zzmb<?, ?> zzd;

    static {
        Class<GeneratedMessage> cls;
        try {
            cls = GeneratedMessage.class;
            int i11 = GeneratedMessage.f8750a;
        } catch (Throwable unused) {
            cls = null;
        }
        zza = cls;
        zzb = zzab(false);
        zzc = zzab(true);
        zzd = new zzmd();
    }

    public static zzmb<?, ?> zzA() {
        return zzc;
    }

    public static zzmb<?, ?> zzB() {
        return zzd;
    }

    static <UT, UB> UB zzC(int i11, List<Integer> list, zzkb zzkbVar, UB ub2, zzmb<UT, UB> zzmbVar) {
        if (zzkbVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                int iIntValue = list.get(i13).intValue();
                if (zzkbVar.zza(iIntValue)) {
                    if (i13 != i12) {
                        list.set(i12, Integer.valueOf(iIntValue));
                    }
                    i12++;
                } else {
                    ub2 = (UB) zzD(i11, iIntValue, ub2, zzmbVar);
                }
            }
            if (i12 != size) {
                list.subList(i12, size).clear();
                return ub2;
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!zzkbVar.zza(iIntValue2)) {
                    ub2 = (UB) zzD(i11, iIntValue2, ub2, zzmbVar);
                    it.remove();
                }
            }
        }
        return ub2;
    }

    static <UT, UB> UB zzD(int i11, int i12, UB ub2, zzmb<UT, UB> zzmbVar) {
        if (ub2 == null) {
            ub2 = zzmbVar.zze();
        }
        zzmbVar.zzf(ub2, i11, i12);
        return ub2;
    }

    static <T, FT extends zzjn<FT>> void zzE(zzjk<FT> zzjkVar, T t11, T t12) {
        zzjkVar.zza(t12);
        throw null;
    }

    static <T, UT, UB> void zzF(zzmb<UT, UB> zzmbVar, T t11, T t12) {
        zzmbVar.zzh(t11, zzmbVar.zzd(zzmbVar.zzc(t11), zzmbVar.zzc(t12)));
    }

    public static void zzG(Class<?> cls) {
        Class<?> cls2;
        if (!zzjx.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean zzH(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <T> void zzI(zzkx zzkxVar, T t11, T t12, long j11) {
        zzml.zzs(t11, j11, zzkx.zzb(zzml.zzf(t11, j11), zzml.zzf(t12, j11)));
    }

    public static void zzJ(int i11, List<Boolean> list, zzjf zzjfVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzc(i11, list, z11);
    }

    public static void zzK(int i11, List<zzix> list, zzjf zzjfVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zze(i11, list);
    }

    public static void zzL(int i11, List<Double> list, zzjf zzjfVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzg(i11, list, z11);
    }

    public static void zzM(int i11, List<Integer> list, zzjf zzjfVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzj(i11, list, z11);
    }

    public static void zzN(int i11, List<Integer> list, zzjf zzjfVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzl(i11, list, z11);
    }

    public static void zzO(int i11, List<Long> list, zzjf zzjfVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzn(i11, list, z11);
    }

    public static void zzP(int i11, List<Float> list, zzjf zzjfVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzp(i11, list, z11);
    }

    public static void zzQ(int i11, List<?> list, zzjf zzjfVar, zzln zzlnVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i12 = 0; i12 < list.size(); i12++) {
            zzjfVar.zzq(i11, list.get(i12), zzlnVar);
        }
    }

    public static void zzR(int i11, List<Integer> list, zzjf zzjfVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzs(i11, list, z11);
    }

    public static void zzS(int i11, List<Long> list, zzjf zzjfVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzu(i11, list, z11);
    }

    public static void zzT(int i11, List<?> list, zzjf zzjfVar, zzln zzlnVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i12 = 0; i12 < list.size(); i12++) {
            zzjfVar.zzv(i11, list.get(i12), zzlnVar);
        }
    }

    public static void zzU(int i11, List<Integer> list, zzjf zzjfVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzx(i11, list, z11);
    }

    public static void zzV(int i11, List<Long> list, zzjf zzjfVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzz(i11, list, z11);
    }

    public static void zzW(int i11, List<Integer> list, zzjf zzjfVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzB(i11, list, z11);
    }

    public static void zzX(int i11, List<Long> list, zzjf zzjfVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzD(i11, list, z11);
    }

    public static void zzY(int i11, List<String> list, zzjf zzjfVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzG(i11, list);
    }

    public static void zzZ(int i11, List<Integer> list, zzjf zzjfVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzI(i11, list, z11);
    }

    static int zza(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzje.zzA(i11 << 3) + 1);
    }

    public static void zzaa(int i11, List<Long> list, zzjf zzjfVar, boolean z11) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzjfVar.zzK(i11, list, z11);
    }

    private static zzmb<?, ?> zzab(boolean z11) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (zzmb) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z11));
        } catch (Throwable unused2) {
            return null;
        }
    }

    static int zzb(List<?> list) {
        return list.size();
    }

    static int zzc(int i11, List<zzix> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzz = size * zzje.zzz(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZzz += zzje.zzt(list.get(i12));
        }
        return iZzz;
    }

    static int zzd(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzje.zzz(i11));
    }

    static int zze(List<Integer> list) {
        int iZzv;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjy) {
            zzjy zzjyVar = (zzjy) list;
            iZzv = 0;
            while (i11 < size) {
                iZzv += zzje.zzv(zzjyVar.zze(i11));
                i11++;
            }
        } else {
            iZzv = 0;
            while (i11 < size) {
                iZzv += zzje.zzv(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzv;
    }

    static int zzf(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzje.zzA(i11 << 3) + 4);
    }

    static int zzg(List<?> list) {
        return list.size() * 4;
    }

    static int zzh(int i11, List<?> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzje.zzA(i11 << 3) + 8);
    }

    static int zzi(List<?> list) {
        return list.size() * 8;
    }

    static int zzj(int i11, List<zzlc> list, zzln zzlnVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzu = 0;
        for (int i12 = 0; i12 < size; i12++) {
            iZzu += zzje.zzu(i11, list.get(i12), zzlnVar);
        }
        return iZzu;
    }

    static int zzk(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzl(list) + (size * zzje.zzz(i11));
    }

    static int zzl(List<Integer> list) {
        int iZzv;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjy) {
            zzjy zzjyVar = (zzjy) list;
            iZzv = 0;
            while (i11 < size) {
                iZzv += zzje.zzv(zzjyVar.zze(i11));
                i11++;
            }
        } else {
            iZzv = 0;
            while (i11 < size) {
                iZzv += zzje.zzv(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzv;
    }

    static int zzm(int i11, List<Long> list, boolean z11) {
        if (list.size() == 0) {
            return 0;
        }
        return zzn(list) + (list.size() * zzje.zzz(i11));
    }

    static int zzn(List<Long> list) {
        int iZzB;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkr) {
            zzkr zzkrVar = (zzkr) list;
            iZzB = 0;
            while (i11 < size) {
                iZzB += zzje.zzB(zzkrVar.zza(i11));
                i11++;
            }
        } else {
            iZzB = 0;
            while (i11 < size) {
                iZzB += zzje.zzB(list.get(i11).longValue());
                i11++;
            }
        }
        return iZzB;
    }

    static int zzo(int i11, Object obj, zzln zzlnVar) {
        if (!(obj instanceof zzkk)) {
            return zzje.zzA(i11 << 3) + zzje.zzx((zzlc) obj, zzlnVar);
        }
        int iZzA = zzje.zzA(i11 << 3);
        int iZza = ((zzkk) obj).zza();
        return iZzA + zzje.zzA(iZza) + iZza;
    }

    static int zzp(int i11, List<?> list, zzln zzlnVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzz = zzje.zzz(i11) * size;
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = list.get(i12);
            iZzz += obj instanceof zzkk ? zzje.zzw((zzkk) obj) : zzje.zzx((zzlc) obj, zzlnVar);
        }
        return iZzz;
    }

    static int zzq(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzr(list) + (size * zzje.zzz(i11));
    }

    static int zzr(List<Integer> list) {
        int iZzA;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjy) {
            zzjy zzjyVar = (zzjy) list;
            iZzA = 0;
            while (i11 < size) {
                int iZze = zzjyVar.zze(i11);
                iZzA += zzje.zzA((iZze >> 31) ^ (iZze + iZze));
                i11++;
            }
        } else {
            iZzA = 0;
            while (i11 < size) {
                int iIntValue = list.get(i11).intValue();
                iZzA += zzje.zzA((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i11++;
            }
        }
        return iZzA;
    }

    static int zzs(int i11, List<Long> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzt(list) + (size * zzje.zzz(i11));
    }

    static int zzt(List<Long> list) {
        int iZzB;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkr) {
            zzkr zzkrVar = (zzkr) list;
            iZzB = 0;
            while (i11 < size) {
                long jZza = zzkrVar.zza(i11);
                iZzB += zzje.zzB((jZza >> 63) ^ (jZza + jZza));
                i11++;
            }
        } else {
            iZzB = 0;
            while (i11 < size) {
                long jLongValue = list.get(i11).longValue();
                iZzB += zzje.zzB((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i11++;
            }
        }
        return iZzB;
    }

    static int zzu(int i11, List<?> list) {
        int size = list.size();
        int i12 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzz = zzje.zzz(i11) * size;
        if (list instanceof zzkm) {
            zzkm zzkmVar = (zzkm) list;
            while (i12 < size) {
                Object objZzf = zzkmVar.zzf(i12);
                iZzz += objZzf instanceof zzix ? zzje.zzt((zzix) objZzf) : zzje.zzy((String) objZzf);
                i12++;
            }
        } else {
            while (i12 < size) {
                Object obj = list.get(i12);
                iZzz += obj instanceof zzix ? zzje.zzt((zzix) obj) : zzje.zzy((String) obj);
                i12++;
            }
        }
        return iZzz;
    }

    static int zzv(int i11, List<Integer> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzw(list) + (size * zzje.zzz(i11));
    }

    static int zzw(List<Integer> list) {
        int iZzA;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzjy) {
            zzjy zzjyVar = (zzjy) list;
            iZzA = 0;
            while (i11 < size) {
                iZzA += zzje.zzA(zzjyVar.zze(i11));
                i11++;
            }
        } else {
            iZzA = 0;
            while (i11 < size) {
                iZzA += zzje.zzA(list.get(i11).intValue());
                i11++;
            }
        }
        return iZzA;
    }

    static int zzx(int i11, List<Long> list, boolean z11) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzy(list) + (size * zzje.zzz(i11));
    }

    static int zzy(List<Long> list) {
        int iZzB;
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkr) {
            zzkr zzkrVar = (zzkr) list;
            iZzB = 0;
            while (i11 < size) {
                iZzB += zzje.zzB(zzkrVar.zza(i11));
                i11++;
            }
        } else {
            iZzB = 0;
            while (i11 < size) {
                iZzB += zzje.zzB(list.get(i11).longValue());
                i11++;
            }
        }
        return iZzB;
    }

    public static zzmb<?, ?> zzz() {
        return zzb;
    }
}
