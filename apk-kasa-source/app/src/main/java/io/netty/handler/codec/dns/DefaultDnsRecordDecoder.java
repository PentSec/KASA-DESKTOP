package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultDnsRecordDecoder implements DnsRecordDecoder {
    static final String ROOT = ".";

    protected DefaultDnsRecordDecoder() {
    }

    public static String decodeName(ByteBuf byteBuf) {
        return DnsCodecUtil.decodeDomainName(byteBuf);
    }

    protected String decodeName0(ByteBuf byteBuf) {
        return decodeName(byteBuf);
    }

    @Override // io.netty.handler.codec.dns.DnsRecordDecoder
    public final DnsQuestion decodeQuestion(ByteBuf byteBuf) throws Exception {
        return new DefaultDnsQuestion(decodeName(byteBuf), DnsRecordType.valueOf(byteBuf.readUnsignedShort()), byteBuf.readUnsignedShort());
    }

    @Override // io.netty.handler.codec.dns.DnsRecordDecoder
    public final <T extends DnsRecord> T decodeRecord(ByteBuf byteBuf) throws Exception {
        int i11 = byteBuf.readerIndex();
        String strDecodeName = decodeName(byteBuf);
        int iWriterIndex = byteBuf.writerIndex();
        if (iWriterIndex - byteBuf.readerIndex() < 10) {
            byteBuf.readerIndex(i11);
            return null;
        }
        DnsRecordType dnsRecordTypeValueOf = DnsRecordType.valueOf(byteBuf.readUnsignedShort());
        int unsignedShort = byteBuf.readUnsignedShort();
        long unsignedInt = byteBuf.readUnsignedInt();
        int unsignedShort2 = byteBuf.readUnsignedShort();
        int i12 = byteBuf.readerIndex();
        if (iWriterIndex - i12 < unsignedShort2) {
            byteBuf.readerIndex(i11);
            return null;
        }
        T t11 = (T) decodeRecord(strDecodeName, dnsRecordTypeValueOf, unsignedShort, unsignedInt, byteBuf, i12, unsignedShort2);
        byteBuf.readerIndex(i12 + unsignedShort2);
        return t11;
    }

    protected DnsRecord decodeRecord(String str, DnsRecordType dnsRecordType, int i11, long j11, ByteBuf byteBuf, int i12, int i13) throws Exception {
        if (dnsRecordType == DnsRecordType.PTR) {
            return new DefaultDnsPtrRecord(str, i11, j11, decodeName0(byteBuf.duplicate().setIndex(i12, i12 + i13)));
        }
        if (dnsRecordType != DnsRecordType.CNAME && dnsRecordType != DnsRecordType.NS) {
            return new DefaultDnsRawRecord(str, dnsRecordType, i11, j11, byteBuf.retainedDuplicate().setIndex(i12, i12 + i13));
        }
        return new DefaultDnsRawRecord(str, dnsRecordType, i11, j11, DnsCodecUtil.decompressDomainName(byteBuf.duplicate().setIndex(i12, i12 + i13)));
    }
}
