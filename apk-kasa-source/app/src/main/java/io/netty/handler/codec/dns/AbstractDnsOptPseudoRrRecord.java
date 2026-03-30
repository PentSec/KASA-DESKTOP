package io.netty.handler.codec.dns;

import io.netty.util.internal.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractDnsOptPseudoRrRecord extends AbstractDnsRecord implements DnsOptPseudoRecord {
    protected AbstractDnsOptPseudoRrRecord(int i11, int i12, int i13) {
        super("", DnsRecordType.OPT, i11, packIntoLong(i12, i13));
    }

    private static long packIntoLong(int i11, int i12) {
        return ((long) (((i11 & 255) << 24) | ((i12 & 255) << 16) | 0 | 0)) & 4294967295L;
    }

    @Override // io.netty.handler.codec.dns.DnsOptPseudoRecord
    public int extendedRcode() {
        return (short) ((((int) timeToLive()) >> 24) & 255);
    }

    @Override // io.netty.handler.codec.dns.DnsOptPseudoRecord
    public int flags() {
        return (short) (((short) timeToLive()) & 255);
    }

    @Override // io.netty.handler.codec.dns.AbstractDnsRecord
    public String toString() {
        return toStringBuilder().toString();
    }

    final StringBuilder toStringBuilder() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(StringUtil.simpleClassName(this));
        sb2.append('(');
        sb2.append("OPT flags:");
        sb2.append(flags());
        sb2.append(" version:");
        sb2.append(version());
        sb2.append(" extendedRecode:");
        sb2.append(extendedRcode());
        sb2.append(" udp:");
        sb2.append(dnsClass());
        sb2.append(')');
        return sb2;
    }

    @Override // io.netty.handler.codec.dns.DnsOptPseudoRecord
    public int version() {
        return (short) ((((int) timeToLive()) >> 16) & 255);
    }

    protected AbstractDnsOptPseudoRrRecord(int i11) {
        super("", DnsRecordType.OPT, i11, 0L);
    }
}
