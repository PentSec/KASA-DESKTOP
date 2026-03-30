package y20;

import androidx.annotation.NonNull;
import com.tplink.libtapocameranetwork.model.Account;
import com.tplink.libtapocameranetwork.model.LoginResult;
import com.tplink.libtapocameranetwork.model.MultipleRequest;
import com.tplink.libtapocameranetwork.model.MultipleResponse;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.Wrappers;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: LocalSession.java */
/* JADX INFO: loaded from: classes6.dex */
public class y extends u20.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final a f93027c;

    public y(@NonNull String str, @NonNull a aVar) {
        super(str);
        this.f93027c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t c(MultipleResponse multipleResponse) throws Exception {
        return ze0.q.a0(multipleResponse.getResponses());
    }

    ze0.q<ResponseBody> b(String str) {
        return this.f93027c.d(str);
    }

    public ze0.q<Response<LoginResult>> d(Account account) {
        return this.f93027c.b(this.f90451a.Q1(account)).k(t20.m.l());
    }

    protected ze0.q<Response<Wrappers>> e(String str, Request<MultipleRequest> request) {
        return this.f93027c.c(str, request).k(t20.m.j(request)).U0(new df0.l() { // from class: y20.x
            @Override // df0.l
            public final Object apply(Object obj) {
                return y.c((MultipleResponse) obj);
            }
        });
    }

    protected ze0.q<Response<MultipleResponse>> f(String str, Request<MultipleRequest> request) {
        return this.f93027c.c(str, request).k(t20.m.k(request));
    }

    protected ze0.q<Response<Wrappers>> g(Request request) {
        return this.f93027c.a(request);
    }
}
