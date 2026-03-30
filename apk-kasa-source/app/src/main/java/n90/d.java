package n90;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: SignatureHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f83253b;

    public d(String accessKey, String secret) {
        this.f83252a = accessKey;
        this.f83253b = secret;
    }

    public String a(String requestBody) throws NoSuchAlgorithmException {
        byte[] bytes;
        if (requestBody != null) {
            bytes = requestBody.getBytes();
            if (bytes.length <= 0) {
                bytes = "{}".getBytes();
            }
        } else {
            bytes = "{}".getBytes();
        }
        String strA = v70.c.a(v70.c.b(bytes));
        v70.d.c("SignatureHelper", strA);
        return strA;
    }

    public String b(String contentMd5, long timeStamp, String nonce, String path) throws NoSuchAlgorithmException, InvalidKeyException {
        StringBuilder sb2 = new StringBuilder();
        if (contentMd5 != null) {
            sb2.append(contentMd5);
            sb2.append("\n");
        }
        sb2.append(timeStamp);
        sb2.append("\n");
        if (nonce != null) {
            sb2.append(nonce);
            sb2.append("\n");
        }
        sb2.append(path);
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f83253b.getBytes(), "HmacSHA1");
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(secretKeySpec);
        String strD = v70.c.d(mac.doFinal(sb2.toString().getBytes()));
        v70.d.c("SignatureHelper", strD);
        return strD;
    }
}
