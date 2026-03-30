package io.netty.handler.codec.haproxy;

import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.haproxy.HAProxyProxiedProtocol;
import io.netty.handler.codec.haproxy.HAProxyTLV;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.ByteProcessor;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.ResourceLeakTracker;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class HAProxyMessage extends AbstractReferenceCounted {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final ResourceLeakDetector<HAProxyMessage> leakDetector = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(HAProxyMessage.class);
    private final HAProxyCommand command;
    private final String destinationAddress;
    private final int destinationPort;
    private final ResourceLeakTracker<HAProxyMessage> leak;
    private final HAProxyProtocolVersion protocolVersion;
    private final HAProxyProxiedProtocol proxiedProtocol;
    private final String sourceAddress;
    private final int sourcePort;
    private final List<HAProxyTLV> tlvs;

    /* JADX INFO: renamed from: io.netty.handler.codec.haproxy.HAProxyMessage$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily;
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type;

        static {
            int[] iArr = new int[HAProxyProxiedProtocol.AddressFamily.values().length];
            $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily = iArr;
            try {
                iArr[HAProxyProxiedProtocol.AddressFamily.AF_UNSPEC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily[HAProxyProxiedProtocol.AddressFamily.AF_UNIX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily[HAProxyProxiedProtocol.AddressFamily.AF_IPv4.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily[HAProxyProxiedProtocol.AddressFamily.AF_IPv6.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[HAProxyTLV.Type.values().length];
            $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type = iArr2;
            try {
                iArr2[HAProxyTLV.Type.PP2_TYPE_SSL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[HAProxyTLV.Type.PP2_TYPE_ALPN.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[HAProxyTLV.Type.PP2_TYPE_AUTHORITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[HAProxyTLV.Type.PP2_TYPE_SSL_VERSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[HAProxyTLV.Type.PP2_TYPE_SSL_CN.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[HAProxyTLV.Type.PP2_TYPE_NETNS.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[HAProxyTLV.Type.OTHER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private HAProxyMessage(HAProxyProtocolVersion hAProxyProtocolVersion, HAProxyCommand hAProxyCommand, HAProxyProxiedProtocol hAProxyProxiedProtocol, String str, String str2, String str3, String str4) {
        this(hAProxyProtocolVersion, hAProxyCommand, hAProxyProxiedProtocol, str, str2, portStringToInt(str3), portStringToInt(str4));
    }

    private static void checkAddress(String str, HAProxyProxiedProtocol.AddressFamily addressFamily) {
        ObjectUtil.checkNotNull(addressFamily, "addrFamily");
        int[] iArr = AnonymousClass1.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily;
        int i11 = iArr[addressFamily.ordinal()];
        if (i11 == 1) {
            if (str == null) {
                return;
            }
            throw new IllegalArgumentException("unable to validate an AF_UNSPEC address: " + str);
        }
        if (i11 == 2) {
            ObjectUtil.checkNotNull(str, "address");
            if (str.getBytes(CharsetUtil.US_ASCII).length <= 108) {
                return;
            }
            throw new IllegalArgumentException("invalid AF_UNIX address: " + str);
        }
        ObjectUtil.checkNotNull(str, "address");
        int i12 = iArr[addressFamily.ordinal()];
        if (i12 == 3) {
            if (NetUtil.isValidIpV4Address(str)) {
                return;
            }
            throw new IllegalArgumentException("invalid IPv4 address: " + str);
        }
        if (i12 != 4) {
            throw new IllegalArgumentException("unexpected addrFamily: " + addressFamily);
        }
        if (NetUtil.isValidIpV6Address(str)) {
            return;
        }
        throw new IllegalArgumentException("invalid IPv6 address: " + str);
    }

    private static void checkPort(int i11, HAProxyProxiedProtocol.AddressFamily addressFamily) {
        int i12 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily[addressFamily.ordinal()];
        if (i12 == 1 || i12 == 2) {
            if (i11 == 0) {
                return;
            }
            throw new IllegalArgumentException("port cannot be specified with addrFamily: " + addressFamily);
        }
        if (i12 != 3 && i12 != 4) {
            throw new IllegalArgumentException("unexpected addrFamily: " + addressFamily);
        }
        if (i11 < 0 || i11 > 65535) {
            throw new IllegalArgumentException("invalid port: " + i11 + " (expected: 0 ~ 65535)");
        }
    }

    static HAProxyMessage decodeHeader(ByteBuf byteBuf) {
        String strIpBytesToString;
        String strIpBytesToString2;
        int unsignedShort;
        int unsignedShort2;
        ObjectUtil.checkNotNull(byteBuf, "header");
        int i11 = 16;
        if (byteBuf.readableBytes() < 16) {
            throw new HAProxyProtocolException("incomplete header: " + byteBuf.readableBytes() + " bytes (expected: 16+ bytes)");
        }
        byteBuf.skipBytes(12);
        byte b11 = byteBuf.readByte();
        try {
            HAProxyProtocolVersion hAProxyProtocolVersionValueOf = HAProxyProtocolVersion.valueOf(b11);
            HAProxyProtocolVersion hAProxyProtocolVersion = HAProxyProtocolVersion.V2;
            if (hAProxyProtocolVersionValueOf != hAProxyProtocolVersion) {
                throw new HAProxyProtocolException("version 1 unsupported: 0x" + Integer.toHexString(b11));
            }
            try {
                HAProxyCommand hAProxyCommandValueOf = HAProxyCommand.valueOf(b11);
                HAProxyCommand hAProxyCommand = HAProxyCommand.LOCAL;
                if (hAProxyCommandValueOf == hAProxyCommand) {
                    return unknownMsg(hAProxyProtocolVersion, hAProxyCommand);
                }
                try {
                    HAProxyProxiedProtocol hAProxyProxiedProtocolValueOf = HAProxyProxiedProtocol.valueOf(byteBuf.readByte());
                    if (hAProxyProxiedProtocolValueOf == HAProxyProxiedProtocol.UNKNOWN) {
                        return unknownMsg(hAProxyProtocolVersion, HAProxyCommand.PROXY);
                    }
                    int unsignedShort3 = byteBuf.readUnsignedShort();
                    HAProxyProxiedProtocol.AddressFamily addressFamily = hAProxyProxiedProtocolValueOf.addressFamily();
                    if (addressFamily != HAProxyProxiedProtocol.AddressFamily.AF_UNIX) {
                        if (addressFamily == HAProxyProxiedProtocol.AddressFamily.AF_IPv4) {
                            if (unsignedShort3 < 12 || byteBuf.readableBytes() < 12) {
                                throw new HAProxyProtocolException("incomplete IPv4 address information: " + Math.min(unsignedShort3, byteBuf.readableBytes()) + " bytes (expected: 12+ bytes)");
                            }
                            i11 = 4;
                        } else {
                            if (addressFamily != HAProxyProxiedProtocol.AddressFamily.AF_IPv6) {
                                throw new HAProxyProtocolException("unable to parse address information (unknown address family: " + addressFamily + ')');
                            }
                            if (unsignedShort3 < 36 || byteBuf.readableBytes() < 36) {
                                throw new HAProxyProtocolException("incomplete IPv6 address information: " + Math.min(unsignedShort3, byteBuf.readableBytes()) + " bytes (expected: 36+ bytes)");
                            }
                        }
                        strIpBytesToString = ipBytesToString(byteBuf, i11);
                        strIpBytesToString2 = ipBytesToString(byteBuf, i11);
                        unsignedShort = byteBuf.readUnsignedShort();
                        unsignedShort2 = byteBuf.readUnsignedShort();
                    } else {
                        if (unsignedShort3 < 216 || byteBuf.readableBytes() < 216) {
                            throw new HAProxyProtocolException("incomplete UNIX socket address information: " + Math.min(unsignedShort3, byteBuf.readableBytes()) + " bytes (expected: 216+ bytes)");
                        }
                        int i12 = byteBuf.readerIndex();
                        ByteProcessor byteProcessor = ByteProcessor.FIND_NUL;
                        int iForEachByte = byteBuf.forEachByte(i12, 108, byteProcessor);
                        int i13 = iForEachByte == -1 ? 108 : iForEachByte - i12;
                        Charset charset = CharsetUtil.US_ASCII;
                        String string = byteBuf.toString(i12, i13, charset);
                        int i14 = i12 + 108;
                        int iForEachByte2 = byteBuf.forEachByte(i14, 108, byteProcessor);
                        String string2 = byteBuf.toString(i14, iForEachByte2 == -1 ? 108 : iForEachByte2 - i14, charset);
                        byteBuf.readerIndex(i14 + 108);
                        unsignedShort = 0;
                        unsignedShort2 = 0;
                        strIpBytesToString2 = string2;
                        strIpBytesToString = string;
                    }
                    return new HAProxyMessage(hAProxyProtocolVersionValueOf, hAProxyCommandValueOf, hAProxyProxiedProtocolValueOf, strIpBytesToString, strIpBytesToString2, unsignedShort, unsignedShort2, readTlvs(byteBuf));
                } catch (IllegalArgumentException e11) {
                    throw new HAProxyProtocolException(e11);
                }
            } catch (IllegalArgumentException e12) {
                throw new HAProxyProtocolException(e12);
            }
        } catch (IllegalArgumentException e13) {
            throw new HAProxyProtocolException(e13);
        }
    }

    private static String ipBytesToString(ByteBuf byteBuf, int i11) {
        StringBuilder sb2 = new StringBuilder();
        int i12 = 0;
        if (i11 == 4) {
            while (i12 < 4) {
                sb2.append(byteBuf.readByte() & 255);
                sb2.append('.');
                i12++;
            }
        } else {
            while (i12 < 8) {
                sb2.append(Integer.toHexString(byteBuf.readUnsignedShort()));
                sb2.append(':');
                i12++;
            }
        }
        sb2.setLength(sb2.length() - 1);
        return sb2.toString();
    }

    private static int portStringToInt(String str) {
        try {
            int i11 = Integer.parseInt(str);
            if (i11 > 0 && i11 <= 65535) {
                return i11;
            }
            throw new IllegalArgumentException("invalid port: " + str + " (expected: 1 ~ 65535)");
        } catch (NumberFormatException e11) {
            throw new IllegalArgumentException("invalid port: " + str, e11);
        }
    }

    private static HAProxyTLV readNextTLV(ByteBuf byteBuf) {
        if (byteBuf.readableBytes() < 4) {
            return null;
        }
        byte b11 = byteBuf.readByte();
        HAProxyTLV.Type typeTypeForByteValue = HAProxyTLV.Type.typeForByteValue(b11);
        int unsignedShort = byteBuf.readUnsignedShort();
        switch (AnonymousClass1.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type[typeTypeForByteValue.ordinal()]) {
            case 1:
                ByteBuf byteBufRetainedSlice = byteBuf.retainedSlice(byteBuf.readerIndex(), unsignedShort);
                ByteBuf slice = byteBuf.readSlice(unsignedShort);
                byte b12 = slice.readByte();
                int i11 = slice.readInt();
                if (slice.readableBytes() >= 4) {
                    ArrayList arrayList = new ArrayList(4);
                    do {
                        HAProxyTLV nextTLV = readNextTLV(slice);
                        if (nextTLV != null) {
                            arrayList.add(nextTLV);
                        }
                        break;
                    } while (slice.readableBytes() >= 4);
                }
                break;
        }
        return null;
    }

    private static List<HAProxyTLV> readTlvs(ByteBuf byteBuf) {
        HAProxyTLV nextTLV = readNextTLV(byteBuf);
        if (nextTLV == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(4);
        do {
            arrayList.add(nextTLV);
            if (nextTLV instanceof HAProxySSLTLV) {
                arrayList.addAll(((HAProxySSLTLV) nextTLV).encapsulatedTLVs());
            }
            nextTLV = readNextTLV(byteBuf);
        } while (nextTLV != null);
        return arrayList;
    }

    private void tryRecord() {
        ResourceLeakTracker<HAProxyMessage> resourceLeakTracker = this.leak;
        if (resourceLeakTracker != null) {
            resourceLeakTracker.record();
        }
    }

    private static HAProxyMessage unknownMsg(HAProxyProtocolVersion hAProxyProtocolVersion, HAProxyCommand hAProxyCommand) {
        return new HAProxyMessage(hAProxyProtocolVersion, hAProxyCommand, HAProxyProxiedProtocol.UNKNOWN, (String) null, (String) null, 0, 0);
    }

    public HAProxyCommand command() {
        return this.command;
    }

    @Override // io.netty.util.AbstractReferenceCounted
    protected void deallocate() {
        try {
            Iterator<HAProxyTLV> it = this.tlvs.iterator();
            while (it.hasNext()) {
                it.next().release();
            }
        } finally {
            ResourceLeakTracker<HAProxyMessage> resourceLeakTracker = this.leak;
            if (resourceLeakTracker != null) {
                resourceLeakTracker.close(this);
            }
        }
    }

    public String destinationAddress() {
        return this.destinationAddress;
    }

    public int destinationPort() {
        return this.destinationPort;
    }

    public HAProxyProtocolVersion protocolVersion() {
        return this.protocolVersion;
    }

    public HAProxyProxiedProtocol proxiedProtocol() {
        return this.proxiedProtocol;
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted
    public boolean release() {
        tryRecord();
        return super.release();
    }

    public String sourceAddress() {
        return this.sourceAddress;
    }

    public int sourcePort() {
        return this.sourcePort;
    }

    int tlvNumBytes() {
        int i11 = 0;
        for (int i12 = 0; i12 < this.tlvs.size(); i12++) {
            i11 += this.tlvs.get(i12).totalNumBytes();
        }
        return i11;
    }

    public List<HAProxyTLV> tlvs() {
        return this.tlvs;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(256);
        sb2.append(StringUtil.simpleClassName(this));
        sb2.append("(protocolVersion: ");
        sb2.append(this.protocolVersion);
        sb2.append(", command: ");
        sb2.append(this.command);
        sb2.append(", proxiedProtocol: ");
        sb2.append(this.proxiedProtocol);
        sb2.append(", sourceAddress: ");
        sb2.append(this.sourceAddress);
        sb2.append(", destinationAddress: ");
        sb2.append(this.destinationAddress);
        sb2.append(", sourcePort: ");
        sb2.append(this.sourcePort);
        sb2.append(", destinationPort: ");
        sb2.append(this.destinationPort);
        sb2.append(", tlvs: [");
        if (!this.tlvs.isEmpty()) {
            Iterator<HAProxyTLV> it = this.tlvs.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(", ");
            }
            sb2.setLength(sb2.length() - 2);
        }
        sb2.append("])");
        return sb2.toString();
    }

    public HAProxyMessage(HAProxyProtocolVersion hAProxyProtocolVersion, HAProxyCommand hAProxyCommand, HAProxyProxiedProtocol hAProxyProxiedProtocol, String str, String str2, int i11, int i12) {
        this(hAProxyProtocolVersion, hAProxyCommand, hAProxyProxiedProtocol, str, str2, i11, i12, Collections.emptyList());
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted
    public boolean release(int i11) {
        tryRecord();
        return super.release(i11);
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted
    public HAProxyMessage retain() {
        tryRecord();
        return (HAProxyMessage) super.retain();
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted
    public HAProxyMessage touch() {
        tryRecord();
        return (HAProxyMessage) super.touch();
    }

    public HAProxyMessage(HAProxyProtocolVersion hAProxyProtocolVersion, HAProxyCommand hAProxyCommand, HAProxyProxiedProtocol hAProxyProxiedProtocol, String str, String str2, int i11, int i12, List<? extends HAProxyTLV> list) {
        ObjectUtil.checkNotNull(hAProxyProtocolVersion, "protocolVersion");
        ObjectUtil.checkNotNull(hAProxyProxiedProtocol, "proxiedProtocol");
        ObjectUtil.checkNotNull(list, "tlvs");
        HAProxyProxiedProtocol.AddressFamily addressFamily = hAProxyProxiedProtocol.addressFamily();
        checkAddress(str, addressFamily);
        checkAddress(str2, addressFamily);
        checkPort(i11, addressFamily);
        checkPort(i12, addressFamily);
        this.protocolVersion = hAProxyProtocolVersion;
        this.command = hAProxyCommand;
        this.proxiedProtocol = hAProxyProxiedProtocol;
        this.sourceAddress = str;
        this.destinationAddress = str2;
        this.sourcePort = i11;
        this.destinationPort = i12;
        this.tlvs = Collections.unmodifiableList(list);
        this.leak = leakDetector.track(this);
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted
    public HAProxyMessage retain(int i11) {
        tryRecord();
        return (HAProxyMessage) super.retain(i11);
    }

    @Override // io.netty.util.ReferenceCounted
    public HAProxyMessage touch(Object obj) {
        ResourceLeakTracker<HAProxyMessage> resourceLeakTracker = this.leak;
        if (resourceLeakTracker != null) {
            resourceLeakTracker.record(obj);
        }
        return this;
    }

    static HAProxyMessage decodeHeader(String str) {
        if (str != null) {
            String[] strArrSplit = str.split(SSLClient.WHITE_SPACE);
            int length = strArrSplit.length;
            if (length >= 2) {
                if ("PROXY".equals(strArrSplit[0])) {
                    try {
                        HAProxyProxiedProtocol hAProxyProxiedProtocolValueOf = HAProxyProxiedProtocol.valueOf(strArrSplit[1]);
                        if (hAProxyProxiedProtocolValueOf != HAProxyProxiedProtocol.TCP4 && hAProxyProxiedProtocolValueOf != HAProxyProxiedProtocol.TCP6 && hAProxyProxiedProtocolValueOf != HAProxyProxiedProtocol.UNKNOWN) {
                            throw new HAProxyProtocolException("unsupported v1 proxied protocol: " + strArrSplit[1]);
                        }
                        if (hAProxyProxiedProtocolValueOf == HAProxyProxiedProtocol.UNKNOWN) {
                            return unknownMsg(HAProxyProtocolVersion.V1, HAProxyCommand.PROXY);
                        }
                        if (length == 6) {
                            try {
                                return new HAProxyMessage(HAProxyProtocolVersion.V1, HAProxyCommand.PROXY, hAProxyProxiedProtocolValueOf, strArrSplit[2], strArrSplit[3], strArrSplit[4], strArrSplit[5]);
                            } catch (RuntimeException e11) {
                                throw new HAProxyProtocolException("invalid HAProxy message", e11);
                            }
                        }
                        throw new HAProxyProtocolException("invalid TCP4/6 header: " + str + " (expected: 6 parts)");
                    } catch (IllegalArgumentException e12) {
                        throw new HAProxyProtocolException(e12);
                    }
                }
                throw new HAProxyProtocolException("unknown identifier: " + strArrSplit[0]);
            }
            throw new HAProxyProtocolException("invalid header: " + str + " (expected: 'PROXY' and proxied protocol values)");
        }
        throw new HAProxyProtocolException("header");
    }
}
