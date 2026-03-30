package y20;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.libtapocameranetwork.model.MultipleRequest;
import com.tplink.libtapocameranetwork.model.MultipleResponse;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.Wrappers;
import m20.e8;
import u20.z7;

/* JADX INFO: compiled from: LocalChildCameraTransport.java */
/* JADX INFO: loaded from: classes6.dex */
public class w extends z7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private q f93024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private s20.a f93025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final String f93026e;

    public w(@Nullable String str, @Nullable e8 e8Var) {
        this.f93026e = str;
        Ic(e8Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t Dc(Response response) throws Exception {
        return response.getResult() != null ? ze0.q.h0((MultipleResponse) response.getResult()) : ze0.q.L(new Throwable("Result type error or null: not MultipleResponse."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t Ec(MultipleResponse multipleResponse) throws Exception {
        return ze0.q.a0(multipleResponse.getResponses());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Fc(Response response) throws Exception {
        qb0.a.q("LocalChildCameraTrans", String.format("postControlChild Response#result class: %s\nResponseData:\n%s", response.getResult().getClass().getCanonicalName(), xc0.b.g(response)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t Gc(Response response) throws Exception {
        return response.getResult() != null ? ze0.q.h0(response) : ze0.q.L(new Throwable("Result type error or null: not MultipleResponse."));
    }

    private <T> ze0.q<Response<T>> Hc(Request request, Class<T> cls) {
        s20.a aVar;
        if (TextUtils.isEmpty(this.f93026e)) {
            return ze0.q.L(new Exception("Null camera id."));
        }
        q qVar = this.f93024c;
        return (qVar == null || !qVar.X5() || (aVar = this.f93025d) == null) ? ze0.q.L(new Exception("Null or not available parent local transport.")) : aVar.u(this.f93026e, request, cls).G(new df0.g() { // from class: y20.v
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                w.Fc((Response) obj);
            }
        });
    }

    @Override // u20.z7
    public ze0.q<Response<Wrappers>> Ca(Request<MultipleRequest> request) {
        return Hc(request, MultipleResponse.class).P(new df0.l() { // from class: y20.t
            @Override // df0.l
            public final Object apply(Object obj) {
                return w.Dc((Response) obj);
            }
        }).U0(new df0.l() { // from class: y20.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return w.Ec((MultipleResponse) obj);
            }
        });
    }

    @Override // u20.z7
    public ze0.q<Response<MultipleResponse>> Da(Request<MultipleRequest> request) {
        return Hc(request, MultipleResponse.class).P(new df0.l() { // from class: y20.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return w.Gc((Response) obj);
            }
        });
    }

    @Override // u20.z7
    protected ze0.q<Response<Wrappers>> Ea(Request request) {
        return ze0.q.K();
    }

    public void Ic(@Nullable e8 e8Var) {
        if (e8Var == null || e8Var.y4()) {
            this.f93024c = null;
            this.f93025d = null;
            Va(false);
            return;
        }
        q qVarV3 = e8Var.v3();
        s20.a aVarI2 = e8Var.I2();
        if (qVarV3 == null || !qVarV3.X5() || qVarV3.od()) {
            this.f93024c = null;
            this.f93025d = null;
            Va(false);
        } else {
            this.f93024c = qVarV3;
            this.f93025d = aVarI2;
            Va(true);
        }
    }
}
