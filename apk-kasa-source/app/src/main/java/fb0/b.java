package fb0;

import com.tplink.libtpstreampreconnect.bean.BaseConnection;
import com.tplink.libtpstreampreconnect.bean.NatBean;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: CreationImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class b implements a, Callable<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    BaseConnection f75977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    NatBean f75978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected eb0.a f75979c;

    b(BaseConnection connection, eb0.a callback) {
        this.f75977a = connection;
        this.f75979c = callback;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean call() throws Exception {
        NatBean natBean = new NatBean();
        this.f75978b = natBean;
        natBean.setDeviceIdMD5(this.f75977a.getDeviceIdMD5());
        this.f75978b.setIp(a());
        int port = getPort();
        this.f75978b.setPort(port);
        this.f75978b.setDeviceModel(this.f75977a.getDeviceModel());
        boolean z11 = port > 0;
        this.f75977a.setIp(this.f75978b.getIp());
        this.f75977a.setPort(this.f75978b.getPort());
        this.f75977a.setPortId(this.f75978b.getPortId());
        this.f75977a.setStatistics(this.f75978b.getStatistics());
        eb0.a aVar = this.f75979c;
        if (aVar == null) {
            if (this.f75978b.getPortId() >= 0) {
                db0.d.d(this.f75978b.getPortId());
            }
        } else if (z11) {
            aVar.a(this.f75978b);
        } else {
            aVar.b(this.f75978b);
        }
        return Boolean.valueOf(z11);
    }
}
