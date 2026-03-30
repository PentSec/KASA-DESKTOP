package org.bouncycastle.cert;

import ii0.m;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.t0;
import org.bouncycastle.util.g;

/* JADX INFO: loaded from: classes8.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Set f84985a = Collections.unmodifiableSet(new HashSet());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List f84986b = Collections.unmodifiableList(new ArrayList());

    static boolean[] a(l0 l0Var) {
        if (l0Var == null) {
            return null;
        }
        byte[] bArrP = l0Var.p();
        int length = (bArrP.length * 8) - l0Var.r();
        boolean[] zArr = new boolean[length];
        for (int i11 = 0; i11 != length; i11++) {
            zArr[i11] = (bArrP[i11 / 8] & (128 >>> (i11 % 8))) != 0;
        }
        return zArr;
    }

    static Set b(m mVar) {
        return mVar == null ? f84985a : Collections.unmodifiableSet(new HashSet(Arrays.asList(mVar.g())));
    }

    static List c(m mVar) {
        return mVar == null ? f84986b : Collections.unmodifiableList(Arrays.asList(mVar.i()));
    }

    static Set d(m mVar) {
        return mVar == null ? f84985a : Collections.unmodifiableSet(new HashSet(Arrays.asList(mVar.m())));
    }

    static boolean e(ii0.a aVar, ii0.a aVar2) {
        if (!aVar.g().equals((ASN1Primitive) aVar2.g())) {
            return false;
        }
        if (g.c("org.bouncycastle.x509.allow_absent_equiv_NULL")) {
            if (aVar.j() == null) {
                return aVar2.j() == null || aVar2.j().equals(t0.f84956a);
            }
            if (aVar2.j() == null) {
                return aVar.j() == null || aVar.j().equals(t0.f84956a);
            }
        }
        if (aVar.j() != null) {
            return aVar.j().equals(aVar2.j());
        }
        if (aVar2.j() != null) {
            return aVar2.j().equals(aVar.j());
        }
        return true;
    }

    static ASN1Primitive f(byte[] bArr) throws IOException {
        ASN1Primitive aSN1PrimitiveJ = ASN1Primitive.j(bArr);
        if (aSN1PrimitiveJ != null) {
            return aSN1PrimitiveJ;
        }
        throw new IOException("no content found");
    }

    static Date g(h hVar) {
        try {
            return hVar.p();
        } catch (ParseException e11) {
            throw new IllegalStateException("unable to recover date: " + e11.getMessage());
        }
    }
}
