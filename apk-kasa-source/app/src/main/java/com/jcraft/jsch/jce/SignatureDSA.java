package com.jcraft.jsch.jce;

import com.jcraft.jsch.Buffer;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.Signature;
import java.security.spec.DSAPrivateKeySpec;
import java.security.spec.DSAPublicKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public class SignatureDSA implements com.jcraft.jsch.SignatureDSA {
    KeyFactory keyFactory;
    Signature signature;

    @Override // com.jcraft.jsch.Signature
    public void init() throws Exception {
        this.signature = Signature.getInstance("SHA1withDSA");
        this.keyFactory = KeyFactory.getInstance("DSA");
    }

    protected byte[] normalize(byte[] bArr) {
        if (bArr.length <= 1 || bArr[0] != 0 || (bArr[1] & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0) {
            return bArr;
        }
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 1, bArr2, 0, length);
        return normalize(bArr2);
    }

    @Override // com.jcraft.jsch.SignatureDSA
    public void setPrvKey(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws Exception {
        this.signature.initSign(this.keyFactory.generatePrivate(new DSAPrivateKeySpec(new BigInteger(bArr), new BigInteger(bArr2), new BigInteger(bArr3), new BigInteger(bArr4))));
    }

    @Override // com.jcraft.jsch.SignatureDSA
    public void setPubKey(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws Exception {
        this.signature.initVerify(this.keyFactory.generatePublic(new DSAPublicKeySpec(new BigInteger(bArr), new BigInteger(bArr2), new BigInteger(bArr3), new BigInteger(bArr4))));
    }

    @Override // com.jcraft.jsch.Signature
    public byte[] sign() throws Exception {
        byte[] bArrSign = this.signature.sign();
        int i11 = bArrSign[3] & 255;
        byte[] bArr = new byte[i11];
        System.arraycopy(bArrSign, 4, bArr, 0, i11);
        int i12 = 4 + i11 + 1;
        int i13 = i12 + 1;
        int i14 = bArrSign[i12] & 255;
        byte[] bArr2 = new byte[i14];
        System.arraycopy(bArrSign, i13, bArr2, 0, i14);
        byte[] bArr3 = new byte[40];
        int i15 = i11 > 20 ? 1 : 0;
        int i16 = i11 > 20 ? 0 : 20 - i11;
        if (i11 > 20) {
            i11 = 20;
        }
        System.arraycopy(bArr, i15, bArr3, i16, i11);
        int i17 = i14 > 20 ? 1 : 0;
        int i18 = i14 > 20 ? 20 : 40 - i14;
        if (i14 > 20) {
            i14 = 20;
        }
        System.arraycopy(bArr2, i17, bArr3, i18, i14);
        return bArr3;
    }

    @Override // com.jcraft.jsch.Signature
    public void update(byte[] bArr) throws Exception {
        this.signature.update(bArr);
    }

    @Override // com.jcraft.jsch.Signature
    public boolean verify(byte[] bArr) throws Exception {
        Buffer buffer = new Buffer(bArr);
        if (new String(buffer.getString()).equals("ssh-dss")) {
            int i11 = buffer.getInt();
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, buffer.getOffSet(), bArr2, 0, i11);
            bArr = bArr2;
        }
        byte[] bArr3 = new byte[20];
        System.arraycopy(bArr, 0, bArr3, 0, 20);
        byte[] bArrNormalize = normalize(bArr3);
        byte[] bArr4 = new byte[20];
        System.arraycopy(bArr, 20, bArr4, 0, 20);
        byte[] bArrNormalize2 = normalize(bArr4);
        byte b11 = (bArrNormalize[0] & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0 ? (byte) 1 : (byte) 0;
        byte b12 = (bArrNormalize2[0] & DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE) != 0 ? (byte) 1 : (byte) 0;
        byte[] bArr5 = new byte[bArrNormalize.length + bArrNormalize2.length + 6 + b11 + b12];
        bArr5[0] = 48;
        byte length = (byte) (bArrNormalize.length + bArrNormalize2.length + 4);
        bArr5[1] = length;
        byte b13 = (byte) (length + b11);
        bArr5[1] = b13;
        bArr5[1] = (byte) (b13 + b12);
        bArr5[2] = 2;
        byte length2 = (byte) bArrNormalize.length;
        bArr5[3] = length2;
        bArr5[3] = (byte) (length2 + b11);
        System.arraycopy(bArrNormalize, 0, bArr5, b11 + 4, bArrNormalize.length);
        bArr5[bArr5[3] + 4] = 2;
        bArr5[bArr5[3] + 5] = (byte) bArrNormalize2.length;
        int i12 = bArr5[3] + 5;
        bArr5[i12] = (byte) (bArr5[i12] + b12);
        System.arraycopy(bArrNormalize2, 0, bArr5, bArr5[3] + 6 + b12, bArrNormalize2.length);
        return this.signature.verify(bArr5);
    }
}
