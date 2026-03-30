package io.netty.resolver.dns;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.handler.codec.dns.DnsRawRecord;
import io.netty.handler.codec.dns.DnsRecord;
import java.net.IDN;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes7.dex */
final class DnsAddressDecoder {
    private static final int INADDRSZ4 = 4;
    private static final int INADDRSZ6 = 16;

    private DnsAddressDecoder() {
    }

    static InetAddress decodeAddress(DnsRecord dnsRecord, String str, boolean z11) {
        if (!(dnsRecord instanceof DnsRawRecord)) {
            return null;
        }
        ByteBuf byteBufContent = ((ByteBufHolder) dnsRecord).content();
        int i11 = byteBufContent.readableBytes();
        if (i11 != 4 && i11 != 16) {
            return null;
        }
        byte[] bArr = new byte[i11];
        byteBufContent.getBytes(byteBufContent.readerIndex(), bArr);
        if (z11) {
            try {
                str = IDN.toUnicode(str);
            } catch (UnknownHostException e11) {
                throw new Error(e11);
            }
        }
        return InetAddress.getByAddress(str, bArr);
    }
}
