package aq;

import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: PartitionIsolationInterceptor.java */
/* JADX INFO: loaded from: classes4.dex */
public class s implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o10.b f847a;

    public s(o10.b bVar) {
        this.f847a = bVar;
    }

    private Response a(Request request, String str) {
        IoTCloudException ioTCloudException = new IoTCloudException(20000, "Cloud Data Partition Isolation Need Refresh");
        ioTCloudException.setServerUrl(SSLClient.HTTPS_PREFIX + str);
        return new Response.Builder().code(400).message("Response.error()").request(request).body(ResponseBody.create(MediaType.parse(HttpHeaders.Values.APPLICATION_JSON), pb0.a.a().u(ioTCloudException))).protocol(Protocol.HTTP_1_1).build();
    }

    private boolean b(Response response, String str) {
        return response != null && response.code() == 422;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        o10.b bVar;
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        return (responseProceed.body() == null || (bVar = this.f847a) == null || bVar.a() == null || !b(responseProceed, request.url().host())) ? responseProceed : a(request, request.url().host());
    }
}
