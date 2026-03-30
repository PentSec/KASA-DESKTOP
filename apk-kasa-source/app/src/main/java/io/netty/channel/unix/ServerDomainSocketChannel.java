package io.netty.channel.unix;

import io.netty.channel.a;

/* JADX INFO: loaded from: classes7.dex */
public interface ServerDomainSocketChannel extends a, UnixChannel {
    @Override // io.netty.channel.Channel
    DomainSocketAddress localAddress();

    @Override // io.netty.channel.Channel
    DomainSocketAddress remoteAddress();
}
