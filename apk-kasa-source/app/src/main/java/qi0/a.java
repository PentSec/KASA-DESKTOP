package qi0;

import java.math.BigInteger;
import org.bouncycastle.crypto.i;
import vi0.e;
import vi0.f;
import vi0.g;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private vi0.c f87166a;

    public org.bouncycastle.crypto.b a() {
        b bVar = b.f87167a;
        e eVarB = this.f87166a.b();
        BigInteger bigIntegerA = bVar.a(eVarB, this.f87166a.a());
        return new org.bouncycastle.crypto.b(new g(bVar.b(eVarB, bigIntegerA), eVarB), new f(bigIntegerA, eVarB));
    }

    public void b(i iVar) {
        this.f87166a = (vi0.c) iVar;
    }
}
