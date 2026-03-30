package com.google.android.gms.internal.vision;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzacd' uses external variables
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
public class zzkf {
    public static final zzkf zzacb;
    public static final zzkf zzacc;
    public static final zzkf zzacd;
    public static final zzkf zzace;
    public static final zzkf zzacf;
    public static final zzkf zzacg;
    public static final zzkf zzach;
    public static final zzkf zzaci;
    public static final zzkf zzacj;
    public static final zzkf zzack;
    public static final zzkf zzacl;
    public static final zzkf zzacm;
    public static final zzkf zzacn;
    public static final zzkf zzaco;
    public static final zzkf zzacp;
    public static final zzkf zzacq;
    public static final zzkf zzacr;
    public static final zzkf zzacs;
    private static final /* synthetic */ zzkf[] zzacv;
    private final zzki zzact;
    private final int zzacu;

    static {
        zzkf zzkfVar = new zzkf("DOUBLE", 0, zzki.DOUBLE, 1);
        zzacb = zzkfVar;
        zzkf zzkfVar2 = new zzkf("FLOAT", 1, zzki.FLOAT, 5);
        zzacc = zzkfVar2;
        zzki zzkiVar = zzki.LONG;
        final int i11 = 2;
        zzkf zzkfVar3 = new zzkf("INT64", 2, zzkiVar, 0);
        zzacd = zzkfVar3;
        final int i12 = 3;
        zzkf zzkfVar4 = new zzkf("UINT64", 3, zzkiVar, 0);
        zzace = zzkfVar4;
        zzki zzkiVar2 = zzki.INT;
        zzkf zzkfVar5 = new zzkf("INT32", 4, zzkiVar2, 0);
        zzacf = zzkfVar5;
        zzkf zzkfVar6 = new zzkf("FIXED64", 5, zzkiVar, 1);
        zzacg = zzkfVar6;
        zzkf zzkfVar7 = new zzkf("FIXED32", 6, zzkiVar2, 5);
        zzach = zzkfVar7;
        zzkf zzkfVar8 = new zzkf("BOOL", 7, zzki.BOOLEAN, 0);
        zzaci = zzkfVar8;
        final zzki zzkiVar3 = zzki.STRING;
        final String str = "STRING";
        final int i13 = 8;
        zzkf zzkfVar9 = new zzkf(str, i13, zzkiVar3, i11) { // from class: com.google.android.gms.internal.vision.zzke
            {
                int i14 = 8;
                int i15 = 2;
                zzkc zzkcVar = null;
            }
        };
        zzacj = zzkfVar9;
        final zzki zzkiVar4 = zzki.MESSAGE;
        final String str2 = "GROUP";
        final int i14 = 9;
        zzkf zzkfVar10 = new zzkf(str2, i14, zzkiVar4, i12) { // from class: com.google.android.gms.internal.vision.zzkh
            {
                int i15 = 9;
                int i16 = 3;
                zzkc zzkcVar = null;
            }
        };
        zzack = zzkfVar10;
        final String str3 = "MESSAGE";
        final int i15 = 10;
        final int i16 = 2;
        zzkf zzkfVar11 = new zzkf(str3, i15, zzkiVar4, i16) { // from class: com.google.android.gms.internal.vision.zzkg
            {
                int i17 = 10;
                int i18 = 2;
                zzkc zzkcVar = null;
            }
        };
        zzacl = zzkfVar11;
        final zzki zzkiVar5 = zzki.BYTE_STRING;
        final String str4 = "BYTES";
        final int i17 = 11;
        zzkf zzkfVar12 = new zzkf(str4, i17, zzkiVar5, i16) { // from class: com.google.android.gms.internal.vision.zzkj
            {
                int i18 = 11;
                int i19 = 2;
                zzkc zzkcVar = null;
            }
        };
        zzacm = zzkfVar12;
        zzkf zzkfVar13 = new zzkf("UINT32", 12, zzkiVar2, 0);
        zzacn = zzkfVar13;
        zzkf zzkfVar14 = new zzkf("ENUM", 13, zzki.ENUM, 0);
        zzaco = zzkfVar14;
        zzkf zzkfVar15 = new zzkf("SFIXED32", 14, zzkiVar2, 5);
        zzacp = zzkfVar15;
        zzkf zzkfVar16 = new zzkf("SFIXED64", 15, zzkiVar, 1);
        zzacq = zzkfVar16;
        zzkf zzkfVar17 = new zzkf("SINT32", 16, zzkiVar2, 0);
        zzacr = zzkfVar17;
        zzkf zzkfVar18 = new zzkf("SINT64", 17, zzkiVar, 0);
        zzacs = zzkfVar18;
        zzacv = new zzkf[]{zzkfVar, zzkfVar2, zzkfVar3, zzkfVar4, zzkfVar5, zzkfVar6, zzkfVar7, zzkfVar8, zzkfVar9, zzkfVar10, zzkfVar11, zzkfVar12, zzkfVar13, zzkfVar14, zzkfVar15, zzkfVar16, zzkfVar17, zzkfVar18};
    }

    private zzkf(String str, int i11, zzki zzkiVar, int i12) {
        this.zzact = zzkiVar;
        this.zzacu = i12;
    }

    public static zzkf[] values() {
        return (zzkf[]) zzacv.clone();
    }

    public final zzki zziq() {
        return this.zzact;
    }

    public final int zzir() {
        return this.zzacu;
    }

    /* synthetic */ zzkf(String str, int i11, zzki zzkiVar, int i12, zzkc zzkcVar) {
        this(str, i11, zzkiVar, i12);
    }
}
