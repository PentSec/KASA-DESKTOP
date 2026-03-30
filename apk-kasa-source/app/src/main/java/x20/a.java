package x20;

import com.tplink.libtapocameranetwork.model.MultipleRequest;
import com.tplink.libtapocameranetwork.model.MultipleResponse;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.Wrappers;
import u20.z7;
import ze0.q;

/* JADX INFO: compiled from: IoTRemoteCameraTransport.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends z7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f92438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f92439d;

    public a(d dVar) {
        this.f92439d = dVar;
        this.f92438c = new c(dVar.b(), dVar.a());
    }

    @Override // u20.z7
    public q<Response<Wrappers>> Ca(Request<MultipleRequest> request) {
        return this.f92438c.d(this.f92439d.b(), request);
    }

    @Override // u20.z7
    public q<Response<MultipleResponse>> Da(Request<MultipleRequest> request) {
        return this.f92438c.e(this.f92439d.b(), request);
    }

    @Override // u20.z7
    protected q<Response<Wrappers>> Ea(Request request) {
        return this.f92438c.f(request);
    }

    public void zc(d dVar) {
        this.f92439d = dVar;
    }
}
