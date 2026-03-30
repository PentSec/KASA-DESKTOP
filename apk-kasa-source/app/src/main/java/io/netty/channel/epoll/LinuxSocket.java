package io.netty.channel.epoll;

import io.netty.channel.ChannelException;
import io.netty.channel.DefaultFileRegion;
import io.netty.channel.epoll.NativeDatagramPacketArray;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.channel.unix.Errors;
import io.netty.channel.unix.NativeInetAddress;
import io.netty.channel.unix.PeerCredentials;
import io.netty.channel.unix.Socket;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SocketUtils;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes7.dex */
final class LinuxSocket extends Socket {
    static final InetAddress INET6_ANY = unsafeInetAddrByName("::");
    private static final InetAddress INET_ANY = unsafeInetAddrByName("0.0.0.0");
    private static final long MAX_UINT32_T = 4294967295L;

    LinuxSocket(int i11) {
        super(i11);
    }

    private static InetAddress deriveInetAddress(NetworkInterface networkInterface, boolean z11) {
        InetAddress inetAddress = z11 ? INET6_ANY : INET_ANY;
        if (networkInterface != null) {
            Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
            while (inetAddresses.hasMoreElements()) {
                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                if ((inetAddressNextElement instanceof Inet6Address) == z11) {
                    return inetAddressNextElement;
                }
            }
        }
        return inetAddress;
    }

    private InternetProtocolFamily family() {
        return this.ipv6 ? InternetProtocolFamily.IPv6 : InternetProtocolFamily.IPv4;
    }

    private static native int getInterface(int i11, boolean z11);

    private static native int getIpMulticastLoop(int i11, boolean z11) throws IOException;

    private static native PeerCredentials getPeerCredentials(int i11) throws IOException;

    private static native int getSoBusyPoll(int i11) throws IOException;

    private static native int getTcpDeferAccept(int i11) throws IOException;

    private static native void getTcpInfo(int i11, long[] jArr) throws IOException;

    private static native int getTcpKeepCnt(int i11) throws IOException;

    private static native int getTcpKeepIdle(int i11) throws IOException;

    private static native int getTcpKeepIntvl(int i11) throws IOException;

    private static native int getTcpNotSentLowAt(int i11) throws IOException;

    private static native int getTcpUserTimeout(int i11) throws IOException;

    private static native int getTimeToLive(int i11) throws IOException;

    private static InetAddress inetAddress(int i11) {
        try {
            return InetAddress.getByAddress(new byte[]{(byte) ((i11 >>> 24) & 255), (byte) ((i11 >>> 16) & 255), (byte) ((i11 >>> 8) & 255), (byte) (i11 & 255)});
        } catch (UnknownHostException unused) {
            return null;
        }
    }

    private static int interfaceIndex(NetworkInterface networkInterface) {
        if (PlatformDependent.javaVersion() >= 7) {
            return networkInterface.getIndex();
        }
        return -1;
    }

    private static native int isIpFreeBind(int i11) throws IOException;

    private static native int isIpRecvOrigDestAddr(int i11) throws IOException;

    private static native int isIpTransparent(int i11) throws IOException;

    private static native int isTcpCork(int i11) throws IOException;

    private static native int isTcpFastOpenConnect(int i11) throws IOException;

    private static native int isTcpQuickAck(int i11) throws IOException;

    private static native void joinGroup(int i11, boolean z11, byte[] bArr, byte[] bArr2, int i12, int i13) throws IOException;

    private static native void joinSsmGroup(int i11, boolean z11, byte[] bArr, byte[] bArr2, int i12, int i13, byte[] bArr3) throws IOException;

    private static native void leaveGroup(int i11, boolean z11, byte[] bArr, byte[] bArr2, int i12, int i13) throws IOException;

    private static native void leaveSsmGroup(int i11, boolean z11, byte[] bArr, byte[] bArr2, int i12, int i13, byte[] bArr3) throws IOException;

    public static LinuxSocket newSocketDgram(boolean z11) {
        return new LinuxSocket(Socket.newSocketDgram0(z11));
    }

