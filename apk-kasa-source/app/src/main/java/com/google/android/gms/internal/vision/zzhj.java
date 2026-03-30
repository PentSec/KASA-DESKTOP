package com.google.android.gms.internal.vision;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzxy' uses external variables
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
public final class zzhj {
    public static final zzhj zzxx;
    public static final zzhj zzxy;
    public static final zzhj zzxz;
    public static final zzhj zzya;
    public static final zzhj zzyb;
    public static final zzhj zzyc;
    public static final zzhj zzyd;
    public static final zzhj zzye;
    public static final zzhj zzyf;
    public static final zzhj zzyg;
    private static final /* synthetic */ zzhj[] zzyk;
    private final Class<?> zzyh;
    private final Class<?> zzyi;
    private final Object zzyj;

    static {
        zzhj zzhjVar = new zzhj("VOID", 0, Void.class, Void.class, null);
        zzxx = zzhjVar;
        Class cls = Integer.TYPE;
        zzhj zzhjVar2 = new zzhj("INT", 1, cls, Integer.class, 0);
        zzxy = zzhjVar2;
        zzhj zzhjVar3 = new zzhj("LONG", 2, Long.TYPE, Long.class, 0L);
        zzxz = zzhjVar3;
        zzhj zzhjVar4 = new zzhj("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzya = zzhjVar4;
        zzhj zzhjVar5 = new zzhj("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zzyb = zzhjVar5;
        zzhj zzhjVar6 = new zzhj("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzyc = zzhjVar6;
        zzhj zzhjVar7 = new zzhj("STRING", 6, String.class, String.class, "");
        zzyd = zzhjVar7;
        zzhj zzhjVar8 = new zzhj("BYTE_STRING", 7, zzfm.class, zzfm.class, zzfm.zzsm);
        zzye = zzhjVar8;
        zzhj zzhjVar9 = new zzhj("ENUM", 8, cls, Integer.class, null);
        zzyf = zzhjVar9;
        zzhj zzhjVar10 = new zzhj("MESSAGE", 9, Object.class, Object.class, null);
        zzyg = zzhjVar10;
        zzyk = new zzhj[]{zzhjVar, zzhjVar2, zzhjVar3, zzhjVar4, zzhjVar5, zzhjVar6, zzhjVar7, zzhjVar8, zzhjVar9, zzhjVar10};
    }

    private zzhj(String str, int i11, Class cls, Class cls2, Object obj) {
        this.zzyh = cls;
        this.zzyi = cls2;
        this.zzyj = obj;
    }

    public static zzhj[] values() {
        return (zzhj[]) zzyk.clone();
    }

    public final Class<?> zzgw() {
        return this.zzyi;
    }
}
