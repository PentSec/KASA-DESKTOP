package com.google.android.gms.internal.mlkit_vision_common;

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
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzex {
    public static final zzex zza;
    public static final zzex zzb;
    public static final zzex zzc;
    public static final zzex zzd;
    public static final zzex zze;
    public static final zzex zzf;
    public static final zzex zzg;
    public static final zzex zzh;
    public static final zzex zzi;
    public static final zzex zzj;
    private static final /* synthetic */ zzex[] zzn;
    private final Class<?> zzk;
    private final Class<?> zzl;
    private final Object zzm;

    static {
        zzex zzexVar = new zzex("VOID", 0, Void.class, Void.class, null);
        zza = zzexVar;
        Class cls = Integer.TYPE;
        zzex zzexVar2 = new zzex("INT", 1, cls, Integer.class, 0);
        zzb = zzexVar2;
        zzex zzexVar3 = new zzex("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzexVar3;
        zzex zzexVar4 = new zzex("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzexVar4;
        zzex zzexVar5 = new zzex("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = zzexVar5;
        zzex zzexVar6 = new zzex("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzexVar6;
        zzex zzexVar7 = new zzex("STRING", 6, String.class, String.class, "");
        zzg = zzexVar7;
        zzex zzexVar8 = new zzex("BYTE_STRING", 7, zzdj.class, zzdj.class, zzdj.zza);
        zzh = zzexVar8;
        zzex zzexVar9 = new zzex("ENUM", 8, cls, Integer.class, null);
        zzi = zzexVar9;
        zzex zzexVar10 = new zzex("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzexVar10;
        zzn = new zzex[]{zzexVar, zzexVar2, zzexVar3, zzexVar4, zzexVar5, zzexVar6, zzexVar7, zzexVar8, zzexVar9, zzexVar10};
    }

    private zzex(String str, int i11, Class cls, Class cls2, Object obj) {
        this.zzk = cls;
        this.zzl = cls2;
        this.zzm = obj;
    }

    public static zzex[] values() {
        return (zzex[]) zzn.clone();
    }

    public final Class<?> zza() {
        return this.zzl;
    }
}
