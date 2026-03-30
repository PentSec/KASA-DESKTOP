package io.netty.handler.codec.haproxy;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.handler.codec.haproxy.HAProxyProxiedProtocol;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@ChannelHandler.a
public final class HAProxyMessageEncoder extends MessageToByteEncoder<HAProxyMessage> {
    public static final HAProxyMessageEncoder INSTANCE = new HAProxyMessageEncoder();
    static final int TOTAL_UNIX_ADDRESS_BYTES_LENGTH = 216;
    static final int UNIX_ADDRESS_BYTES_LENGTH = 108;
    private static final int V2_VERSION_BITMASK = 32;

    /* JADX INFO: renamed from: io.netty.handler.codec.haproxy.HAProxyMessageEncoder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProtocolVersion;
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily;

        static {
            int[] iArr = new int[HAProxyProxiedProtocol.AddressFamily.values().length];
            $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily = iArr;
            try {
                iArr[HAProxyProxiedProtocol.AddressFamily.AF_IPv4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily[HAProxyProxiedProtocol.AddressFamily.AF_IPv6.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily[HAProxyProxiedProtocol.AddressFamily.AF_UNIX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily[HAProxyProxiedProtocol.AddressFamily.AF_UNSPEC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[HAProxyProtocolVersion.values().length];
            $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProtocolVersion = iArr2;
            try {
                iArr2[HAProxyProtocolVersion.V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$haproxy$HAProxyProtocolVersion[HAProxyProtocolVersion.V2.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private HAProxyMessageEncoder() {
    }

    private static void encodeTlv(HAProxyTLV hAProxyTLV, ByteBuf byteBuf) {
        if (!(hAProxyTLV instanceof HAProxySSLTLV)) {
            byteBuf.writeByte(hAProxyTLV.typeByteValue());
            ByteBuf byteBufContent = hAProxyTLV.content();
            int i11 = byteBufContent.readableBytes();
            byteBuf.writeShort(i11);
            byteBuf.writeBytes(byteBufContent.readSlice(i11));
            return;
        }
        HAProxySSLTLV hAProxySSLTLV = (HAProxySSLTLV) hAProxyTLV;
        byteBuf.writeByte(hAProxyTLV.typeByteValue());
        byteBuf.writeShort(hAProxySSLTLV.contentNumBytes());
        byteBuf.writeByte(hAProxySSLTLV.client());
        byteBuf.writeInt(hAProxySSLTLV.verify());
        encodeTlvs(hAProxySSLTLV.encapsulatedTLVs(), byteBuf);
    }

    private static void encodeTlvs(List<HAProxyTLV> list, ByteBuf byteBuf) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            encodeTlv(list.get(i11), byteBuf);
        }
    }

    private static void encodeV1(HAProxyMessage hAProxyMessage, ByteBuf byteBuf) {
        byteBuf.writeBytes(HAProxyConstants.TEXT_PREFIX);
        byteBuf.writeByte(32);
        String strName = hAProxyMessage.proxiedProtocol().name();
        Charset charset = CharsetUtil.US_ASCII;
        byteBuf.writeCharSequence(strName, charset);
        byteBuf.writeByte(32);
        byteBuf.writeCharSequence(hAProxyMessage.sourceAddress(), charset);
        byteBuf.writeByte(32);
        byteBuf.writeCharSequence(hAProxyMessage.destinationAddress(), charset);
        byteBuf.writeByte(32);
        byteBuf.writeCharSequence(String.valueOf(hAProxyMessage.sourcePort()), charset);
        byteBuf.writeByte(32);
        byteBuf.writeCharSequence(String.valueOf(hAProxyMessage.destinationPort()), charset);
        byteBuf.writeByte(13);
        byteBuf.writeByte(10);
    }

    private static void encodeV2(HAProxyMessage hAProxyMessage, ByteBuf byteBuf) {
        byteBuf.writeBytes(HAProxyConstants.BINARY_PREFIX);
        byteBuf.writeByte(hAProxyMessage.command().byteValue() | 32);
        byteBuf.writeByte(hAProxyMessage.proxiedProtocol().byteValue());
        int i11 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily[hAProxyMessage.proxiedProtocol().addressFamily().ordinal()];
        if (i11 == 1 || i11 == 2) {
            byte[] bArrCreateByteArrayFromIpAddressString = NetUtil.createByteArrayFromIpAddressString(hAProxyMessage.sourceAddress());
            byte[] bArrCreateByteArrayFromIpAddressString2 = NetUtil.createByteArrayFromIpAddressString(hAProxyMessage.destinationAddress());
            byteBuf.writeShort(bArrCreateByteArrayFromIpAddressString.length + bArrCreateByteArrayFromIpAddressString2.length + 4 + hAProxyMessage.tlvNumBytes());
            byteBuf.writeBytes(bArrCreateByteArrayFromIpAddressString);
            byteBuf.writeBytes(bArrCreateByteArrayFromIpAddressString2);
            byteBuf.writeShort(hAProxyMessage.sourcePort());
            byteBuf.writeShort(hAProxyMessage.destinationPort());
            encodeTlvs(hAProxyMessage.tlvs(), byteBuf);
            return;
        }
        if (i11 != 3) {
            if (i11 != 4) {
                throw new HAProxyProtocolException("unexpected addrFamily");
            }
            byteBuf.writeShort(0);
        } else {
            byteBuf.writeShort(hAProxyMessage.tlvNumBytes() + 216);
            String strSourceAddress = hAProxyMessage.sourceAddress();
            Charset charset = CharsetUtil.US_ASCII;
            byteBuf.writeZero(108 - byteBuf.writeCharSequence(strSourceAddress, charset));
            byteBuf.writeZero(108 - byteBuf.writeCharSequence(hAProxyMessage.destinationAddress(), charset));
            encodeTlvs(hAProxyMessage.tlvs(), byteBuf);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, HAProxyMessage hAProxyMessage, ByteBuf byteBuf) throws Exception {
        int i11 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyProtocolVersion[hAProxyMessage.protocolVersion().ordinal()];
        if (i11 == 1) {
            encodeV1(hAProxyMessage, byteBuf);
        } else {
            if (i11 == 2) {
                encodeV2(hAProxyMessage, byteBuf);
                return;
            }
            throw new HAProxyProtocolException("Unsupported version: " + hAProxyMessage.protocolVersion());
        }
    }
}
