package com.tplinkra.network.transport.http;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.SDKConfig;
import com.tplinkra.network.common.URLBuilder;
import com.tplinkra.network.transport.Transport;
import com.tplinkra.network.transport.URLConnectionProvider;
import com.tplinkra.qa.TestContext;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes7.dex */
public class HttpClient implements Transport<HttpResponse> {
    protected static SDKLogger A = SDKLogger.w("Kasa-" + HttpClient.class.getSimpleName());
    private static SSLSocketFactory B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f73379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f73380b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f73383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f73384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f73385g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Map<String, String> f73386i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected String f73388o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected TestContext f73392s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected Boolean f73393v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected boolean f73395x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected String f73396y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected boolean f73397z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f73381c = 10000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f73382d = 10000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected String f73387k = SSLClient.HTTP_POST;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected HttpResponseType f73389p = HttpResponseType.STRING;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected URLConnectionProvider<URLConnection> f73390q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected SSLContext f73391r = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected boolean f73394w = true;

    public static final class HttpClientBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f73398a = 10000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f73399b = 10000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected String f73400c = SSLClient.HTTP_POST;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected HttpResponseType f73401d = HttpResponseType.STRING;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected URLConnectionProvider<URLConnection> f73402e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected SSLContext f73403f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected boolean f73404g = true;

