package v70;

import android.util.Base64;
import android.util.Log;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: CodecUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f91253a = "c";

    public static String a(byte[] bytes) {
        if (bytes == null) {
            return null;
        }
        return Base64.encodeToString(bytes, 2);
    }

    public static byte[] b(byte[] bytes) throws NoSuchAlgorithmException {
        if (bytes == null) {
            return bytes;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("md5");
        messageDigest.update(bytes);
        return messageDigest.digest();
    }

    public static String c(String value) {
        if (value == null) {
            return value;
        }
        try {
            return d(b(value.getBytes()));
        } catch (NoSuchAlgorithmException e11) {
            Log.e(f91253a, e11.toString());
            return value;
        }
    }

    public static String d(byte[] array) {
        if (array == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : array) {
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
