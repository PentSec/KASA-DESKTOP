package org.bouncycastle.jce.interfaces;

import fj0.a;
import java.math.BigInteger;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes8.dex */
public interface GOST3410PrivateKey extends PrivateKey {
    /* synthetic */ a getParameters();

    BigInteger getX();
}
