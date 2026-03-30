package com.jcraft.jsch.jce;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairGenRSA implements com.jcraft.jsch.KeyPairGenRSA {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte[] f9704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    byte[] f9705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    byte[] f9706e;

    /* JADX INFO: renamed from: ep, reason: collision with root package name */
    byte[] f9707ep;

    /* JADX INFO: renamed from: eq, reason: collision with root package name */
    byte[] f9708eq;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    byte[] f9709n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    byte[] f9710p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    byte[] f9711q;

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getC() {
        return this.f9704c;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getD() {
        return this.f9705d;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getE() {
        return this.f9706e;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getEP() {
        return this.f9707ep;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getEQ() {
        return this.f9708eq;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getN() {
        return this.f9709n;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getP() {
        return this.f9710p;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getQ() {
        return this.f9711q;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public void init(int i11) throws Exception {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(i11, new SecureRandom());
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) privateKey;
        this.f9705d = rSAPrivateKey.getPrivateExponent().toByteArray();
        this.f9706e = ((RSAPublicKey) publicKey).getPublicExponent().toByteArray();
        this.f9709n = rSAPrivateKey.getModulus().toByteArray();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) privateKey;
        this.f9704c = rSAPrivateCrtKey.getCrtCoefficient().toByteArray();
        this.f9707ep = rSAPrivateCrtKey.getPrimeExponentP().toByteArray();
        this.f9708eq = rSAPrivateCrtKey.getPrimeExponentQ().toByteArray();
        this.f9710p = rSAPrivateCrtKey.getPrimeP().toByteArray();
        this.f9711q = rSAPrivateCrtKey.getPrimeQ().toByteArray();
    }
}
