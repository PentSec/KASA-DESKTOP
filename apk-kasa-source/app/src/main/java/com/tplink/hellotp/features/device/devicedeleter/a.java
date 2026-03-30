package com.tplink.hellotp.features.device.devicedeleter;

import android.util.Log;
import com.tplink.hellotp.features.device.devicedeleter.d;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.ResetRequest;

/* JADX INFO: compiled from: BoundDeviceDeleter.java */
/* JADX INFO: loaded from: classes3.dex */
class a implements c<DeviceContext> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f14866d = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.tplink.hellotp.features.device.devicedeleter.b f14867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f14868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f14869c;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.devicedeleter.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BoundDeviceDeleter.java */
    class C0272a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f14870c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d.a f14871d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0272a(Object[] objArr, DeviceContext deviceContext, d.a aVar) {
            super(objArr);
            this.f14870c = deviceContext;
            this.f14871d = aVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            a.this.f14867a.a(this.f14870c, this.f14871d);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(a.f14866d, Log.getStackTraceString(iOTResponse.getException()));
            d.a aVar = this.f14871d;
            if (aVar != null) {
                aVar.jc(iOTResponse, this.f14870c);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f14866d, "onFailed to perform factory restore");
            d.a aVar = this.f14871d;
            if (aVar != null) {
                aVar.jc(iOTResponse, this.f14870c);
            }
        }
    }

    /* JADX INFO: compiled from: BoundDeviceDeleter.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f14873a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d.a f14874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d.a<DeviceContext> f14875c;

        /* JADX INFO: renamed from: com.tplink.hellotp.features.device.devicedeleter.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BoundDeviceDeleter.java */
        class C0273a implements d.a<DeviceContext> {
            C0273a() {
            }

            @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
            public void N9() {
                if (b.this.f14874b != null) {
                    b.this.f14874b.N9();
                }
            }

            @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void jc(IOTResponse iOTResponse, DeviceContext deviceContext) {
                if (deviceContext != null && org.apache.commons.lang.b.d(deviceContext.isLocal())) {
                    b.this.f14873a.g(deviceContext, b.this.f14874b);
                } else if (b.this.f14874b != null) {
                    b.this.f14874b.jc(iOTResponse, deviceContext);
                }
            }

            @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
            public void v1() {
                if (b.this.f14874b != null) {
                    b.this.f14874b.v1();
                }
            }
        }

        /* synthetic */ b(a aVar, d.a aVar2, C0272a c0272a) {
            this(aVar, aVar2);
        }

        private b(a aVar, d.a aVar2) {
            this.f14875c = new C0273a();
            this.f14873a = aVar;
            this.f14874b = aVar2;
        }
    }

    a(com.tplink.hellotp.features.device.devicedeleter.b bVar, e eVar, zd0.a aVar) {
        this.f14867a = bVar;
        this.f14868b = eVar;
        this.f14869c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(DeviceContext deviceContext, d.a aVar) {
        ResetRequest resetRequest = new ResetRequest();
        resetRequest.setFullReset(Boolean.TRUE);
        IOTRequest iOTRequestL = td0.c.l(td0.c.i(this.f14869c, deviceContext), resetRequest);
        try {
            ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel())).invoke(iOTRequestL, new C0272a(new Object[]{deviceContext}, deviceContext, aVar));
        } catch (UnknownDeviceException e11) {
            r.b(f14866d, Log.getStackTraceString(e11));
            if (aVar != null) {
                aVar.jc(iOTRequestL.clone(e11), deviceContext);
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void delete(DeviceContext deviceContext) {
        a(deviceContext, null);
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void a(DeviceContext deviceContext, d.a aVar) {
        if (!this.f14869c.c0()) {
            this.f14868b.a(deviceContext, aVar);
        }
        this.f14868b.a(deviceContext, new b(this, aVar, null).f14875c);
    }
}
