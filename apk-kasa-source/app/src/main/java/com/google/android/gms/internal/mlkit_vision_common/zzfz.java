package com.google.android.gms.internal.mlkit_vision_common;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfz<T> implements zzgi<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhg.zzc();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzfv zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final boolean zzk;
    private final int[] zzl;
    private final int zzm;
    private final int zzn;
    private final zzga zzo;
    private final zzff zzp;
    private final zzha<?, ?> zzq;
    private final zzea<?> zzr;
    private final zzfo zzs;

    private zzfz(int[] iArr, Object[] objArr, int i11, int i12, zzfv zzfvVar, boolean z11, boolean z12, int[] iArr2, int i13, int i14, zzga zzgaVar, zzff zzffVar, zzha<?, ?> zzhaVar, zzea<?> zzeaVar, zzfo zzfoVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i11;
        this.zzf = i12;
        this.zzi = zzfvVar instanceof zzek;
        this.zzj = z11;
        this.zzh = zzeaVar != null && zzeaVar.zza(zzfvVar);
        this.zzk = false;
        this.zzl = iArr2;
        this.zzm = i13;
        this.zzn = i14;
        this.zzo = zzgaVar;
        this.zzp = zzffVar;
        this.zzq = zzhaVar;
        this.zzr = zzeaVar;
        this.zzg = zzfvVar;
        this.zzs = zzfoVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0388  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static <T> com.google.android.gms.internal.mlkit_vision_common.zzfz<T> zza(java.lang.Class<T> r33, com.google.android.gms.internal.mlkit_vision_common.zzft r34, com.google.android.gms.internal.mlkit_vision_common.zzga r35, com.google.android.gms.internal.mlkit_vision_common.zzff r36, com.google.android.gms.internal.mlkit_vision_common.zzha<?, ?> r37, com.google.android.gms.internal.mlkit_vision_common.zzea<?> r38, com.google.android.gms.internal.mlkit_vision_common.zzfo r39) {
        /*
            Method dump skipped, instruction units count: 1045
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_common.zzfz.zza(java.lang.Class, com.google.android.gms.internal.mlkit_vision_common.zzft, com.google.android.gms.internal.mlkit_vision_common.zzga, com.google.android.gms.internal.mlkit_vision_common.zzff, com.google.android.gms.internal.mlkit_vision_common.zzha, com.google.android.gms.internal.mlkit_vision_common.zzea, com.google.android.gms.internal.mlkit_vision_common.zzfo):com.google.android.gms.internal.mlkit_vision_common.zzfz");
    }

    private static <T> long zze(T t11, long j11) {
        return ((Long) zzhg.zzf(t11, j11)).longValue();
    }

    private static <T> boolean zzf(T t11, long j11) {
        return ((Boolean) zzhg.zzf(t11, j11)).booleanValue();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgi
    public final void zzb(T t11, T t12) {
        t12.getClass();
        for (int i11 = 0; i11 < this.zzc.length; i11 += 3) {
            int iZzc = zzc(i11);
            long j11 = 1048575 & iZzc;
            int i12 = this.zzc[i11];
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza(t11, j11, zzhg.zze(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 1:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza((Object) t11, j11, zzhg.zzd(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 2:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza((Object) t11, j11, zzhg.zzb(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 3:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza((Object) t11, j11, zzhg.zzb(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 4:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza((Object) t11, j11, zzhg.zza(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 5:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza((Object) t11, j11, zzhg.zzb(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 6:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza((Object) t11, j11, zzhg.zza(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 7:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza(t11, j11, zzhg.zzc(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 8:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza(t11, j11, zzhg.zzf(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 9:
                    zza(t11, t12, i11);
                    break;
                case 10:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza(t11, j11, zzhg.zzf(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 11:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza((Object) t11, j11, zzhg.zza(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 12:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza((Object) t11, j11, zzhg.zza(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 13:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza((Object) t11, j11, zzhg.zza(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 14:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza((Object) t11, j11, zzhg.zzb(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 15:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza((Object) t11, j11, zzhg.zza(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 16:
                    if (zza((Object) t12, i11)) {
                        zzhg.zza((Object) t11, j11, zzhg.zzb(t12, j11));
                        zzb((Object) t11, i11);
                    }
                    break;
                case 17:
                    zza(t11, t12, i11);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzp.zza(t11, t12, j11);
                    break;
                case 50:
                    zzgk.zza(this.zzs, t11, t12, j11);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zza(t12, i12, i11)) {
                        zzhg.zza(t11, j11, zzhg.zzf(t12, j11));
                        zzb(t11, i12, i11);
                    }
                    break;
                case 60:
                    zzb(t11, t12, i11);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zza(t12, i12, i11)) {
                        zzhg.zza(t11, j11, zzhg.zzf(t12, j11));
                        zzb(t11, i12, i11);
                    }
                    break;
                case 68:
                    zzb(t11, t12, i11);
                    break;
            }
        }
        zzgk.zza(this.zzq, t11, t12);
        if (this.zzh) {
            zzgk.zza(this.zzr, t11, t12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dd  */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.mlkit_vision_common.zzgi] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.mlkit_vision_common.zzgi] */
    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzc(T r19) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_common.zzfz.zzc(java.lang.Object):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:421:0x090b A[PHI: r5
  0x090b: PHI (r5v4 int) = 
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v14 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v15 int)
  (r5v1 int)
 binds: [B:256:0x0545, B:461:0x09b9, B:458:0x09af, B:452:0x0993, B:449:0x0981, B:446:0x0972, B:443:0x0965, B:440:0x0958, B:436:0x094d, B:433:0x0942, B:430:0x0935, B:427:0x0928, B:424:0x0915, B:396:0x081e, B:390:0x0801, B:384:0x07e4, B:378:0x07c7, B:372:0x07a9, B:366:0x078b, B:360:0x076d, B:354:0x074f, B:348:0x0731, B:342:0x0713, B:336:0x06f5, B:330:0x06d7, B:324:0x06b9, B:318:0x069b, B:313:0x0667, B:310:0x065a, B:307:0x064a, B:304:0x063a, B:301:0x062a, B:298:0x061c, B:295:0x060f, B:292:0x0603, B:286:0x05e5, B:283:0x05d1, B:280:0x05bf, B:277:0x05af, B:274:0x059f, B:438:0x0954, B:271:0x0592, B:268:0x0584, B:265:0x0574, B:262:0x0564, B:420:0x090a, B:259:0x054e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzd(T r20) {
        /*
            Method dump skipped, instruction units count: 2974
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_common.zzfz.zzd(java.lang.Object):int");
    }

    private final int zzc(int i11) {
        return this.zzc[i11 + 1];
    }

    private static <T> float zzc(T t11, long j11) {
        return ((Float) zzhg.zzf(t11, j11)).floatValue();
    }

    private final boolean zzc(T t11, T t12, int i11) {
        return zza((Object) t11, i11) == zza((Object) t12, i11);
    }

    private final void zzb(T t11, T t12, int i11) {
        int iZzc = zzc(i11);
        int i12 = this.zzc[i11];
        long j11 = iZzc & 1048575;
        if (zza(t12, i12, i11)) {
            Object objZzf = zzhg.zzf(t11, j11);
            Object objZzf2 = zzhg.zzf(t12, j11);
            if (objZzf != null && objZzf2 != null) {
                zzhg.zza(t11, j11, zzem.zza(objZzf, objZzf2));
                zzb(t11, i12, i11);
            } else if (objZzf2 != null) {
                zzhg.zza(t11, j11, objZzf2);
                zzb(t11, i12, i11);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzb(T r18, com.google.android.gms.internal.mlkit_vision_common.zzhu r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_common.zzfz.zzb(java.lang.Object, com.google.android.gms.internal.mlkit_vision_common.zzhu):void");
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(string).length());
            sb2.append("Field ");
            sb2.append(str);
            sb2.append(" for ");
            sb2.append(name);
            sb2.append(" not found. Known fields are ");
            sb2.append(string);
            throw new RuntimeException(sb2.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01c1  */
    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zza(T r10, T r11) {
        /*
            Method dump skipped, instruction units count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_common.zzfz.zza(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgi
    public final int zza(T t11) {
        int i11;
        int iZza;
        int length = this.zzc.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iZzc = zzc(i13);
            int i14 = this.zzc[i13];
            long j11 = 1048575 & iZzc;
            int iHashCode = 37;
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    i11 = i12 * 53;
                    iZza = zzem.zza(Double.doubleToLongBits(zzhg.zze(t11, j11)));
                    i12 = i11 + iZza;
                    break;
                case 1:
                    i11 = i12 * 53;
                    iZza = Float.floatToIntBits(zzhg.zzd(t11, j11));
                    i12 = i11 + iZza;
                    break;
                case 2:
                    i11 = i12 * 53;
                    iZza = zzem.zza(zzhg.zzb(t11, j11));
                    i12 = i11 + iZza;
                    break;
                case 3:
                    i11 = i12 * 53;
                    iZza = zzem.zza(zzhg.zzb(t11, j11));
                    i12 = i11 + iZza;
                    break;
                case 4:
                    i11 = i12 * 53;
                    iZza = zzhg.zza(t11, j11);
                    i12 = i11 + iZza;
                    break;
                case 5:
                    i11 = i12 * 53;
                    iZza = zzem.zza(zzhg.zzb(t11, j11));
                    i12 = i11 + iZza;
                    break;
                case 6:
                    i11 = i12 * 53;
                    iZza = zzhg.zza(t11, j11);
                    i12 = i11 + iZza;
                    break;
                case 7:
                    i11 = i12 * 53;
                    iZza = zzem.zza(zzhg.zzc(t11, j11));
                    i12 = i11 + iZza;
                    break;
                case 8:
                    i11 = i12 * 53;
                    iZza = ((String) zzhg.zzf(t11, j11)).hashCode();
                    i12 = i11 + iZza;
                    break;
                case 9:
                    Object objZzf = zzhg.zzf(t11, j11);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i11 = i12 * 53;
                    iZza = zzhg.zzf(t11, j11).hashCode();
                    i12 = i11 + iZza;
                    break;
                case 11:
                    i11 = i12 * 53;
                    iZza = zzhg.zza(t11, j11);
                    i12 = i11 + iZza;
                    break;
                case 12:
                    i11 = i12 * 53;
                    iZza = zzhg.zza(t11, j11);
                    i12 = i11 + iZza;
                    break;
                case 13:
                    i11 = i12 * 53;
                    iZza = zzhg.zza(t11, j11);
                    i12 = i11 + iZza;
                    break;
                case 14:
                    i11 = i12 * 53;
                    iZza = zzem.zza(zzhg.zzb(t11, j11));
                    i12 = i11 + iZza;
                    break;
                case 15:
                    i11 = i12 * 53;
                    iZza = zzhg.zza(t11, j11);
                    i12 = i11 + iZza;
                    break;
                case 16:
                    i11 = i12 * 53;
                    iZza = zzem.zza(zzhg.zzb(t11, j11));
                    i12 = i11 + iZza;
                    break;
                case 17:
                    Object objZzf2 = zzhg.zzf(t11, j11);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i11 = i12 * 53;
                    iZza = zzhg.zzf(t11, j11).hashCode();
                    i12 = i11 + iZza;
                    break;
                case 50:
                    i11 = i12 * 53;
                    iZza = zzhg.zzf(t11, j11).hashCode();
                    i12 = i11 + iZza;
                    break;
                case 51:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzem.zza(Double.doubleToLongBits(zzb(t11, j11)));
                        i12 = i11 + iZza;
                    }
                    break;
                case 52:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = Float.floatToIntBits(zzc(t11, j11));
                        i12 = i11 + iZza;
                    }
                    break;
                case 53:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzem.zza(zze(t11, j11));
                        i12 = i11 + iZza;
                    }
                    break;
                case 54:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzem.zza(zze(t11, j11));
                        i12 = i11 + iZza;
                    }
                    break;
                case 55:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzd(t11, j11);
                        i12 = i11 + iZza;
                    }
                    break;
                case 56:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzem.zza(zze(t11, j11));
                        i12 = i11 + iZza;
                    }
                    break;
                case 57:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzd(t11, j11);
                        i12 = i11 + iZza;
                    }
                    break;
                case 58:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzem.zza(zzf(t11, j11));
                        i12 = i11 + iZza;
                    }
                    break;
                case 59:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = ((String) zzhg.zzf(t11, j11)).hashCode();
                        i12 = i11 + iZza;
                    }
                    break;
                case 60:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzhg.zzf(t11, j11).hashCode();
                        i12 = i11 + iZza;
                    }
                    break;
                case 61:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzhg.zzf(t11, j11).hashCode();
                        i12 = i11 + iZza;
                    }
                    break;
                case 62:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzd(t11, j11);
                        i12 = i11 + iZza;
                    }
                    break;
                case 63:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzd(t11, j11);
                        i12 = i11 + iZza;
                    }
                    break;
                case 64:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzd(t11, j11);
                        i12 = i11 + iZza;
                    }
                    break;
                case 65:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzem.zza(zze(t11, j11));
                        i12 = i11 + iZza;
                    }
                    break;
                case 66:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzd(t11, j11);
                        i12 = i11 + iZza;
                    }
                    break;
                case 67:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzem.zza(zze(t11, j11));
                        i12 = i11 + iZza;
                    }
                    break;
                case 68:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZza = zzhg.zzf(t11, j11).hashCode();
                        i12 = i11 + iZza;
                    }
                    break;
            }
        }
        int iHashCode2 = (i12 * 53) + this.zzq.zza(t11).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzr.zza(t11).hashCode() : iHashCode2;
    }

    private final void zza(T t11, T t12, int i11) {
        long jZzc = zzc(i11) & 1048575;
        if (zza((Object) t12, i11)) {
            Object objZzf = zzhg.zzf(t11, jZzc);
            Object objZzf2 = zzhg.zzf(t12, jZzc);
            if (objZzf != null && objZzf2 != null) {
                zzhg.zza(t11, jZzc, zzem.zza(objZzf, objZzf2));
                zzb((Object) t11, i11);
            } else if (objZzf2 != null) {
                zzhg.zza(t11, jZzc, objZzf2);
                zzb((Object) t11, i11);
            }
        }
    }

    private static <UT, UB> int zza(zzha<UT, UB> zzhaVar, T t11) {
        return zzhaVar.zzd(zzhaVar.zza(t11));
    }

    private static List<?> zza(Object obj, long j11) {
        return (List) zzhg.zzf(obj, j11);
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r14, com.google.android.gms.internal.mlkit_vision_common.zzhu r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2916
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_common.zzfz.zza(java.lang.Object, com.google.android.gms.internal.mlkit_vision_common.zzhu):void");
    }

    private final Object zzb(int i11) {
        return this.zzd[(i11 / 3) << 1];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgi
    public final void zzb(T t11) {
        int i11;
        int i12 = this.zzm;
        while (true) {
            i11 = this.zzn;
            if (i12 >= i11) {
                break;
            }
            long jZzc = zzc(this.zzl[i12]) & 1048575;
            Object objZzf = zzhg.zzf(t11, jZzc);
            if (objZzf != null) {
                zzhg.zza(t11, jZzc, this.zzs.zzb(objZzf));
            }
            i12++;
        }
        int length = this.zzl.length;
        while (i11 < length) {
            this.zzp.zza(t11, this.zzl[i11]);
            i11++;
        }
        this.zzq.zzb(t11);
        if (this.zzh) {
            this.zzr.zzc(t11);
        }
    }

    private static <T> double zzb(T t11, long j11) {
        return ((Double) zzhg.zzf(t11, j11)).doubleValue();
    }

    private final void zzb(T t11, int i11) {
        int iZzd = zzd(i11);
        long j11 = 1048575 & iZzd;
        if (j11 == 1048575) {
            return;
        }
        zzhg.zza((Object) t11, j11, (1 << (iZzd >>> 20)) | zzhg.zza(t11, j11));
    }

    private final void zzb(T t11, int i11, int i12) {
        zzhg.zza((Object) t11, zzd(i12) & 1048575, i11);
    }

    private final int zzd(int i11) {
        return this.zzc[i11 + 2];
    }

    private static <T> int zzd(T t11, long j11) {
        return ((Integer) zzhg.zzf(t11, j11)).intValue();
    }

    private final <K, V> void zza(zzhu zzhuVar, int i11, Object obj, int i12) throws IOException {
        if (obj != null) {
            zzhuVar.zza(i11, this.zzs.zzc(zzb(i12)), this.zzs.zza(obj));
        }
    }

    private static <UT, UB> void zza(zzha<UT, UB> zzhaVar, T t11, zzhu zzhuVar) throws IOException {
        zzhaVar.zza(zzhaVar.zza(t11), zzhuVar);
    }

    private final zzgi zza(int i11) {
        int i12 = (i11 / 3) << 1;
        zzgi zzgiVar = (zzgi) this.zzd[i12];
        if (zzgiVar != null) {
            return zzgiVar;
        }
        zzgi<T> zzgiVarZza = zzgh.zza().zza((Class) this.zzd[i12 + 1]);
        this.zzd[i12] = zzgiVarZza;
        return zzgiVarZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i11, zzgi zzgiVar) {
        return zzgiVar.zzc(zzhg.zzf(obj, i11 & 1048575));
    }

    private static void zza(int i11, Object obj, zzhu zzhuVar) throws IOException {
        if (obj instanceof String) {
            zzhuVar.zza(i11, (String) obj);
        } else {
            zzhuVar.zza(i11, (zzdj) obj);
        }
    }

    private final boolean zza(T t11, int i11, int i12, int i13, int i14) {
        if (i12 == 1048575) {
            return zza((Object) t11, i11);
        }
        return (i13 & i14) != 0;
    }

    private final boolean zza(T t11, int i11) {
        int iZzd = zzd(i11);
        long j11 = iZzd & 1048575;
        if (j11 != 1048575) {
            return (zzhg.zza(t11, j11) & (1 << (iZzd >>> 20))) != 0;
        }
        int iZzc = zzc(i11);
        long j12 = iZzc & 1048575;
        switch ((iZzc & 267386880) >>> 20) {
            case 0:
                return zzhg.zze(t11, j12) != 0.0d;
            case 1:
                return zzhg.zzd(t11, j12) != 0.0f;
            case 2:
                return zzhg.zzb(t11, j12) != 0;
            case 3:
                return zzhg.zzb(t11, j12) != 0;
            case 4:
                return zzhg.zza(t11, j12) != 0;
            case 5:
                return zzhg.zzb(t11, j12) != 0;
            case 6:
                return zzhg.zza(t11, j12) != 0;
            case 7:
                return zzhg.zzc(t11, j12);
            case 8:
                Object objZzf = zzhg.zzf(t11, j12);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzdj) {
                    return !zzdj.zza.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzhg.zzf(t11, j12) != null;
            case 10:
                return !zzdj.zza.equals(zzhg.zzf(t11, j12));
            case 11:
                return zzhg.zza(t11, j12) != 0;
            case 12:
                return zzhg.zza(t11, j12) != 0;
            case 13:
                return zzhg.zza(t11, j12) != 0;
            case 14:
                return zzhg.zzb(t11, j12) != 0;
            case 15:
                return zzhg.zza(t11, j12) != 0;
            case 16:
                return zzhg.zzb(t11, j12) != 0;
            case 17:
                return zzhg.zzf(t11, j12) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(T t11, int i11, int i12) {
        return zzhg.zza(t11, (long) (zzd(i12) & 1048575)) == i11;
    }
}
