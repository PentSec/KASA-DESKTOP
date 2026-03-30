package n30;

import cl0.o;
import cl0.t;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import ze0.q;

/* JADX INFO: compiled from: IotKLAPApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'J\u0014\u0010\t\u001a\u00020\b2\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0002H'J$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u000b\u001a\u00020\n2\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¨\u0006\r"}, d2 = {"Ln30/a;", "", "Lokhttp3/RequestBody;", "requestBody", "Lze0/q;", "Lokhttp3/ResponseBody;", "b", "appConfirm", "Lze0/a;", "c", "", RtspHeaders.Values.SEQ, "a", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a {
    @o("app/request")
    q<ResponseBody> a(@t(RtspHeaders.Values.SEQ) int seq, @cl0.a RequestBody requestBody);

    @o("app/handshake1")
    q<ResponseBody> b(@cl0.a RequestBody requestBody);

    @o("app/handshake2")
    ze0.a c(@cl0.a RequestBody appConfirm);
}
