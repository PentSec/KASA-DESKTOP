package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzjf {
    private final zzje zza;

    private zzjf(zzje zzjeVar) {
        zzkf.zzf(zzjeVar, "output");
        this.zza = zzjeVar;
        zzjeVar.zza = this;
    }

    public static zzjf zza(zzje zzjeVar) {
        zzjf zzjfVar = zzjeVar.zza;
        return zzjfVar != null ? zzjfVar : new zzjf(zzjeVar);
    }

    public final void zzA(int i11, int i12) throws IOException {
        this.zza.zzp(i11, (i12 >> 31) ^ (i12 + i12));
    }

    public final void zzB(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                zzje zzjeVar = this.zza;
                int iIntValue = list.get(i12).intValue();
                zzjeVar.zzp(i11, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i12++;
            }
            return;
        }
        this.zza.zzo(i11, 2);
        int iZzA = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            int iIntValue2 = list.get(i13).intValue();
            iZzA += zzje.zzA((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        this.zza.zzq(iZzA);
        while (i12 < list.size()) {
            zzje zzjeVar2 = this.zza;
            int iIntValue3 = list.get(i12).intValue();
            zzjeVar2.zzq((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i12++;
        }
    }

    public final void zzC(int i11, long j11) throws IOException {
        this.zza.zzr(i11, (j11 >> 63) ^ (j11 + j11));
    }

    public final void zzD(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                zzje zzjeVar = this.zza;
                long jLongValue = list.get(i12).longValue();
                zzjeVar.zzr(i11, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i12++;
            }
            return;
        }
        this.zza.zzo(i11, 2);
        int iZzB = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            long jLongValue2 = list.get(i13).longValue();
            iZzB += zzje.zzB((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        this.zza.zzq(iZzB);
        while (i12 < list.size()) {
            zzje zzjeVar2 = this.zza;
            long jLongValue3 = list.get(i12).longValue();
            zzjeVar2.zzs((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i12++;
        }
    }

    @Deprecated
    public final void zzE(int i11) throws IOException {
        this.zza.zzo(i11, 3);
    }

    public final void zzF(int i11, String str) throws IOException {
        this.zza.zzm(i11, str);
    }

    public final void zzG(int i11, List<String> list) throws IOException {
        int i12 = 0;
        if (!(list instanceof zzkm)) {
            while (i12 < list.size()) {
                this.zza.zzm(i11, list.get(i12));
                i12++;
            }
            return;
        }
        zzkm zzkmVar = (zzkm) list;
        while (i12 < list.size()) {
            Object objZzf = zzkmVar.zzf(i12);
            if (objZzf instanceof String) {
                this.zza.zzm(i11, (String) objZzf);
            } else {
                this.zza.zze(i11, (zzix) objZzf);
            }
            i12++;
        }
    }

    public final void zzH(int i11, int i12) throws IOException {
        this.zza.zzp(i11, i12);
    }

    public final void zzI(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzp(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zza.zzo(i11, 2);
        int iZzA = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzA += zzje.zzA(list.get(i13).intValue());
        }
        this.zza.zzq(iZzA);
        while (i12 < list.size()) {
            this.zza.zzq(list.get(i12).intValue());
            i12++;
        }
    }

    public final void zzJ(int i11, long j11) throws IOException {
        this.zza.zzr(i11, j11);
    }

    public final void zzK(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzr(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zza.zzo(i11, 2);
        int iZzB = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzB += zzje.zzB(list.get(i13).longValue());
        }
        this.zza.zzq(iZzB);
        while (i12 < list.size()) {
            this.zza.zzs(list.get(i12).longValue());
            i12++;
        }
    }

    public final void zzb(int i11, boolean z11) throws IOException {
        this.zza.zzd(i11, z11);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void zzc(int i11, List<Boolean> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzd(i11, list.get(i12).booleanValue());
                i12++;
            }
            return;
        }
        this.zza.zzo(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            list.get(i14).booleanValue();
            i13++;
        }
        this.zza.zzq(i13);
        while (i12 < list.size()) {
            this.zza.zzb(list.get(i12).booleanValue() ? (byte) 1 : (byte) 0);
            i12++;
        }
    }

    public final void zzd(int i11, zzix zzixVar) throws IOException {
        this.zza.zze(i11, zzixVar);
    }

    public final void zze(int i11, List<zzix> list) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.zza.zze(i11, list.get(i12));
        }
    }

    public final void zzf(int i11, double d11) throws IOException {
        this.zza.zzh(i11, Double.doubleToRawLongBits(d11));
    }

    public final void zzg(int i11, List<Double> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzh(i11, Double.doubleToRawLongBits(list.get(i12).doubleValue()));
                i12++;
            }
            return;
        }
        this.zza.zzo(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            list.get(i14).doubleValue();
            i13 += 8;
        }
        this.zza.zzq(i13);
        while (i12 < list.size()) {
            this.zza.zzi(Double.doubleToRawLongBits(list.get(i12).doubleValue()));
            i12++;
        }
    }

    @Deprecated
    public final void zzh(int i11) throws IOException {
        this.zza.zzo(i11, 4);
    }

    public final void zzi(int i11, int i12) throws IOException {
        this.zza.zzj(i11, i12);
    }

    public final void zzj(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzj(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zza.zzo(i11, 2);
        int iZzv = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzv += zzje.zzv(list.get(i13).intValue());
        }
        this.zza.zzq(iZzv);
        while (i12 < list.size()) {
            this.zza.zzk(list.get(i12).intValue());
            i12++;
        }
    }

    public final void zzk(int i11, int i12) throws IOException {
        this.zza.zzf(i11, i12);
    }

    public final void zzl(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzf(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zza.zzo(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            list.get(i14).intValue();
            i13 += 4;
        }
        this.zza.zzq(i13);
        while (i12 < list.size()) {
            this.zza.zzg(list.get(i12).intValue());
            i12++;
        }
    }

    public final void zzm(int i11, long j11) throws IOException {
        this.zza.zzh(i11, j11);
    }

    public final void zzn(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzh(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zza.zzo(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            list.get(i14).longValue();
            i13 += 8;
        }
        this.zza.zzq(i13);
        while (i12 < list.size()) {
            this.zza.zzi(list.get(i12).longValue());
            i12++;
        }
    }

    public final void zzo(int i11, float f11) throws IOException {
        this.zza.zzf(i11, Float.floatToRawIntBits(f11));
    }

    public final void zzp(int i11, List<Float> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzf(i11, Float.floatToRawIntBits(list.get(i12).floatValue()));
                i12++;
            }
            return;
        }
        this.zza.zzo(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            list.get(i14).floatValue();
            i13 += 4;
        }
        this.zza.zzq(i13);
        while (i12 < list.size()) {
            this.zza.zzg(Float.floatToRawIntBits(list.get(i12).floatValue()));
            i12++;
        }
    }

    public final void zzq(int i11, Object obj, zzln zzlnVar) throws IOException {
        zzje zzjeVar = this.zza;
        zzjeVar.zzo(i11, 3);
        zzlnVar.zzm((zzlc) obj, zzjeVar.zza);
        zzjeVar.zzo(i11, 4);
    }

    public final void zzr(int i11, int i12) throws IOException {
        this.zza.zzj(i11, i12);
    }

    public final void zzs(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzj(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zza.zzo(i11, 2);
        int iZzv = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzv += zzje.zzv(list.get(i13).intValue());
        }
        this.zza.zzq(iZzv);
        while (i12 < list.size()) {
            this.zza.zzk(list.get(i12).intValue());
            i12++;
        }
    }

    public final void zzt(int i11, long j11) throws IOException {
        this.zza.zzr(i11, j11);
    }

    public final void zzu(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzr(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zza.zzo(i11, 2);
        int iZzB = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzB += zzje.zzB(list.get(i13).longValue());
        }
        this.zza.zzq(iZzB);
        while (i12 < list.size()) {
            this.zza.zzs(list.get(i12).longValue());
            i12++;
        }
    }

    public final void zzv(int i11, Object obj, zzln zzlnVar) throws IOException {
        zzlc zzlcVar = (zzlc) obj;
        zzjc zzjcVar = (zzjc) this.zza;
        zzjcVar.zzq((i11 << 3) | 2);
        zzih zzihVar = (zzih) zzlcVar;
        int iZzbo = zzihVar.zzbo();
        if (iZzbo == -1) {
            iZzbo = zzlnVar.zza(zzihVar);
            zzihVar.zzbr(iZzbo);
        }
        zzjcVar.zzq(iZzbo);
        zzlnVar.zzm(zzlcVar, zzjcVar.zza);
    }

    public final void zzw(int i11, int i12) throws IOException {
        this.zza.zzf(i11, i12);
    }

    public final void zzx(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzf(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zza.zzo(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            list.get(i14).intValue();
            i13 += 4;
        }
        this.zza.zzq(i13);
        while (i12 < list.size()) {
            this.zza.zzg(list.get(i12).intValue());
            i12++;
        }
    }

    public final void zzy(int i11, long j11) throws IOException {
        this.zza.zzh(i11, j11);
    }

    public final void zzz(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzh(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zza.zzo(i11, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            list.get(i14).longValue();
            i13 += 8;
        }
        this.zza.zzq(i13);
        while (i12 < list.size()) {
            this.zza.zzi(list.get(i12).longValue());
            i12++;
        }
    }
}
