package o90;

import android.text.TextUtils;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpp2pcommon.enumpkg.StreamType;

/* JADX INFO: compiled from: PollStreamClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m90.a f84001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f84002c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k90.a f84007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j90.a<byte[]> f84008i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f84000a = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f84004e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f84005f = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f84009j = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f84006g = new byte[524288];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i90.b f84003d = new i90.b(n90.c.a(40000, 20001));

    /* JADX INFO: compiled from: PollStreamClient.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f84010a;

        static {
            int[] iArr = new int[StreamType.values().length];
            f84010a = iArr;
            try {
                iArr[StreamType.STREAM_TYPE_PLAYBACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public d(m90.a param, String clientType) {
        this.f84001b = param;
        this.f84002c = clientType;
    }

    private String a() {
        StringBuilder sb2 = new StringBuilder("");
        if (a.f84010a[this.f84001b.r().ordinal()] != 1) {
            sb2.append(String.format("GET %s HTTP/1.1", "/https/stream/keepalive"));
            sb2.append(SSLClient.NEW_LINE);
        } else {
            sb2.append(String.format("GET %s HTTP/1.1", "/vod/data/keepalive"));
            sb2.append(SSLClient.NEW_LINE);
        }
        String str = this.f84001b.h() + SSLClient.COLON + this.f84001b.i();
        sb2.append("Authorization");
        sb2.append(": ");
        sb2.append(this.f84001b.c());
        sb2.append(SSLClient.NEW_LINE);
        sb2.append("User-Agent");
        sb2.append(": ");
        String str2 = this.f84002c;
        if (str2 == null) {
            str2 = "curl/7.35.0";
        }
        sb2.append(str2);
        sb2.append(SSLClient.NEW_LINE);
        sb2.append("Host");
        sb2.append(": ");
        sb2.append(str);
        sb2.append(SSLClient.NEW_LINE);
        sb2.append("Accept");
        sb2.append(": ");
        sb2.append("*/*");
        sb2.append(SSLClient.NEW_LINE);
        sb2.append(SSLClient.NEW_LINE);
        return sb2.toString();
    }

    private boolean c(String response) {
        if (TextUtils.isEmpty(response)) {
            return false;
        }
        boolean zContains = response.contains("200");
        this.f84004e = zContains;
        return zContains;
    }

    private boolean e(String response) {
        if (TextUtils.isEmpty(response)) {
            return false;
        }
        return response.contains("503");
    }

    public void b() {
        this.f84005f = true;
        this.f84003d.a();
    }

    public boolean d() {
        return this.f84004e;
    }

    public void f(byte[] data) {
        v70.d.c("LOCAL_CONTEXT_POLL_STREAM", new String(data));
        this.f84003d.f(data);
    }

    public void g(j90.a<byte[]> connectionCallBack) {
        this.f84008i = connectionCallBack;
    }

    public void h(k90.a errorCollector) {
        this.f84007h = errorCollector;
    }

    public void i() {
        try {
            this.f84003d.g(15000);
            this.f84003d.b(this.f84001b.h(), this.f84001b.i());
            String strA = a();
            int i11 = 0;
            do {
                v70.d.c("LOCAL_CONTEXT_POLL_STREAM", strA);
                this.f84003d.f(strA.getBytes());
                String strE = this.f84003d.e();
                v70.d.c("LOCAL_CONTEXT_POLL_STREAM", strE);
                if (e(strE)) {
                    this.f84007h.d(-2005);
                    this.f84007h.e(503);
                    return;
                } else {
                    i11++;
                    if (c(strE)) {
                        return;
                    }
                }
            } while (i11 <= 2);
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f84007h.d(-2004);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        v70.d.c("LOCAL_CONTEXT_POLL_STREAM", "length: " + r2);
        r7.f84007h.b(-1, new java.lang.Exception("非法数据长度 length=" + r2));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j() {
        /*
            r7 = this;
            i90.b r0 = r7.f84003d
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0.g(r1)
        L8:
            boolean r0 = r7.f84005f
            java.lang.String r1 = "LOCAL_CONTEXT_POLL_STREAM"
            if (r0 != 0) goto L81
            r0 = -1
            i90.b r2 = r7.f84003d     // Catch: java.lang.Exception -> L64
            byte[] r3 = r7.f84006g     // Catch: java.lang.Exception -> L64
            int r2 = r2.d(r3)     // Catch: java.lang.Exception -> L64
            if (r2 > 0) goto L49
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L64
            r3.<init>()     // Catch: java.lang.Exception -> L64
            java.lang.String r4 = "length: "
            r3.append(r4)     // Catch: java.lang.Exception -> L64
            r3.append(r2)     // Catch: java.lang.Exception -> L64
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L64
            v70.d.c(r1, r3)     // Catch: java.lang.Exception -> L64
            k90.a r3 = r7.f84007h     // Catch: java.lang.Exception -> L64
            java.lang.Exception r4 = new java.lang.Exception     // Catch: java.lang.Exception -> L64
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L64
            r5.<init>()     // Catch: java.lang.Exception -> L64
            java.lang.String r6 = "非法数据长度 length="
            r5.append(r6)     // Catch: java.lang.Exception -> L64
            r5.append(r2)     // Catch: java.lang.Exception -> L64
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Exception -> L64
            r4.<init>(r2)     // Catch: java.lang.Exception -> L64
            r3.b(r0, r4)     // Catch: java.lang.Exception -> L64
            goto L81
        L49:
            byte[] r3 = r7.f84006g     // Catch: java.lang.Exception -> L64
            r4 = 0
            byte[] r2 = java.util.Arrays.copyOfRange(r3, r4, r2)     // Catch: java.lang.Exception -> L64
            boolean r3 = r7.f84009j     // Catch: java.lang.Exception -> L64
            if (r3 == 0) goto L5e
            r7.f84009j = r4     // Catch: java.lang.Exception -> L64
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> L64
            r3.<init>(r2)     // Catch: java.lang.Exception -> L64
            v70.d.c(r1, r3)     // Catch: java.lang.Exception -> L64
        L5e:
            j90.a<byte[]> r3 = r7.f84008i     // Catch: java.lang.Exception -> L64
            r3.b(r2)     // Catch: java.lang.Exception -> L64
            goto L8
        L64:
            r2 = move-exception
            r2.printStackTrace()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "error: "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            v70.d.c(r1, r3)
            k90.a r3 = r7.f84007h
            r3.b(r0, r2)
        L81:
            i90.b r0 = r7.f84003d
            r0.a()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "读取数据线程关闭: "
            r0.append(r2)
            m90.a r2 = r7.f84001b
            com.tplink.libtpp2pcommon.enumpkg.StreamType r2 = r2.r()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            v70.d.c(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o90.d.j():void");
    }
}
