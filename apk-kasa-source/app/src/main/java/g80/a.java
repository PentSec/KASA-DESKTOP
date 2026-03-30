package g80;

import android.content.Context;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AESEncryptor.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f76463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f76464b = "0123456789ABCDEF";

    public a(String str) {
        this.f76463a = str;
    }

    private void a(StringBuffer stringBuffer, byte b11) {
        stringBuffer.append("0123456789ABCDEF".charAt((b11 >> 4) & 15));
        stringBuffer.append("0123456789ABCDEF".charAt(b11 & BinaryMemcacheOpcodes.PREPEND));
    }

    public byte[] b(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(2, secretKeySpec);
        return cipher.doFinal(bArr2);
    }

    public String c(String str, Context context) throws Exception {
        String str2 = this.f76463a;
        return str2 != null ? d(str, context, str2) : str;
    }

    public String d(String str, Context context, String str2) throws Exception {
        return new String(b(ac0.a.g(str2.getBytes("utf-8")), h(str)));
    }

    public byte[] e(byte[] bArr, byte[] bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(1, secretKeySpec);
        return cipher.doFinal(bArr2);
    }

    public String f(String str, Context context) throws Exception {
        String str2 = this.f76463a;
        return str2 != null ? g(str, context, str2) : str;
    }

    public String g(String str, Context context, String str2) throws Exception {
        return i(e(ac0.a.g(str2.getBytes("utf-8")), str.getBytes()));
    }

    public byte[] h(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            bArr[i11] = Integer.valueOf(str.substring(i12, i12 + 2), 16).byteValue();
        }
        return bArr;
    }

    public String i(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (byte b11 : bArr) {
            a(stringBuffer, b11);
        }
        return stringBuffer.toString();
    }
}
