package c70;

import bb.d;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserStatus;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Event;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.MaterialsResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.ShowedTaskParams;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.ShowedTaskResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.TokenInfo;
import j70.c;
import j70.f;
import retrofit2.v;
import ze0.q;

/* JADX INFO: compiled from: IAMCloudImp.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d70.a f1713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f1714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f1715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1716f = "US";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f1717g;

    public a(d70.a aVar, String str, String str2) {
        this.f1713c = aVar;
        this.f1714d = str;
        this.f1715e = str2;
    }

    @Override // j70.f
    public void a(String str) {
        this.f1711a = str;
    }

    @Override // j70.f
    public void b(String str) {
        this.f1716f = str;
    }

    @Override // j70.f
    public q<v<CanaryUserStatus>> c(String str, String str2) {
        return this.f1713c.f(this.f1712b, this.f1711a, str, this.f1716f, this.f1717g, str2);
    }

    @Override // j70.f
    public void clear() {
        this.f1711a = null;
    }

    @Override // j70.f
    public void d(String str, String str2, c cVar, boolean z11) {
        i70.b.a().execute(new b(str, str2, z11 ? this.f1714d : this.f1715e, cVar));
    }

    @Override // j70.f
    public q<v<ShowedTaskResult>> e(String str, String str2) {
        ShowedTaskParams showedTaskParams = new ShowedTaskParams();
        showedTaskParams.setAccountId(this.f1711a);
        showedTaskParams.setTaskId(str);
        return this.f1713c.a(this.f1712b, showedTaskParams, this.f1716f, this.f1717g, str2);
    }

    @Override // j70.f
    public void f(Event event) {
        if (l70.f.f().e() == 1) {
            qb0.a.d("IAMCloudImp", "data analysis disable,do not upload event");
        } else {
            this.f1713c.d(this.f1712b, event, this.f1716f, this.f1717g).m(new d()).G(jf0.a.b(i70.a.a())).C();
        }
    }

    @Override // j70.f
    public void g(String str) {
        this.f1712b = str;
    }

    @Override // j70.f
    public q<TokenInfo> h(String str) {
        return this.f1713c.b(this.f1712b, str, this.f1716f);
    }

    @Override // j70.f
    public void i(Event event, int i11) {
        this.f1713c.e(this.f1712b, event, this.f1716f, i11, this.f1717g).m(new d()).G(jf0.a.b(i70.a.a())).C();
    }

    @Override // j70.f
    public void j(String str) {
        this.f1717g = str;
    }

    @Override // j70.f
    public q<v<MaterialsResult>> k(String str, String str2) {
        return this.f1713c.c(this.f1712b, this.f1711a, str, this.f1716f, this.f1717g, str2);
    }
}
