package com.tplink.libtpp2pstun.libs.stun.util;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: Address.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f71152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f71153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f71154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f71155d;

    public a(int firstOctet, int secondOctet, int thirdOctet, int fourthOctet) throws UtilityException {
        if (firstOctet < 0 || firstOctet > 255 || secondOctet < 0 || secondOctet > 255 || thirdOctet < 0 || thirdOctet > 255 || fourthOctet < 0 || fourthOctet > 255) {
            throw new UtilityException("Address is malformed.");
        }
        this.f71152a = firstOctet;
        this.f71153b = secondOctet;
        this.f71154c = thirdOctet;
        this.f71155d = fourthOctet;
    }

    public byte[] a() throws UtilityException {
        return new byte[]{b.b(this.f71152a), b.b(this.f71153b), b.b(this.f71154c), b.b(this.f71155d)};
    }

    public InetAddress b() throws UtilityException, UnknownHostException {
        return InetAddress.getByAddress(new byte[]{b.b(this.f71152a), b.b(this.f71153b), b.b(this.f71154c), b.b(this.f71155d)});
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            byte[] bArrA = a();
            byte[] bArrA2 = ((a) obj).a();
            if (bArrA[0] == bArrA2[0] && bArrA[1] == bArrA2[1] && bArrA[2] == bArrA2[2]) {
                if (bArrA[3] == bArrA2[3]) {
                    return true;
                }
            }
        } catch (UtilityException unused) {
        }
        return false;
    }

    public int hashCode() {
        return (this.f71152a << 24) + (this.f71153b << 16) + (this.f71154c << 8) + this.f71155d;
    }

    public String toString() {
        return this.f71152a + "." + this.f71153b + "." + this.f71154c + "." + this.f71155d;
    }
}
