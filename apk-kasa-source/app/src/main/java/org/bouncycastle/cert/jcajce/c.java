package org.bouncycastle.cert.jcajce;

import ii0.w;
import java.math.BigInteger;
import java.security.PublicKey;
import java.util.Date;

/* JADX INFO: loaded from: classes8.dex */
public class c extends ki0.b {
    public c(gi0.c cVar, BigInteger bigInteger, Date date, Date date2, gi0.c cVar2, PublicKey publicKey) {
        super(cVar, bigInteger, date, date2, cVar2, w.i(publicKey.getEncoded()));
    }
}