    public static LinuxSocket newSocketDomain() {
        return new LinuxSocket(Socket.newSocketDomain0());
    }

    public static LinuxSocket newSocketStream(boolean z11) {
        return new LinuxSocket(Socket.newSocketStream0(z11));
    }

    private static native long sendFile(int i11, DefaultFileRegion defaultFileRegion, long j11, long j12, long j13) throws IOException;

    private static native void setInterface(int i11, boolean z11, byte[] bArr, int i12, int i13) throws IOException;

    private static native void setIpFreeBind(int i11, int i12) throws IOException;

    private static native void setIpMulticastLoop(int i11, boolean z11, int i12) throws IOException;

    private static native void setIpRecvOrigDestAddr(int i11, int i12) throws IOException;

    private static native void setIpTransparent(int i11, int i12) throws IOException;

    private static native void setSoBusyPoll(int i11, int i12) throws IOException;

    private static native void setTcpCork(int i11, int i12) throws IOException;

    private static native void setTcpDeferAccept(int i11, int i12) throws IOException;

    private static native void setTcpFastOpen(int i11, int i12) throws IOException;

    private static native void setTcpFastOpenConnect(int i11, int i12) throws IOException;

    private static native void setTcpKeepCnt(int i11, int i12) throws IOException;

    private static native void setTcpKeepIdle(int i11, int i12) throws IOException;

    private static native void setTcpKeepIntvl(int i11, int i12) throws IOException;

    private static native void setTcpMd5Sig(int i11, boolean z11, byte[] bArr, int i12, byte[] bArr2) throws IOException;

    private static native void setTcpNotSentLowAt(int i11, int i12) throws IOException;

    private static native void setTcpQuickAck(int i11, int i12) throws IOException;

    private static native void setTcpUserTimeout(int i11, int i12) throws IOException;

    private static native void setTimeToLive(int i11, int i12) throws IOException;

    private static InetAddress unsafeInetAddrByName(String str) {
        try {
            return InetAddress.getByName(str);
        } catch (UnknownHostException e11) {
            throw new ChannelException(e11);
        }
    }

    InetAddress getInterface() throws IOException {
        NetworkInterface networkInterface = getNetworkInterface();
        if (networkInterface == null) {
            return null;
        }
        Enumeration<InetAddress> enumerationAddressesFromNetworkInterface = SocketUtils.addressesFromNetworkInterface(networkInterface);
        if (enumerationAddressesFromNetworkInterface.hasMoreElements()) {
            return enumerationAddressesFromNetworkInterface.nextElement();
        }
        return null;
    }

    NetworkInterface getNetworkInterface() throws IOException {
        int i11 = getInterface(intValue(), this.ipv6);
        if (this.ipv6) {
            if (PlatformDependent.javaVersion() >= 7) {
                return NetworkInterface.getByIndex(i11);
            }
            return null;
        }
        InetAddress inetAddress = inetAddress(i11);
        if (inetAddress != null) {
            return NetworkInterface.getByInetAddress(inetAddress);
        }
        return null;
    }

    PeerCredentials getPeerCredentials() throws IOException {
        return getPeerCredentials(intValue());
    }

    int getSoBusyPoll() throws IOException {
        return getSoBusyPoll(intValue());
    }

    int getTcpDeferAccept() throws IOException {
        return getTcpDeferAccept(intValue());
    }

    void getTcpInfo(EpollTcpInfo epollTcpInfo) throws IOException {
        getTcpInfo(intValue(), epollTcpInfo.info);
    }

    int getTcpKeepCnt() throws IOException {
        return getTcpKeepCnt(intValue());
    }

    int getTcpKeepIdle() throws IOException {
        return getTcpKeepIdle(intValue());
    }

    int getTcpKeepIntvl() throws IOException {
        return getTcpKeepIntvl(intValue());
    }

    long getTcpNotSentLowAt() throws IOException {
        return ((long) getTcpNotSentLowAt(intValue())) & 4294967295L;
    }

    int getTcpUserTimeout() throws IOException {
        return getTcpUserTimeout(intValue());
    }

