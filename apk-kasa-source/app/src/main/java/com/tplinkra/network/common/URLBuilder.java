package com.tplinkra.network.common;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.helpers.KeyValue;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class URLBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f73333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f73334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f73335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f73336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f73337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f73338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f73339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f73340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<KeyValue> f73341k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f73342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Charset f73343m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f73344n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f73345o;

    public URLBuilder() {
        this.f73337g = -1;
    }

    private String c() {
        StringBuilder sb2 = new StringBuilder();
        String str = this.f73331a;
        if (str != null) {
            sb2.append(str);
            sb2.append(':');
        }
        String str2 = this.f73332b;
        if (str2 != null) {
            sb2.append(str2);
        } else {
            if (this.f73333c != null) {
                sb2.append("//");
                sb2.append(this.f73333c);
            } else if (this.f73336f != null) {
                sb2.append("//");
                String str3 = this.f73335e;
                if (str3 != null) {
                    sb2.append(str3);
                    sb2.append("@");
                } else {
                    String str4 = this.f73334d;
                    if (str4 != null) {
                        sb2.append(h(str4));
                        sb2.append("@");
                    }
                }
                if (NetworkUtils.a(this.f73336f)) {
                    sb2.append("[");
                    sb2.append(this.f73336f);
                    sb2.append("]");
                } else {
                    sb2.append(this.f73336f);
                }
                if (this.f73337g >= 0) {
                    sb2.append(SSLClient.COLON);
                    sb2.append(this.f73337g);
                }
            }
            String str5 = this.f73339i;
            if (str5 != null) {
                sb2.append(j(str5));
            } else {
                String str6 = this.f73338h;
                if (str6 != null) {
                    sb2.append(e(j(str6)));
                }
            }
            if (this.f73340j != null) {
                sb2.append("?");
                sb2.append(this.f73340j);
            } else if (this.f73341k != null) {
                sb2.append("?");
                sb2.append(g(this.f73341k));
            } else if (this.f73342l != null) {
                sb2.append("?");
                sb2.append(f(this.f73342l));
            }
        }
        if (this.f73345o != null) {
            sb2.append("#");
            sb2.append(this.f73345o);
        } else if (this.f73344n != null) {
            sb2.append("#");
            sb2.append(f(this.f73344n));
        }
        return sb2.toString();
    }

    private void d(URI uri) {
        this.f73331a = uri.getScheme();
        this.f73332b = uri.getRawSchemeSpecificPart();
        this.f73333c = uri.getRawAuthority();
        this.f73336f = uri.getHost();
        this.f73337g = uri.getPort();
        this.f73335e = uri.getRawUserInfo();
        this.f73334d = uri.getUserInfo();
        this.f73339i = uri.getRawPath();
        this.f73338h = uri.getPath();
        this.f73340j = uri.getRawQuery();
        String rawQuery = uri.getRawQuery();
        Charset charset = this.f73343m;
        if (charset == null) {
            charset = Consts.f73317a;
        }
        this.f73341k = k(rawQuery, charset);
        this.f73345o = uri.getRawFragment();
        this.f73344n = uri.getFragment();
    }

    private String e(String str) {
        Charset charset = this.f73343m;
        if (charset == null) {
            charset = Consts.f73317a;
        }
        return URLEncodedUtils.b(str, charset);
    }

    private String f(String str) {
        Charset charset = this.f73343m;
        if (charset == null) {
            charset = Consts.f73317a;
        }
        return URLEncodedUtils.c(str, charset);
    }

    private String g(List<KeyValue> list) {
        Charset charset = this.f73343m;
        if (charset == null) {
            charset = Consts.f73317a;
        }
        return URLEncodedUtils.g(list, charset);
    }

    private String h(String str) {
        Charset charset = this.f73343m;
        if (charset == null) {
            charset = Consts.f73317a;
        }
        return URLEncodedUtils.d(str, charset);
    }

    private static String j(String str) {
        if (str == null) {
            return null;
        }
        int i11 = 0;
        while (i11 < str.length() && str.charAt(i11) == '/') {
            i11++;
        }
        return i11 > 1 ? str.substring(i11 - 1) : str;
    }

    private List<KeyValue> k(String str, Charset charset) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        return URLEncodedUtils.i(str, charset);
    }

    public URLBuilder a(String str, String str2) {
        if (this.f73341k == null) {
            this.f73341k = new ArrayList();
        }
        this.f73341k.add(new KeyValue(str, str2));
        this.f73340j = null;
        this.f73332b = null;
        this.f73342l = null;
        return this;
    }

    public URI b() {
        try {
            return new URI(c());
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    public Charset getCharset() {
        return this.f73343m;
    }

    public String getFragment() {
        return this.f73344n;
    }

    public String getHost() {
        return this.f73336f;
    }

    public String getPath() {
        return this.f73338h;
    }

    public int getPort() {
        return this.f73337g;
    }

    public List<KeyValue> getQueryParams() {
        return this.f73341k != null ? new ArrayList(this.f73341k) : new ArrayList();
    }

    public String getScheme() {
        return this.f73331a;
    }

    public String getUserInfo() {
        return this.f73334d;
    }

    public String i(String str) {
        if (getQueryParams() == null) {
            return null;
        }
        for (KeyValue keyValue : getQueryParams()) {
            if ("cursor".equals(keyValue.getKey())) {
                return (String) keyValue.getValue();
            }
        }
        return null;
    }

    public URLBuilder l(String str, String str2) {
        if (this.f73341k == null) {
            this.f73341k = new ArrayList();
        }
        if (!this.f73341k.isEmpty()) {
            Iterator<KeyValue> it = this.f73341k.iterator();
            while (it.hasNext()) {
                if (it.next().getKey().equals(str)) {
                    it.remove();
                }
            }
        }
        this.f73341k.add(new KeyValue(str, str2));
        this.f73340j = null;
        this.f73332b = null;
        this.f73342l = null;
        return this;
    }

    public URLBuilder m(String str) {
        this.f73338h = str;
        this.f73332b = null;
        this.f73339i = null;
        return this;
    }

    public String toString() {
        return c();
    }

    public URLBuilder(String str) {
        try {
            d(new URI(str));
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }
}
