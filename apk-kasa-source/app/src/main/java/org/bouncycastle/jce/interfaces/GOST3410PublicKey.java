package org.bouncycastle.jce.interfaces;

import fj0.a;
import java.math.BigInteger;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes8.dex */
public interface GOST3410PublicKey extends PublicKey {
    /* synthetic */ a getParameters();

    BigInteger getY();
}
