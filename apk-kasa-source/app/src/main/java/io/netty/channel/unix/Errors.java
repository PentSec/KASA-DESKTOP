package io.netty.channel.unix;

import io.netty.util.internal.EmptyArrays;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.nio.channels.AlreadyConnectedException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.ConnectionPendingException;
import java.nio.channels.NotYetConnectedException;

/* JADX INFO: loaded from: classes7.dex */
public final class Errors {
    public static final int ERRNO_ENOENT_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoENOENT();
    public static final int ERRNO_ENOTCONN_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoENOTCONN();
    public static final int ERRNO_EBADF_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoEBADF();
    public static final int ERRNO_EPIPE_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoEPIPE();
    public static final int ERRNO_ECONNRESET_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoECONNRESET();
    public static final int ERRNO_EAGAIN_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoEAGAIN();
    public static final int ERRNO_EWOULDBLOCK_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoEWOULDBLOCK();
    public static final int ERRNO_EINPROGRESS_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errnoEINPROGRESS();
    public static final int ERROR_ECONNREFUSED_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errorECONNREFUSED();
    public static final int ERROR_EISCONN_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errorEISCONN();
    public static final int ERROR_EALREADY_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errorEALREADY();
    public static final int ERROR_ENETUNREACH_NEGATIVE = -ErrorsStaticallyReferencedJniMethods.errorENETUNREACH();
    private static final String[] ERRORS = new String[512];

    static final class NativeConnectException extends ConnectException {
        private static final long serialVersionUID = -5532328671712318161L;
        private final int expectedErr;

        NativeConnectException(String str, int i11) {
            super(str + "(..) failed: " + Errors.ERRORS[-i11]);
            this.expectedErr = i11;
        }

        int expectedErr() {
            return this.expectedErr;
        }
    }

    public static final class NativeIoException extends IOException {
        private static final long serialVersionUID = 8222160204268655526L;
        private final int expectedErr;
        private final boolean fillInStackTrace;

        public NativeIoException(String str, int i11) {
            this(str, i11, true);
        }

        public int expectedErr() {
            return this.expectedErr;
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            if (!this.fillInStackTrace) {
                return this;
            }
            return super.fillInStackTrace();
        }

        public NativeIoException(String str, int i11, boolean z11) {
            super(str + "(..) failed: " + Errors.ERRORS[-i11]);
            this.expectedErr = i11;
            this.fillInStackTrace = z11;
        }
    }

    static {
        int i11 = 0;
        while (true) {
            String[] strArr = ERRORS;
            if (i11 >= strArr.length) {
                return;
            }
            strArr[i11] = ErrorsStaticallyReferencedJniMethods.strError(i11);
            i11++;
        }
    }

    private Errors() {
    }

    @Deprecated
    public static int ioResult(String str, int i11, NativeIoException nativeIoException, ClosedChannelException closedChannelException) throws IOException {
        if (i11 == ERRNO_EAGAIN_NEGATIVE || i11 == ERRNO_EWOULDBLOCK_NEGATIVE) {
            return 0;
        }
        if (i11 == nativeIoException.expectedErr()) {
            throw nativeIoException;
        }
        if (i11 == ERRNO_EBADF_NEGATIVE) {
            throw closedChannelException;
        }
        if (i11 == ERRNO_ENOTCONN_NEGATIVE) {
            throw new NotYetConnectedException();
        }
        if (i11 == ERRNO_ENOENT_NEGATIVE) {
            throw new FileNotFoundException();
        }
        throw newIOException(str, i11);
    }

    public static NativeIoException newConnectionResetException(String str, int i11) {
        NativeIoException nativeIoException = new NativeIoException(str, i11, false);
        nativeIoException.setStackTrace(EmptyArrays.EMPTY_STACK_TRACE);
        return nativeIoException;
    }

    public static NativeIoException newIOException(String str, int i11) {
        return new NativeIoException(str, i11);
    }

    static void throwConnectException(String str, int i11) throws IOException {
        if (i11 == ERROR_EALREADY_NEGATIVE) {
            throw new ConnectionPendingException();
        }
        if (i11 == ERROR_ENETUNREACH_NEGATIVE) {
            throw new NoRouteToHostException();
        }
        if (i11 == ERROR_EISCONN_NEGATIVE) {
            throw new AlreadyConnectedException();
        }
        if (i11 == ERRNO_ENOENT_NEGATIVE) {
            throw new FileNotFoundException();
        }
        throw new ConnectException(str + "(..) failed: " + ERRORS[-i11]);
    }

    public static int ioResult(String str, int i11) throws IOException {
        if (i11 == ERRNO_EAGAIN_NEGATIVE || i11 == ERRNO_EWOULDBLOCK_NEGATIVE) {
            return 0;
        }
        if (i11 != ERRNO_EBADF_NEGATIVE) {
            if (i11 != ERRNO_ENOTCONN_NEGATIVE) {
                if (i11 == ERRNO_ENOENT_NEGATIVE) {
                    throw new FileNotFoundException();
                }
                throw new NativeIoException(str, i11, false);
            }
            throw new NotYetConnectedException();
        }
        throw new ClosedChannelException();
    }
}
