package z20;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.libtapocameranetwork.model.MultipleRequest;
import com.tplink.libtapocameranetwork.model.MultipleResponse;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.Wrappers;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import java.util.HashMap;
import java.util.Map;
import u20.g8;
import u20.z7;
import ze0.q;

/* JADX INFO: compiled from: RemoteCameraTransport.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends z7 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f93533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f93534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f93535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, String> f93536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private v20.a f93537g = new a();

    /* JADX INFO: compiled from: RemoteCameraTransport.java */
    class a implements v20.a {
        a() {
        }

        @Override // v20.a
        public Map<String, String> a(@NonNull String str) {
            if (b.this.f93536f != null) {
                return b.this.f93536f;
            }
            return null;
        }

        @Override // v20.a
        public Map<String, String> b(@NonNull String str) {
            return null;
        }
    }

    public b(g gVar) {
        this.f93533c = gVar;
        if (gVar.a() != null) {
            n7.a aVarA = gVar.a();
            Bc(aVarA.b(), aVarA.t(), aVarA.p(), aVarA.d(), aVarA.o(), aVarA.m());
        }
        g8 g8Var = new g8();
        this.f93534d = gVar.d();
        this.f93535e = g8Var.c(gVar.c(), null, this.f93537g, gVar.b());
    }

    @Override // u20.z7
    public void Aa() {
        super.Aa();
    }

    public g Ac() {
        return this.f93533c;
    }

    public void Bc(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6) {
        HashMap map = new HashMap(5);
        this.f93536f = map;
        map.put("appName", str);
        this.f93536f.put("termID", str2);
        this.f93536f.put("ospf", str3);
        this.f93536f.put("appVer", str4);
        this.f93536f.put("netType", str5);
        this.f93536f.put(AuthenticationConstants.FACET_LOCALE, str6);
    }

    @Override // u20.z7
    public q<Response<Wrappers>> Ca(Request<MultipleRequest> request) {
        return TextUtils.isEmpty(this.f93534d) ? q.L(new Throwable("cloud token is null")) : this.f93535e.a(this.f93534d, request);
    }

    public void Cc(g gVar) {
        if (gVar.a() != null) {
            n7.a aVarA = gVar.a();
            Bc(aVarA.b(), aVarA.t(), aVarA.p(), aVarA.d(), aVarA.o(), aVarA.m());
        }
        if (!TextUtils.equals(this.f93534d, gVar.d())) {
            this.f93534d = gVar.d();
        }
        this.f93533c = gVar;
    }

    @Override // u20.z7
    public q<Response<MultipleResponse>> Da(Request<MultipleRequest> request) {
        return TextUtils.isEmpty(this.f93534d) ? q.L(new Throwable("cloud token is null")) : this.f93535e.b(this.f93534d, request);
    }

    @Override // u20.z7
    protected q<Response<Wrappers>> Ea(Request request) {
        return this.f93535e.c(request);
    }
}