    int getTimeToLive() throws IOException {
        return getTimeToLive(intValue());
    }

    boolean isIpFreeBind() throws IOException {
        return isIpFreeBind(intValue()) != 0;
    }

    boolean isIpRecvOrigDestAddr() throws IOException {
        return isIpRecvOrigDestAddr(intValue()) != 0;
    }

    boolean isIpTransparent() throws IOException {
        return isIpTransparent(intValue()) != 0;
    }

    boolean isLoopbackModeDisabled() throws IOException {
        return getIpMulticastLoop(intValue(), this.ipv6) == 0;
    }

    boolean isTcpCork() throws IOException {
        return isTcpCork(intValue()) != 0;
    }

    boolean isTcpFastOpenConnect() throws IOException {
        return isTcpFastOpenConnect(intValue()) != 0;
    }

    boolean isTcpQuickAck() throws IOException {
        return isTcpQuickAck(intValue()) != 0;
    }

    void joinGroup(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2) throws IOException {
        NativeInetAddress nativeInetAddressNewInstance = NativeInetAddress.newInstance(inetAddress);
        NativeInetAddress nativeInetAddressNewInstance2 = NativeInetAddress.newInstance(deriveInetAddress(networkInterface, inetAddress instanceof Inet6Address));
        if (inetAddress2 == null) {
            joinGroup(intValue(), this.ipv6, nativeInetAddressNewInstance.address(), nativeInetAddressNewInstance2.address(), nativeInetAddressNewInstance.scopeId(), interfaceIndex(networkInterface));
        } else {
            joinSsmGroup(intValue(), this.ipv6, nativeInetAddressNewInstance.address(), nativeInetAddressNewInstance2.address(), nativeInetAddressNewInstance.scopeId(), interfaceIndex(networkInterface), NativeInetAddress.newInstance(inetAddress2).address());
        }
    }

    void leaveGroup(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2) throws IOException {
        NativeInetAddress nativeInetAddressNewInstance = NativeInetAddress.newInstance(inetAddress);
        NativeInetAddress nativeInetAddressNewInstance2 = NativeInetAddress.newInstance(deriveInetAddress(networkInterface, inetAddress instanceof Inet6Address));
        if (inetAddress2 == null) {
            leaveGroup(intValue(), this.ipv6, nativeInetAddressNewInstance.address(), nativeInetAddressNewInstance2.address(), nativeInetAddressNewInstance.scopeId(), interfaceIndex(networkInterface));
        } else {
            leaveSsmGroup(intValue(), this.ipv6, nativeInetAddressNewInstance.address(), nativeInetAddressNewInstance2.address(), nativeInetAddressNewInstance.scopeId(), interfaceIndex(networkInterface), NativeInetAddress.newInstance(inetAddress2).address());
        }
    }

    int recvmmsg(NativeDatagramPacketArray.NativeDatagramPacket[] nativeDatagramPacketArr, int i11, int i12) throws IOException {
        return Native.recvmmsg(intValue(), this.ipv6, nativeDatagramPacketArr, i11, i12);
    }

    long sendFile(DefaultFileRegion defaultFileRegion, long j11, long j12, long j13) throws IOException {
        defaultFileRegion.open();
        long jSendFile = sendFile(intValue(), defaultFileRegion, j11, j12, j13);
        return jSendFile >= 0 ? jSendFile : Errors.ioResult("sendfile", (int) jSendFile);
    }

    int sendmmsg(NativeDatagramPacketArray.NativeDatagramPacket[] nativeDatagramPacketArr, int i11, int i12) throws IOException {
        return Native.sendmmsg(intValue(), this.ipv6, nativeDatagramPacketArr, i11, i12);
    }

    void setInterface(InetAddress inetAddress) throws IOException {
        NativeInetAddress nativeInetAddressNewInstance = NativeInetAddress.newInstance(inetAddress);
        setInterface(intValue(), this.ipv6, nativeInetAddressNewInstance.address(), nativeInetAddressNewInstance.scopeId(), interfaceIndex(inetAddress));
    }

