package jd;

import androidx.annotation.Nullable;
import cn.g;
import com.tplink.hellotp.discovery.DeviceListType;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.shared.DeviceListEvent;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.factory.ContextFactory;
import jd.c;

/* JADX INFO: compiled from: AbstractZDeviceDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<V extends c> extends com.tplink.hellotp.ui.mvp.a<V> implements jd.b<V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f79957e = d.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected AppManager f79958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f79959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected zd0.a f79960d;

    /* JADX INFO: renamed from: jd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractZDeviceDetailPresenter.java */
    class C0560a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f79961c;

        C0560a(DeviceContext deviceContext) {
            this.f79961c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetDeviceContextResponse) || !a.this.C8()) {
                return;
            }
            DeviceContext deviceContext = ((GetDeviceContextResponse) iOTResponse.getData()).getDeviceContext();
            a.this.F8(deviceContext, this.f79961c);
            ((c) a.this.B8()).U2(deviceContext);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !a.this.C8()) {
                return;
            }
            ((c) a.this.B8()).a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getMsg() == null || !a.this.C8()) {
                return;
            }
            ((c) a.this.B8()).a(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: AbstractZDeviceDetailPresenter.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f79963a;

        static {
            int[] iArr = new int[DeviceListEvent.values().length];
            f79963a = iArr;
            try {
                iArr[DeviceListEvent.DEVICE_ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f79963a[DeviceListEvent.DEVICE_UPDATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public a(AppManager appManager, String str, zd0.a aVar) {
        this.f79958b = appManager;
        this.f79959c = str;
        this.f79960d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8(DeviceContext deviceContext, DeviceContext deviceContext2) {
        if (deviceContext == null || deviceContext2 == null || deviceContext.getDeviceState() == null || deviceContext2.getDeviceState() == null) {
            return;
        }
        try {
            deviceContext2.getDeviceState().merge(deviceContext.getDeviceState());
        } catch (ClassCastException e11) {
            r.b(f79957e, r.d(e11));
        }
        this.f79958b.i0(deviceContext2);
    }

    @Nullable
    protected AbstractSmartDevice E8(DeviceContext deviceContext) {
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            r.c(f79957e, "Unable to resolve device", e11);
            return null;
        }
    }

    @Override // jd.b
    public void a7() {
        AbstractSmartDevice abstractSmartDevice;
        DeviceContext deviceContextZ = this.f79958b.z(this.f79959c);
        if (deviceContextZ == null) {
            return;
        }
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f79960d), deviceContextZ);
        GetDeviceContextRequest getDeviceContextRequest = new GetDeviceContextRequest();
        try {
            abstractSmartDevice = (AbstractSmartDevice) DeviceFactory.resolve(deviceContextZ.getDeviceType(), deviceContextZ.getModel());
        } catch (UnknownDeviceException e11) {
            r.c(f79957e, "Unable to resolve device", e11);
            abstractSmartDevice = null;
        }
        if (abstractSmartDevice == null) {
            return;
        }
        abstractSmartDevice.invoke(td0.c.l(iOTContextB, getDeviceContextRequest), new C0560a(deviceContextZ));
    }

    public void onEventMainThread(g gVar) {
        r.e(f79957e, "deviceListChangedEvent: " + gVar.b() + ", " + gVar.a().getDeviceAddress());
        DeviceContext deviceContextA = gVar.a();
        DeviceListEvent deviceListEventB = gVar.b();
        if (gVar.c() == DeviceListType.SAVED) {
            int i11 = b.f79963a[deviceListEventB.ordinal()];
            if ((i11 == 1 || i11 == 2) && deviceContextA.getDeviceId().equals(this.f79959c)) {
                B8().U2(deviceContextA);
            }
        }
    }
}
