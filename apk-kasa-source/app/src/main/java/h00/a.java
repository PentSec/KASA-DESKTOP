package h00;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AesUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    private static Cipher a(int i11) throws NoSuchPaddingException, NoSuchAlgorithmException {
        if (i11 == 1) {
            return Cipher.getInstance("AES/CBC/PKCS7Padding");
        }
        if (i11 == 2) {
            return Cipher.getInstance("AES/CTR/NoPadding");
        }
        return null;
    }

    public static int b(String str) {
        if ("AES-128-CBC".equals(str)) {
            return 1;
        }
        return "AES-128-CTR".equals(str) ? 2 : -1;
    }

    public static byte[] c(String str) {
        if (com.google.common.base.a.e(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    public static Cipher d(String str, String str2, int i11) {
        try {
            Cipher cipherA = a(i11);
            if (cipherA == null) {
                throw new RuntimeException("cipher is null");
            }
            try {
                cipherA.init(2, new SecretKeySpec(ac0.a.b(str), "AES"), new IvParameterSpec(c(str2)));
                return cipherA;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e11) {
                throw new RuntimeException(e11);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e12) {
            throw new RuntimeException(e12);
        }
    }

    public static Cipher e(byte[] bArr, byte[] bArr2, int i11) {
        try {
            Cipher cipherA = a(i11);
            if (cipherA == null) {
                throw new RuntimeException("cipher is null");
            }
            try {
                cipherA.init(2, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArr2));
                return cipherA;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e11) {
                throw new RuntimeException(e11);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e12) {
            throw new RuntimeException(e12);
        }
    }
}
