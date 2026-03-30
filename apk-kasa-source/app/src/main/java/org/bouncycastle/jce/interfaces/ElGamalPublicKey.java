package org.bouncycastle.jce.interfaces;

import gj0.h;
import java.math.BigInteger;
import javax.crypto.interfaces.DHKey;
import javax.crypto.interfaces.DHPublicKey;

/* JADX INFO: loaded from: classes8.dex */
public interface ElGamalPublicKey extends DHKey, DHPublicKey {
    /* synthetic */ h getParameters();

    BigInteger getY();
}
