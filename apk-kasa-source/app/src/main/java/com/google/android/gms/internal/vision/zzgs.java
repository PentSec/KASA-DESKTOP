package com.google.android.gms.internal.vision;

import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zztz' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzgs {
    private static final zzgs zztz;
    private static final zzgs zzua;
    private static final zzgs zzub;
    private static final zzgs zzuc;
    private static final zzgs zzud;
    private static final zzgs zzue;
    private static final zzgs zzuf;
    private static final zzgs zzug;
    private static final zzgs zzuh;
    private static final zzgs zzui;
    private static final zzgs zzuj;
    private static final zzgs zzuk;
    private static final zzgs zzul;
    private static final zzgs zzum;
    private static final zzgs zzun;
    private static final zzgs zzuo;
    private static final zzgs zzup;
    private static final zzgs zzuq;
    private static final zzgs zzur;
    private static final zzgs zzus;
    private static final zzgs zzut;
    private static final zzgs zzuu;
    private static final zzgs zzuv;
    private static final zzgs zzuw;
    private static final zzgs zzux;
    private static final zzgs zzuy;
    private static final zzgs zzuz;
    private static final zzgs zzva;
    private static final zzgs zzvb;
    private static final zzgs zzvc;
    private static final zzgs zzvd;
    private static final zzgs zzve;
    private static final zzgs zzvf;
    private static final zzgs zzvg;
    private static final zzgs zzvh;
    public static final zzgs zzvi;
    private static final zzgs zzvj;
    private static final zzgs zzvk;
    private static final zzgs zzvl;
    private static final zzgs zzvm;
    private static final zzgs zzvn;
    private static final zzgs zzvo;
    private static final zzgs zzvp;
    private static final zzgs zzvq;
    private static final zzgs zzvr;
    private static final zzgs zzvs;
    private static final zzgs zzvt;
    private static final zzgs zzvu;
    public static final zzgs zzvv;
    private static final zzgs zzvw;
    private static final zzgs zzvx;
    private static final zzgs[] zzwc;
    private static final Type[] zzwd;
    private static final /* synthetic */ zzgs[] zzwe;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f7092id;
    private final zzhj zzvy;
    private final zzgu zzvz;
    private final Class<?> zzwa;
    private final boolean zzwb;

    static {
        zzgu zzguVar = zzgu.SCALAR;
        zzhj zzhjVar = zzhj.zzyb;
        zzgs zzgsVar = new zzgs("DOUBLE", 0, 0, zzguVar, zzhjVar);
        zztz = zzgsVar;
        zzhj zzhjVar2 = zzhj.zzya;
        zzgs zzgsVar2 = new zzgs("FLOAT", 1, 1, zzguVar, zzhjVar2);
        zzua = zzgsVar2;
        zzhj zzhjVar3 = zzhj.zzxz;
        zzgs zzgsVar3 = new zzgs("INT64", 2, 2, zzguVar, zzhjVar3);
        zzub = zzgsVar3;
        zzgs zzgsVar4 = new zzgs("UINT64", 3, 3, zzguVar, zzhjVar3);
        zzuc = zzgsVar4;
        zzhj zzhjVar4 = zzhj.zzxy;
        zzgs zzgsVar5 = new zzgs("INT32", 4, 4, zzguVar, zzhjVar4);
        zzud = zzgsVar5;
        zzgs zzgsVar6 = new zzgs("FIXED64", 5, 5, zzguVar, zzhjVar3);
        zzue = zzgsVar6;
        zzgs zzgsVar7 = new zzgs("FIXED32", 6, 6, zzguVar, zzhjVar4);
        zzuf = zzgsVar7;
        zzhj zzhjVar5 = zzhj.zzyc;
        zzgs zzgsVar8 = new zzgs("BOOL", 7, 7, zzguVar, zzhjVar5);
        zzug = zzgsVar8;
        zzhj zzhjVar6 = zzhj.zzyd;
        zzgs zzgsVar9 = new zzgs("STRING", 8, 8, zzguVar, zzhjVar6);
        zzuh = zzgsVar9;
        zzhj zzhjVar7 = zzhj.zzyg;
        zzgs zzgsVar10 = new zzgs("MESSAGE", 9, 9, zzguVar, zzhjVar7);
        zzui = zzgsVar10;
        zzhj zzhjVar8 = zzhj.zzye;
        zzgs zzgsVar11 = new zzgs("BYTES", 10, 10, zzguVar, zzhjVar8);
        zzuj = zzgsVar11;
        zzgs zzgsVar12 = new zzgs("UINT32", 11, 11, zzguVar, zzhjVar4);
        zzuk = zzgsVar12;
        zzhj zzhjVar9 = zzhj.zzyf;
        zzgs zzgsVar13 = new zzgs("ENUM", 12, 12, zzguVar, zzhjVar9);
        zzul = zzgsVar13;
        zzgs zzgsVar14 = new zzgs("SFIXED32", 13, 13, zzguVar, zzhjVar4);
        zzum = zzgsVar14;
        zzgs zzgsVar15 = new zzgs("SFIXED64", 14, 14, zzguVar, zzhjVar3);
        zzun = zzgsVar15;
        zzgs zzgsVar16 = new zzgs("SINT32", 15, 15, zzguVar, zzhjVar4);
        zzuo = zzgsVar16;
        zzgs zzgsVar17 = new zzgs("SINT64", 16, 16, zzguVar, zzhjVar3);
        zzup = zzgsVar17;
        zzgs zzgsVar18 = new zzgs("GROUP", 17, 17, zzguVar, zzhjVar7);
        zzuq = zzgsVar18;
        zzgu zzguVar2 = zzgu.VECTOR;
        zzgs zzgsVar19 = new zzgs("DOUBLE_LIST", 18, 18, zzguVar2, zzhjVar);
        zzur = zzgsVar19;
        zzgs zzgsVar20 = new zzgs("FLOAT_LIST", 19, 19, zzguVar2, zzhjVar2);
        zzus = zzgsVar20;
        zzgs zzgsVar21 = new zzgs("INT64_LIST", 20, 20, zzguVar2, zzhjVar3);
        zzut = zzgsVar21;
        zzgs zzgsVar22 = new zzgs("UINT64_LIST", 21, 21, zzguVar2, zzhjVar3);
        zzuu = zzgsVar22;
        zzgs zzgsVar23 = new zzgs("INT32_LIST", 22, 22, zzguVar2, zzhjVar4);
        zzuv = zzgsVar23;
        zzgs zzgsVar24 = new zzgs("FIXED64_LIST", 23, 23, zzguVar2, zzhjVar3);
        zzuw = zzgsVar24;
        zzgs zzgsVar25 = new zzgs("FIXED32_LIST", 24, 24, zzguVar2, zzhjVar4);
        zzux = zzgsVar25;
        zzgs zzgsVar26 = new zzgs("BOOL_LIST", 25, 25, zzguVar2, zzhjVar5);
        zzuy = zzgsVar26;
        zzgs zzgsVar27 = new zzgs("STRING_LIST", 26, 26, zzguVar2, zzhjVar6);
        zzuz = zzgsVar27;
        zzgs zzgsVar28 = new zzgs("MESSAGE_LIST", 27, 27, zzguVar2, zzhjVar7);
        zzva = zzgsVar28;
        zzgs zzgsVar29 = new zzgs("BYTES_LIST", 28, 28, zzguVar2, zzhjVar8);
        zzvb = zzgsVar29;
        zzgs zzgsVar30 = new zzgs("UINT32_LIST", 29, 29, zzguVar2, zzhjVar4);
        zzvc = zzgsVar30;
        zzgs zzgsVar31 = new zzgs("ENUM_LIST", 30, 30, zzguVar2, zzhjVar9);
        zzvd = zzgsVar31;
        zzgs zzgsVar32 = new zzgs("SFIXED32_LIST", 31, 31, zzguVar2, zzhjVar4);
        zzve = zzgsVar32;
        zzgs zzgsVar33 = new zzgs("SFIXED64_LIST", 32, 32, zzguVar2, zzhjVar3);
        zzvf = zzgsVar33;
        zzgs zzgsVar34 = new zzgs("SINT32_LIST", 33, 33, zzguVar2, zzhjVar4);
        zzvg = zzgsVar34;
        zzgs zzgsVar35 = new zzgs("SINT64_LIST", 34, 34, zzguVar2, zzhjVar3);
        zzvh = zzgsVar35;
        zzgu zzguVar3 = zzgu.PACKED_VECTOR;
        zzgs zzgsVar36 = new zzgs("DOUBLE_LIST_PACKED", 35, 35, zzguVar3, zzhjVar);
        zzvi = zzgsVar36;
        zzgs zzgsVar37 = new zzgs("FLOAT_LIST_PACKED", 36, 36, zzguVar3, zzhjVar2);
        zzvj = zzgsVar37;
        zzgs zzgsVar38 = new zzgs("INT64_LIST_PACKED", 37, 37, zzguVar3, zzhjVar3);
        zzvk = zzgsVar38;
        zzgs zzgsVar39 = new zzgs("UINT64_LIST_PACKED", 38, 38, zzguVar3, zzhjVar3);
        zzvl = zzgsVar39;
        zzgs zzgsVar40 = new zzgs("INT32_LIST_PACKED", 39, 39, zzguVar3, zzhjVar4);
        zzvm = zzgsVar40;
        zzgs zzgsVar41 = new zzgs("FIXED64_LIST_PACKED", 40, 40, zzguVar3, zzhjVar3);
        zzvn = zzgsVar41;
        zzgs zzgsVar42 = new zzgs("FIXED32_LIST_PACKED", 41, 41, zzguVar3, zzhjVar4);
        zzvo = zzgsVar42;
        zzgs zzgsVar43 = new zzgs("BOOL_LIST_PACKED", 42, 42, zzguVar3, zzhjVar5);
        zzvp = zzgsVar43;
        zzgs zzgsVar44 = new zzgs("UINT32_LIST_PACKED", 43, 43, zzguVar3, zzhjVar4);
        zzvq = zzgsVar44;
        zzgs zzgsVar45 = new zzgs("ENUM_LIST_PACKED", 44, 44, zzguVar3, zzhjVar9);
        zzvr = zzgsVar45;
        zzgs zzgsVar46 = new zzgs("SFIXED32_LIST_PACKED", 45, 45, zzguVar3, zzhjVar4);
        zzvs = zzgsVar46;
        zzgs zzgsVar47 = new zzgs("SFIXED64_LIST_PACKED", 46, 46, zzguVar3, zzhjVar3);
        zzvt = zzgsVar47;
        zzgs zzgsVar48 = new zzgs("SINT32_LIST_PACKED", 47, 47, zzguVar3, zzhjVar4);
        zzvu = zzgsVar48;
        zzgs zzgsVar49 = new zzgs("SINT64_LIST_PACKED", 48, 48, zzguVar3, zzhjVar3);
        zzvv = zzgsVar49;
        zzgs zzgsVar50 = new zzgs("GROUP_LIST", 49, 49, zzguVar2, zzhjVar7);
        zzvw = zzgsVar50;
        zzgs zzgsVar51 = new zzgs("MAP", 50, 50, zzgu.MAP, zzhj.zzxx);
        zzvx = zzgsVar51;
        zzwe = new zzgs[]{zzgsVar, zzgsVar2, zzgsVar3, zzgsVar4, zzgsVar5, zzgsVar6, zzgsVar7, zzgsVar8, zzgsVar9, zzgsVar10, zzgsVar11, zzgsVar12, zzgsVar13, zzgsVar14, zzgsVar15, zzgsVar16, zzgsVar17, zzgsVar18, zzgsVar19, zzgsVar20, zzgsVar21, zzgsVar22, zzgsVar23, zzgsVar24, zzgsVar25, zzgsVar26, zzgsVar27, zzgsVar28, zzgsVar29, zzgsVar30, zzgsVar31, zzgsVar32, zzgsVar33, zzgsVar34, zzgsVar35, zzgsVar36, zzgsVar37, zzgsVar38, zzgsVar39, zzgsVar40, zzgsVar41, zzgsVar42, zzgsVar43, zzgsVar44, zzgsVar45, zzgsVar46, zzgsVar47, zzgsVar48, zzgsVar49, zzgsVar50, zzgsVar51};
        zzwd = new Type[0];
        zzgs[] zzgsVarArrValues = values();
        zzwc = new zzgs[zzgsVarArrValues.length];
        for (zzgs zzgsVar52 : zzgsVarArrValues) {
            zzwc[zzgsVar52.f7092id] = zzgsVar52;
        }
    }

    private zzgs(String str, int i11, int i12, zzgu zzguVar, zzhj zzhjVar) {
        int i13;
        this.f7092id = i12;
        this.zzvz = zzguVar;
        this.zzvy = zzhjVar;
        int i14 = zzgr.zztx[zzguVar.ordinal()];
        if (i14 == 1 || i14 == 2) {
            this.zzwa = zzhjVar.zzgw();
        } else {
            this.zzwa = null;
        }
        this.zzwb = (zzguVar != zzgu.SCALAR || (i13 = zzgr.zzty[zzhjVar.ordinal()]) == 1 || i13 == 2 || i13 == 3) ? false : true;
    }

    public static zzgs[] values() {
        return (zzgs[]) zzwe.clone();
    }

    public final int id() {
        return this.f7092id;
    }
}
