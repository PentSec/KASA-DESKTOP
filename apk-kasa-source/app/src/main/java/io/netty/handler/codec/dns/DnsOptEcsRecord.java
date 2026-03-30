package io.netty.handler.codec.dns;

/* JADX INFO: loaded from: classes7.dex */
public interface DnsOptEcsRecord extends DnsOptPseudoRecord {
    byte[] address();

    int scopePrefixLength();

    int sourcePrefixLength();
}
