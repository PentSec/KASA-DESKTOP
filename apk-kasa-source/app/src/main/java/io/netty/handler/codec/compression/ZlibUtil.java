package io.netty.handler.codec.compression;

import com.jcraft.jzlib.Deflater;
import com.jcraft.jzlib.Inflater;
import com.jcraft.jzlib.JZlib;

/* JADX INFO: loaded from: classes7.dex */
final class ZlibUtil {

    /* JADX INFO: renamed from: io.netty.handler.codec.compression.ZlibUtil$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper;

        static {
            int[] iArr = new int[ZlibWrapper.values().length];
            $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper = iArr;
            try {
                iArr[ZlibWrapper.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[ZlibWrapper.ZLIB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[ZlibWrapper.GZIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[ZlibWrapper.ZLIB_OR_NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private ZlibUtil() {
    }

    static JZlib.WrapperType convertWrapperType(ZlibWrapper zlibWrapper) {
        int i11 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[zlibWrapper.ordinal()];
        if (i11 == 1) {
            return JZlib.W_NONE;
        }
        if (i11 == 2) {
            return JZlib.W_ZLIB;
        }
        if (i11 == 3) {
            return JZlib.W_GZIP;
        }
        if (i11 == 4) {
            return JZlib.W_ANY;
        }
        throw new Error();
    }

    static CompressionException deflaterException(Deflater deflater, String str, int i11) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" (");
        sb2.append(i11);
        sb2.append(')');
        if (deflater.msg != null) {
            str2 = ": " + deflater.msg;
        } else {
            str2 = "";
        }
        sb2.append(str2);
        return new CompressionException(sb2.toString());
    }

    static void fail(Inflater inflater, String str, int i11) {
        throw inflaterException(inflater, str, i11);
    }

    static DecompressionException inflaterException(Inflater inflater, String str, int i11) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" (");
        sb2.append(i11);
        sb2.append(')');
        if (inflater.msg != null) {
            str2 = ": " + inflater.msg;
        } else {
            str2 = "";
        }
        sb2.append(str2);
        return new DecompressionException(sb2.toString());
    }

    static int wrapperOverhead(ZlibWrapper zlibWrapper) {
        int i11 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[zlibWrapper.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 2;
        }
        if (i11 == 3) {
            return 10;
        }
        if (i11 == 4) {
            return 2;
        }
        throw new Error();
    }

    static void fail(Deflater deflater, String str, int i11) {
        throw deflaterException(deflater, str, i11);
    }
}
