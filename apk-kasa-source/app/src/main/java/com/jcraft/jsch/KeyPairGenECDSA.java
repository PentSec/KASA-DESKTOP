package com.jcraft.jsch;

/* JADX INFO: loaded from: classes2.dex */
public interface KeyPairGenECDSA {
    byte[] getD();

    byte[] getR();

    byte[] getS();

    void init(int i11) throws Exception;
}
