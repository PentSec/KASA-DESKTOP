package k30;

import cl0.o;
import cl0.t;
import com.tplink.libtapoiotnetwork.TPIoTRequest;
import com.tplink.libtapoiotnetwork.transport.http.bean.handshake.HandShakeResponse;
import com.tplink.libtapoiotnetwork.transport.http.bean.secure.SecurePassThroughRequest;
import com.tplink.libtapoiotnetwork.transport.http.bean.secure.SecurePassThroughResponse;
import ze0.q;

/* JADX INFO: compiled from: IoTHttpApi.java */
/* JADX INFO: loaded from: classes6.dex */
public interface a {
    @o("app")
    q<SecurePassThroughResponse> a(@cl0.a SecurePassThroughRequest securePassThroughRequest);

    @o("app")
    q<HandShakeResponse> b(@cl0.a TPIoTRequest tPIoTRequest);

    @o("app")
    q<SecurePassThroughResponse> c(@t("token") String str, @cl0.a SecurePassThroughRequest securePassThroughRequest);
}
