package com.google.android.gms.internal.vision;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzju {
    private static final Logger logger = Logger.getLogger(zzju.class.getName());
    private static final boolean zzabe;
    private static final boolean zzabf;
    private static final zzd zzabg;
    private static final boolean zzabh;
    private static final long zzabi;
    private static final long zzabj;
    private static final long zzabk;
    private static final long zzabl;
    private static final long zzabm;
    private static final long zzabn;
    private static final long zzabo;
    private static final long zzabp;
    private static final long zzabq;
    private static final long zzabr;
    private static final long zzabs;
    private static final long zzabt;
    private static final long zzabu;
    private static final long zzabv;
    private static final int zzabw;
    static final boolean zzabx;
    private static final Class<?> zzsb;
    private static final boolean zztg;
    private static final Unsafe zzzi;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    static final class zzb extends zzd {
        zzb(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final void zza(Object obj, long j11, boolean z11) {
            this.zzaca.putBoolean(obj, j11, z11);
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final void zze(Object obj, long j11, byte b11) {
            this.zzaca.putByte(obj, j11, b11);
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final boolean zzm(Object obj, long j11) {
            return this.zzaca.getBoolean(obj, j11);
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final float zzn(Object obj, long j11) {
            return this.zzaca.getFloat(obj, j11);
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final double zzo(Object obj, long j11) {
            return this.zzaca.getDouble(obj, j11);
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final byte zzy(Object obj, long j11) {
            return this.zzaca.getByte(obj, j11);
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final void zza(Object obj, long j11, float f11) {
            this.zzaca.putFloat(obj, j11, f11);
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final void zza(Object obj, long j11, double d11) {
            this.zzaca.putDouble(obj, j11, d11);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    static abstract class zzd {
        Unsafe zzaca;

        zzd(Unsafe unsafe) {
            this.zzaca = unsafe;
        }

        public abstract void zza(Object obj, long j11, double d11);

        public abstract void zza(Object obj, long j11, float f11);

        public final void zza(Object obj, long j11, long j12) {
            this.zzaca.putLong(obj, j11, j12);
        }

        public abstract void zza(Object obj, long j11, boolean z11);

        public final void zzb(Object obj, long j11, int i11) {
            this.zzaca.putInt(obj, j11, i11);
        }

        public abstract void zze(Object obj, long j11, byte b11);

        public final int zzk(Object obj, long j11) {
            return this.zzaca.getInt(obj, j11);
        }

        public final long zzl(Object obj, long j11) {
            return this.zzaca.getLong(obj, j11);
        }

        public abstract boolean zzm(Object obj, long j11);

        public abstract float zzn(Object obj, long j11);

        public abstract double zzo(Object obj, long j11);

        public abstract byte zzy(Object obj, long j11);
    }

    static {
        Unsafe unsafeZzim = zzim();
        zzzi = unsafeZzim;
        zzsb = zzff.zzdt();
        boolean zZzk = zzk(Long.TYPE);
        zzabe = zZzk;
        boolean zZzk2 = zzk(Integer.TYPE);
        zzabf = zZzk2;
        zzd zzbVar = null;
        if (unsafeZzim != null) {
            if (!zzff.zzds()) {
                zzbVar = new zzb(unsafeZzim);
            } else if (zZzk) {
                zzbVar = new zzc(unsafeZzim);
            } else if (zZzk2) {
                zzbVar = new zza(unsafeZzim);
            }
        }
        zzabg = zzbVar;
        zzabh = zzio();
        zztg = zzin();
        long jZzi = zzi(byte[].class);
        zzabi = jZzi;
        zzabj = zzi(boolean[].class);
        zzabk = zzj(boolean[].class);
        zzabl = zzi(int[].class);
        zzabm = zzj(int[].class);
        zzabn = zzi(long[].class);
        zzabo = zzj(long[].class);
        zzabp = zzi(float[].class);
        zzabq = zzj(float[].class);
        zzabr = zzi(double[].class);
        zzabs = zzj(double[].class);
        zzabt = zzi(Object[].class);
        zzabu = zzj(Object[].class);
        Field fieldZzip = zzip();
        zzabv = (fieldZzip == null || zzbVar == null) ? -1L : zzbVar.zzaca.objectFieldOffset(fieldZzip);
        zzabw = (int) (jZzi & 7);
        zzabx = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zzju() {
    }

    static void zza(Object obj, long j11, long j12) {
        zzabg.zza(obj, j11, j12);
    }

    static void zzb(Object obj, long j11, int i11) {
        zzabg.zzb(obj, j11, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzc(Object obj, long j11, boolean z11) {
        zzb(obj, j11, z11 ? (byte) 1 : (byte) 0);
    }

    static <T> T zzh(Class<T> cls) {
        try {
            return (T) zzzi.allocateInstance(cls);
        } catch (InstantiationException e11) {
            throw new IllegalStateException(e11);
        }
    }

    private static int zzi(Class<?> cls) {
        if (zztg) {
            return zzabg.zzaca.arrayBaseOffset(cls);
        }
        return -1;
    }

    static boolean zzik() {
        return zztg;
    }

    static boolean zzil() {
        return zzabh;
    }

    static Unsafe zzim() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzjw());
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean zzin() {
        Unsafe unsafe = zzzi;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            if (zzff.zzds()) {
                return true;
            }
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th2) {
            Logger logger2 = logger;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th2);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 71);
            sb2.append("platform method missing - proto runtime falling back to safer methods: ");
            sb2.append(strValueOf);
            logger2.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", sb2.toString());
            return false;
        }
    }

    private static boolean zzio() {
        Unsafe unsafe = zzzi;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (zzip() == null) {
                return false;
            }
            if (zzff.zzds()) {
                return true;
            }
            cls.getMethod("getByte", cls2);
            cls.getMethod("putByte", cls2, Byte.TYPE);
            cls.getMethod("getInt", cls2);
            cls.getMethod("putInt", cls2, Integer.TYPE);
            cls.getMethod("getLong", cls2);
            cls.getMethod("putLong", cls2, cls2);
            cls.getMethod("copyMemory", cls2, cls2, cls2);
            cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
            return true;
        } catch (Throwable th2) {
            Logger logger2 = logger;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th2);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 71);
            sb2.append("platform method missing - proto runtime falling back to safer methods: ");
            sb2.append(strValueOf);
            logger2.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb2.toString());
            return false;
        }
    }

    private static Field zzip() {
        Field fieldZzb;
        if (zzff.zzds() && (fieldZzb = zzb(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldZzb;
        }
        Field fieldZzb2 = zzb(Buffer.class, "address");
        if (fieldZzb2 == null || fieldZzb2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZzb2;
    }

    private static int zzj(Class<?> cls) {
        if (zztg) {
            return zzabg.zzaca.arrayIndexScale(cls);
        }
        return -1;
    }

    static int zzk(Object obj, long j11) {
        return zzabg.zzk(obj, j11);
    }

    static long zzl(Object obj, long j11) {
        return zzabg.zzl(obj, j11);
    }

    static boolean zzm(Object obj, long j11) {
        return zzabg.zzm(obj, j11);
    }

    static float zzn(Object obj, long j11) {
        return zzabg.zzn(obj, j11);
    }

    static double zzo(Object obj, long j11) {
        return zzabg.zzo(obj, j11);
    }

    static Object zzp(Object obj, long j11) {
        return zzabg.zzaca.getObject(obj, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte zzq(Object obj, long j11) {
        return (byte) (zzk(obj, (-4) & j11) >>> ((int) (((~j11) & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte zzr(Object obj, long j11) {
        return (byte) (zzk(obj, (-4) & j11) >>> ((int) ((j11 & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzs(Object obj, long j11) {
        return zzq(obj, j11) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzt(Object obj, long j11) {
        return zzr(obj, j11) != 0;
    }

    static void zza(Object obj, long j11, boolean z11) {
        zzabg.zza(obj, j11, z11);
    }

    private static Field zzb(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean zzk(Class<?> cls) {
        if (!zzff.zzds()) {
            return false;
        }
        try {
            Class<?> cls2 = zzsb;
            Class<?> cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class<?> cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    static final class zza extends zzd {
        zza(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final void zza(Object obj, long j11, boolean z11) {
            if (zzju.zzabx) {
                zzju.zzb(obj, j11, z11);
            } else {
                zzju.zzc(obj, j11, z11);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final void zze(Object obj, long j11, byte b11) {
            if (zzju.zzabx) {
                zzju.zza(obj, j11, b11);
            } else {
                zzju.zzb(obj, j11, b11);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final boolean zzm(Object obj, long j11) {
            return zzju.zzabx ? zzju.zzs(obj, j11) : zzju.zzt(obj, j11);
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final float zzn(Object obj, long j11) {
            return Float.intBitsToFloat(zzk(obj, j11));
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final double zzo(Object obj, long j11) {
            return Double.longBitsToDouble(zzl(obj, j11));
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final byte zzy(Object obj, long j11) {
            return zzju.zzabx ? zzju.zzq(obj, j11) : zzju.zzr(obj, j11);
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final void zza(Object obj, long j11, float f11) {
            zzb(obj, j11, Float.floatToIntBits(f11));
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final void zza(Object obj, long j11, double d11) {
            zza(obj, j11, Double.doubleToLongBits(d11));
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
    static final class zzc extends zzd {
        zzc(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final void zza(Object obj, long j11, boolean z11) {
            if (zzju.zzabx) {
                zzju.zzb(obj, j11, z11);
            } else {
                zzju.zzc(obj, j11, z11);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final void zze(Object obj, long j11, byte b11) {
            if (zzju.zzabx) {
                zzju.zza(obj, j11, b11);
            } else {
                zzju.zzb(obj, j11, b11);
            }
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final boolean zzm(Object obj, long j11) {
            return zzju.zzabx ? zzju.zzs(obj, j11) : zzju.zzt(obj, j11);
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final float zzn(Object obj, long j11) {
            return Float.intBitsToFloat(zzk(obj, j11));
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final double zzo(Object obj, long j11) {
            return Double.longBitsToDouble(zzl(obj, j11));
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final byte zzy(Object obj, long j11) {
            return zzju.zzabx ? zzju.zzq(obj, j11) : zzju.zzr(obj, j11);
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final void zza(Object obj, long j11, float f11) {
            zzb(obj, j11, Float.floatToIntBits(f11));
        }

        @Override // com.google.android.gms.internal.vision.zzju.zzd
        public final void zza(Object obj, long j11, double d11) {
            zza(obj, j11, Double.doubleToLongBits(d11));
        }
    }

    static void zza(Object obj, long j11, float f11) {
        zzabg.zza(obj, j11, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzb(Object obj, long j11, byte b11) {
        long j12 = (-4) & j11;
        int i11 = (((int) j11) & 3) << 3;
        zzb(obj, j12, ((255 & b11) << i11) | (zzk(obj, j12) & (~(255 << i11))));
    }

    static void zza(Object obj, long j11, double d11) {
        zzabg.zza(obj, j11, d11);
    }

    static void zza(Object obj, long j11, Object obj2) {
        zzabg.zzaca.putObject(obj, j11, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzb(Object obj, long j11, boolean z11) {
        zza(obj, j11, z11 ? (byte) 1 : (byte) 0);
    }

    static byte zza(byte[] bArr, long j11) {
        return zzabg.zzy(bArr, zzabi + j11);
    }

    static void zza(byte[] bArr, long j11, byte b11) {
        zzabg.zze(bArr, zzabi + j11, b11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(Object obj, long j11, byte b11) {
        long j12 = (-4) & j11;
        int iZzk = zzk(obj, j12);
        int i11 = ((~((int) j11)) & 3) << 3;
        zzb(obj, j12, ((255 & b11) << i11) | (iZzk & (~(255 << i11))));
    }
}
