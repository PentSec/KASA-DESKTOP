package zp;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.cloud.bean.common.IoTWebServiceIdParams;
import com.tplink.libcloud.datapartition.PartitionIsolationGetManager;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import ze0.q;

/* JADX INFO: compiled from: IoTAccountContext.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends n7.b implements o10.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final xp.a f93975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f93976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private IoTWebServiceIdParams f93977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f93978i;

    public a(TCAccountBean tCAccountBean, n7.a aVar, String str, IoTWebServiceIdParams ioTWebServiceIdParams) {
        super(tCAccountBean, aVar);
        this.f93977h = ioTWebServiceIdParams;
        b bVar = new b(str, ioTWebServiceIdParams, tCAccountBean.getToken(), aVar, this);
        this.f93978i = bVar;
        this.f93975f = new xp.a(str, bVar);
    }

    @Override // o10.b
    public Map<String, Pair<String, Long>> a() {
        return f().isEmpty() ? j().h() : f();
    }

    @Override // o10.b
    public q<Boolean> b(String str) {
        return ((PartitionIsolationGetManager) s7.b.a(this, PartitionIsolationGetManager.class)).b(str);
    }

    @Override // n7.b, p7.b.c, p7.b.C0675b, p7.b.a
    @NonNull
    public <T extends p7.a> T create(@NonNull Class<T> cls) {
        try {
            return cls.getConstructor(a.class).newInstance(this);
        } catch (IllegalAccessException e11) {
            e = e11;
            throw new RuntimeException("Cannot create an instance of " + cls, e);
        } catch (InstantiationException e12) {
            e = e12;
            throw new RuntimeException("Cannot create an instance of " + cls, e);
        } catch (NoSuchMethodException unused) {
            return (T) super.create(cls);
        } catch (InvocationTargetException e13) {
            e = e13;
            throw new RuntimeException("Cannot create an instance of " + cls, e);
        }
    }

    @Override // n7.b
    public void d() {
        this.f93975f.v1();
        super.d();
    }

    @Override // n7.b
    public void l(TCAccountBean tCAccountBean) {
        String token = e() != null ? e().getToken() : null;
        super.l(tCAccountBean);
        if (tCAccountBean != null) {
            this.f93976g = (token == null || token.equals(tCAccountBean.getToken())) ? false : true;
            this.f93975f.y1(tCAccountBean.getToken());
        }
    }

    public String n() {
        return j().b();
    }

    public String o() {
        return this.f93975f.x1().f();
    }

    public xp.a p() {
        return this.f93975f;
    }

    public IoTWebServiceIdParams q() {
        return this.f93977h;
    }

    public String r() {
        return j().t();
    }

    public boolean s() {
        return this.f93976g;
    }

    public void t(String str) {
        this.f93975f.x1().m(str);
    }

    public void u(boolean z11) {
        this.f93978i.o(z11);
    }

    public void v(String str) {
        this.f93978i.p(str);
    }

    public void w(String str) {
        this.f93978i.q(str);
    }

    public void x(boolean z11) {
        this.f93976g = z11;
    }
}
