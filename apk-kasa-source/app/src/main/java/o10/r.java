package o10;

import com.tplink.libcloud.exception.NbuCloudException;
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
/* JADX INFO: loaded from: classes6.dex */
public class r implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f83823a;

    public r(b bVar) {
        this.f83823a = bVar;
    }

    private Response a(Request request, String str) {
        NbuCloudException nbuCloudException = new NbuCloudException(20000, "Cloud Data Partition Isolation Need Refresh");
        nbuCloudException.setServerUrl(SSLClient.HTTPS_PREFIX + str);
        return new Response.Builder().code(400).message("Response.error()").request(request).body(ResponseBody.create(MediaType.parse(HttpHeaders.Values.APPLICATION_JSON), pb0.a.a().u(nbuCloudException))).protocol(Protocol.HTTP_1_1).build();
    }

    private boolean b(Response response, String str) {
        return response != null && response.code() == 422;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        b bVar;
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        return (responseProceed.body() == null || (bVar = this.f83823a) == null || bVar.a() == null || !b(responseProceed, request.url().host())) ? responseProceed : a(request, request.url().host());
    }
}
