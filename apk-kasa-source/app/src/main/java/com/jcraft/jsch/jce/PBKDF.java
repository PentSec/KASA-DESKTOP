package com.jcraft.jsch.jce;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public class PBKDF implements com.jcraft.jsch.PBKDF {
    @Override // com.jcraft.jsch.PBKDF
    public byte[] getKey(byte[] bArr, byte[] bArr2, int i11, int i12) {
        char[] cArr = new char[bArr.length];
        for (int i13 = 0; i13 < bArr.length; i13++) {
            cArr[i13] = (char) (bArr[i13] & 255);
        }
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(cArr, bArr2, i11, i12 * 8)).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException unused) {
            return null;
        }
    }
}
