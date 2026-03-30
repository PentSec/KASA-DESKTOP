package com.jcraft.jsch.jce;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.DSAKey;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.interfaces.DSAPublicKey;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairGenDSA implements com.jcraft.jsch.KeyPairGenDSA {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    byte[] f9696g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    byte[] f9697p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    byte[] f9698q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    byte[] f9699x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    byte[] f9700y;

    @Override // com.jcraft.jsch.KeyPairGenDSA
    public byte[] getG() {
        return this.f9696g;
    }

    @Override // com.jcraft.jsch.KeyPairGenDSA
    public byte[] getP() {
        return this.f9697p;
    }

    @Override // com.jcraft.jsch.KeyPairGenDSA
    public byte[] getQ() {
        return this.f9698q;
    }

    @Override // com.jcraft.jsch.KeyPairGenDSA
    public byte[] getX() {
        return this.f9699x;
    }

    @Override // com.jcraft.jsch.KeyPairGenDSA
    public byte[] getY() {
        return this.f9700y;
    }

    @Override // com.jcraft.jsch.KeyPairGenDSA
    public void init(int i11) throws Exception {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("DSA");
        keyPairGenerator.initialize(i11, new SecureRandom());
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        this.f9699x = ((DSAPrivateKey) privateKey).getX().toByteArray();
        this.f9700y = ((DSAPublicKey) publicKey).getY().toByteArray();
        DSAParams params = ((DSAKey) privateKey).getParams();
        this.f9697p = params.getP().toByteArray();
        this.f9698q = params.getQ().toByteArray();
        this.f9696g = params.getG().toByteArray();
    }
}
