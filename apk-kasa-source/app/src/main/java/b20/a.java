package b20;

import androidx.annotation.NonNull;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libkasanetwork.bean.KasaDeviceContext;
import com.tplink.libtpappcommonmedia.exception.MediaException;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.iotclient.CloudClient;
import ze0.q;
import ze0.r;
import ze0.s;

/* JADX INFO: compiled from: KasaClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f980c = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private KasaDeviceContext f981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private UserContext f982b;

    /* JADX INFO: renamed from: b20.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KasaClient.java */
    class C0024a implements s<IOTResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Request f983a;

        /* JADX INFO: renamed from: b20.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KasaClient.java */
        class C0025a extends AndroidResponseHandler {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ r f985c;

            C0025a(r rVar) {
                this.f985c = rVar;
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                qb0.a.e("postRequest onComplete" + a.this.c().getDeviceModel() + "__deviceId=" + a.this.c().getDeviceId());
                this.f985c.onNext(iOTResponse);
                this.f985c.onComplete();
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                if (iOTResponse == null) {
                    qb0.a.e("postRequest onException response is null");
                    this.f985c.onError(new IoTException(-10004, "KasaClient postRequest onException response is null"));
                    return;
                }
                qb0.a.e("postRequest onException code=" + iOTResponse.getErrorCode() + " msg=" + iOTResponse.getMsg());
                Integer errorCode = iOTResponse.getErrorCode();
                this.f985c.onError(new IoTException(errorCode != null ? errorCode.intValue() : -10003, iOTResponse.getMsg()));
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
                if (iOTResponse == null) {
                    qb0.a.e("postRequest onFailed response is null");
                    this.f985c.onError(new IoTException(MediaException.INVALID_DATA, "KasaClient postRequest onFailed response is null"));
                    return;
                }
                qb0.a.e("postRequest onFailed code=" + iOTResponse.getErrorCode() + " msg=" + iOTResponse.getMsg() + "model=" + a.this.c().getDeviceModel() + "__deviceId=" + a.this.c().getDeviceId());
                Integer errorCode = iOTResponse.getErrorCode();
                this.f985c.onError(new IoTException(errorCode != null ? errorCode.intValue() : MediaException.CONNECTION_ERROR, iOTResponse.getMsg()));
            }
        }

        C0024a(Request request) {
            this.f983a = request;
        }

        @Override // ze0.s
        public void subscribe(r<IOTResponse> rVar) throws Exception {
            a.this.h(this.f983a, new C0025a(rVar));
        }
    }

    /* JADX INFO: compiled from: KasaClient.java */
    class b implements s<IOTResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Request f988b;

        /* JADX INFO: renamed from: b20.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KasaClient.java */
        class C0026a extends AndroidResponseHandler {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ r f990c;

            C0026a(r rVar) {
                this.f990c = rVar;
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                qb0.a.e("postRequest onComplete" + a.this.c().getDeviceModel() + "__deviceId=" + a.this.c().getDeviceId());
                this.f990c.onNext(iOTResponse);
                this.f990c.onComplete();
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                if (iOTResponse == null) {
                    qb0.a.e("postRequest onException response is null");
                    this.f990c.onError(new IoTException(-10004, "KasaClient postRequest onException response is null"));
                    return;
                }
                qb0.a.e("postRequest onException code=" + iOTResponse.getErrorCode() + " msg=" + iOTResponse.getMsg());
                Integer errorCode = iOTResponse.getErrorCode();
                this.f990c.onError(new IoTException(errorCode != null ? errorCode.intValue() : -10003, iOTResponse.getMsg()));
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
                if (iOTResponse == null) {
                    qb0.a.e("postRequest onFailed response is null");
                    this.f990c.onError(new IoTException(MediaException.INVALID_DATA, "KasaClient postRequest onFailed response is null"));
                    return;
                }
                qb0.a.e("postRequest onFailed code=" + iOTResponse.getErrorCode() + " msg=" + iOTResponse.getMsg() + "model=" + a.this.c().getDeviceModel() + "__deviceId=" + a.this.c().getDeviceId());
                Integer errorCode = iOTResponse.getErrorCode();
                this.f990c.onError(new IoTException(errorCode != null ? errorCode.intValue() : MediaException.CONNECTION_ERROR, iOTResponse.getMsg()));
            }
        }

        b(String str, Request request) {
            this.f987a = str;
            this.f988b = request;
        }

        @Override // ze0.s
        public void subscribe(r<IOTResponse> rVar) throws Exception {
            a.this.i(this.f987a, this.f988b, new C0026a(rVar));
        }
    }

    /* JADX INFO: compiled from: KasaClient.java */
    class c implements s<IOTResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CloudClient f992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Request f993b;

        /* JADX INFO: renamed from: b20.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KasaClient.java */
        class C0027a extends AndroidResponseHandler {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ r f995c;

            C0027a(r rVar) {
                this.f995c = rVar;
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                this.f995c.onNext(iOTResponse);
                this.f995c.onComplete();
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                if (iOTResponse == null) {
                    this.f995c.onError(new IoTException(-10004, "KasaClient postRequest onException response is null"));
                } else {
                    Integer errorCode = iOTResponse.getErrorCode();
                    this.f995c.onError(new IoTException(errorCode != null ? errorCode.intValue() : -10003, iOTResponse.getMsg()));
                }
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
                if (iOTResponse == null) {
                    this.f995c.onError(new IoTException(MediaException.INVALID_DATA, "KasaClient postRequest onFailed response is null"));
                } else {
                    Integer errorCode = iOTResponse.getErrorCode();
                    this.f995c.onError(new IoTException(errorCode != null ? errorCode.intValue() : MediaException.CONNECTION_ERROR, iOTResponse.getMsg()));
                }
            }
        }

        c(CloudClient cloudClient, Request request) {
            this.f992a = cloudClient;
            this.f993b = request;
        }

        @Override // ze0.s
        public void subscribe(r<IOTResponse> rVar) throws Exception {
            a.this.k(this.f992a, this.f993b, new C0027a(rVar));
        }
    }

    public a() {
    }

    private IOTRequest b(Request request) {
        return IOTRequest.builder().iotContext(ContextFactory.b(this.f982b, c())).request(request).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DeviceContext c() {
        KasaDeviceContext kasaDeviceContext = this.f981a;
        if (kasaDeviceContext == null) {
            return new DeviceContextImpl();
        }
        ALKasaDevice ioTDevice = kasaDeviceContext.getIoTDevice();
        if (ioTDevice == null) {
            return new DeviceContextImpl();
        }
        ioTDevice.createUpdateDeviceContext();
        return ioTDevice.getLocalIoTDevice();
    }

    private UserContext d(KasaDeviceContext kasaDeviceContext, String str) {
        n7.b accountContext;
        return e20.b.a((kasaDeviceContext == null || (accountContext = kasaDeviceContext.getAccountContext()) == null) ? null : accountContext.e(), str);
    }

    private void e(KasaDeviceContext kasaDeviceContext, String str) {
        this.f981a = kasaDeviceContext;
        this.f982b = d(kasaDeviceContext, str);
    }

    public q<IOTResponse> f(Request request) {
        return q.o(new C0024a(request));
    }

    public q<IOTResponse> g(String str, Request request) {
        return q.o(new b(str, request));
    }

    public void h(Request request, AndroidResponseHandler androidResponseHandler) {
        IOTRequest iOTRequestB = b(request);
        SmartDevice smartDeviceE = e20.b.e(c(), iOTRequestB);
        if (smartDeviceE != null) {
            smartDeviceE.invoke(iOTRequestB, androidResponseHandler);
        } else {
            qb0.a.f(f980c, "Could not resolve smart device");
            androidResponseHandler.g(new IOTResponse(IOTResponseStatus.ERROR, "KasaClient postRequest smartDevice is null"));
        }
    }

    public void i(String str, Request request, AndroidResponseHandler androidResponseHandler) {
        IOTRequest iOTRequestB = b(request);
        AbstractSmartDevice abstractSmartDevice = (AbstractSmartDevice) DeviceFactory.resolve(str, DiscoveryUtils.a(c().getModel(), c().getHardwareVersion()));
        if (abstractSmartDevice != null) {
            abstractSmartDevice.invoke(iOTRequestB, androidResponseHandler);
        } else {
            qb0.a.f(f980c, "Could not resolve smart device");
            androidResponseHandler.g(new IOTResponse(IOTResponseStatus.ERROR, "KasaClient postRequest smartDevice is null"));
        }
    }

    public q<IOTResponse> j(CloudClient cloudClient, Request request) {
        return q.o(new c(cloudClient, request));
    }

    public void k(CloudClient cloudClient, Request request, AndroidResponseHandler androidResponseHandler) {
        if (cloudClient == null) {
            androidResponseHandler.g(new IOTResponse(IOTResponseStatus.ERROR, "cloudClient is null"));
        } else {
            cloudClient.invoke(b(request), androidResponseHandler);
        }
    }

    public void l(KasaDeviceContext kasaDeviceContext, String str) {
        qb0.a.e("KasaClient updateTransport getDeviceIdMD5 " + kasaDeviceContext.getDeviceIdMD5() + "kasaDeviceContext=" + kasaDeviceContext.hashCode());
        e(kasaDeviceContext, str);
        ALKasaDevice ioTDevice = kasaDeviceContext.getIoTDevice();
        if (ioTDevice != null) {
            qb0.a.e("KasaClient updateTransport");
            ioTDevice.createUpdateDeviceContext();
        }
    }

    public a(@NonNull KasaDeviceContext kasaDeviceContext, String str) {
        qb0.a.e("KasaClient getDeviceIdMD5 " + kasaDeviceContext.getDeviceIdMD5() + "kasaDeviceContext=" + kasaDeviceContext.hashCode());
        e(kasaDeviceContext, str);
    }
}