        private HttpClientBuilder() {
        }
    }

    class a extends com.google.gson.reflect.a<c<String>> {
        a() {
        }
    }

    class b extends com.google.gson.reflect.a<d<String>> {
        b() {
        }
    }

    private static class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f73407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        T f73408b;

        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    private static class d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @z3.c("error_code")
        int f73409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a<T> f73410b;

        static class a<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            R f73411a;

            public a(R r11) {
                this.f73411a = r11;
            }
        }

        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    public HttpClient() {
    }

    private String d() {
        String name = Level.INFO.getName();
        try {
            SDKConfig config = Configuration.getConfig();
            if (config == null || config.getNetwork() == null || config.getNetwork().getHttpConfig() == null) {
                return name;
            }
            Utils.h0(config.getNetwork().getHttpConfig().getLogLevel());
            return name;
        } catch (Exception e11) {
            A.n(Utils.A(e11), e11);
            return name;
        }
    }

    private String e() {
        try {
            URLBuilder uRLBuilder = new URLBuilder(this.f73379a);
            if (uRLBuilder.i("token") != null) {
                uRLBuilder.l("token", "****");
            }
            if (uRLBuilder.i("email") != null) {
                uRLBuilder.l("email", "****");
            }
            if (uRLBuilder.i("clientSecret") != null) {
                uRLBuilder.l("clientSecret", "****");
            }
            return uRLBuilder.b().toString();
        } catch (Exception e11) {
            A.c(this.f73388o, Utils.A(e11), e11);
            return null;
        }
    }

    private boolean f() {
        if (Configuration.getConfig() == null || Configuration.getConfig().getLogging() == null) {
            return false;
        }
        return Utils.O(Configuration.getConfig().getLogging().getEnableComplianceAwareLogging(), false);
    }

    private void g(String str) {
        String strD = d();
        if ("INFO".equals(strD)) {
            A.e(this.f73388o, str);
        } else if ("FINE".equals(strD)) {
            A.a(this.f73388o, str);
        }
    }

    private String j() {
        if (this.f73392s == null) {
            return this.f73379a;
        }
        if (!(!Utils.h0(r0.getTestId()))) {
            return this.f73379a;
        }
        URLBuilder uRLBuilder = new URLBuilder(this.f73379a);
        if (!Utils.h0(this.f73392s.getTestSuiteId())) {
            uRLBuilder.a("testSuiteId", this.f73392s.getTestSuiteId());
        }
        if (!Utils.h0(this.f73392s.getTestId())) {
            uRLBuilder.a("testId", this.f73392s.getTestId());
        }
        if (!Utils.h0(this.f73392s.getModule())) {
            uRLBuilder.a("mockModule", this.f73392s.getModule());
        }
        if (!Utils.h0(this.f73392s.getMethod())) {
            uRLBuilder.a("mockMethod", this.f73392s.getMethod());
        }
        if (!Utils.h0(this.f73392s.getMockId())) {
            uRLBuilder.a("mockId", this.f73392s.getMockId());
        }
        return uRLBuilder.toString();
    }

    public void a(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Basic ");
        sb2.append(Utils.m(str + SSLClient.COLON + str2));
        b("Authorization", sb2.toString());
    }

    public void b(String str, String str2) {
        if (this.f73386i == null) {
            this.f73386i = new HashMap();
        }
        this.f73386i.put(str, str2);
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public HttpResponse call() {
        return k();
    }

    public HttpResponse get() {
        this.f73387k = SSLClient.HTTP_GET;
        return k();
    }

    public int getConnectionTimeout() {
        return this.f73381c;
    }

    public String getContentType() {
        return this.f73385g;
    }

    public int getReadTimeout() {
        return this.f73382d;
    }

    public String getRequest() {
        return this.f73383e;
    }

    public String getRequestId() {
        return this.f73388o;
    }

    public String getRequestMethod() {
        return this.f73387k;
    }

    public HttpResponseType getResponseType() {
        return this.f73389p;
    }

    public TestContext getTestContext() {
        return this.f73392s;
    }

    public String getUnencryptedRequest() {
        return this.f73384f;
    }

    public String getUrl() {
        return this.f73379a;
    }

    public URLConnectionProvider<URLConnection> getUrlConnectionProvider() {
        return this.f73390q;
    }

    protected void h(Throwable th2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        sb2.append(getRequestId());
        sb2.append("]");
        sb2.append(SSLClient.WHITE_SPACE);
        sb2.append("(REQ)");
        sb2.append(SSLClient.WHITE_SPACE);
        sb2.append(getRequestMethod());
        sb2.append(SSLClient.WHITE_SPACE);
        sb2.append(e());
        sb2.append(SSLClient.WHITE_SPACE);
        sb2.append(th2.getMessage());
        if (A.y()) {
            A.n(sb2.toString(), th2);
        } else {
            A.m(sb2.toString());
        }
    }

    public HttpResponse i() {
        this.f73387k = SSLClient.HTTP_POST;
        return k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0276 A[Catch: all -> 0x031a, TRY_ENTER, TryCatch #5 {all -> 0x031a, blocks: (B:47:0x00fe, B:49:0x0124, B:50:0x012b, B:52:0x0132, B:54:0x0138, B:55:0x0142, B:57:0x0148, B:58:0x015e, B:60:0x0162, B:61:0x0169, B:63:0x0171, B:65:0x017e, B:67:0x0193, B:66:0x0188, B:108:0x0276, B:110:0x027b, B:112:0x0281, B:113:0x0284, B:116:0x028a, B:118:0x029d, B:122:0x02c1, B:123:0x02df, B:121:0x02be, B:137:0x030b, B:139:0x0310, B:141:0x0316, B:142:0x0319), top: B:161:0x00fe, outer: #3, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0288  */
    /* JADX WARN: Type inference failed for: r10v23, types: [T, com.google.gson.h] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.tplinkra.network.transport.http.HttpClient] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.tplinkra.network.transport.http.HttpClient$a] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tplinkra.network.transport.http.HttpResponse k() {
        /*
            Method dump skipped, instruction units count: 824
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplinkra.network.transport.http.HttpClient.k():com.tplinkra.network.transport.http.HttpResponse");
    }

    public void setConnectionTimeout(int i11) {
        this.f73381c = i11;
    }

    public void setContentType(String str) {
        this.f73385g = str;
    }

    public void setIsTransferByHex(boolean z11) {
        this.f73397z = z11;
    }

    public void setPiiAware(boolean z11) {
        this.f73393v = Boolean.valueOf(z11);
    }

    public void setReadTimeout(int i11) {
        this.f73382d = i11;
    }

    public void setRequest(String str) {
        this.f73383e = str;
        this.f73396y = str;
    }

    public void setRequestId(String str) {
        if (Utils.h0(str)) {
            return;
        }
        this.f73388o = str;
    }

    public void setRequestMethod(String str) {
        this.f73387k = str;
    }

    public void setRequestObject(Object obj) {
        if (obj == null) {
            return;
        }
        if (f()) {
            this.f73396y = JsonUtils.r(obj);
        } else {
            this.f73396y = JsonUtils.p(obj);
        }
        this.f73383e = Utils.A0(obj);
    }

    public void setResponseType(HttpResponseType httpResponseType) {
        this.f73389p = httpResponseType;
    }

    public void setSniEnabled(boolean z11) {
        this.f73395x = z11;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f73391r = sSLContext;
    }

    public void setTestContext(TestContext testContext) {
        this.f73392s = testContext;
    }

    public void setUnencryptedRequest(String str) {
        this.f73384f = str;
    }

    public void setUrl(String str) {
        this.f73379a = str;
        this.f73380b = str != null && str.endsWith("/data/LINKIE2.json");
    }

    public void setUrlConnectionProvider(URLConnectionProvider<URLConnection> uRLConnectionProvider) {
        this.f73390q = uRLConnectionProvider;
    }

    public HttpClient(String str, String str2) {
        this.f73379a = str2;
        this.f73388o = str;
        if (Utils.h0(str)) {
            this.f73388o = Utils.G();
        }
        String str3 = this.f73379a;
        this.f73380b = str3 != null && str3.endsWith("/data/LINKIE2.json");
    }
}
