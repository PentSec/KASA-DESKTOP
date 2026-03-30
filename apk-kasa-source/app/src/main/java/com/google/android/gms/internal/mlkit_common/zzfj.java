package com.google.android.gms.internal.mlkit_common;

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
/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzfj {
    public static final zzfj zza;
    public static final zzfj zzb;
    public static final zzfj zzc;
    public static final zzfj zzd;
    public static final zzfj zze;
    public static final zzfj zzf;
    public static final zzfj zzg;
    public static final zzfj zzh;
    public static final zzfj zzi;
    public static final zzfj zzj;
    private static final /* synthetic */ zzfj[] zzn;
    private final Class<?> zzk;
    private final Class<?> zzl;
    private final Object zzm;

    static {
        zzfj zzfjVar = new zzfj("VOID", 0, Void.class, Void.class, null);
        zza = zzfjVar;
        Class cls = Integer.TYPE;
        zzfj zzfjVar2 = new zzfj("INT", 1, cls, Integer.class, 0);
        zzb = zzfjVar2;
        zzfj zzfjVar3 = new zzfj("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzfjVar3;
        zzfj zzfjVar4 = new zzfj("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzfjVar4;
        zzfj zzfjVar5 = new zzfj("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = zzfjVar5;
        zzfj zzfjVar6 = new zzfj("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzfjVar6;
        zzfj zzfjVar7 = new zzfj("STRING", 6, String.class, String.class, "");
        zzg = zzfjVar7;
        zzfj zzfjVar8 = new zzfj("BYTE_STRING", 7, zzdv.class, zzdv.class, zzdv.zza);
        zzh = zzfjVar8;
        zzfj zzfjVar9 = new zzfj("ENUM", 8, cls, Integer.class, null);
        zzi = zzfjVar9;
        zzfj zzfjVar10 = new zzfj("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzfjVar10;
        zzn = new zzfj[]{zzfjVar, zzfjVar2, zzfjVar3, zzfjVar4, zzfjVar5, zzfjVar6, zzfjVar7, zzfjVar8, zzfjVar9, zzfjVar10};
    }

    private zzfj(String str, int i11, Class cls, Class cls2, Object obj) {
        this.zzk = cls;
        this.zzl = cls2;
        this.zzm = obj;
    }

    public static zzfj[] values() {
        return (zzfj[]) zzn.clone();
    }

    public final Class<?> zza() {
        return this.zzl;
    }
}
