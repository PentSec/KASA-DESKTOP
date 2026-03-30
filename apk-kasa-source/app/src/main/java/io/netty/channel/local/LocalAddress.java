package io.netty.channel.local;

import io.netty.channel.Channel;
import io.netty.util.internal.ObjectUtil;
import java.net.SocketAddress;

/* JADX INFO: loaded from: classes7.dex */
public final class LocalAddress extends SocketAddress implements Comparable<LocalAddress> {
    public static final LocalAddress ANY = new LocalAddress("ANY");
    private static final long serialVersionUID = 4644331421130916435L;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f78717id;
    private final String strVal;

    LocalAddress(Channel channel) {
        StringBuilder sb2 = new StringBuilder(16);
        sb2.append("local:E");
        sb2.append(Long.toHexString((((long) channel.hashCode()) & 4294967295L) | 4294967296L));
        sb2.setCharAt(7, ':');
        this.f78717id = sb2.substring(6);
        this.strVal = sb2.toString();
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocalAddress) {
            return this.f78717id.equals(((LocalAddress) obj).f78717id);
        }
        return false;
    }

    public int hashCode() {
        return this.f78717id.hashCode();
    }

    public String id() {
        return this.f78717id;
    }

    public String toString() {
        return this.strVal;
    }

    @Override // java.lang.Comparable
    public int compareTo(LocalAddress localAddress) {
        return this.f78717id.compareTo(localAddress.f78717id);
    }

    public LocalAddress(String str) {
        ObjectUtil.checkNotNull(str, "id");
        String lowerCase = str.trim().toLowerCase();
        if (!lowerCase.isEmpty()) {
            this.f78717id = lowerCase;
            this.strVal = "local:" + lowerCase;
            return;
        }
        throw new IllegalArgumentException("empty id");
    }
}
