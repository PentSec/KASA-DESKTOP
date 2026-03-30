package n90;

import com.tplink.libtpmediastatistics.SSLClient;
import io.netty.handler.codec.http.HttpHeaders;

/* JADX INFO: compiled from: StreamUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {
    public static <T> String a(T packet) {
        String strA = a.a(packet);
        return "----device-stream-boundary--" + SSLClient.NEW_LINE + "Content-Type" + SSLClient.COLON + SSLClient.WHITE_SPACE + HttpHeaders.Values.APPLICATION_JSON + SSLClient.NEW_LINE + "Content-Length" + SSLClient.COLON + SSLClient.WHITE_SPACE + strA.getBytes().length + SSLClient.NEW_LINE + SSLClient.NEW_LINE + strA;
    }
}
