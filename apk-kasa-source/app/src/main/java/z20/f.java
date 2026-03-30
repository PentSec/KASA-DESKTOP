package z20;

import androidx.annotation.NonNull;
import com.tplink.libtapocameranetwork.model.Method;
import com.tplink.libtapocameranetwork.model.MultipleRequest;
import com.tplink.libtapocameranetwork.model.MultipleResponse;
import com.tplink.libtapocameranetwork.model.PassThroughRequestData;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.Wrappers;
import df0.l;
import t20.m;
import ze0.q;

/* JADX INFO: compiled from: RemoteSession.java */
/* JADX INFO: loaded from: classes6.dex */
public class f extends u20.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final a f93539c;

    public f(@NonNull String str, @NonNull a aVar) {
        super(str);
        this.f93539c = aVar;
    }

    protected q<Response<Wrappers>> a(String str, Request<MultipleRequest> request) {
        PassThroughRequestData passThroughRequestData = new PassThroughRequestData(request, this.f90452b);
        return this.f93539c.a(str, passThroughRequestData).k(m.j(new Request(Method.PASS_THROUGH, passThroughRequestData))).i0(new c()).k(m.j(request)).i0(new l() { // from class: z20.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return ((MultipleResponse) obj).getResponses();
            }
        }).U0(new e());
    }

    protected q<Response<MultipleResponse>> b(String str, Request<MultipleRequest> request) {
        PassThroughRequestData passThroughRequestData = new PassThroughRequestData(request, this.f90452b);
        return this.f93539c.a(str, passThroughRequestData).k(m.j(new Request(Method.PASS_THROUGH, passThroughRequestData))).i0(new c()).k(m.k(request));
    }

    protected q<Response<Wrappers>> c(Request request) {
        throw new UnsupportedOperationException();
    }
}
