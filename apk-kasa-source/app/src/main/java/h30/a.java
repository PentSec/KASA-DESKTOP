package h30;

import com.tplink.libtapoiotnetwork.TPIoTRequest;
import com.tplink.libtapoiotnetwork.TPIoTResponse;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import ze0.q;

/* JADX INFO: compiled from: IoTAbstractTransport.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f77030a;

    public boolean d() {
        return this.f77030a;
    }

    public abstract <T> q<TPIoTResponse> f(TPIoTRequest<T> tPIoTRequest) throws IoTTransportException;

    public void g(boolean z11) {
        this.f77030a = z11;
    }

    public void e() {
    }
}
