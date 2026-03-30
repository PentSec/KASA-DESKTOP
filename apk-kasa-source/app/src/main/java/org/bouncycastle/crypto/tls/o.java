package org.bouncycastle.crypto.tls;

import java.math.BigInteger;
import java.util.Vector;

/* JADX INFO: loaded from: classes8.dex */
public class o implements p0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final Vector f85164c = new Vector();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Vector f85165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f85166b;

    static {
        b(li0.b.f81960q);
        b(li0.b.f81961r);
        b(li0.b.f81962s);
        b(li0.b.f81963t);
        b(li0.b.f81964u);
        b(li0.b.f81947d);
        b(li0.b.f81948e);
        b(li0.b.f81949f);
        b(li0.b.f81950g);
        b(li0.b.f81951h);
        b(li0.b.f81952i);
    }

    public o() {
        this(2048);
    }

    private static void b(vi0.e eVar) {
        f85164c.addElement(eVar);
    }

    @Override // org.bouncycastle.crypto.tls.p0
    public boolean a(vi0.e eVar) {
        return f(eVar) && e(eVar);
    }

    protected boolean c(vi0.e eVar, vi0.e eVar2) {
        return eVar == eVar2 || (d(eVar.f(), eVar2.f()) && d(eVar.b(), eVar2.b()));
    }

    protected boolean d(BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger == bigInteger2 || bigInteger.equals(bigInteger2);
    }

    protected boolean e(vi0.e eVar) {
        for (int i11 = 0; i11 < this.f85165a.size(); i11++) {
            if (c(eVar, (vi0.e) this.f85165a.elementAt(i11))) {
                return true;
            }
        }
        return false;
    }

    protected boolean f(vi0.e eVar) {
        return eVar.f().bitLength() >= g();
    }

    public int g() {
        return this.f85166b;
    }

    public o(int i11) {
        this(f85164c, i11);
    }

    public o(Vector vector, int i11) {
        this.f85165a = vector;
        this.f85166b = i11;
    }
}
