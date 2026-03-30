package bb0;

import android.text.TextUtils;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: Authenticate.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f1160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f1161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f1162i;

    private a() {
    }

    private boolean g(String header) {
        return header.toLowerCase().startsWith("digest");
    }

    private void h(String challenge) {
        if (g(challenge)) {
            l(challenge);
            int iIndexOf = challenge.toLowerCase().indexOf("realm");
            if (iIndexOf < 0) {
                return;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(challenge.substring(iIndexOf), SSLClient.COMMA);
            while (stringTokenizer.hasMoreTokens()) {
                n(stringTokenizer.nextToken());
            }
            p("MD5");
        }
    }

    private void i(String header) {
        String lowerCase = header.toLowerCase();
        int iIndexOf = lowerCase.indexOf("qop=");
        if (iIndexOf < 0) {
            return;
        }
        int iIndexOf2 = lowerCase.indexOf(SSLClient.DOUBLE_QUOTATION, iIndexOf + 4);
        int i11 = iIndexOf2 + 1;
        int iIndexOf3 = lowerCase.indexOf(SSLClient.DOUBLE_QUOTATION, i11);
        if (iIndexOf2 < 0 || iIndexOf3 < 0) {
            return;
        }
        try {
            v(header.substring(i11, iIndexOf3));
        } catch (IndexOutOfBoundsException e11) {
            e11.printStackTrace();
        }
    }

    public static a j(String digestHeader) {
        a aVar = new a();
        aVar.h(digestHeader);
        return aVar;
    }

    private void k(String header) {
        String lowerCase = header.toLowerCase();
        int iIndexOf = lowerCase.indexOf("domain=");
        if (iIndexOf < 0) {
            return;
        }
        int iIndexOf2 = lowerCase.indexOf(SSLClient.DOUBLE_QUOTATION, iIndexOf);
        int iIndexOf3 = lowerCase.indexOf(SSLClient.DOUBLE_QUOTATION, iIndexOf2 + 1);
        if (iIndexOf2 < 0 || iIndexOf3 < 0) {
            return;
        }
        try {
            r(header.substring(iIndexOf + 1, iIndexOf3));
        } catch (IndexOutOfBoundsException e11) {
            e11.printStackTrace();
        }
    }

    private void l(String headerValue) {
        k(headerValue);
        i(headerValue);
    }

    private void m(String val) {
        val.replaceAll("\\\"", SSLClient.DOUBLE_QUOTATION);
        s(val);
    }

    private void n(String param) {
        String lowerCase;
        int iIndexOf = param.indexOf("=");
        if (iIndexOf < 0) {
            return;
        }
        String strSubstring = null;
        try {
            lowerCase = param.substring(0, iIndexOf).toLowerCase();
            try {
                strSubstring = param.substring(iIndexOf + 1);
            } catch (IndexOutOfBoundsException e11) {
                e = e11;
                e.printStackTrace();
            }
        } catch (IndexOutOfBoundsException e12) {
            e = e12;
            lowerCase = null;
        }
        if (TextUtils.isEmpty(lowerCase) || TextUtils.isEmpty(strSubstring)) {
            return;
        }
        try {
            String strO = o(strSubstring);
            if ("nonce".equals(lowerCase)) {
                m(strO);
            } else {
                u(lowerCase, strO);
            }
        } catch (IndexOutOfBoundsException e13) {
            e13.printStackTrace();
        }
    }

    private String o(String val) throws IndexOutOfBoundsException {
        if (val.charAt(0) == '\"') {
            val = val.substring(1);
        }
        return val.charAt(val.length() - 1) == '\"' ? val.substring(0, val.length() - 1) : val;
    }

    private void p(String algorithm) {
        this.f1159f = algorithm;
    }

    private void q(String charSet) {
        this.f1161h = charSet;
    }

    private void r(String domains) {
        this.f1155b = domains;
    }

    private void s(String nonce) {
        this.f1156c = nonce;
    }

    private void t(String opaque) {
        this.f1157d = opaque;
    }

    private void u(String key, String val) {
        if (key.equals("realm")) {
            w(val);
            return;
        }
        if (key.equals("opaque")) {
            t(val);
            return;
        }
        if (key.equals("stale")) {
            x(val);
            return;
        }
        if (key.equals("algorithm")) {
            p(val);
        } else if (key.equals("charset")) {
            q(val);
        } else if (key.equals("userhash")) {
            y(val);
        }
    }

    private void v(String qop) {
        this.f1160g = qop;
    }

    private void w(String realm) {
        this.f1154a = realm;
    }

    private void x(String stale) {
        this.f1158e = stale;
    }

    private void y(String userHash) {
        this.f1162i = userHash;
    }

    public String a() {
        return this.f1159f;
    }

    public String b() {
        return this.f1156c;
    }

    public String c() {
        return this.f1157d;
    }

    public String d() {
        return this.f1160g;
    }

    public String e() {
        return this.f1154a;
    }

    public String f() {
        return this.f1162i;
    }
}
