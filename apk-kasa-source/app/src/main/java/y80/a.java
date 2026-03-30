package y80;

import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleRequest;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleResponse;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import ze0.q;

/* JADX INFO: compiled from: RobotAbstractTransport.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f93177a;

    public boolean d() {
        return this.f93177a;
    }

    public abstract q<Response<MultipleResponse>> f(Request<MultipleRequest> request);

    public abstract <R, T> q<Response<R>> g(Request<T> request, Class<R> cls);

    public void h(boolean z11) {
        this.f93177a = z11;
    }

    public void e() {
    }
}
