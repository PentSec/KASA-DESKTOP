package com.google.android.gms.internal.mlkit_vision_common;

import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzc' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzeg {
    public static final zzeg zza;
    private static final zzeg zzaa;
    private static final zzeg zzab;
    private static final zzeg zzac;
    private static final zzeg zzad;
    private static final zzeg zzae;
    private static final zzeg zzaf;
    private static final zzeg zzag;
    private static final zzeg zzah;
    private static final zzeg zzai;
    private static final zzeg zzaj;
    private static final zzeg zzak;
    private static final zzeg zzal;
    private static final zzeg zzam;
    private static final zzeg zzan;
    private static final zzeg zzao;
    private static final zzeg zzap;
    private static final zzeg zzaq;
    private static final zzeg zzar;
    private static final zzeg zzas;
    private static final zzeg zzat;
    private static final zzeg zzau;
    private static final zzeg zzav;
    private static final zzeg zzaw;
    private static final zzeg zzax;
    private static final zzeg zzay;
    public static final zzeg zzb;
    private static final zzeg[] zzbe;
    private static final Type[] zzbf;
    private static final /* synthetic */ zzeg[] zzbg;
    private static final zzeg zzc;
    private static final zzeg zzd;
    private static final zzeg zze;
    private static final zzeg zzf;
    private static final zzeg zzg;
    private static final zzeg zzh;
    private static final zzeg zzi;
    private static final zzeg zzj;
    private static final zzeg zzk;
    private static final zzeg zzl;
    private static final zzeg zzm;
    private static final zzeg zzn;
    private static final zzeg zzo;
    private static final zzeg zzp;
    private static final zzeg zzq;
    private static final zzeg zzr;
    private static final zzeg zzs;
    private static final zzeg zzt;
    private static final zzeg zzu;
    private static final zzeg zzv;
    private static final zzeg zzw;
    private static final zzeg zzx;
    private static final zzeg zzy;
    private static final zzeg zzz;
    private final zzex zzaz;
    private final int zzba;
    private final zzei zzbb;
    private final Class<?> zzbc;
    private final boolean zzbd;

    static {
        zzei zzeiVar = zzei.SCALAR;
        zzex zzexVar = zzex.zze;
        zzeg zzegVar = new zzeg("DOUBLE", 0, 0, zzeiVar, zzexVar);
        zzc = zzegVar;
        zzex zzexVar2 = zzex.zzd;
        zzeg zzegVar2 = new zzeg("FLOAT", 1, 1, zzeiVar, zzexVar2);
        zzd = zzegVar2;
        zzex zzexVar3 = zzex.zzc;
        zzeg zzegVar3 = new zzeg("INT64", 2, 2, zzeiVar, zzexVar3);
        zze = zzegVar3;
        zzeg zzegVar4 = new zzeg("UINT64", 3, 3, zzeiVar, zzexVar3);
        zzf = zzegVar4;
        zzex zzexVar4 = zzex.zzb;
        zzeg zzegVar5 = new zzeg("INT32", 4, 4, zzeiVar, zzexVar4);
        zzg = zzegVar5;
        zzeg zzegVar6 = new zzeg("FIXED64", 5, 5, zzeiVar, zzexVar3);
        zzh = zzegVar6;
        zzeg zzegVar7 = new zzeg("FIXED32", 6, 6, zzeiVar, zzexVar4);
        zzi = zzegVar7;
        zzex zzexVar5 = zzex.zzf;
        zzeg zzegVar8 = new zzeg("BOOL", 7, 7, zzeiVar, zzexVar5);
        zzj = zzegVar8;
        zzex zzexVar6 = zzex.zzg;
        zzeg zzegVar9 = new zzeg("STRING", 8, 8, zzeiVar, zzexVar6);
        zzk = zzegVar9;
        zzex zzexVar7 = zzex.zzj;
        zzeg zzegVar10 = new zzeg("MESSAGE", 9, 9, zzeiVar, zzexVar7);
        zzl = zzegVar10;
        zzex zzexVar8 = zzex.zzh;
        zzeg zzegVar11 = new zzeg("BYTES", 10, 10, zzeiVar, zzexVar8);
        zzm = zzegVar11;
        zzeg zzegVar12 = new zzeg("UINT32", 11, 11, zzeiVar, zzexVar4);
        zzn = zzegVar12;
        zzex zzexVar9 = zzex.zzi;
        zzeg zzegVar13 = new zzeg("ENUM", 12, 12, zzeiVar, zzexVar9);
        zzo = zzegVar13;
        zzeg zzegVar14 = new zzeg("SFIXED32", 13, 13, zzeiVar, zzexVar4);
        zzp = zzegVar14;
        zzeg zzegVar15 = new zzeg("SFIXED64", 14, 14, zzeiVar, zzexVar3);
        zzq = zzegVar15;
        zzeg zzegVar16 = new zzeg("SINT32", 15, 15, zzeiVar, zzexVar4);
        zzr = zzegVar16;
        zzeg zzegVar17 = new zzeg("SINT64", 16, 16, zzeiVar, zzexVar3);
        zzs = zzegVar17;
        zzeg zzegVar18 = new zzeg("GROUP", 17, 17, zzeiVar, zzexVar7);
        zzt = zzegVar18;
        zzei zzeiVar2 = zzei.VECTOR;
        zzeg zzegVar19 = new zzeg("DOUBLE_LIST", 18, 18, zzeiVar2, zzexVar);
        zzu = zzegVar19;
        zzeg zzegVar20 = new zzeg("FLOAT_LIST", 19, 19, zzeiVar2, zzexVar2);
        zzv = zzegVar20;
        zzeg zzegVar21 = new zzeg("INT64_LIST", 20, 20, zzeiVar2, zzexVar3);
        zzw = zzegVar21;
        zzeg zzegVar22 = new zzeg("UINT64_LIST", 21, 21, zzeiVar2, zzexVar3);
        zzx = zzegVar22;
        zzeg zzegVar23 = new zzeg("INT32_LIST", 22, 22, zzeiVar2, zzexVar4);
        zzy = zzegVar23;
        zzeg zzegVar24 = new zzeg("FIXED64_LIST", 23, 23, zzeiVar2, zzexVar3);
        zzz = zzegVar24;
        zzeg zzegVar25 = new zzeg("FIXED32_LIST", 24, 24, zzeiVar2, zzexVar4);
        zzaa = zzegVar25;
        zzeg zzegVar26 = new zzeg("BOOL_LIST", 25, 25, zzeiVar2, zzexVar5);
        zzab = zzegVar26;
        zzeg zzegVar27 = new zzeg("STRING_LIST", 26, 26, zzeiVar2, zzexVar6);
        zzac = zzegVar27;
        zzeg zzegVar28 = new zzeg("MESSAGE_LIST", 27, 27, zzeiVar2, zzexVar7);
        zzad = zzegVar28;
        zzeg zzegVar29 = new zzeg("BYTES_LIST", 28, 28, zzeiVar2, zzexVar8);
        zzae = zzegVar29;
        zzeg zzegVar30 = new zzeg("UINT32_LIST", 29, 29, zzeiVar2, zzexVar4);
        zzaf = zzegVar30;
        zzeg zzegVar31 = new zzeg("ENUM_LIST", 30, 30, zzeiVar2, zzexVar9);
        zzag = zzegVar31;
        zzeg zzegVar32 = new zzeg("SFIXED32_LIST", 31, 31, zzeiVar2, zzexVar4);
        zzah = zzegVar32;
        zzeg zzegVar33 = new zzeg("SFIXED64_LIST", 32, 32, zzeiVar2, zzexVar3);
        zzai = zzegVar33;
        zzeg zzegVar34 = new zzeg("SINT32_LIST", 33, 33, zzeiVar2, zzexVar4);
        zzaj = zzegVar34;
        zzeg zzegVar35 = new zzeg("SINT64_LIST", 34, 34, zzeiVar2, zzexVar3);
        zzak = zzegVar35;
        zzei zzeiVar3 = zzei.PACKED_VECTOR;
        zzeg zzegVar36 = new zzeg("DOUBLE_LIST_PACKED", 35, 35, zzeiVar3, zzexVar);
        zza = zzegVar36;
        zzeg zzegVar37 = new zzeg("FLOAT_LIST_PACKED", 36, 36, zzeiVar3, zzexVar2);
        zzal = zzegVar37;
        zzeg zzegVar38 = new zzeg("INT64_LIST_PACKED", 37, 37, zzeiVar3, zzexVar3);
        zzam = zzegVar38;
        zzeg zzegVar39 = new zzeg("UINT64_LIST_PACKED", 38, 38, zzeiVar3, zzexVar3);
        zzan = zzegVar39;
        zzeg zzegVar40 = new zzeg("INT32_LIST_PACKED", 39, 39, zzeiVar3, zzexVar4);
        zzao = zzegVar40;
        zzeg zzegVar41 = new zzeg("FIXED64_LIST_PACKED", 40, 40, zzeiVar3, zzexVar3);
        zzap = zzegVar41;
        zzeg zzegVar42 = new zzeg("FIXED32_LIST_PACKED", 41, 41, zzeiVar3, zzexVar4);
        zzaq = zzegVar42;
        zzeg zzegVar43 = new zzeg("BOOL_LIST_PACKED", 42, 42, zzeiVar3, zzexVar5);
        zzar = zzegVar43;
        zzeg zzegVar44 = new zzeg("UINT32_LIST_PACKED", 43, 43, zzeiVar3, zzexVar4);
        zzas = zzegVar44;
        zzeg zzegVar45 = new zzeg("ENUM_LIST_PACKED", 44, 44, zzeiVar3, zzexVar9);
        zzat = zzegVar45;
        zzeg zzegVar46 = new zzeg("SFIXED32_LIST_PACKED", 45, 45, zzeiVar3, zzexVar4);
        zzau = zzegVar46;
        zzeg zzegVar47 = new zzeg("SFIXED64_LIST_PACKED", 46, 46, zzeiVar3, zzexVar3);
        zzav = zzegVar47;
        zzeg zzegVar48 = new zzeg("SINT32_LIST_PACKED", 47, 47, zzeiVar3, zzexVar4);
        zzaw = zzegVar48;
        zzeg zzegVar49 = new zzeg("SINT64_LIST_PACKED", 48, 48, zzeiVar3, zzexVar3);
        zzb = zzegVar49;
        zzeg zzegVar50 = new zzeg("GROUP_LIST", 49, 49, zzeiVar2, zzexVar7);
        zzax = zzegVar50;
        zzeg zzegVar51 = new zzeg("MAP", 50, 50, zzei.MAP, zzex.zza);
        zzay = zzegVar51;
        zzbg = new zzeg[]{zzegVar, zzegVar2, zzegVar3, zzegVar4, zzegVar5, zzegVar6, zzegVar7, zzegVar8, zzegVar9, zzegVar10, zzegVar11, zzegVar12, zzegVar13, zzegVar14, zzegVar15, zzegVar16, zzegVar17, zzegVar18, zzegVar19, zzegVar20, zzegVar21, zzegVar22, zzegVar23, zzegVar24, zzegVar25, zzegVar26, zzegVar27, zzegVar28, zzegVar29, zzegVar30, zzegVar31, zzegVar32, zzegVar33, zzegVar34, zzegVar35, zzegVar36, zzegVar37, zzegVar38, zzegVar39, zzegVar40, zzegVar41, zzegVar42, zzegVar43, zzegVar44, zzegVar45, zzegVar46, zzegVar47, zzegVar48, zzegVar49, zzegVar50, zzegVar51};
        zzbf = new Type[0];
        zzeg[] zzegVarArrValues = values();
        zzbe = new zzeg[zzegVarArrValues.length];
        for (zzeg zzegVar52 : zzegVarArrValues) {
            zzbe[zzegVar52.zzba] = zzegVar52;
        }
    }

    private zzeg(String str, int i11, int i12, zzei zzeiVar, zzex zzexVar) {
        int i13;
        this.zzba = i12;
        this.zzbb = zzeiVar;
        this.zzaz = zzexVar;
        int i14 = zzej.zza[zzeiVar.ordinal()];
        if (i14 == 1 || i14 == 2) {
            this.zzbc = zzexVar.zza();
        } else {
            this.zzbc = null;
        }
        this.zzbd = (zzeiVar != zzei.SCALAR || (i13 = zzej.zzb[zzexVar.ordinal()]) == 1 || i13 == 2 || i13 == 3) ? false : true;
    }

    public static zzeg[] values() {
        return (zzeg[]) zzbg.clone();
    }

    public final int zza() {
        return this.zzba;
    }
}
