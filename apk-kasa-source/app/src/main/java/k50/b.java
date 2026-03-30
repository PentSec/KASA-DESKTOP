package k50;

import androidx.annotation.Nullable;
import com.tplink.libtpcommonstream.stream.control.request.param.StreamUriParams;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: StreamConnection.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class b implements Callable<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f80598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f80599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f80600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f80601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f80602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    protected StreamUriParams f80603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected boolean f80604g = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected boolean f80605i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f80606k = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f80607o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private v70.a f80608p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected cb0.a f80609q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected String f80610r;

    protected byte[] b(byte[] encryptData) throws Exception {
        v70.a aVar = this.f80608p;
        return aVar != null ? aVar.a(encryptData) : encryptData;
    }

    protected byte[] c(byte[] plainData) throws Exception {
        v70.a aVar = this.f80608p;
        return aVar != null ? aVar.b(plainData) : plainData;
    }

    protected String d() {
        StreamUriParams streamUriParams = this.f80603f;
        return streamUriParams != null ? c.a(streamUriParams) : "";
    }

    public int e() {
        return this.f80602e;
    }

    public String f() {
        return this.f80598a;
    }

    public int g() {
        return this.f80601d;
    }

    protected void h(String keyChains, String password) {
        try {
            this.f80608p = a.b(keyChains, password);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    protected void i(v70.a aes) {
        this.f80608p = aes;
    }

    protected boolean j() {
        return this.f80608p == null;
    }

    public boolean k() {
        return this.f80605i;
    }

    protected boolean l() {
        return m40.c.v(this.f80598a);
    }

    public boolean m() {
        int i11 = this.f80602e;
        return (i11 == 0 || 17 == i11) ? false : true;
    }

    protected boolean n() {
        return this.f80608p != null;
    }

    public abstract void o(String command);

    public void p(int connectionType) {
        this.f80602e = connectionType;
    }

    public void q(String deviceIdMD5) {
        this.f80598a = deviceIdMD5;
    }

    public void r(String ip2) {
        this.f80599b = ip2;
    }

    public void s(int port) {
        this.f80600c = port;
    }

    public void t(int streamType) {
        this.f80601d = streamType;
    }

    public void u(@Nullable StreamUriParams streamUriParams) {
        this.f80603f = streamUriParams;
    }
}
