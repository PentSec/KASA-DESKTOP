package org.bouncycastle.jcajce.provider.asymmetric.edec;

import com.tplink.libtpmediastatistics.SSLClient;
import org.bouncycastle.util.c;
import org.bouncycastle.util.encoders.d;
import org.bouncycastle.util.i;
import vi0.m0;
import vi0.o0;
import vi0.v;
import vi0.x;

/* JADX INFO: loaded from: classes8.dex */
class b {
    private static String a(byte[] bArr) {
        return new c(bArr).toString();
    }

    static boolean b(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return !b(bArr, bArr);
        }
        int i11 = 0;
        for (int i12 = 0; i12 != bArr.length; i12++) {
            i11 |= bArr[i12] ^ bArr2[i12];
        }
        return i11 == 0;
    }

    static String c(String str, String str2, vi0.b bVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String strD = i.d();
        byte[] bArrC = bVar instanceof o0 ? ((o0) bVar).c() : bVar instanceof x ? ((x) bVar).c() : bVar instanceof m0 ? ((m0) bVar).c() : ((v) bVar).c();
        stringBuffer.append(str2);
        stringBuffer.append(SSLClient.WHITE_SPACE);
        stringBuffer.append(str);
        stringBuffer.append(" [");
        stringBuffer.append(a(bArrC));
        stringBuffer.append("]");
        stringBuffer.append(strD);
        stringBuffer.append("    public data: ");
        stringBuffer.append(d.d(bArrC));
        stringBuffer.append(strD);
        return stringBuffer.toString();
    }
}
