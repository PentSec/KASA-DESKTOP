package io.netty.channel.epoll;

import io.netty.channel.unix.FileDescriptor;
import io.netty.util.internal.SystemPropertyUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class Epoll {
    private static final Throwable UNAVAILABILITY_CAUSE;

    static {
        UnsupportedOperationException th2;
        FileDescriptor fileDescriptorNewEpollCreate;
        FileDescriptor fileDescriptorNewEventFd;
        if (SystemPropertyUtil.getBoolean("io.netty.transport.noNative", false)) {
            th2 = new UnsupportedOperationException("Native transport was explicit disabled with -Dio.netty.transport.noNative=true");
        } else {
            th2 = null;
            try {
                try {
                    fileDescriptorNewEpollCreate = Native.newEpollCreate();
                } catch (Throwable th3) {
                    fileDescriptorNewEpollCreate = null;
                    th2 = th3;
                }
                try {
                    fileDescriptorNewEventFd = Native.newEventFd();
                    if (fileDescriptorNewEpollCreate != null) {
                        try {
                            fileDescriptorNewEpollCreate.close();
                        } catch (Exception unused) {
                        }
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    if (fileDescriptorNewEpollCreate != null) {
                        fileDescriptorNewEpollCreate.close();
                    }
                }
                if (fileDescriptorNewEventFd != null) {
                    fileDescriptorNewEventFd.close();
                }
            } catch (Exception unused2) {
            }
        }
        UNAVAILABILITY_CAUSE = th2;
    }

    private Epoll() {
    }

    public static void ensureAvailability() {
        Throwable th2 = UNAVAILABILITY_CAUSE;
        if (th2 != null) {
            throw ((Error) new UnsatisfiedLinkError("failed to load the required native library").initCause(th2));
        }
    }

    public static boolean isAvailable() {
        return UNAVAILABILITY_CAUSE == null;
    }

    public static Throwable unavailabilityCause() {
        return UNAVAILABILITY_CAUSE;
    }
}
