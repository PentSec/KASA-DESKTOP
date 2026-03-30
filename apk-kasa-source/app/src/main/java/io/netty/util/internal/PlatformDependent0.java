package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.security.PrivilegedAction;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes7.dex */
@SuppressJava6Requirement(reason = "Unsafe access is guarded")
final class PlatformDependent0 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long ADDRESS_FIELD_OFFSET;
    private static final Method ALLOCATE_ARRAY_METHOD;
    private static final long BYTE_ARRAY_BASE_OFFSET;
    private static final Constructor<?> DIRECT_BUFFER_CONSTRUCTOR;
    private static final Throwable EXPLICIT_NO_UNSAFE_CAUSE;
    static final int HASH_CODE_ASCII_SEED = -1028477387;
    static final int HASH_CODE_C1 = -862048943;
    static final int HASH_CODE_C2 = 461845907;
    private static final Object INTERNAL_UNSAFE;
    private static final long INT_ARRAY_BASE_OFFSET;
    private static final long INT_ARRAY_INDEX_SCALE;
    private static final boolean IS_ANDROID;
    private static final boolean IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE;
    private static final int JAVA_VERSION;
    private static final long LONG_ARRAY_BASE_OFFSET;
    private static final long LONG_ARRAY_INDEX_SCALE;
    private static final boolean UNALIGNED;
    static final Unsafe UNSAFE;
    private static final long UNSAFE_COPY_THRESHOLD = 1048576;
    private static final Throwable UNSAFE_UNAVAILABILITY_CAUSE;
    private static final InternalLogger logger;

    static {
        final ByteBuffer byteBufferAllocateDirect;
        final Unsafe unsafe;
        Field field;
        long jAllocateMemory;
        Constructor<?> constructor;
        boolean zBooleanValue;
        Object obj;
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) PlatformDependent0.class);
        logger = internalLoggerFactory;
        Throwable thExplicitNoUnsafeCause0 = explicitNoUnsafeCause0();
        EXPLICIT_NO_UNSAFE_CAUSE = thExplicitNoUnsafeCause0;
        JAVA_VERSION = javaVersion0();
        IS_ANDROID = isAndroid0();
        IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE = explicitTryReflectionSetAccessible0();
        Method method = null;
        Object obj2 = null;
        method = null;
        method = null;
        method = null;
        if (thExplicitNoUnsafeCause0 != null) {
            byteBufferAllocateDirect = null;
            unsafe = null;
            field = null;
        } else {
            byteBufferAllocateDirect = ByteBuffer.allocateDirect(1);
            Object objDoPrivileged = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent0.1
                @Override // java.security.PrivilegedAction
                public Object run() {
                    try {
                        Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
                        Throwable thTrySetAccessible = ReflectionUtil.trySetAccessible(declaredField, false);
                        return thTrySetAccessible != null ? thTrySetAccessible : declaredField.get(null);
                    } catch (IllegalAccessException e11) {
                        return e11;
                    } catch (NoClassDefFoundError e12) {
                        return e12;
                    } catch (NoSuchFieldException e13) {
                        return e13;
                    } catch (SecurityException e14) {
                        return e14;
                    }
                }
            });
            if (objDoPrivileged instanceof Throwable) {
                thExplicitNoUnsafeCause0 = (Throwable) objDoPrivileged;
                internalLoggerFactory.debug("sun.misc.Unsafe.theUnsafe: unavailable", thExplicitNoUnsafeCause0);
                unsafe = null;
            } else {
                unsafe = (Unsafe) objDoPrivileged;
                internalLoggerFactory.debug("sun.misc.Unsafe.theUnsafe: available");
            }
            if (unsafe != null) {
                Object objDoPrivileged2 = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent0.2
                    @Override // java.security.PrivilegedAction
                    public Object run() {
                        try {
                            Class<?> cls = unsafe.getClass();
                            Class<?> cls2 = Long.TYPE;
                            cls.getDeclaredMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                            return null;
                        } catch (NoSuchMethodException e11) {
                            return e11;
                        } catch (SecurityException e12) {
                            return e12;
                        }
                    }
                });
                if (objDoPrivileged2 == null) {
                    internalLoggerFactory.debug("sun.misc.Unsafe.copyMemory: available");
                } else {
                    thExplicitNoUnsafeCause0 = (Throwable) objDoPrivileged2;
                    internalLoggerFactory.debug("sun.misc.Unsafe.copyMemory: unavailable", thExplicitNoUnsafeCause0);
                    unsafe = null;
                }
            }
            if (unsafe != null) {
                Object objDoPrivileged3 = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent0.3
                    @Override // java.security.PrivilegedAction
                    public Object run() {
                        try {
                            Field declaredField = Buffer.class.getDeclaredField("address");
                            if (unsafe.getLong(byteBufferAllocateDirect, unsafe.objectFieldOffset(declaredField)) == 0) {
                                return null;
                            }
                            return declaredField;
                        } catch (NoSuchFieldException e11) {
                            return e11;
                        } catch (SecurityException e12) {
                            return e12;
                        }
                    }
                });
                if (objDoPrivileged3 instanceof Field) {
                    field = (Field) objDoPrivileged3;
                    internalLoggerFactory.debug("java.nio.Buffer.address: available");
                } else {
                    Throwable th2 = (Throwable) objDoPrivileged3;
                    internalLoggerFactory.debug("java.nio.Buffer.address: unavailable", th2);
                    unsafe = null;
                    thExplicitNoUnsafeCause0 = th2;
                    field = null;
                }
            } else {
                field = null;
            }
            if (unsafe != null) {
                long jArrayIndexScale = unsafe.arrayIndexScale(byte[].class);
                if (jArrayIndexScale != 1) {
                    internalLoggerFactory.debug("unsafe.arrayIndexScale is {} (expected: 1). Not using unsafe.", Long.valueOf(jArrayIndexScale));
                    thExplicitNoUnsafeCause0 = new UnsupportedOperationException("Unexpected unsafe.arrayIndexScale");
                    unsafe = null;
                }
            }
        }
        UNSAFE_UNAVAILABILITY_CAUSE = thExplicitNoUnsafeCause0;
        UNSAFE = unsafe;
        if (unsafe == null) {
            ADDRESS_FIELD_OFFSET = -1L;
            BYTE_ARRAY_BASE_OFFSET = -1L;
            LONG_ARRAY_BASE_OFFSET = -1L;
            LONG_ARRAY_INDEX_SCALE = -1L;
            INT_ARRAY_BASE_OFFSET = -1L;
            INT_ARRAY_INDEX_SCALE = -1L;
            UNALIGNED = false;
            DIRECT_BUFFER_CONSTRUCTOR = null;
            ALLOCATE_ARRAY_METHOD = null;
        } else {
            try {
                Object objDoPrivileged4 = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent0.4
                    @Override // java.security.PrivilegedAction
                    public Object run() {
                        try {
                            Constructor<?> declaredConstructor = byteBufferAllocateDirect.getClass().getDeclaredConstructor(Long.TYPE, Integer.TYPE);
                            Throwable thTrySetAccessible = ReflectionUtil.trySetAccessible(declaredConstructor, true);
                            return thTrySetAccessible != null ? thTrySetAccessible : declaredConstructor;
                        } catch (NoSuchMethodException e11) {
                            return e11;
                        } catch (SecurityException e12) {
                            return e12;
                        }
                    }
                });
                if (objDoPrivileged4 instanceof Constructor) {
                    jAllocateMemory = unsafe.allocateMemory(1L);
                    try {
                        ((Constructor) objDoPrivileged4).newInstance(Long.valueOf(jAllocateMemory), 1);
                        constructor = (Constructor) objDoPrivileged4;
                        internalLoggerFactory.debug("direct buffer constructor: available");
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        constructor = null;
                    } catch (Throwable th3) {
                        th = th3;
                        if (jAllocateMemory != -1) {
                            UNSAFE.freeMemory(jAllocateMemory);
                        }
                        throw th;
                    }
                } else {
                    internalLoggerFactory.debug("direct buffer constructor: unavailable", (Throwable) objDoPrivileged4);
                    constructor = null;
                    jAllocateMemory = -1;
                }
                if (jAllocateMemory != -1) {
                    UNSAFE.freeMemory(jAllocateMemory);
                }
                DIRECT_BUFFER_CONSTRUCTOR = constructor;
                ADDRESS_FIELD_OFFSET = objectFieldOffset(field);
                Unsafe unsafe2 = UNSAFE;
                BYTE_ARRAY_BASE_OFFSET = unsafe2.arrayBaseOffset(byte[].class);
                INT_ARRAY_BASE_OFFSET = unsafe2.arrayBaseOffset(int[].class);
                INT_ARRAY_INDEX_SCALE = unsafe2.arrayIndexScale(int[].class);
                LONG_ARRAY_BASE_OFFSET = unsafe2.arrayBaseOffset(long[].class);
                LONG_ARRAY_INDEX_SCALE = unsafe2.arrayIndexScale(long[].class);
                Object objDoPrivileged5 = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent0.5
                    @Override // java.security.PrivilegedAction
                    public Object run() {
                        try {
                            Class<?> cls = Class.forName("java.nio.Bits", false, PlatformDependent0.getSystemClassLoader());
                            int iJavaVersion = PlatformDependent0.javaVersion();
                            if (iJavaVersion >= 9) {
                                try {
                                    Field declaredField = cls.getDeclaredField(iJavaVersion >= 11 ? "UNALIGNED" : "unaligned");
                                    if (declaredField.getType() == Boolean.TYPE) {
                                        Unsafe unsafe3 = PlatformDependent0.UNSAFE;
                                        return Boolean.valueOf(unsafe3.getBoolean(unsafe3.staticFieldBase(declaredField), unsafe3.staticFieldOffset(declaredField)));
                                    }
                                } catch (NoSuchFieldException unused2) {
                                }
                            }
                            Method declaredMethod = cls.getDeclaredMethod("unaligned", new Class[0]);
                            Throwable thTrySetAccessible = ReflectionUtil.trySetAccessible(declaredMethod, true);
                            return thTrySetAccessible != null ? thTrySetAccessible : declaredMethod.invoke(null, new Object[0]);
                        } catch (ClassNotFoundException e11) {
                            return e11;
                        } catch (IllegalAccessException e12) {
                            return e12;
                        } catch (NoSuchMethodException e13) {
                            return e13;
                        } catch (SecurityException e14) {
                            return e14;
                        } catch (InvocationTargetException e15) {
                            return e15;
                        }
                    }
                });
                if (objDoPrivileged5 instanceof Boolean) {
                    zBooleanValue = ((Boolean) objDoPrivileged5).booleanValue();
                    logger.debug("java.nio.Bits.unaligned: available, {}", Boolean.valueOf(zBooleanValue));
                } else {
                    boolean zMatches = SystemPropertyUtil.get("os.arch", "").matches("^(i[3-6]86|x86(_64)?|x64|amd64)$");
                    logger.debug("java.nio.Bits.unaligned: unavailable {}", Boolean.valueOf(zMatches), (Throwable) objDoPrivileged5);
                    zBooleanValue = zMatches;
                }
                UNALIGNED = zBooleanValue;
                if (javaVersion() >= 9) {
                    final Object objDoPrivileged6 = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent0.6
                        @Override // java.security.PrivilegedAction
                        public Object run() {
                            try {
                                return PlatformDependent0.getClassLoader(PlatformDependent0.class).loadClass("jdk.internal.misc.Unsafe").getDeclaredMethod("getUnsafe", new Class[0]).invoke(null, new Object[0]);
                            } catch (Throwable th4) {
                                return th4;
                            }
                        }
                    });
                    if (objDoPrivileged6 instanceof Throwable) {
                        obj = null;
                    } else {
                        Object objDoPrivileged7 = AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: io.netty.util.internal.PlatformDependent0.7
                            @Override // java.security.PrivilegedAction
                            public Object run() {
                                try {
                                    return objDoPrivileged6.getClass().getDeclaredMethod("allocateUninitializedArray", Class.class, Integer.TYPE);
                                } catch (NoSuchMethodException e11) {
                                    return e11;
                                } catch (SecurityException e12) {
                                    return e12;
                                }
                            }
                        });
                        if (objDoPrivileged7 instanceof Method) {
                            try {
                                Method method2 = (Method) objDoPrivileged7;
                                obj = objDoPrivileged6;
                                objDoPrivileged6 = objDoPrivileged7;
                                method = method2;
                            } catch (IllegalAccessException | InvocationTargetException e11) {
                                obj = objDoPrivileged6;
                                objDoPrivileged6 = e11;
                            }
                        } else {
                            obj = objDoPrivileged6;
                            objDoPrivileged6 = objDoPrivileged7;
                        }
                    }
                    if (objDoPrivileged6 instanceof Throwable) {
                        logger.debug("jdk.internal.misc.Unsafe.allocateUninitializedArray(int): unavailable", (Throwable) objDoPrivileged6);
                    } else {
                        logger.debug("jdk.internal.misc.Unsafe.allocateUninitializedArray(int): available");
                    }
                } else {
                    logger.debug("jdk.internal.misc.Unsafe.allocateUninitializedArray(int): unavailable prior to Java9");
                    obj = null;
                }
                ALLOCATE_ARRAY_METHOD = method;
                obj2 = obj;
            } catch (Throwable th4) {
                th = th4;
                jAllocateMemory = -1;
            }
        }
        INTERNAL_UNSAFE = obj2;
        logger.debug("java.nio.DirectByteBuffer.<init>(long, int): {}", DIRECT_BUFFER_CONSTRUCTOR != null ? "available" : "unavailable");
    }

    private PlatformDependent0() {
    }

    static int addressSize() {
        return UNSAFE.addressSize();
    }

    static ByteBuffer allocateDirectNoCleaner(int i11) {
        return newDirectBuffer(UNSAFE.allocateMemory(Math.max(1, i11)), i11);
    }

    static long allocateMemory(long j11) {
        return UNSAFE.allocateMemory(j11);
    }

    static byte[] allocateUninitializedArray(int i11) {
        try {
            return (byte[]) ALLOCATE_ARRAY_METHOD.invoke(INTERNAL_UNSAFE, Byte.TYPE, Integer.valueOf(i11));
        } catch (IllegalAccessException e11) {
            throw new Error(e11);
        } catch (InvocationTargetException e12) {
            throw new Error(e12);
        }
    }

    static long byteArrayBaseOffset() {
        return BYTE_ARRAY_BASE_OFFSET;
    }

    static void copyMemory(long j11, long j12, long j13) {
        if (javaVersion() <= 8) {
            copyMemoryWithSafePointPolling(j11, j12, j13);
        } else {
            UNSAFE.copyMemory(j11, j12, j13);
        }
    }

    private static void copyMemoryWithSafePointPolling(long j11, long j12, long j13) {
        while (j13 > 0) {
            long jMin = Math.min(j13, 1048576L);
            UNSAFE.copyMemory(j11, j12, jMin);
            j13 -= jMin;
            j11 += jMin;
            j12 += jMin;
        }
    }

    static long directBufferAddress(ByteBuffer byteBuffer) {
        return getLong(byteBuffer, ADDRESS_FIELD_OFFSET);
    }

    static boolean equals(byte[] bArr, int i11, byte[] bArr2, int i12, int i13) {
        int i14 = i13 & 7;
        long j11 = BYTE_ARRAY_BASE_OFFSET + ((long) i11);
        long j12 = i12 - i11;
        if (i13 >= 8) {
            long j13 = ((long) i14) + j11;
            long j14 = (j11 - 8) + ((long) i13);
            while (j14 >= j13) {
                Unsafe unsafe = UNSAFE;
                long j15 = j13;
                if (unsafe.getLong(bArr, j14) != unsafe.getLong(bArr2, j14 + j12)) {
                    return false;
                }
                j14 -= 8;
                j13 = j15;
            }
        }
        if (i14 >= 4) {
            i14 -= 4;
            long j16 = ((long) i14) + j11;
            Unsafe unsafe2 = UNSAFE;
            if (unsafe2.getInt(bArr, j16) != unsafe2.getInt(bArr2, j16 + j12)) {
                return false;
            }
        }
        long j17 = j12 + j11;
        if (i14 >= 2) {
            Unsafe unsafe3 = UNSAFE;
            return unsafe3.getChar(bArr, j11) == unsafe3.getChar(bArr2, j17) && (i14 == 2 || unsafe3.getByte(bArr, j11 + 2) == unsafe3.getByte(bArr2, j17 + 2));
        }
        if (i14 != 0) {
            Unsafe unsafe4 = UNSAFE;
            if (unsafe4.getByte(bArr, j11) != unsafe4.getByte(bArr2, j17)) {
                return false;
            }
        }
        return true;
    }

    static int equalsConstantTime(byte[] bArr, int i11, byte[] bArr2, int i12, int i13) {
        long j11 = i13 & 7;
        long j12 = BYTE_ARRAY_BASE_OFFSET + ((long) i11);
        long j13 = j12 + j11;
        long j14 = i12 - i11;
        long j15 = 0;
        for (long j16 = (j12 - 8) + ((long) i13); j16 >= j13; j16 -= 8) {
            Unsafe unsafe = UNSAFE;
            j15 |= unsafe.getLong(bArr, j16) ^ unsafe.getLong(bArr2, j16 + j14);
        }
        if (j11 >= 4) {
            Unsafe unsafe2 = UNSAFE;
            j15 |= (long) (unsafe2.getInt(bArr2, j12 + j14) ^ unsafe2.getInt(bArr, j12));
            j11 -= 4;
        }
        if (j11 >= 2) {
            long j17 = j13 - j11;
            Unsafe unsafe3 = UNSAFE;
            j15 |= (long) (unsafe3.getChar(bArr2, j17 + j14) ^ unsafe3.getChar(bArr, j17));
            j11 -= 2;
        }
        if (j11 == 1) {
            long j18 = j13 - 1;
            Unsafe unsafe4 = UNSAFE;
            j15 |= (long) (unsafe4.getByte(bArr, j18) ^ unsafe4.getByte(bArr2, j18 + j14));
        }
        return ConstantTimeUtils.equalsConstantTime(j15, 0L);
    }

    private static Throwable explicitNoUnsafeCause0() {
        boolean z11 = SystemPropertyUtil.getBoolean("io.netty.noUnsafe", false);
        InternalLogger internalLogger = logger;
        internalLogger.debug("-Dio.netty.noUnsafe: {}", Boolean.valueOf(z11));
        if (z11) {
            internalLogger.debug("sun.misc.Unsafe: unavailable (io.netty.noUnsafe)");
            return new UnsupportedOperationException("sun.misc.Unsafe: unavailable (io.netty.noUnsafe)");
        }
        String str = SystemPropertyUtil.contains("io.netty.tryUnsafe") ? "io.netty.tryUnsafe" : "org.jboss.netty.tryUnsafe";
        if (SystemPropertyUtil.getBoolean(str, true)) {
            return null;
        }
        String str2 = "sun.misc.Unsafe: unavailable (" + str + ")";
        internalLogger.debug(str2);
        return new UnsupportedOperationException(str2);
    }

    private static boolean explicitTryReflectionSetAccessible0() {
        return SystemPropertyUtil.getBoolean("io.netty.tryReflectionSetAccessible", javaVersion() < 9);
    }

    static void freeMemory(long j11) {
        UNSAFE.freeMemory(j11);
    }

    static byte getByte(long j11) {
        return UNSAFE.getByte(j11);
    }

    static ClassLoader getClassLoader(final Class<?> cls) {
        return System.getSecurityManager() == null ? cls.getClassLoader() : (ClassLoader) AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() { // from class: io.netty.util.internal.PlatformDependent0.8
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.security.PrivilegedAction
            public ClassLoader run() {
                return cls.getClassLoader();
            }
        });
    }

    static ClassLoader getContextClassLoader() {
        return System.getSecurityManager() == null ? Thread.currentThread().getContextClassLoader() : (ClassLoader) AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() { // from class: io.netty.util.internal.PlatformDependent0.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.security.PrivilegedAction
            public ClassLoader run() {
                return Thread.currentThread().getContextClassLoader();
            }
        });
    }

    static int getInt(Object obj, long j11) {
        return UNSAFE.getInt(obj, j11);
    }

    private static long getLong(Object obj, long j11) {
        return UNSAFE.getLong(obj, j11);
    }

    static Object getObject(Object obj, long j11) {
        return UNSAFE.getObject(obj, j11);
    }

    static short getShort(long j11) {
        return UNSAFE.getShort(j11);
    }

    static ClassLoader getSystemClassLoader() {
        return System.getSecurityManager() == null ? ClassLoader.getSystemClassLoader() : (ClassLoader) AccessController.doPrivileged(new PrivilegedAction<ClassLoader>() { // from class: io.netty.util.internal.PlatformDependent0.10
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.security.PrivilegedAction
            public ClassLoader run() {
                return ClassLoader.getSystemClassLoader();
            }
        });
    }

    static Throwable getUnsafeUnavailabilityCause() {
        return UNSAFE_UNAVAILABILITY_CAUSE;
    }

    static boolean hasAllocateArrayMethod() {
        return ALLOCATE_ARRAY_METHOD != null;
    }

    static boolean hasDirectBufferNoCleanerConstructor() {
        return DIRECT_BUFFER_CONSTRUCTOR != null;
    }

    static boolean hasUnsafe() {
        return UNSAFE != null;
    }

    static int hashCodeAscii(byte[] bArr, int i11, int i12) {
        int i13;
        long j11 = BYTE_ARRAY_BASE_OFFSET + ((long) i11);
        int i14 = i12 & 7;
        long j12 = ((long) i14) + j11;
        int iHashCodeAsciiSanitize = HASH_CODE_ASCII_SEED;
        for (long j13 = (j11 - 8) + ((long) i12); j13 >= j12; j13 -= 8) {
            iHashCodeAsciiSanitize = hashCodeAsciiCompute(UNSAFE.getLong(bArr, j13), iHashCodeAsciiSanitize);
        }
        if (i14 == 0) {
            return iHashCodeAsciiSanitize;
        }
        boolean z11 = (i14 != 2) & (i14 != 4) & (i14 != 6);
        int i15 = HASH_CODE_C2;
        if (z11) {
            iHashCodeAsciiSanitize = (iHashCodeAsciiSanitize * HASH_CODE_C1) + hashCodeAsciiSanitize(UNSAFE.getByte(bArr, j11));
            j11++;
            i13 = HASH_CODE_C2;
        } else {
            i13 = HASH_CODE_C1;
        }
        if ((i14 != 5) & (i14 != 1) & (i14 != 4)) {
            iHashCodeAsciiSanitize = (iHashCodeAsciiSanitize * i13) + hashCodeAsciiSanitize(UNSAFE.getShort(bArr, j11));
            if (i13 != HASH_CODE_C1) {
                i15 = HASH_CODE_C1;
            }
            j11 += 2;
            i13 = i15;
        }
        return i14 >= 4 ? (iHashCodeAsciiSanitize * i13) + hashCodeAsciiSanitize(UNSAFE.getInt(bArr, j11)) : iHashCodeAsciiSanitize;
    }

    static int hashCodeAsciiCompute(long j11, int i11) {
        return (i11 * HASH_CODE_C1) + (hashCodeAsciiSanitize((int) j11) * HASH_CODE_C2) + ((int) ((j11 & 2242545357458243584L) >>> 32));
    }

    static int hashCodeAsciiSanitize(byte b11) {
        return b11 & 31;
    }

    static boolean isAndroid() {
        return IS_ANDROID;
    }

    private static boolean isAndroid0() {
        boolean zEquals = "Dalvik".equals(SystemPropertyUtil.get("java.vm.name"));
        if (zEquals) {
            logger.debug("Platform: Android");
        }
        return zEquals;
    }

    static boolean isExplicitNoUnsafe() {
        return EXPLICIT_NO_UNSAFE_CAUSE != null;
    }

    static boolean isExplicitTryReflectionSetAccessible() {
        return IS_EXPLICIT_TRY_REFLECTION_SET_ACCESSIBLE;
    }

    static boolean isUnaligned() {
        return UNALIGNED;
    }

    static boolean isZero(byte[] bArr, int i11, int i12) {
        if (i12 <= 0) {
            return true;
        }
        long j11 = BYTE_ARRAY_BASE_OFFSET + ((long) i11);
        int i13 = i12 & 7;
        long j12 = ((long) i13) + j11;
        for (long j13 = (j11 - 8) + ((long) i12); j13 >= j12; j13 -= 8) {
            if (UNSAFE.getLong(bArr, j13) != 0) {
                return false;
            }
        }
        if (i13 >= 4) {
            i13 -= 4;
            if (UNSAFE.getInt(bArr, ((long) i13) + j11) != 0) {
                return false;
            }
        }
        return i13 >= 2 ? UNSAFE.getChar(bArr, j11) == 0 && (i13 == 2 || bArr[i11 + 2] == 0) : bArr[i11] == 0;
    }

    static int javaVersion() {
        return JAVA_VERSION;
    }

    private static int javaVersion0() {
        int iMajorVersionFromJavaSpecificationVersion = isAndroid0() ? 6 : majorVersionFromJavaSpecificationVersion();
        logger.debug("Java version: {}", Integer.valueOf(iMajorVersionFromJavaSpecificationVersion));
        return iMajorVersionFromJavaSpecificationVersion;
    }

    static int majorVersion(String str) {
        String[] strArrSplit = str.split("\\.");
        int[] iArr = new int[strArrSplit.length];
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            iArr[i11] = Integer.parseInt(strArrSplit[i11]);
        }
        int i12 = iArr[0];
        return i12 == 1 ? iArr[1] : i12;
    }

    static int majorVersionFromJavaSpecificationVersion() {
        return majorVersion(SystemPropertyUtil.get("java.specification.version", "1.6"));
    }

    static ByteBuffer newDirectBuffer(long j11, int i11) {
        ObjectUtil.checkPositiveOrZero(i11, "capacity");
        try {
            return (ByteBuffer) DIRECT_BUFFER_CONSTRUCTOR.newInstance(Long.valueOf(j11), Integer.valueOf(i11));
        } catch (Throwable th2) {
            if (th2 instanceof Error) {
                throw th2;
            }
            throw new Error(th2);
        }
    }

    static long objectFieldOffset(Field field) {
        return UNSAFE.objectFieldOffset(field);
    }

    static void putByte(long j11, byte b11) {
        UNSAFE.putByte(j11, b11);
    }

    static void putInt(long j11, int i11) {
        UNSAFE.putInt(j11, i11);
    }

    static void putLong(long j11, long j12) {
        UNSAFE.putLong(j11, j12);
    }

    static void putObject(Object obj, long j11, Object obj2) {
        UNSAFE.putObject(obj, j11, obj2);
    }

    static void putShort(long j11, short s11) {
        UNSAFE.putShort(j11, s11);
    }

    static ByteBuffer reallocateDirectNoCleaner(ByteBuffer byteBuffer, int i11) {
        return newDirectBuffer(UNSAFE.reallocateMemory(directBufferAddress(byteBuffer), i11), i11);
    }

    static long reallocateMemory(long j11, long j12) {
        return UNSAFE.reallocateMemory(j11, j12);
    }

    static void setMemory(long j11, long j12, byte b11) {
        UNSAFE.setMemory(j11, j12, b11);
    }

    static void throwException(Throwable th2) {
        UNSAFE.throwException((Throwable) ObjectUtil.checkNotNull(th2, "cause"));
    }

    static boolean unalignedAccess() {
        return UNALIGNED;
    }

    static byte getByte(byte[] bArr, int i11) {
        return UNSAFE.getByte(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i11));
    }

    static int getInt(long j11) {
        return UNSAFE.getInt(j11);
    }

    static long getLong(long j11) {
        return UNSAFE.getLong(j11);
    }

    static short getShort(byte[] bArr, int i11) {
        return UNSAFE.getShort(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i11));
    }

    static int hashCodeAsciiSanitize(int i11) {
        return i11 & 522133279;
    }

    static void putByte(byte[] bArr, int i11, byte b11) {
        UNSAFE.putByte(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i11), b11);
    }

    static void putInt(byte[] bArr, int i11, int i12) {
        UNSAFE.putInt(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i11), i12);
    }

    static void putLong(byte[] bArr, int i11, long j11) {
        UNSAFE.putLong(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i11), j11);
    }

    static void putShort(byte[] bArr, int i11, short s11) {
        UNSAFE.putShort(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i11), s11);
    }

    static void setMemory(Object obj, long j11, long j12, byte b11) {
        UNSAFE.setMemory(obj, j11, j12, b11);
    }

    private static void copyMemoryWithSafePointPolling(Object obj, long j11, Object obj2, long j12, long j13) {
        long j14 = j11;
        long j15 = j12;
        long j16 = j13;
        while (j16 > 0) {
            long jMin = Math.min(j16, 1048576L);
            UNSAFE.copyMemory(obj, j14, obj2, j15, jMin);
            j16 -= jMin;
            j14 += jMin;
            j15 += jMin;
        }
    }

    static byte getByte(byte[] bArr, long j11) {
        return UNSAFE.getByte(bArr, BYTE_ARRAY_BASE_OFFSET + j11);
    }

    static int getInt(byte[] bArr, int i11) {
        return UNSAFE.getInt(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i11));
    }

    static long getLong(byte[] bArr, int i11) {
        return UNSAFE.getLong(bArr, BYTE_ARRAY_BASE_OFFSET + ((long) i11));
    }

    static int hashCodeAsciiSanitize(short s11) {
        return s11 & 7967;
    }

    static void copyMemory(Object obj, long j11, Object obj2, long j12, long j13) {
        if (javaVersion() <= 8) {
            copyMemoryWithSafePointPolling(obj, j11, obj2, j12, j13);
        } else {
            UNSAFE.copyMemory(obj, j11, obj2, j12, j13);
        }
    }

    static int getInt(int[] iArr, long j11) {
        return UNSAFE.getInt(iArr, INT_ARRAY_BASE_OFFSET + (INT_ARRAY_INDEX_SCALE * j11));
    }

    static long getLong(long[] jArr, long j11) {
        return UNSAFE.getLong(jArr, LONG_ARRAY_BASE_OFFSET + (LONG_ARRAY_INDEX_SCALE * j11));
    }
}
