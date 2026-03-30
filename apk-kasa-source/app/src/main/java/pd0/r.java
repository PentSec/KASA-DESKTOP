package pd0;

import android.util.Pair;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.nbu.exception.NbuCloudException;
import io.netty.handler.codec.http.HttpHeaders;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: NbuPartitionIsolationInterceptor.java */
/* JADX INFO: loaded from: classes6.dex */
public class r implements Interceptor {
    private Response a(Request request, String str) {
        NbuCloudException nbuCloudException = new NbuCloudException(20000, "Cloud Data Partition Isolation Need Refresh");
        nbuCloudException.setServerUrl(new Pair<>(Boolean.FALSE, SSLClient.HTTPS_PREFIX + str));
        return new Response.Builder().code(400).message("Response.error()").request(request).body(ResponseBody.create(MediaType.parse(HttpHeaders.Values.APPLICATION_JSON), pb0.a.a().u(nbuCloudException))).protocol(Protocol.HTTP_1_1).build();
    }

    private boolean b(Response response) {
        return !response.isSuccessful() && response.code() == 422;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws Exception {
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        if (responseProceed.body() == null) {
            return responseProceed;
        }
        if (b(responseProceed)) {
            return a(request, request.url().host());
        }
        MediaType mediaTypeContentType = responseProceed.body().contentType();
        String strString = responseProceed.body().string();
        for (s sVar : od0.a.a().b().values()) {
            if (sVar != null && sVar.a(strString)) {
                return a(request, request.url().host());
            }
        }
        return responseProceed.newBuilder().body(ResponseBody.create(mediaTypeContentType, strString)).build();
    }
}
