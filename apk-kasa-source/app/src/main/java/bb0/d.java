package bb0;

import android.text.TextUtils;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.devicecapability.actions.request.ActionRequest;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/* JADX INFO: compiled from: HTTPDigest.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f1175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f1176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f1177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f1178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1179e;

    public d(c client, a challenge) {
        this.f1175a = client;
        this.f1176b = challenge;
    }

    private void a() {
        this.f1177c = new b();
        e();
        b();
        d();
        c();
        h();
        j();
    }

    private void b() {
        String strA = this.f1176b.a();
        if (strA == null) {
            this.f1177c.j("md5");
        } else {
            this.f1177c.j(strA);
        }
    }

    private void c() {
        String strD = this.f1176b.d();
        int iIndexOf = strD.trim().indexOf(SSLClient.COMMA);
        if (iIndexOf > -1) {
            strD = strD.trim().substring(0, iIndexOf);
        }
        this.f1177c.l(strD);
    }

    private void d() {
        try {
            URL url = new URL(this.f1175a.c());
            String authority = url.getAuthority();
            String string = url.toString();
            this.f1177c.n(string.substring(string.indexOf(authority) + authority.length()));
        } catch (IndexOutOfBoundsException | MalformedURLException e11) {
            e11.printStackTrace();
            this.f1177c.n("/stream");
        }
    }

    private void e() {
        if (!"true".equals(this.f1176b.f())) {
            this.f1177c.p(this.f1175a.d());
            return;
        }
        this.f1177c.p(l((this.f1175a.d() + SSLClient.COLON + this.f1176b.e()).getBytes()));
        this.f1177c.o("true");
    }

    private String f() {
        String str = this.f1175a.d() + SSLClient.COLON + this.f1176b.e() + SSLClient.COLON + this.f1175a.a();
        if (!this.f1177c.a().endsWith("-sess")) {
            return str;
        }
        return SSLClient.COLON + l(str.getBytes()) + SSLClient.COLON + this.f1176b.b() + SSLClient.COLON + this.f1177c.b();
    }

    private String g() {
        String str = this.f1175a.b() + SSLClient.COLON + this.f1177c.f();
        if (!this.f1176b.d().equals("auth-int")) {
            return str;
        }
        return str + SSLClient.COLON + l(this.f1178d);
    }

    private void h() {
        String str = this.f1179e;
        if (str != null) {
            this.f1177c.k(str);
            b.i();
        } else {
            new SecureRandom().nextBytes(new byte[64]);
            this.f1177c.k(n(16));
            b.i();
        }
    }

    private String i() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Digest username=\"");
        sb2.append(this.f1177c.h());
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(SSLClient.COMMA);
        sb2.append("realm");
        sb2.append("=");
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(this.f1176b.e());
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(SSLClient.COMMA);
        sb2.append(ActionRequest.TYPE_URI);
        sb2.append("=");
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(this.f1177c.f());
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(SSLClient.COMMA);
        sb2.append("algorithm");
        sb2.append("=");
        sb2.append(this.f1176b.a());
        sb2.append(SSLClient.COMMA);
        sb2.append("nonce");
        sb2.append("=");
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(this.f1176b.b());
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(SSLClient.COMMA);
        sb2.append("nc");
        sb2.append("=");
        sb2.append(this.f1177c.c());
        sb2.append(SSLClient.COMMA);
        sb2.append("cnonce");
        sb2.append("=");
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(this.f1177c.b());
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(SSLClient.COMMA);
        sb2.append("qop");
        sb2.append("=");
        sb2.append(this.f1177c.d());
        sb2.append(SSLClient.COMMA);
        sb2.append(StreamControlType.RESPONSE);
        sb2.append("=");
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(this.f1177c.e());
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(SSLClient.COMMA);
        sb2.append("opaque");
        sb2.append("=");
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(this.f1176b.c());
        sb2.append(SSLClient.DOUBLE_QUOTATION);
        sb2.append(this.f1177c.g() == null ? "" : this.f1177c.g());
        return sb2.toString();
    }

    private void j() {
        this.f1177c.m(m(l(f().getBytes()), l(g().getBytes())));
    }

    private String l(byte[] src) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(this.f1177c.a().replace("-sess", ""));
            messageDigest.update(src);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b11)));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    private String m(String H1, String H2) {
        return l((H1 + SSLClient.COLON + (this.f1176b.b() + SSLClient.COLON + this.f1177c.c() + SSLClient.COLON + this.f1177c.b() + SSLClient.COLON + this.f1177c.d() + SSLClient.COLON + H2)).getBytes());
    }

    public String k() {
        if (this.f1177c == null) {
            a();
        }
        return i();
    }

    public String n(int keyLength) {
        SecureRandom secureRandom = new SecureRandom();
        String str = "";
        String str2 = "";
        for (int i11 = 0; i11 < keyLength; i11++) {
            try {
                str2 = i11 % 2 > 0 ? str2 + Integer.toHexString((secureRandom.nextInt() % 10) + 48).toLowerCase() : str2 + Integer.toHexString((secureRandom.nextInt() % 26) + 97).toLowerCase();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        str = str2;
        return (TextUtils.isEmpty(str) || str.length() != keyLength) ? "a9h5b7i3j2y8c0a6" : str;
    }
}
