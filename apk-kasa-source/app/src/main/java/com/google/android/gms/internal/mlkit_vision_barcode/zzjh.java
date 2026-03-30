package com.google.android.gms.internal.mlkit_vision_barcode;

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
/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class zzjh {
    public static final zzjh zza;
    public static final zzjh zzb;
    public static final zzjh zzc;
    public static final zzjh zzd;
    public static final zzjh zze;
    public static final zzjh zzf;
    public static final zzjh zzg;
    public static final zzjh zzh;
    public static final zzjh zzi;
    public static final zzjh zzj;
    public static final zzjh zzk;
    public static final zzjh zzl;
    public static final zzjh zzm;
    public static final zzjh zzn;
    public static final zzjh zzo;
    public static final zzjh zzp;
    public static final zzjh zzq;
    public static final zzjh zzr;
    private static final /* synthetic */ zzjh[] zzu;
    private final zzjk zzs;
    private final int zzt;

    static {
        zzjh zzjhVar = new zzjh("DOUBLE", 0, zzjk.DOUBLE, 1);
        zza = zzjhVar;
        zzjh zzjhVar2 = new zzjh("FLOAT", 1, zzjk.FLOAT, 5);
        zzb = zzjhVar2;
        zzjk zzjkVar = zzjk.LONG;
        final int i11 = 2;
        zzjh zzjhVar3 = new zzjh("INT64", 2, zzjkVar, 0);
        zzc = zzjhVar3;
        final int i12 = 3;
        zzjh zzjhVar4 = new zzjh("UINT64", 3, zzjkVar, 0);
        zzd = zzjhVar4;
        zzjk zzjkVar2 = zzjk.INT;
        zzjh zzjhVar5 = new zzjh("INT32", 4, zzjkVar2, 0);
        zze = zzjhVar5;
        zzjh zzjhVar6 = new zzjh("FIXED64", 5, zzjkVar, 1);
        zzf = zzjhVar6;
        zzjh zzjhVar7 = new zzjh("FIXED32", 6, zzjkVar2, 5);
        zzg = zzjhVar7;
        zzjh zzjhVar8 = new zzjh("BOOL", 7, zzjk.BOOLEAN, 0);
        zzh = zzjhVar8;
        final zzjk zzjkVar3 = zzjk.STRING;
        final String str = "STRING";
        final int i13 = 8;
        zzjh zzjhVar9 = new zzjh(str, i13, zzjkVar3, i11) { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzjg
            {
                int i14 = 8;
                int i15 = 2;
                zzje zzjeVar = null;
            }
        };
        zzi = zzjhVar9;
        final zzjk zzjkVar4 = zzjk.MESSAGE;
        final String str2 = "GROUP";
        final int i14 = 9;
        zzjh zzjhVar10 = new zzjh(str2, i14, zzjkVar4, i12) { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzjj
            {
                int i15 = 9;
                int i16 = 3;
                zzje zzjeVar = null;
            }
        };
        zzj = zzjhVar10;
        final String str3 = "MESSAGE";
        final int i15 = 10;
        final int i16 = 2;
        zzjh zzjhVar11 = new zzjh(str3, i15, zzjkVar4, i16) { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzji
            {
                int i17 = 10;
                int i18 = 2;
                zzje zzjeVar = null;
            }
        };
        zzk = zzjhVar11;
        final zzjk zzjkVar5 = zzjk.BYTE_STRING;
        final String str4 = "BYTES";
        final int i17 = 11;
        zzjh zzjhVar12 = new zzjh(str4, i17, zzjkVar5, i16) { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzjl
            {
                int i18 = 11;
                int i19 = 2;
                zzje zzjeVar = null;
            }
        };
        zzl = zzjhVar12;
        zzjh zzjhVar13 = new zzjh("UINT32", 12, zzjkVar2, 0);
        zzm = zzjhVar13;
        zzjh zzjhVar14 = new zzjh("ENUM", 13, zzjk.ENUM, 0);
        zzn = zzjhVar14;
        zzjh zzjhVar15 = new zzjh("SFIXED32", 14, zzjkVar2, 5);
        zzo = zzjhVar15;
        zzjh zzjhVar16 = new zzjh("SFIXED64", 15, zzjkVar, 1);
        zzp = zzjhVar16;
        zzjh zzjhVar17 = new zzjh("SINT32", 16, zzjkVar2, 0);
        zzq = zzjhVar17;
        zzjh zzjhVar18 = new zzjh("SINT64", 17, zzjkVar, 0);
        zzr = zzjhVar18;
        zzu = new zzjh[]{zzjhVar, zzjhVar2, zzjhVar3, zzjhVar4, zzjhVar5, zzjhVar6, zzjhVar7, zzjhVar8, zzjhVar9, zzjhVar10, zzjhVar11, zzjhVar12, zzjhVar13, zzjhVar14, zzjhVar15, zzjhVar16, zzjhVar17, zzjhVar18};
    }

    private zzjh(String str, int i11, zzjk zzjkVar, int i12) {
        this.zzs = zzjkVar;
        this.zzt = i12;
    }

    public static zzjh[] values() {
        return (zzjh[]) zzu.clone();
    }

    public final zzjk zza() {
        return this.zzs;
    }

    public final int zzb() {
        return this.zzt;
    }

    /* synthetic */ zzjh(String str, int i11, zzjk zzjkVar, int i12, zzje zzjeVar) {
        this(str, i11, zzjkVar, i12);
    }
}
