package io.netty.resolver.dns;

import io.netty.util.internal.PlatformDependent;
import java.net.InetSocketAddress;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class ShuffledDnsServerAddressStream implements DnsServerAddressStream {
    private final List<InetSocketAddress> addresses;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f78771i;

    ShuffledDnsServerAddressStream(List<InetSocketAddress> list) {
        this.addresses = list;
        shuffle();
    }

    private void shuffle() {
        Collections.shuffle(this.addresses, PlatformDependent.threadLocalRandom());
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public InetSocketAddress next() {
        int i11 = this.f78771i;
        InetSocketAddress inetSocketAddress = this.addresses.get(i11);
        int i12 = i11 + 1;
        if (i12 < this.addresses.size()) {
            this.f78771i = i12;
        } else {
            this.f78771i = 0;
            shuffle();
        }
        return inetSocketAddress;
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public int size() {
        return this.addresses.size();
    }

    public String toString() {
        return SequentialDnsServerAddressStream.toString("shuffled", this.f78771i, this.addresses);
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public ShuffledDnsServerAddressStream duplicate() {
        return new ShuffledDnsServerAddressStream(this.addresses, this.f78771i);
    }

    private ShuffledDnsServerAddressStream(List<InetSocketAddress> list, int i11) {
        this.addresses = list;
        this.f78771i = i11;
    }
}
