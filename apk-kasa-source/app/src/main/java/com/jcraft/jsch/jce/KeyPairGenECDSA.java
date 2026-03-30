package com.jcraft.jsch.jce;

import com.jcraft.jsch.JSchException;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairGenECDSA implements com.jcraft.jsch.KeyPairGenECDSA {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    byte[] f9701d;
    ECParameterSpec params;
    ECPrivateKey prvKey;
    ECPublicKey pubKey;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    byte[] f9702r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    byte[] f9703s;

    private void bzero(byte[] bArr) {
        for (int i11 = 0; i11 < bArr.length; i11++) {
            bArr[i11] = 0;
        }
    }

    private byte[] chop0(byte[] bArr) {
        if (bArr[0] != 0 || (bArr[1] & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) == 0) {
            return bArr;
        }
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 1, bArr2, 0, length);
        bzero(bArr);
        return bArr2;
    }

    private byte[] insert0(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 1];
        System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        bzero(bArr);
        return bArr2;
    }

    @Override // com.jcraft.jsch.KeyPairGenECDSA
    public byte[] getD() {
        return this.f9701d;
    }

    ECPrivateKey getPrivateKey() {
        return this.prvKey;
    }

    ECPublicKey getPublicKey() {
        return this.pubKey;
    }

    @Override // com.jcraft.jsch.KeyPairGenECDSA
    public byte[] getR() {
        return this.f9702r;
    }

    @Override // com.jcraft.jsch.KeyPairGenECDSA
    public byte[] getS() {
        return this.f9703s;
    }

    @Override // com.jcraft.jsch.KeyPairGenECDSA
    public void init(int i11) throws Exception {
        String str;
        if (i11 == 256) {
            str = "secp256r1";
        } else if (i11 == 384) {
            str = "secp384r1";
        } else {
            if (i11 != 521) {
                throw new JSchException("unsupported key size: " + i11);
            }
            str = "secp521r1";
        }
        for (int i12 = 0; i12 < 1000; i12++) {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
            keyPairGenerator.initialize(new ECGenParameterSpec(str));
            KeyPair keyPairGenKeyPair = keyPairGenerator.genKeyPair();
            this.prvKey = (ECPrivateKey) keyPairGenKeyPair.getPrivate();
            ECPublicKey eCPublicKey = (ECPublicKey) keyPairGenKeyPair.getPublic();
            this.pubKey = eCPublicKey;
            this.params = eCPublicKey.getParams();
            this.f9701d = this.prvKey.getS().toByteArray();
            ECPoint w11 = this.pubKey.getW();
            this.f9702r = w11.getAffineX().toByteArray();
            byte[] byteArray = w11.getAffineY().toByteArray();
            this.f9703s = byteArray;
            byte[] bArr = this.f9702r;
            if (bArr.length == byteArray.length && ((i11 == 256 && bArr.length == 32) || ((i11 == 384 && bArr.length == 48) || (i11 == 521 && bArr.length == 66)))) {
                break;
            }
        }
        byte[] bArr2 = this.f9701d;
        if (bArr2.length < this.f9702r.length) {
            this.f9701d = insert0(bArr2);
        }
    }
}
