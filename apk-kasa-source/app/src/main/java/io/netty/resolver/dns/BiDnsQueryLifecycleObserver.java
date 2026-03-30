package io.netty.resolver.dns;

import io.netty.channel.ChannelFuture;
import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.codec.dns.DnsResponseCode;
import io.netty.util.internal.ObjectUtil;
import java.net.InetSocketAddress;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class BiDnsQueryLifecycleObserver implements DnsQueryLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DnsQueryLifecycleObserver f78763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DnsQueryLifecycleObserver f78764b;

    public BiDnsQueryLifecycleObserver(DnsQueryLifecycleObserver dnsQueryLifecycleObserver, DnsQueryLifecycleObserver dnsQueryLifecycleObserver2) {
        this.f78763a = (DnsQueryLifecycleObserver) ObjectUtil.checkNotNull(dnsQueryLifecycleObserver, "a");
        this.f78764b = (DnsQueryLifecycleObserver) ObjectUtil.checkNotNull(dnsQueryLifecycleObserver2, "b");
    }

    @Override // io.netty.resolver.dns.DnsQueryLifecycleObserver
    public DnsQueryLifecycleObserver queryCNAMEd(DnsQuestion dnsQuestion) {
        try {
            this.f78763a.queryCNAMEd(dnsQuestion);
            return this;
        } finally {
            this.f78764b.queryCNAMEd(dnsQuestion);
        }
    }

    @Override // io.netty.resolver.dns.DnsQueryLifecycleObserver
    public void queryCancelled(int i11) {
        try {
            this.f78763a.queryCancelled(i11);
        } finally {
            this.f78764b.queryCancelled(i11);
        }
    }

    @Override // io.netty.resolver.dns.DnsQueryLifecycleObserver
    public void queryFailed(Throwable th2) {
        try {
            this.f78763a.queryFailed(th2);
        } finally {
            this.f78764b.queryFailed(th2);
        }
    }

    @Override // io.netty.resolver.dns.DnsQueryLifecycleObserver
    public DnsQueryLifecycleObserver queryNoAnswer(DnsResponseCode dnsResponseCode) {
        try {
            this.f78763a.queryNoAnswer(dnsResponseCode);
            return this;
        } finally {
            this.f78764b.queryNoAnswer(dnsResponseCode);
        }
    }

    @Override // io.netty.resolver.dns.DnsQueryLifecycleObserver
    public DnsQueryLifecycleObserver queryRedirected(List<InetSocketAddress> list) {
        try {
            this.f78763a.queryRedirected(list);
            return this;
        } finally {
            this.f78764b.queryRedirected(list);
        }
    }

    @Override // io.netty.resolver.dns.DnsQueryLifecycleObserver
    public void querySucceed() {
        try {
            this.f78763a.querySucceed();
        } finally {
            this.f78764b.querySucceed();
        }
    }

    @Override // io.netty.resolver.dns.DnsQueryLifecycleObserver
    public void queryWritten(InetSocketAddress inetSocketAddress, ChannelFuture channelFuture) {
        try {
            this.f78763a.queryWritten(inetSocketAddress, channelFuture);
        } finally {
            this.f78764b.queryWritten(inetSocketAddress, channelFuture);
        }
    }
}
