package io.netty.resolver.dns.macos;

import io.netty.channel.unix.NativeInetAddress;
import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes7.dex */
final class DnsResolver {
    private final String domain;
    private final InetSocketAddress[] nameservers;
    private final String options;
    private final int port;
    private final int searchOrder;
    private final String[] searches;
    private final int timeout;

    DnsResolver(String str, byte[][] bArr, int i11, String[] strArr, String str2, int i12, int i13) {
        this.domain = str;
        if (bArr == null) {
            this.nameservers = new InetSocketAddress[0];
        } else {
            this.nameservers = new InetSocketAddress[bArr.length];
            for (int i14 = 0; i14 < bArr.length; i14++) {
                byte[] bArr2 = bArr[i14];
                this.nameservers[i14] = NativeInetAddress.address(bArr2, 0, bArr2.length);
            }
        }
        this.port = i11;
        this.searches = strArr;
        this.options = str2;
        this.timeout = i12;
        this.searchOrder = i13;
    }

    String domain() {
        return this.domain;
    }

    InetSocketAddress[] nameservers() {
        return this.nameservers;
    }

    String options() {
        return this.options;
    }

    int port() {
        return this.port;
    }

    int searchOrder() {
        return this.searchOrder;
    }

    String[] searches() {
        return this.searches;
    }

    int timeout() {
        return this.timeout;
    }
}
