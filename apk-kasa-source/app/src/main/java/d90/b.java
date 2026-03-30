package d90;

import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.h;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.libtapocameranetwork.repo.ThingCloudASyncRepository;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Method;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleRequest;
import com.tplink.libtpnetwork.robotnetwork.datamodel.MultipleResponse;
import com.tplink.libtpnetwork.robotnetwork.datamodel.PassThroughRequestData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.PassThroughResponseData;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Request;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Response;
import com.tplink.libtpnetwork.robotnetwork.exception.RobotException;
import df0.l;
import e90.g;
import java.util.ArrayList;
import ze0.q;

/* JADX INFO: compiled from: RobotIoTTransport.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends y80.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Gson f74527e = new com.google.gson.c().c().b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final ThingCloudASyncRepository f74528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f74529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f74530d;

    /* JADX INFO: compiled from: RobotIoTTransport.java */
    class a implements l<h, Response<MultipleResponse>> {

        /* JADX INFO: renamed from: d90.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RobotIoTTransport.java */
        class C0442a extends com.google.gson.reflect.a<PassThroughResponseData<Response<MultipleResponse>>> {
            C0442a() {
            }
        }

        a() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Response<MultipleResponse> apply(@NonNull h hVar) throws Exception {
            Response<MultipleResponse> response = (Response) ((PassThroughResponseData) b.f74527e.h(hVar, new C0442a().getType())).getResponseData();
            if (response != null) {
                return response;
            }
            throw new IoTCloudException(-11, "robot iot passThrough service result error");
        }
    }

    public b(c cVar) {
        this.f74528b = (ThingCloudASyncRepository) s7.b.a(cVar.b().getTcAccountContext(), ThingCloudASyncRepository.class);
        this.f74530d = cVar.a();
        this.f74529c = cVar.b().getThingUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response k(Class cls, Request request, Response response) throws Exception {
        if (response.isSuccess() && response.getResult() != null) {
            MultipleResponse multipleResponse = (MultipleResponse) response.getResult();
            if (multipleResponse.getResponses().size() > 0) {
                Response<?> response2 = multipleResponse.getResponses().get(0);
                if (!response2.isSuccess()) {
                    throw new RobotException(response2.getErrorCode(), "");
                }
                return new Response(response2.getErrorCode(), request.getMethod(), g.o(response2.getResult(), cls));
            }
        }
        throw new IoTCloudException(-11, "robot iot passThrough service result error");
    }

    @Override // y80.a
    public q<Response<MultipleResponse>> f(Request<MultipleRequest> request) {
        ThingServiceParams thingServiceParams = new ThingServiceParams();
        thingServiceParams.setServiceId("passthrough");
        thingServiceParams.setInputParams(f74527e.A(new PassThroughRequestData(request)));
        return this.f74528b.f(this.f74529c, this.f74530d, thingServiceParams).i0(new a());
    }

    @Override // y80.a
    public <R, T> q<Response<R>> g(final Request<T> request, final Class<R> cls) {
        new ThingServiceParams().setServiceId("passthrough");
        ArrayList arrayList = new ArrayList();
        arrayList.add(request);
        return f(new Request<>(Method.MULTIPLE_REQUEST, new MultipleRequest(arrayList))).i0(new l() { // from class: d90.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return b.k(cls, request, (Response) obj);
            }
        });
    }

    public void l(c cVar) {
        this.f74530d = cVar.a();
        this.f74529c = cVar.b().getThingUrl();
    }
}
