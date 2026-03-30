package com.jcraft.jsch;

/* JADX INFO: loaded from: classes2.dex */
public interface KeyPairGenDSA {
    byte[] getG();

    byte[] getP();

    byte[] getQ();

    byte[] getX();

    byte[] getY();

    void init(int i11) throws Exception;
}
