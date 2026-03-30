package p30;

import androidx.core.app.NotificationCompat;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.passthrough.params.PassThroughParams;
import com.tplink.cloud.bean.passthrough.result.PassThroughResult;
import com.tplink.libtapoiotnetwork.TPIoTRequest;
import com.tplink.libtapoiotnetwork.TPIoTResponse;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import df0.g;
import df0.l;
import df0.n;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import m7.h;
import ze0.q;
import ze0.r;
import ze0.s;
import ze0.t;

/* JADX INFO: compiled from: IoTPassThroughTransport.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends h30.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p30.b f86227c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.disposables.b f86229e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.tplink.libtapoiotnetwork.transport.remote.MultiRequest.a f86226b = new com.tplink.libtapoiotnetwork.transport.remote.MultiRequest.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.reactivex.subjects.c<TPIoTRequest> f86228d = PublishSubject.x1().v1();

    /* JADX INFO: renamed from: p30.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IoTPassThroughTransport.java */
    class C0671a implements l<Boolean, t<TPIoTResponse>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPIoTRequest f86230a;

        /* JADX INFO: renamed from: p30.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IoTPassThroughTransport.java */
        class C0672a implements s<TPIoTResponse> {
            C0672a() {
            }

            @Override // ze0.s
            public void subscribe(r<TPIoTResponse> rVar) throws Exception {
                ArrayList arrayList = new ArrayList();
                arrayList.add(rVar);
                a.this.f86226b.b(C0671a.this.f86230a, arrayList);
                a.this.f86226b.a(C0671a.this.f86230a);
                a.this.f86228d.onNext(C0671a.this.f86230a);
            }
        }

        C0671a(TPIoTRequest tPIoTRequest) {
            this.f86230a = tPIoTRequest;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<TPIoTResponse> apply(Boolean bool) throws Exception {
            return bool.booleanValue() ? q.o(new C0672a()) : q.L(new IoTTransportException(1002));
        }
    }

    /* JADX INFO: compiled from: IoTPassThroughTransport.java */
    class b implements g<CloudResult<PassThroughResult>> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(CloudResult<PassThroughResult> cloudResult) throws Exception {
            if (a.this.f86226b.l()) {
                a.this.o(cloudResult);
            } else {
                a.this.n(cloudResult);
            }
        }
    }

    /* JADX INFO: compiled from: IoTPassThroughTransport.java */
    class c implements l<PassThroughParams, t<CloudResult<PassThroughResult>>> {

        /* JADX INFO: renamed from: p30.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IoTPassThroughTransport.java */
        class C0673a implements l<Throwable, t<CloudResult<PassThroughResult>>> {
            C0673a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public t<CloudResult<PassThroughResult>> apply(Throwable th2) throws Exception {
                a.this.f86226b.m(th2);
                return q.h0(new CloudResult());
            }
        }

        c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<CloudResult<PassThroughResult>> apply(PassThroughParams passThroughParams) throws Exception {
            return ((h) a.this.f86227c.a().i().w1(h.class)).a(a.this.f86227c.c(), passThroughParams).q0(new C0673a());
        }
    }

    /* JADX INFO: compiled from: IoTPassThroughTransport.java */
    class d implements l<TPIoTRequest, PassThroughParams> {
        d() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PassThroughParams apply(TPIoTRequest tPIoTRequest) throws Exception {
            return new PassThroughParams(a.this.f86227c.b(), a.this.f86226b.h());
        }
    }

    /* JADX INFO: compiled from: IoTPassThroughTransport.java */
    class e implements n<TPIoTRequest> {
        e() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(TPIoTRequest tPIoTRequest) throws Exception {
            return !a.this.f86226b.i();
        }
    }

    public a(p30.b bVar) {
        this.f86227c = bVar;
        m();
    }

    private void m() {
        this.f86229e = this.f86228d.o0(jf0.a.c()).N(new e()).i0(new d()).P(new c()).M0(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(CloudResult<PassThroughResult> cloudResult) {
        if (cloudResult == null) {
            this.f86226b.m(new IoTTransportException(1200));
            return;
        }
        if (cloudResult.getErrorCode() != 0) {
            this.f86226b.m(new IoTTransportException(cloudResult.getErrorCode()));
            return;
        }
        if (cloudResult.getResult() == null) {
            this.f86226b.m(new IoTTransportException(1200));
        } else {
            if (cloudResult.getResult().getResponseData() == null) {
                this.f86226b.m(new IoTTransportException(1200));
                return;
            }
            TPIoTResponse tPIoTResponse = new TPIoTResponse();
            tPIoTResponse.setResult(cloudResult.getResult().getResponseData().toString());
            this.f86226b.n(tPIoTResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(CloudResult<PassThroughResult> cloudResult) {
        if (cloudResult == null) {
            this.f86226b.m(new IoTTransportException(1200));
            return;
        }
        if (cloudResult.getErrorCode() != 0) {
            this.f86226b.m(new IoTTransportException(cloudResult.getErrorCode()));
            return;
        }
        if (cloudResult.getResult() == null) {
            this.f86226b.m(new IoTTransportException(1200));
            return;
        }
        com.google.gson.h responseData = cloudResult.getResult().getResponseData();
        if (responseData == null) {
            this.f86226b.m(new IoTTransportException(1200));
            return;
        }
        if (responseData.f().s("error_code").c() != 0) {
            this.f86226b.m(new IoTTransportException(1200));
            return;
        }
        for (com.google.gson.h hVar : responseData.f().s("result").f().s("responses").e()) {
            TPIoTResponse tPIoTResponse = new TPIoTResponse();
            tPIoTResponse.setErrorCode(hVar.f().s("error_code") == null ? -1 : hVar.f().s("error_code").c());
            tPIoTResponse.setErrorMsg(hVar.f().s(NotificationCompat.CATEGORY_MESSAGE) == null ? "" : hVar.f().s(NotificationCompat.CATEGORY_MESSAGE).j());
            tPIoTResponse.setResult(hVar.f().toString());
            this.f86226b.n(tPIoTResponse);
        }
    }

    @Override // h30.a
    public void e() {
        io.reactivex.disposables.b bVar = this.f86229e;
        if (bVar != null) {
            bVar.dispose();
            this.f86229e = null;
        }
        super.e();
    }

    @Override // h30.a
    public <T> q<TPIoTResponse> f(TPIoTRequest<T> tPIoTRequest) {
        return q.h0(Boolean.valueOf(d())).P(new C0671a(tPIoTRequest));
    }

    public void p(p30.b bVar) {
        this.f86227c = bVar;
    }
}
