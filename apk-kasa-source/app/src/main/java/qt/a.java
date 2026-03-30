package qt;

import androidx.lifecycle.MediatorLiveData;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import ec0.m;
import java.util.Objects;

/* JADX INFO: compiled from: DownloadBean.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements ec0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f87275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f87276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f87277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f87278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f87279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f87280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f87281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f87282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f87283i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f87284j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f87285k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f87286l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f87287m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private m f87288n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MediatorLiveData<a> f87289o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c f87290p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Exception f87291q;

    public a(String str, String str2) {
        this.f87286l = -1L;
        this.f87287m = 0;
        this.f87277c = str;
        this.f87275a = str2;
    }

    private boolean r(Exception exc) {
        if (exc instanceof MediaException) {
            int errorCode = ((MediaException) exc).getErrorCode();
            String message = exc.getMessage();
            if (errorCode == -3200005) {
                c cVar = this.f87290p;
                if (cVar != null) {
                    cVar.a(new b(this.f87277c, message));
                }
                return true;
            }
            if (errorCode == -3200003 || errorCode == -3200004) {
                this.f87285k = 3;
                this.f87287m = 0;
                MediatorLiveData<a> mediatorLiveData = this.f87289o;
                if (mediatorLiveData != null) {
                    mediatorLiveData.setValue(this);
                }
                c cVar2 = this.f87290p;
                if (cVar2 != null) {
                    cVar2.a(new b(this.f87277c, message, exc));
                }
                return true;
            }
        }
        return false;
    }

    private void z() {
        if (this.f87285k == 2) {
            this.f87286l = System.currentTimeMillis();
        }
    }

    @Override // ec0.a
    public void a(String str) {
        this.f87285k = 4;
        this.f87287m = 100;
        MediatorLiveData<a> mediatorLiveData = this.f87289o;
        if (mediatorLiveData != null) {
            mediatorLiveData.setValue(this);
        }
        c cVar = this.f87290p;
        if (cVar != null) {
            cVar.a(new b(this.f87277c, str));
        }
    }

    @Override // ec0.a
    public void b(long j11) {
        this.f87285k = 1;
        int iL = (int) ((((j11 / 1000) - l()) * 100) / (f() - l()));
        if (iL >= 0) {
            this.f87287m = Math.min(iL, 99);
        }
        MediatorLiveData<a> mediatorLiveData = this.f87289o;
        if (mediatorLiveData != null) {
            mediatorLiveData.setValue(this);
        }
    }

    @Override // ec0.a
    public void c(Exception exc) {
        if (r(exc)) {
            return;
        }
        this.f87285k = 3;
        this.f87287m = 0;
        this.f87291q = exc;
        MediatorLiveData<a> mediatorLiveData = this.f87289o;
        if (mediatorLiveData != null) {
            mediatorLiveData.setValue(this);
        }
        if (this.f87290p != null) {
            if (exc == null) {
                exc = new Exception("common error");
            }
            this.f87290p.a(new b(this.f87277c, exc));
        }
    }

    public String d() {
        d dVar = this.f87276b;
        return dVar != null ? dVar.a() : this.f87277c;
    }

    public String e() {
        d dVar = this.f87276b;
        return dVar != null ? dVar.b() : this.f87283i;
    }

    public boolean equals(Object obj) {
        d dVar;
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            a aVar = (a) obj;
            if (s() && aVar.s()) {
                return this.f87277c.equals(aVar.f87277c);
            }
            if (!s() && !aVar.s()) {
                d dVar2 = this.f87276b;
                if (dVar2 != null && (dVar = aVar.f87276b) != null) {
                    return dVar2.equals(dVar);
                }
                if (dVar2 == null && aVar.f87276b == null) {
                    return this.f87279e == aVar.f87279e && this.f87280f == aVar.f87280f && this.f87277c.equals(aVar.f87277c);
                }
            }
        }
        return false;
    }

    public long f() {
        d dVar = this.f87276b;
        return dVar != null ? dVar.c() : this.f87280f;
    }

    public int[] g() {
        return this.f87284j;
    }

    public Exception h() {
        return this.f87291q;
    }

    public int hashCode() {
        if (s()) {
            return Objects.hash(this.f87277c, this.f87275a);
        }
        d dVar = this.f87276b;
        return dVar != null ? dVar.hashCode() : Objects.hash(this.f87277c, Long.valueOf(this.f87279e), Long.valueOf(this.f87280f));
    }

    public int i() {
        return this.f87287m;
    }

    public String j() {
        return this.f87281g;
    }

    public d k() {
        return this.f87276b;
    }

    public long l() {
        d dVar = this.f87276b;
        return dVar != null ? dVar.e() : this.f87279e;
    }

    public int m() {
        return this.f87285k;
    }

    public long n() {
        return this.f87286l;
    }

    public String o() {
        return this.f87275a;
    }

    @Override // ec0.a
    public void onStart() {
        this.f87285k = 1;
        this.f87287m = 0;
        MediatorLiveData<a> mediatorLiveData = this.f87289o;
        if (mediatorLiveData != null) {
            mediatorLiveData.setValue(this);
        }
    }

    public int p() {
        d dVar = this.f87276b;
        return dVar != null ? dVar.g() : this.f87278d;
    }

    public m q() {
        return this.f87288n;
    }

    public boolean s() {
        return this.f87275a != null;
    }

    public void t() {
        this.f87289o = null;
        this.f87288n = null;
        this.f87290p = null;
        this.f87291q = null;
        String str = this.f87281g;
        if (str != null) {
            a80.d.s(str);
        }
    }

    public void u(int[] iArr) {
        this.f87284j = iArr;
    }

    public void v(MediatorLiveData<a> mediatorLiveData) {
        this.f87289o = mediatorLiveData;
    }

    public void w(c cVar) {
        this.f87290p = cVar;
    }

    public void x(int i11) {
        this.f87285k = i11;
        z();
    }

    public void y(m mVar) {
        if (this.f87288n == null) {
            this.f87288n = mVar;
        }
    }

    public a(d dVar) {
        this.f87286l = -1L;
        this.f87287m = 0;
        this.f87277c = dVar.a();
        this.f87276b = dVar;
        this.f87285k = 2;
        z();
    }

    public a(String str, int i11, long j11, long j12, long j13, String str2, String str3) {
        this.f87286l = -1L;
        this.f87287m = 0;
        this.f87277c = str;
        this.f87278d = i11;
        this.f87279e = j11;
        this.f87280f = j12;
        this.f87282h = j13;
        this.f87281g = str2;
        this.f87283i = str3;
        this.f87285k = 2;
        z();
    }

    @Override // ec0.a
    public void onCancel() {
    }
}
