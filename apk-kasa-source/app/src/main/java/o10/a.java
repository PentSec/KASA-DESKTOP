package o10;

import com.tplink.libcloud.exception.NbuCloudException;
import io.netty.handler.codec.http.HttpHeaders;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: DataPartitionResponseUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static Response a(Request request, String str) {
        NbuCloudException nbuCloudException = new NbuCloudException(20000, "Cloud Data Partition Isolation Need Refresh");
        nbuCloudException.setServerUrl(str);
        return new Response.Builder().code(com.tplink.nbu.exception.NbuCloudException.NBU_CLOUD_DATA_PARTITION_ISOLATION_URL_CROSS_REGION).message("Response.error()").request(request).body(ResponseBody.create(MediaType.parse(HttpHeaders.Values.APPLICATION_JSON), pb0.a.a().u(nbuCloudException))).protocol(Protocol.HTTP_1_1).build();
    }
}
