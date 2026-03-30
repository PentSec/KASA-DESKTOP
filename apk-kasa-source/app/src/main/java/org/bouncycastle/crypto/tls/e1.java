package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.crypto.InvalidCipherTextException;

/* JADX INFO: loaded from: classes8.dex */
public class e1 {
    public static byte[] a(n0 n0Var, vi0.j0 j0Var, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[48];
        n0Var.c().nextBytes(bArr);
        i1.L0(n0Var.a(), bArr, 0);
        oi0.a aVar = new oi0.a(new pi0.h());
        aVar.a(true, new vi0.i0(j0Var, n0Var.c()));
        try {
            byte[] bArrB = aVar.b(bArr, 0, 48);
            if (i1.J(n0Var)) {
                outputStream.write(bArrB);
            } else {
                i1.q0(bArrB, outputStream);
            }
            return bArr;
        } catch (InvalidCipherTextException e11) {
            throw new TlsFatalAlert((short) 80, e11);
        }
    }
}
