package io.netty.handler.codec.socksx.v4;

import io.netty.handler.codec.socksx.SocksMessage;

/* JADX INFO: loaded from: classes7.dex */
public interface Socks4CommandResponse extends SocksMessage {
    String dstAddr();

    int dstPort();

    Socks4CommandStatus status();
}
