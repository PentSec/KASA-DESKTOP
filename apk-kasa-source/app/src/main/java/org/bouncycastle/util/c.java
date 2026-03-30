package org.bouncycastle.util;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static char[] f85480b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f85481a;

    public c(byte[] bArr) {
        this(bArr, BR.playbackViewModel);
    }

    public static byte[] a(byte[] bArr, int i11) {
        if (i11 % 8 != 0) {
            throw new IllegalArgumentException("bitLength must be a multiple of 8");
        }
        mi0.j jVar = new mi0.j(256);
        jVar.update(bArr, 0, bArr.length);
        int i12 = i11 / 8;
        byte[] bArr2 = new byte[i12];
        jVar.f(bArr2, 0, i12);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return a.c(((c) obj).f85481a, this.f85481a);
        }
        return false;
    }

    public int hashCode() {
        return a.w(this.f85481a);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 != this.f85481a.length; i11++) {
            if (i11 > 0) {
                stringBuffer.append(SSLClient.COLON);
            }
            stringBuffer.append(f85480b[(this.f85481a[i11] >>> 4) & 15]);
            stringBuffer.append(f85480b[this.f85481a[i11] & BinaryMemcacheOpcodes.PREPEND]);
        }
        return stringBuffer.toString();
    }

    public c(byte[] bArr, int i11) {
        this.f85481a = a(bArr, i11);
    }
}
