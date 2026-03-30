package x20;

import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.h;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.MultipleRequest;
import com.tplink.libtapocameranetwork.model.MultipleResponse;
import com.tplink.libtapocameranetwork.model.PassThroughRequestData;
import com.tplink.libtapocameranetwork.model.PassThroughResponseData;
import com.tplink.libtapocameranetwork.model.Request;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.TypeAdapter;
import com.tplink.libtapocameranetwork.model.Wrapper;
import com.tplink.libtapocameranetwork.model.Wrappers;
import com.tplink.libtapocameranetwork.repo.ThingCloudASyncRepository;
import df0.g;
import df0.l;
import t20.m;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: IoTRemoteSession.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends u20.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Gson f92440e = new com.google.gson.c().d(Wrapper.class, TypeAdapter.getWrapperSerializer()).d(Wrapper.class, TypeAdapter.getWrapperDeserializer()).d(Wrappers.class, TypeAdapter.getWrapperListSerializer()).d(Wrappers.class, TypeAdapter.getWrapperListDeserializer()).b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final ThingCloudASyncRepository f92441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f92442d;

    /* JADX INFO: compiled from: IoTRemoteSession.java */
    class a implements g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: compiled from: IoTRemoteSession.java */
    class b implements l<h, Response<MultipleResponse>> {

        /* JADX INFO: compiled from: IoTRemoteSession.java */
        class a extends com.google.gson.reflect.a<PassThroughResponseData<Response<MultipleResponse>>> {
            a() {
            }
        }

        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Response<MultipleResponse> apply(h hVar) throws Exception {
            if (hVar != null) {
                return (Response) ((PassThroughResponseData) c.f92440e.h(hVar, new a().getType())).getResponseData();
            }
            throw new IoTCloudException(-11, "service result error");
        }
    }

    /* JADX INFO: renamed from: x20.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IoTRemoteSession.java */
    class C0794c implements g<Throwable> {
        C0794c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: compiled from: IoTRemoteSession.java */
    class d implements l<h, Response<MultipleResponse>> {

        /* JADX INFO: compiled from: IoTRemoteSession.java */
        class a extends com.google.gson.reflect.a<PassThroughResponseData<Response<MultipleResponse>>> {
            a() {
            }
        }

        d() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Response<MultipleResponse> apply(h hVar) throws Exception {
            if (hVar != null) {
                return (Response) ((PassThroughResponseData) c.f92440e.h(hVar, new a().getType())).getResponseData();
            }
            throw new IoTCloudException(-11, "service result error");
        }
    }

    public c(@NonNull String str, TPCameraDeviceContext tPCameraDeviceContext) {
        super(str);
        this.f92441c = (ThingCloudASyncRepository) s7.b.a(tPCameraDeviceContext.getTcAccountContext(), ThingCloudASyncRepository.class);
        this.f92442d = tPCameraDeviceContext.getThingUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t c(MultipleResponse multipleResponse) throws Exception {
        return q.a0(multipleResponse.getResponses());
    }

    protected q<Response<Wrappers>> d(String str, Request<MultipleRequest> request) {
        ThingServiceParams thingServiceParams = new ThingServiceParams();
        thingServiceParams.setServiceId("passthrough");
        thingServiceParams.setInputParams(f92440e.A(new PassThroughRequestData(request, null)));
        return this.f92441c.f(this.f92442d, this.f90452b, thingServiceParams).i0(new b()).k(m.j(request)).U0(new l() { // from class: x20.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return c.c((MultipleResponse) obj);
            }
        }).E(new a());
    }

    protected q<Response<MultipleResponse>> e(String str, Request<MultipleRequest> request) {
        ThingServiceParams thingServiceParams = new ThingServiceParams();
        thingServiceParams.setServiceId("passthrough");
        thingServiceParams.setInputParams(f92440e.A(new PassThroughRequestData(request, null)));
        return this.f92441c.f(this.f92442d, this.f90452b, thingServiceParams).i0(new d()).k(m.k(request)).E(new C0794c());
    }

    protected q<Response<Wrappers>> f(Request request) {
        throw new UnsupportedOperationException();
    }
}
