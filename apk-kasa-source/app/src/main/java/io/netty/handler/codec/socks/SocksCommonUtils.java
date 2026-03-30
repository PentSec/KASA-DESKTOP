package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
final class SocksCommonUtils {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final SocksRequest UNKNOWN_SOCKS_REQUEST = new UnknownSocksRequest();
    public static final SocksResponse UNKNOWN_SOCKS_RESPONSE = new UnknownSocksResponse();
    private static final char ipv6hextetSeparator = ':';

    private SocksCommonUtils() {
    }

    private static void appendHextet(StringBuilder sb2, byte[] bArr, int i11) {
        StringUtil.toHexString(sb2, bArr, i11 << 1, 2);
    }

    public static String ipv6toStr(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(39);
        ipv6toStr(sb2, bArr, 0, 8);
        return sb2.toString();
    }

    static String readUsAscii(ByteBuf byteBuf, int i11) {
        String string = byteBuf.toString(byteBuf.readerIndex(), i11, CharsetUtil.US_ASCII);
        byteBuf.skipBytes(i11);
        return string;
    }

    private static void ipv6toStr(StringBuilder sb2, byte[] bArr, int i11, int i12) {
        int i13 = i12 - 1;
        while (i11 < i13) {
            appendHextet(sb2, bArr, i11);
            sb2.append(ipv6hextetSeparator);
            i11++;
        }
        appendHextet(sb2, bArr, i11);
    }
}
