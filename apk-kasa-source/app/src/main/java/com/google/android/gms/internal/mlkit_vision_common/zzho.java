package com.google.android.gms.internal.mlkit_vision_common;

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
public class zzho {
    public static final zzho zza;
    public static final zzho zzb;
    public static final zzho zzc;
    public static final zzho zzd;
    public static final zzho zze;
    public static final zzho zzf;
    public static final zzho zzg;
    public static final zzho zzh;
    public static final zzho zzi;
    public static final zzho zzj;
    public static final zzho zzk;
    public static final zzho zzl;
    public static final zzho zzm;
    public static final zzho zzn;
    public static final zzho zzo;
    public static final zzho zzp;
    public static final zzho zzq;
    public static final zzho zzr;
    private static final /* synthetic */ zzho[] zzu;
    private final zzhv zzs;
    private final int zzt;

    static {
        zzho zzhoVar = new zzho("DOUBLE", 0, zzhv.DOUBLE, 1);
        zza = zzhoVar;
        zzho zzhoVar2 = new zzho("FLOAT", 1, zzhv.FLOAT, 5);
        zzb = zzhoVar2;
        zzhv zzhvVar = zzhv.LONG;
        final int i11 = 2;
        zzho zzhoVar3 = new zzho("INT64", 2, zzhvVar, 0);
        zzc = zzhoVar3;
        final int i12 = 3;
        zzho zzhoVar4 = new zzho("UINT64", 3, zzhvVar, 0);
        zzd = zzhoVar4;
        zzhv zzhvVar2 = zzhv.INT;
        zzho zzhoVar5 = new zzho("INT32", 4, zzhvVar2, 0);
        zze = zzhoVar5;
        zzho zzhoVar6 = new zzho("FIXED64", 5, zzhvVar, 1);
        zzf = zzhoVar6;
        zzho zzhoVar7 = new zzho("FIXED32", 6, zzhvVar2, 5);
        zzg = zzhoVar7;
        zzho zzhoVar8 = new zzho("BOOL", 7, zzhv.BOOLEAN, 0);
        zzh = zzhoVar8;
        final zzhv zzhvVar3 = zzhv.STRING;
        final String str = "STRING";
        final int i13 = 8;
        zzho zzhoVar9 = new zzho(str, i13, zzhvVar3, i11) { // from class: com.google.android.gms.internal.mlkit_vision_common.zzhr
            {
                int i14 = 8;
                int i15 = 2;
                zzhp zzhpVar = null;
            }
        };
        zzi = zzhoVar9;
        final zzhv zzhvVar4 = zzhv.MESSAGE;
        final String str2 = "GROUP";
        final int i14 = 9;
        zzho zzhoVar10 = new zzho(str2, i14, zzhvVar4, i12) { // from class: com.google.android.gms.internal.mlkit_vision_common.zzhq
            {
                int i15 = 9;
                int i16 = 3;
                zzhp zzhpVar = null;
            }
        };
        zzj = zzhoVar10;
        final String str3 = "MESSAGE";
        final int i15 = 10;
        final int i16 = 2;
        zzho zzhoVar11 = new zzho(str3, i15, zzhvVar4, i16) { // from class: com.google.android.gms.internal.mlkit_vision_common.zzht
            {
                int i17 = 10;
                int i18 = 2;
                zzhp zzhpVar = null;
            }
        };
        zzk = zzhoVar11;
        final zzhv zzhvVar5 = zzhv.BYTE_STRING;
        final String str4 = "BYTES";
        final int i17 = 11;
        zzho zzhoVar12 = new zzho(str4, i17, zzhvVar5, i16) { // from class: com.google.android.gms.internal.mlkit_vision_common.zzhs
            {
                int i18 = 11;
                int i19 = 2;
                zzhp zzhpVar = null;
            }
        };
        zzl = zzhoVar12;
        zzho zzhoVar13 = new zzho("UINT32", 12, zzhvVar2, 0);
        zzm = zzhoVar13;
        zzho zzhoVar14 = new zzho("ENUM", 13, zzhv.ENUM, 0);
        zzn = zzhoVar14;
        zzho zzhoVar15 = new zzho("SFIXED32", 14, zzhvVar2, 5);
        zzo = zzhoVar15;
        zzho zzhoVar16 = new zzho("SFIXED64", 15, zzhvVar, 1);
        zzp = zzhoVar16;
        zzho zzhoVar17 = new zzho("SINT32", 16, zzhvVar2, 0);
        zzq = zzhoVar17;
        zzho zzhoVar18 = new zzho("SINT64", 17, zzhvVar, 0);
        zzr = zzhoVar18;
        zzu = new zzho[]{zzhoVar, zzhoVar2, zzhoVar3, zzhoVar4, zzhoVar5, zzhoVar6, zzhoVar7, zzhoVar8, zzhoVar9, zzhoVar10, zzhoVar11, zzhoVar12, zzhoVar13, zzhoVar14, zzhoVar15, zzhoVar16, zzhoVar17, zzhoVar18};
    }

    private zzho(String str, int i11, zzhv zzhvVar, int i12) {
        this.zzs = zzhvVar;
        this.zzt = i12;
    }

    public static zzho[] values() {
        return (zzho[]) zzu.clone();
    }

    public final zzhv zza() {
        return this.zzs;
    }

    public final int zzb() {
        return this.zzt;
    }

    /* synthetic */ zzho(String str, int i11, zzhv zzhvVar, int i12, zzhp zzhpVar) {
        this(str, i11, zzhvVar, i12);
    }
}
