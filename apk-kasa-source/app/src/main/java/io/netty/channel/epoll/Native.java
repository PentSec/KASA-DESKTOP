package io.netty.channel.epoll;

import io.netty.channel.epoll.NativeDatagramPacketArray;
import io.netty.channel.unix.Errors;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.Socket;
import io.netty.util.internal.NativeLibraryLoader;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public final class Native {
    public static final int EPOLLERR;
    public static final int EPOLLET;
    public static final int EPOLLIN;
    public static final int EPOLLOUT;
    public static final int EPOLLRDHUP;
    static final boolean IS_SUPPORTING_RECVMMSG;
    public static final boolean IS_SUPPORTING_SENDMMSG;
    public static final boolean IS_SUPPORTING_TCP_FASTOPEN;
    public static final String KERNEL_VERSION;
    public static final int TCP_MD5SIG_MAXKEYLEN;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) Native.class);

    /* JADX WARN: Removed duplicated region for block: B:27:0x0013 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        /*
            java.lang.Class<io.netty.channel.epoll.Native> r0 = io.netty.channel.epoll.Native.class
            io.netty.util.internal.logging.InternalLogger r0 = io.netty.util.internal.logging.InternalLoggerFactory.getInstance(r0)
            io.netty.channel.epoll.Native.logger = r0
            java.nio.channels.Selector r0 = java.nio.channels.Selector.open()     // Catch: java.io.IOException -> Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            offsetofEpollData()     // Catch: java.lang.Throwable -> L17 java.lang.UnsatisfiedLinkError -> L19
            if (r0 == 0) goto L1f
        L13:
            r0.close()     // Catch: java.io.IOException -> L1f
            goto L1f
        L17:
            r1 = move-exception
            goto L5f
        L19:
            loadNativeLibrary()     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L1f
            goto L13
        L1f:
            io.netty.channel.unix.Socket.initialize()
            int r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.epollin()
            io.netty.channel.epoll.Native.EPOLLIN = r0
            int r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.epollout()
            io.netty.channel.epoll.Native.EPOLLOUT = r0
            int r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.epollrdhup()
            io.netty.channel.epoll.Native.EPOLLRDHUP = r0
            int r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.epollet()
            io.netty.channel.epoll.Native.EPOLLET = r0
            int r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.epollerr()
            io.netty.channel.epoll.Native.EPOLLERR = r0
            boolean r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.isSupportingSendmmsg()
            io.netty.channel.epoll.Native.IS_SUPPORTING_SENDMMSG = r0
            boolean r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.isSupportingRecvmmsg()
            io.netty.channel.epoll.Native.IS_SUPPORTING_RECVMMSG = r0
            boolean r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.isSupportingTcpFastopen()
            io.netty.channel.epoll.Native.IS_SUPPORTING_TCP_FASTOPEN = r0
            int r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.tcpMd5SigMaxKeyLen()
            io.netty.channel.epoll.Native.TCP_MD5SIG_MAXKEYLEN = r0
            java.lang.String r0 = io.netty.channel.epoll.NativeStaticallyReferencedJniMethods.kernelVersion()
            io.netty.channel.epoll.Native.KERNEL_VERSION = r0
            return
        L5f:
            if (r0 == 0) goto L64
            r0.close()     // Catch: java.io.IOException -> L64
        L64:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.channel.epoll.Native.<clinit>():void");
    }

    private Native() {
    }

    public static int epollBusyWait(FileDescriptor fileDescriptor, EpollEventArray epollEventArray) throws IOException {
        int iEpollBusyWait0 = epollBusyWait0(fileDescriptor.intValue(), epollEventArray.memoryAddress(), epollEventArray.length());
        if (iEpollBusyWait0 >= 0) {
            return iEpollBusyWait0;
        }
        throw Errors.newIOException("epoll_wait", iEpollBusyWait0);
    }

    private static native int epollBusyWait0(int i11, long j11, int i12);

    private static native int epollCreate();

    public static void epollCtlAdd(int i11, int i12, int i13) throws IOException {
        int iEpollCtlAdd0 = epollCtlAdd0(i11, i12, i13);
        if (iEpollCtlAdd0 < 0) {
            throw Errors.newIOException("epoll_ctl", iEpollCtlAdd0);
        }
    }

    private static native int epollCtlAdd0(int i11, int i12, int i13);

    public static void epollCtlDel(int i11, int i12) throws IOException {
        int iEpollCtlDel0 = epollCtlDel0(i11, i12);
        if (iEpollCtlDel0 < 0) {
            throw Errors.newIOException("epoll_ctl", iEpollCtlDel0);
        }
    }

    private static native int epollCtlDel0(int i11, int i12);

    public static void epollCtlMod(int i11, int i12, int i13) throws IOException {
        int iEpollCtlMod0 = epollCtlMod0(i11, i12, i13);
        if (iEpollCtlMod0 < 0) {
            throw Errors.newIOException("epoll_ctl", iEpollCtlMod0);
        }
    }

    private static native int epollCtlMod0(int i11, int i12, int i13);

    private static native int epollWait(int i11, long j11, int i12, int i13);

    @Deprecated
    public static int epollWait(FileDescriptor fileDescriptor, EpollEventArray epollEventArray, FileDescriptor fileDescriptor2, int i11, int i12) throws IOException {
        int i13;
        int i14;
        if (i11 == 0 && i12 == 0) {
            return epollWait(fileDescriptor, epollEventArray, 0);
        }
        if (i11 == Integer.MAX_VALUE) {
            i13 = 0;
            i14 = 0;
        } else {
            i13 = i11;
            i14 = i12;
        }
        int iEpollWait0 = epollWait0(fileDescriptor.intValue(), epollEventArray.memoryAddress(), epollEventArray.length(), fileDescriptor2.intValue(), i13, i14);
        if (iEpollWait0 >= 0) {
            return iEpollWait0;
        }
        throw Errors.newIOException("epoll_wait", iEpollWait0);
    }

    private static native int epollWait0(int i11, long j11, int i12, int i13, int i14, int i15);

    private static native int eventFd();

    public static native void eventFdRead(int i11);

    public static native void eventFdWrite(int i11, long j11);

    private static void loadNativeLibrary() throws Throwable {
        if (!SystemPropertyUtil.get("os.name").toLowerCase(Locale.UK).trim().startsWith("linux")) {
            throw new IllegalStateException("Only supported on Linux");
        }
        String str = "netty_transport_native_epoll_" + PlatformDependent.normalizedArch();
        ClassLoader classLoader = PlatformDependent.getClassLoader(Native.class);
        try {
            NativeLibraryLoader.load(str, classLoader);
        } catch (UnsatisfiedLinkError e11) {
            try {
                NativeLibraryLoader.load("netty_transport_native_epoll", classLoader);
                logger.debug("Failed to load {}", str, e11);
            } catch (UnsatisfiedLinkError e12) {
                ThrowableUtil.addSuppressed(e11, e12);
                throw e11;
            }
        }
    }

    public static FileDescriptor newEpollCreate() {
        return new FileDescriptor(epollCreate());
    }

    public static FileDescriptor newEventFd() {
        return new FileDescriptor(eventFd());
    }

    public static FileDescriptor newTimerFd() {
        return new FileDescriptor(timerFd());
    }

    public static native int offsetofEpollData();

    static int recvmmsg(int i11, boolean z11, NativeDatagramPacketArray.NativeDatagramPacket[] nativeDatagramPacketArr, int i12, int i13) throws IOException {
        int iRecvmmsg0 = recvmmsg0(i11, z11, nativeDatagramPacketArr, i12, i13);
        return iRecvmmsg0 >= 0 ? iRecvmmsg0 : Errors.ioResult("recvmmsg", iRecvmmsg0);
    }

    private static native int recvmmsg0(int i11, boolean z11, NativeDatagramPacketArray.NativeDatagramPacket[] nativeDatagramPacketArr, int i12, int i13);

    @Deprecated
    public static int sendmmsg(int i11, NativeDatagramPacketArray.NativeDatagramPacket[] nativeDatagramPacketArr, int i12, int i13) throws IOException {
        return sendmmsg(i11, Socket.isIPv6Preferred(), nativeDatagramPacketArr, i12, i13);
    }

    private static native int sendmmsg0(int i11, boolean z11, NativeDatagramPacketArray.NativeDatagramPacket[] nativeDatagramPacketArr, int i12, int i13);

    public static native int sizeofEpollEvent();

    public static int splice(int i11, long j11, int i12, long j12, long j13) throws IOException {
        int iSplice0 = splice0(i11, j11, i12, j12, j13);
        return iSplice0 >= 0 ? iSplice0 : Errors.ioResult("splice", iSplice0);
    }

    private static native int splice0(int i11, long j11, int i12, long j12, long j13);

    private static native int timerFd();

    static native void timerFdRead(int i11);

    static native void timerFdSetTime(int i11, int i12, int i13) throws IOException;

    static int sendmmsg(int i11, boolean z11, NativeDatagramPacketArray.NativeDatagramPacket[] nativeDatagramPacketArr, int i12, int i13) throws IOException {
        int iSendmmsg0 = sendmmsg0(i11, z11, nativeDatagramPacketArr, i12, i13);
        return iSendmmsg0 >= 0 ? iSendmmsg0 : Errors.ioResult("sendmmsg", iSendmmsg0);
    }

    static int epollWait(FileDescriptor fileDescriptor, EpollEventArray epollEventArray, boolean z11) throws IOException {
        return epollWait(fileDescriptor, epollEventArray, z11 ? 0 : -1);
    }

    static int epollWait(FileDescriptor fileDescriptor, EpollEventArray epollEventArray, int i11) throws IOException {
        int iEpollWait = epollWait(fileDescriptor.intValue(), epollEventArray.memoryAddress(), epollEventArray.length(), i11);
        if (iEpollWait >= 0) {
            return iEpollWait;
        }
        throw Errors.newIOException("epoll_wait", iEpollWait);
    }
}
