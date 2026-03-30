package com.tplinkra.tplink.appserver.internal;

import ac0.a;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes7.dex */
public class AppServerHttpClientHelper {
    private static final String COMMA = ",";
    private static final String EMPTY = " ";
    private static final String HMACSHA1 = "HmacSHA1";
    private static final String MD5 = "md5";

    public static String byte2hex(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; bArr != null && i11 < bArr.length; i11++) {
            String hexString = Integer.toHexString(bArr[i11] & 255);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString().toLowerCase();
    }

    public static String getAuthorization(String str, String str2, String str3, String str4) {
        return "TimeStamp=" + str + ", Nonce=" + str2 + ", AccessKey=" + str3 + ", Signature=" + str4;
    }

    public static String getContentMD5(String str) {
        byte[] bArrDigest;
        try {
            bArrDigest = MessageDigest.getInstance(MD5).digest(str.getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            bArrDigest = null;
        }
        return a.d(bArrDigest);
    }

    public static String getNonce() {
        return UUID.randomUUID().toString();
    }

    public static String getSignature(String str, String str2, String str3, String str4, String str5) {
        String str6 = str + "\n" + str2 + "\n" + str3 + "\n" + str4;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str5.getBytes(), HMACSHA1);
            Mac mac = Mac.getInstance(HMACSHA1);
            mac.init(secretKeySpec);
            return byte2hex(mac.doFinal(str6.getBytes()));
        } catch (InvalidKeyException | NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
