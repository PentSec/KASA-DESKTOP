package com.tplinkra.tpcommon.tpclient.klap.utils;

import com.tplinkra.common.logging.SDKLogger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes7.dex */
public class EncryptUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SDKLogger f73706a = SDKLogger.v(EncryptUtils.class);

    public static String a(byte[] bArr) {
        try {
            return e(MessageDigest.getInstance("md5").digest(bArr));
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static String b(String str) {
        try {
            return e(MessageDigest.getInstance("md5").digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return str;
        }
    }

    public static byte[] c(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA-256").digest(bArr);
        } catch (NoSuchAlgorithmException e11) {
            f73706a.info(e11.toString());
            return null;
        }
    }

    public static String d(byte[] bArr) {
        try {
            return e(MessageDigest.getInstance("SHA-256").digest(bArr));
        } catch (NoSuchAlgorithmException e11) {
            f73706a.info(e11.toString());
            return "";
        }
    }

    private static String e(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & 255);
            if (hexString.length() == 1) {
                sb2.append("0");
                sb2.append(hexString);
            } else {
                sb2.append(hexString);
            }
        }
        return sb2.toString();
    }
}