    void setIpFreeBind(boolean z11) throws IOException {
        setIpFreeBind(intValue(), z11 ? 1 : 0);
    }

    void setIpRecvOrigDestAddr(boolean z11) throws IOException {
        setIpRecvOrigDestAddr(intValue(), z11 ? 1 : 0);
    }

    void setIpTransparent(boolean z11) throws IOException {
        setIpTransparent(intValue(), z11 ? 1 : 0);
    }

    void setLoopbackModeDisabled(boolean z11) throws IOException {
        setIpMulticastLoop(intValue(), this.ipv6, !z11 ? 1 : 0);
    }

    void setNetworkInterface(NetworkInterface networkInterface) throws IOException {
        InetAddress inetAddressDeriveInetAddress = deriveInetAddress(networkInterface, family() == InternetProtocolFamily.IPv6);
        if (!inetAddressDeriveInetAddress.equals(family() == InternetProtocolFamily.IPv4 ? INET_ANY : INET6_ANY)) {
            NativeInetAddress nativeInetAddressNewInstance = NativeInetAddress.newInstance(inetAddressDeriveInetAddress);
            setInterface(intValue(), this.ipv6, nativeInetAddressNewInstance.address(), nativeInetAddressNewInstance.scopeId(), interfaceIndex(networkInterface));
        } else {
            throw new IOException("NetworkInterface does not support " + family());
        }
    }

    void setSoBusyPoll(int i11) throws IOException {
        setSoBusyPoll(intValue(), i11);
    }

    void setTcpCork(boolean z11) throws IOException {
        setTcpCork(intValue(), z11 ? 1 : 0);
    }

    void setTcpDeferAccept(int i11) throws IOException {
        setTcpDeferAccept(intValue(), i11);
    }

    void setTcpFastOpen(int i11) throws IOException {
        setTcpFastOpen(intValue(), i11);
    }

    void setTcpFastOpenConnect(boolean z11) throws IOException {
        setTcpFastOpenConnect(intValue(), z11 ? 1 : 0);
    }

    void setTcpKeepCnt(int i11) throws IOException {
        setTcpKeepCnt(intValue(), i11);
    }

    void setTcpKeepIdle(int i11) throws IOException {
        setTcpKeepIdle(intValue(), i11);
    }

    void setTcpKeepIntvl(int i11) throws IOException {
        setTcpKeepIntvl(intValue(), i11);
    }

    void setTcpMd5Sig(InetAddress inetAddress, byte[] bArr) throws IOException {
        NativeInetAddress nativeInetAddressNewInstance = NativeInetAddress.newInstance(inetAddress);
        setTcpMd5Sig(intValue(), this.ipv6, nativeInetAddressNewInstance.address(), nativeInetAddressNewInstance.scopeId(), bArr);
    }

    void setTcpNotSentLowAt(long j11) throws IOException {
        if (j11 < 0 || j11 > 4294967295L) {
            throw new IllegalArgumentException("tcpNotSentLowAt must be a uint32_t");
        }
        setTcpNotSentLowAt(intValue(), (int) j11);
    }

    void setTcpQuickAck(boolean z11) throws IOException {
        setTcpQuickAck(intValue(), z11 ? 1 : 0);
    }

    void setTcpUserTimeout(int i11) throws IOException {
        setTcpUserTimeout(intValue(), i11);
    }

    void setTimeToLive(int i11) throws IOException {
        setTimeToLive(intValue(), i11);
    }

    private static int interfaceIndex(InetAddress inetAddress) throws IOException {
        NetworkInterface byInetAddress;
        if (PlatformDependent.javaVersion() < 7 || (byInetAddress = NetworkInterface.getByInetAddress(inetAddress)) == null) {
            return -1;
        }
        return byInetAddress.getIndex();
    }

    public static LinuxSocket newSocketDgram() {
        return newSocketDgram(Socket.isIPv6Preferred());
    }

    public static LinuxSocket newSocketStream() {
        return newSocketStream(Socket.isIPv6Preferred());
    }
}
