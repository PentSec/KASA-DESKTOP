package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzb' uses external variables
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
public final class zzgm {
    public static final zzgm zza;
    public static final zzgm zzb;
    public static final zzgm zzc;
    public static final zzgm zzd;
    public static final zzgm zze;
    public static final zzgm zzf;
    public static final zzgm zzg;
    public static final zzgm zzh;
    public static final zzgm zzi;
    public static final zzgm zzj;
    private static final /* synthetic */ zzgm[] zzn;
    private final Class<?> zzk;
    private final Class<?> zzl;
    private final Object zzm;

    static {
        zzgm zzgmVar = new zzgm("VOID", 0, Void.class, Void.class, null);
        zza = zzgmVar;
        Class cls = Integer.TYPE;
        zzgm zzgmVar2 = new zzgm("INT", 1, cls, Integer.class, 0);
        zzb = zzgmVar2;
        zzgm zzgmVar3 = new zzgm("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzgmVar3;
        zzgm zzgmVar4 = new zzgm("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzgmVar4;
        zzgm zzgmVar5 = new zzgm("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = zzgmVar5;
        zzgm zzgmVar6 = new zzgm("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzgmVar6;
        zzgm zzgmVar7 = new zzgm("STRING", 6, String.class, String.class, "");
        zzg = zzgmVar7;
        zzgm zzgmVar8 = new zzgm("BYTE_STRING", 7, zzew.class, zzew.class, zzew.zza);
        zzh = zzgmVar8;
        zzgm zzgmVar9 = new zzgm("ENUM", 8, cls, Integer.class, null);
        zzi = zzgmVar9;
        zzgm zzgmVar10 = new zzgm("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzgmVar10;
        zzn = new zzgm[]{zzgmVar, zzgmVar2, zzgmVar3, zzgmVar4, zzgmVar5, zzgmVar6, zzgmVar7, zzgmVar8, zzgmVar9, zzgmVar10};
    }

    private zzgm(String str, int i11, Class cls, Class cls2, Object obj) {
        this.zzk = cls;
        this.zzl = cls2;
        this.zzm = obj;
    }

    public static zzgm[] values() {
        return (zzgm[]) zzn.clone();
    }

    public final Class<?> zza() {
        return this.zzl;
    }
}
