package pi;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.SmartDevice;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: InvokeRequestTask.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements Callable<IOTResponse> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SmartDevice f86591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IOTRequest f86592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f86593c;

    public a(SmartDevice smartDevice, IOTRequest iOTRequest, boolean z11) {
        this.f86591a = smartDevice;
        this.f86592b = iOTRequest;
        this.f86593c = z11;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public IOTResponse call() throws Exception {
        IOTResponse iOTResponseInvoke = this.f86591a.invoke(this.f86592b);
        iOTResponseInvoke.setRequest(this.f86592b);
        iOTResponseInvoke.setRequestId(this.f86592b.getRequestId());
        return iOTResponseInvoke;
    }

    public boolean b() {
        return this.f86593c;
    }

    public a(SmartDevice smartDevice, IOTRequest iOTRequest) {
        this(smartDevice, iOTRequest, true);
    }
}
