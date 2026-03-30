package hi0;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.asn1.g1;
import org.bouncycastle.asn1.m;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements gi0.e {
    private int g(ASN1Encodable aSN1Encodable) {
        return c.e(c.q(aSN1Encodable)).hashCode();
    }

    public static Hashtable h(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            Object objNextElement = enumerationKeys.nextElement();
            hashtable2.put(objNextElement, hashtable.get(objNextElement));
        }
        return hashtable2;
    }

    private boolean j(boolean z11, gi0.b bVar, gi0.b[] bVarArr) {
        if (z11) {
            for (int length = bVarArr.length - 1; length >= 0; length--) {
                gi0.b bVar2 = bVarArr[length];
                if (bVar2 != null && k(bVar, bVar2)) {
                    bVarArr[length] = null;
                    return true;
                }
            }
        } else {
            for (int i11 = 0; i11 != bVarArr.length; i11++) {
                gi0.b bVar3 = bVarArr[i11];
                if (bVar3 != null && k(bVar, bVar3)) {
                    bVarArr[i11] = null;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // gi0.e
    public ASN1Encodable b(m mVar, String str) {
        if (str.length() == 0 || str.charAt(0) != '#') {
            if (str.length() != 0 && str.charAt(0) == '\\') {
                str = str.substring(1);
            }
            return i(mVar, str);
        }
        try {
            return c.p(str, 1);
        } catch (IOException unused) {
            throw new ASN1ParsingException("can't recode value for oid " + mVar.r());
        }
    }

    @Override // gi0.e
    public boolean d(gi0.c cVar, gi0.c cVar2) {
        gi0.b[] bVarArrK = cVar.k();
        gi0.b[] bVarArrK2 = cVar2.k();
        if (bVarArrK.length != bVarArrK2.length) {
            return false;
        }
        boolean z11 = (bVarArrK[0].g() == null || bVarArrK2[0].g() == null) ? false : !bVarArrK[0].g().h().equals(bVarArrK2[0].g().h());
        for (int i11 = 0; i11 != bVarArrK.length; i11++) {
            if (!j(z11, bVarArrK[i11], bVarArrK2)) {
                return false;
            }
        }
        return true;
    }

    @Override // gi0.e
    public int f(gi0.c cVar) {
        gi0.b[] bVarArrK = cVar.k();
        int iHashCode = 0;
        for (int i11 = 0; i11 != bVarArrK.length; i11++) {
            if (bVarArrK[i11].j()) {
                gi0.a[] aVarArrI = bVarArrK[i11].i();
                for (int i12 = 0; i12 != aVarArrI.length; i12++) {
                    iHashCode = (iHashCode ^ aVarArrI[i12].h().hashCode()) ^ g(aVarArrI[i12].i());
                }
            } else {
                iHashCode = (iHashCode ^ bVarArrK[i11].g().h().hashCode()) ^ g(bVarArrK[i11].g().i());
            }
        }
        return iHashCode;
    }

    protected ASN1Encodable i(m mVar, String str) {
        return new g1(str);
    }

    protected boolean k(gi0.b bVar, gi0.b bVar2) {
        return c.j(bVar, bVar2);
    }
}
