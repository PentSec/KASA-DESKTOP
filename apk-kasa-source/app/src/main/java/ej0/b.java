package ej0;

import gi0.c;
import ii0.d0;
import java.io.IOException;
import java.security.Principal;
import org.bouncycastle.asn1.q;

/* JADX INFO: loaded from: classes8.dex */
public class b extends d0 implements Principal {
    public b(c cVar) {
        super((q) cVar.c());
    }

    @Override // org.bouncycastle.asn1.l
    public byte[] e() {
        try {
            return f("DER");
        } catch (IOException e11) {
            throw new RuntimeException(e11.toString());
        }
    }

    @Override // java.security.Principal
    public String getName() {
        return toString();
    }
}
