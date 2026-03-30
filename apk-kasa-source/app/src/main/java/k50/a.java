package k50;

import com.tplink.libtpmediakitutility.GenKey;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.db.android.model.Device;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

/* JADX INFO: compiled from: StreamAesUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    private static v70.a a(String username, String nonce, String password) throws NoSuchAlgorithmException {
        if (GenKey.b().equals(username)) {
            v70.d.c("StreamAesUtils", "AES use User Password");
        } else {
            if (!"none".equals(username)) {
                v70.d.c("StreamAesUtils", "AES key-exchange unknown username");
                return null;
            }
            password = GenKey.a();
        }
        return new v70.a(c(nonce + SSLClient.COLON + password), c(username + SSLClient.COLON + nonce));
    }

    public static v70.a b(String keyExchange, String password) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        String str;
        HashMap map = new HashMap();
        String[] strArrSplit = keyExchange.split(SSLClient.WHITE_SPACE);
        if (strArrSplit == null) {
            return null;
        }
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.trim().split("=", 2);
            if (strArrSplit2.length == 2 && (str = strArrSplit2[0]) != null && strArrSplit2[1] != null) {
                String strTrim = str.trim();
                String strTrim2 = strArrSplit2[1].replace(SSLClient.DOUBLE_QUOTATION, "").trim();
                if (strTrim2 != null) {
                    map.put(strTrim, strTrim2);
                }
            }
        }
        if (!map.containsKey("nonce")) {
            return null;
        }
        v70.d.c("StreamAesUtils", "cipher=" + ((String) map.get("cipher")));
        v70.d.c("StreamAesUtils", "username=" + ((String) map.get(Device.USERNAME)));
        v70.d.c("StreamAesUtils", "padding=" + ((String) map.get("padding")));
        v70.d.c("StreamAesUtils", "algorithm=" + ((String) map.get("algorithm")));
        v70.d.c("StreamAesUtils", "nonce=" + ((String) map.get("nonce")));
        return a((String) map.get(Device.USERNAME), (String) map.get("nonce"), password);
    }

    private static byte[] c(String string) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.update(string.getBytes());
        return messageDigest.digest();
    }
}
