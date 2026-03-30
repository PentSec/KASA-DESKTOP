package u8;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.tplink.appserver.AppServerFactory;
import com.tplinkra.tplink.appserver.impl.SetAliasRequest;
import com.tplinkra.tplink.appserver.impl.SetAliasResponse;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SetDeviceNameInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0018B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J \u0010\r\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\"\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lu8/c;", "Lv8/a;", "Lu8/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "P0", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "Lcom/tplinkra/network/response/ResponseHandler;", "responseHandler", "Lpf0/j;", "S0", "R0", "Ldo/b;", "Lcom/tplinkra/iot/IOTResponse;", "z", "Lzd0/a;", "l", "Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "m", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends v8.a implements a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f90693n;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    static {
        String simpleName = c.class.getSimpleName();
        j.g(simpleName, "SetDeviceNameInteractorImpl::class.java.simpleName");
        f90693n = simpleName;
    }

    public c(zd0.a appConfig) {
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    private final boolean P0(DeviceContext deviceContext) {
        return this.appConfig.c0() && mb.a.f(deviceContext, this.appConfig.E());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IOTResponse Q0(c this$0, DeviceContext deviceContext, String name) {
        j.h(this$0, "this$0");
        j.h(deviceContext, "$deviceContext");
        j.h(name, "$name");
        try {
            if (this$0.P0(deviceContext) && !td0.b.y(deviceContext)) {
                mo.b responseHandler = mo.b.l();
                j.g(responseHandler, "responseHandler");
                this$0.R0(deviceContext, name, responseHandler);
                IOTResponse iOTResponseJ = responseHandler.j();
                if (td0.c.c(iOTResponseJ, SetAliasResponse.class)) {
                    return iOTResponseJ;
                }
            }
            mo.b responseHandler2 = mo.b.l();
            j.g(responseHandler2, "responseHandler");
            this$0.S0(deviceContext, name, responseHandler2);
            return responseHandler2.j();
        } catch (Exception e11) {
            r.b(f90693n, r.d(e11));
            return new IOTResponse(e11);
        }
    }

    private final void R0(DeviceContext deviceContext, String str, ResponseHandler responseHandler) {
        SetAliasRequest setAliasRequest = new SetAliasRequest();
        setAliasRequest.setAlias(str);
        setAliasRequest.setDeviceId(deviceContext.getDeviceId());
        AppServerFactory.getInstance().invoke(IOTRequest.builder().userContext(td0.c.o(this.appConfig)).deviceContext(deviceContext).request(setAliasRequest).build(), responseHandler);
    }

    private final void S0(DeviceContext deviceContext, String str, ResponseHandler responseHandler) {
        IOTContext iOTContextI = td0.c.i(this.appConfig, deviceContext);
        SetDeviceAliasRequest setDeviceAliasRequest = new SetDeviceAliasRequest();
        setDeviceAliasRequest.setAlias(str);
        IOTRequest iOTRequestBuild = new IOTRequest.RequestBuilder().iotContext(iOTContextI).request(setDeviceAliasRequest).build();
        DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, responseHandler);
    }

    @Override // u8.a
    public p000do.b<IOTResponse<?>> z(final DeviceContext deviceContext, final String name) {
        j.h(deviceContext, "deviceContext");
        j.h(name, "name");
        return L0(new Callable() { // from class: u8.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return c.Q0(this.f90689a, deviceContext, name);
            }
        });
    }
}
