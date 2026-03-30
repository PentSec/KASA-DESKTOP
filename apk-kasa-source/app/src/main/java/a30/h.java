package a30;

import android.util.Base64;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: EncryptUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0019\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0001\"\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\b\"\u0014\u0010\u000b\u001a\u00020\u00018\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0006\u0010\n\"\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"", "", "f", "a", "d", "c", "b", "", "[C", "HEX_CHARS", "Ljava/lang/String;", "PUBLIC_RSA_KEY", "Ljava/security/PublicKey;", "Ljava/security/PublicKey;", "getPublicKey", "()Ljava/security/PublicKey;", "publicKey", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 5, mv = {1, 7, 1}, xs = "com/tplink/libtapocameranetwork/util/Utils")
final /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final PublicKey f111c;

    static {
        char[] charArray = "0123456789ABCDEF".toCharArray();
        j.g(charArray, "this as java.lang.String).toCharArray()");
        f109a = charArray;
        f110b = "\n    MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQC4D6i0oD/Ga5qb//RfSe8MrPVI\n    rMIGecCxkcGWGj9kxxk74qQNq8XUuXoy2PczQ30BpiRHrlkbtBEPeWLpq85tfubT\n    UjhBz1NPNvWrC88uaYVGvzNpgzZOqDC35961uPTuvdUa8vztcUQjEZy16WbmetRj\n    URFIiWJgFCmemyYVbQIDAQAB\n    ";
        PublicKey publicKeyE = e();
        j.g(publicKeyE, "{\n    val keyBytes = Bas…ublic(keySpec)\n}.invoke()");
        f111c = publicKeyE;
    }

    public static final String a(String str) {
        j.h(str, "<this>");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = str.getBytes(kotlin.text.d.UTF_8);
            j.g(bytes, "this as java.lang.String).getBytes(charset)");
            messageDigest.update(bytes);
            byte[] messageDigest2 = messageDigest.digest();
            j.g(messageDigest2, "messageDigest");
            return g.f(messageDigest2);
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static final String b(String str) throws UnsupportedEncodingException {
        j.h(str, "<this>");
        String decodeUrlComponent = URLDecoder.decode(str, "UTF-8");
        j.g(decodeUrlComponent, "decodeUrlComponent");
        return decodeUrlComponent;
    }

    public static final String c(String str) throws UnsupportedEncodingException {
        j.h(str, "<this>");
        String strEncode = URLEncoder.encode(str, "UTF-8");
        j.g(strEncode, "encode(this, \"UTF-8\")");
        return strEncode;
    }

    public static final String d(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        j.h(str, "<this>");
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, f111c);
        Charset charset = kotlin.text.d.UTF_8;
        byte[] bytes = str.getBytes(charset);
        j.g(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] base64 = Base64.encode(cipher.doFinal(bytes), 2);
        j.g(base64, "base64");
        return new String(base64, charset);
    }

    private static final PublicKey e() {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(f110b, 0)));
    }

    public static final String f(byte[] bArr) {
        j.h(bArr, "<this>");
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b11 : bArr) {
            int i11 = (b11 & 240) >>> 4;
            int i12 = b11 & BinaryMemcacheOpcodes.PREPEND;
            char[] cArr = f109a;
            stringBuffer.append(cArr[i11]);
            stringBuffer.append(cArr[i12]);
        }
        String string = stringBuffer.toString();
        j.g(string, "result.toString()");
        return string;
    }
}
