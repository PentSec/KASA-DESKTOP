package io.netty.handler.codec.socksx.v5;

/* JADX INFO: loaded from: classes7.dex */
public interface Socks5CommandRequest extends a {
    String dstAddr();

    Socks5AddressType dstAddrType();

    int dstPort();

    Socks5CommandType type();
}
