package com.google.android.gms.internal.mlkit_common;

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
/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class zzie {
    public static final zzie zza;
    public static final zzie zzb;
    public static final zzie zzc;
    public static final zzie zzd;
    public static final zzie zze;
    public static final zzie zzf;
    public static final zzie zzg;
    public static final zzie zzh;
    public static final zzie zzi;
    public static final zzie zzj;
    public static final zzie zzk;
    public static final zzie zzl;
    public static final zzie zzm;
    public static final zzie zzn;
    public static final zzie zzo;
    public static final zzie zzp;
    public static final zzie zzq;
    public static final zzie zzr;
    private static final /* synthetic */ zzie[] zzu;
    private final zzih zzs;
    private final int zzt;

    static {
        zzie zzieVar = new zzie("DOUBLE", 0, zzih.DOUBLE, 1);
        zza = zzieVar;
        zzie zzieVar2 = new zzie("FLOAT", 1, zzih.FLOAT, 5);
        zzb = zzieVar2;
        zzih zzihVar = zzih.LONG;
        final int i11 = 2;
        zzie zzieVar3 = new zzie("INT64", 2, zzihVar, 0);
        zzc = zzieVar3;
        final int i12 = 3;
        zzie zzieVar4 = new zzie("UINT64", 3, zzihVar, 0);
        zzd = zzieVar4;
        zzih zzihVar2 = zzih.INT;
        zzie zzieVar5 = new zzie("INT32", 4, zzihVar2, 0);
        zze = zzieVar5;
        zzie zzieVar6 = new zzie("FIXED64", 5, zzihVar, 1);
        zzf = zzieVar6;
        zzie zzieVar7 = new zzie("FIXED32", 6, zzihVar2, 5);
        zzg = zzieVar7;
        zzie zzieVar8 = new zzie("BOOL", 7, zzih.BOOLEAN, 0);
        zzh = zzieVar8;
        final zzih zzihVar3 = zzih.STRING;
        final String str = "STRING";
        final int i13 = 8;
        zzie zzieVar9 = new zzie(str, i13, zzihVar3, i11) { // from class: com.google.android.gms.internal.mlkit_common.zzid
            {
                int i14 = 8;
                int i15 = 2;
                zzib zzibVar = null;
            }
        };
        zzi = zzieVar9;
        final zzih zzihVar4 = zzih.MESSAGE;
        final String str2 = "GROUP";
        final int i14 = 9;
        zzie zzieVar10 = new zzie(str2, i14, zzihVar4, i12) { // from class: com.google.android.gms.internal.mlkit_common.zzig
            {
                int i15 = 9;
                int i16 = 3;
                zzib zzibVar = null;
            }
        };
        zzj = zzieVar10;
        final String str3 = "MESSAGE";
        final int i15 = 10;
        final int i16 = 2;
        zzie zzieVar11 = new zzie(str3, i15, zzihVar4, i16) { // from class: com.google.android.gms.internal.mlkit_common.zzif
            {
                int i17 = 10;
                int i18 = 2;
                zzib zzibVar = null;
            }
        };
        zzk = zzieVar11;
        final zzih zzihVar5 = zzih.BYTE_STRING;
        final String str4 = "BYTES";
        final int i17 = 11;
        zzie zzieVar12 = new zzie(str4, i17, zzihVar5, i16) { // from class: com.google.android.gms.internal.mlkit_common.zzii
            {
                int i18 = 11;
                int i19 = 2;
                zzib zzibVar = null;
            }
        };
        zzl = zzieVar12;
        zzie zzieVar13 = new zzie("UINT32", 12, zzihVar2, 0);
        zzm = zzieVar13;
        zzie zzieVar14 = new zzie("ENUM", 13, zzih.ENUM, 0);
        zzn = zzieVar14;
        zzie zzieVar15 = new zzie("SFIXED32", 14, zzihVar2, 5);
        zzo = zzieVar15;
        zzie zzieVar16 = new zzie("SFIXED64", 15, zzihVar, 1);
        zzp = zzieVar16;
        zzie zzieVar17 = new zzie("SINT32", 16, zzihVar2, 0);
        zzq = zzieVar17;
        zzie zzieVar18 = new zzie("SINT64", 17, zzihVar, 0);
        zzr = zzieVar18;
        zzu = new zzie[]{zzieVar, zzieVar2, zzieVar3, zzieVar4, zzieVar5, zzieVar6, zzieVar7, zzieVar8, zzieVar9, zzieVar10, zzieVar11, zzieVar12, zzieVar13, zzieVar14, zzieVar15, zzieVar16, zzieVar17, zzieVar18};
    }

    private zzie(String str, int i11, zzih zzihVar, int i12) {
        this.zzs = zzihVar;
        this.zzt = i12;
    }

    public static zzie[] values() {
        return (zzie[]) zzu.clone();
    }

    public final zzih zza() {
        return this.zzs;
    }

    public final int zzb() {
        return this.zzt;
    }

    /* synthetic */ zzie(String str, int i11, zzih zzihVar, int i12, zzib zzibVar) {
        this(str, i11, zzihVar, i12);
    }
}
