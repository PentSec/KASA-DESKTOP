package com.tplink.hellotp.model;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.tplink.hellotp.util.r;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.helpers.AsyncHelper;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseHandler;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.SetDeviceLocationRequest;
import com.tplinkra.iot.devices.common.SetLinkieOnRequest;
import com.tplinkra.iot.devices.common.SetTimeZoneRequest;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.network.response.ResponseHandler;
import df0.g;
import java.util.ArrayList;
import java.util.List;
import u7.p;
import x7.i;
import ze0.q;

/* JADX INFO: loaded from: classes3.dex */
public class AppSettingsManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f21581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f21582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private vm.f f21583c;

    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AndroidResponseHandler f21584c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f21585d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f21586e;

        a(AndroidResponseHandler androidResponseHandler, List list, String str) {
            this.f21584c = androidResponseHandler;
            this.f21585d = list;
            this.f21586e = str;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e("AppSettingsManager", "onComplete create or update location timezone");
            AndroidResponseHandler androidResponseHandler = this.f21584c;
            if (androidResponseHandler != null) {
                androidResponseHandler.handle(iOTResponse);
            }
            AppSettingsManager.this.m(this.f21585d, this.f21586e, this.f21584c);
            AppSettingsManager appSettingsManager = AppSettingsManager.this;
            appSettingsManager.n(appSettingsManager.f21581a.c().getSaveTapoDevices(), this.f21586e);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b("AppSettingsManager", Log.getStackTraceString(iOTResponse.getException()));
            AndroidResponseHandler androidResponseHandler = this.f21584c;
            if (androidResponseHandler != null) {
                androidResponseHandler.handle(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b("AppSettingsManager", "onFailed create or update location timezone");
            AndroidResponseHandler androidResponseHandler = this.f21584c;
            if (androidResponseHandler != null) {
                androidResponseHandler.handle(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            r.b("AppSettingsManager", "onFinish create or update location timezone");
            AndroidResponseHandler androidResponseHandler = this.f21584c;
            if (androidResponseHandler != null) {
                androidResponseHandler.handle(iOTResponse);
            }
        }
    }

    class b implements g<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Location f21588a;

        b(Location location) {
            this.f21588a = location;
        }

        @Override // df0.g
        public void accept(Object obj) throws Exception {
            b30.a.c(TPIoTClientManager.M1(ac0.a.h(((BaseALIoTDevice) obj).getDeviceId())), (int) (this.f21588a.getLongitude().doubleValue() * 10000.0d), (int) (this.f21588a.getLatitude().doubleValue() * 10000.0d)).u(bf0.a.a()).C();
        }
    }

    class c implements g<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f21590a;

        c(String str) {
            this.f21590a = str;
        }

        @Override // df0.g
        public void accept(Object obj) throws Exception {
            b30.a.b(TPIoTClientManager.M1(ac0.a.h(((BaseALIoTDevice) obj).getDeviceId())), this.f21590a).u(bf0.a.a()).C();
        }
    }

    private static final class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AsyncHelper f21592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ResponseHandler f21593b;

        public d(AsyncHelper asyncHelper, ResponseHandler responseHandler) {
            this.f21592a = asyncHelper;
            this.f21593b = responseHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f21592a.await();
            ArrayList arrayList = new ArrayList();
            boolean z11 = true;
            for (int i11 = 0; i11 < this.f21592a.getObjectSize(); i11++) {
                IOTResponse iOTResponse = (IOTResponse) this.f21592a.getObject(i11);
                if (iOTResponse.getStatus() != IOTResponseStatus.SUCCESS) {
                    z11 = false;
                }
                arrayList.add(iOTResponse);
            }
            this.f21593b.handle(z11 ? new IOTResponse(IOTResponseStatus.SUCCESS, arrayList) : IOTResponse.builder().status(IOTResponseStatus.FAILED).msg("Some Devices Failed to execute command.").build());
        }
    }

    static final class e extends IOTResponseHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f21594a;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f21595a;

            a(List list) {
                this.f21595a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(e.this.f21594a, e.this.f21594a.getString(p.location_devices_update_failed, String.valueOf(this.f21595a.size())), 0).show();
            }
        }

        public e(Context context) {
            this.f21594a = context;
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onComplete(IOTResponse iOTResponse) {
            r.e("AppSettingsManager", "Appsetting Control Executed: " + Utils.A0(iOTResponse));
            List<IOTResponse> list = (List) iOTResponse.getData();
            ArrayList arrayList = new ArrayList();
            if (list == null || list.size() <= 0) {
                return;
            }
            for (IOTResponse iOTResponse2 : list) {
                if (iOTResponse2.getStatus() == IOTResponseStatus.ERROR || iOTResponse2.getStatus() == IOTResponseStatus.FAILED) {
                    arrayList.add(iOTResponse2);
                }
            }
            if (arrayList.size() < 1) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new a(arrayList));
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onException(IOTResponse iOTResponse) {
            r.e("AppSettingsManager", "Appsetting Control exception: " + Utils.A0(iOTResponse));
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onFailed(IOTResponse iOTResponse) {
            r.e("AppSettingsManager", "Appsetting Control failed: " + Utils.A0(iOTResponse));
        }
    }

    private static final class f extends IOTResponseHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IOTRequest f21597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AsyncHelper f21598b;

        public f(IOTRequest iOTRequest, AsyncHelper asyncHelper) {
            this.f21597a = iOTRequest;
            this.f21598b = asyncHelper;
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onComplete(IOTResponse iOTResponse) {
            r.e("AppSettingsManager", "Device Control Executed: " + Utils.A0(iOTResponse));
            iOTResponse.setRequest(this.f21597a);
            this.f21598b.addObject(iOTResponse);
            this.f21598b.countDown();
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onException(IOTResponse iOTResponse) {
            r.e("AppSettingsManager", "Device Control Exception: " + Utils.A0(iOTResponse));
            iOTResponse.setRequest(this.f21597a);
            this.f21598b.addObject(iOTResponse);
            this.f21598b.countDown();
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onFailed(IOTResponse iOTResponse) {
            r.e("AppSettingsManager", "Device Control Failed: " + Utils.A0(iOTResponse));
            iOTResponse.setRequest(this.f21597a);
            this.f21598b.addObject(iOTResponse);
            this.f21598b.countDown();
        }
    }

    public AppSettingsManager(i iVar, Context context) {
        this.f21581a = iVar;
        this.f21582b = context;
        this.f21583c = iVar.i().a();
    }

    private List<DeviceContext> c(List<DeviceContext> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (DeviceContext deviceContext : list) {
                if (!td0.b.x(deviceContext)) {
                    arrayList.add(deviceContext);
                }
            }
        }
        return arrayList;
    }

    private List<DeviceContext> d(List<DeviceContext> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (DeviceContext deviceContext : list) {
                if (!g(deviceContext)) {
                    arrayList.add(deviceContext);
                }
            }
        }
        return arrayList;
    }

    private boolean e(DeviceContext deviceContext) {
        return (td0.b.g0(deviceContext) || g(deviceContext)) ? false : true;
    }

    private boolean f(DeviceContext deviceContext) {
        return (td0.b.g0(deviceContext) || g(deviceContext)) ? false : true;
    }

    private boolean g(DeviceContext deviceContext) {
        return DeviceFactory.isClassBChildDevice(deviceContext);
    }

    private void h(@Nullable ResponseHandler responseHandler) {
        if (responseHandler == null) {
            return;
        }
        responseHandler.handle(new IOTResponse(IOTResponseStatus.SUCCESS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(List<DeviceContext> list, String str, ResponseHandler responseHandler) {
        if (d(list).isEmpty()) {
            h(responseHandler);
            return;
        }
        e eVar = new e(i.e());
        AsyncHelper asyncHelper = new AsyncHelper();
        asyncHelper.setCountDownLatch(list.size());
        try {
            for (DeviceContext deviceContext : list) {
                SetTimeZoneRequest setTimeZoneRequest = new SetTimeZoneRequest();
                setTimeZoneRequest.setTimezoneId(str);
                IOTRequest iOTRequest = new IOTRequest(new IOTContextImpl(td0.c.o(zd0.a.s(this.f21582b)), deviceContext), setTimeZoneRequest);
                if (!f(deviceContext)) {
                    asyncHelper.countDown();
                } else if (org.apache.commons.lang.b.d(deviceContext.isRemote()) || org.apache.commons.lang.b.d(deviceContext.isLocal())) {
                    DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion())).invoke(iOTRequest, new f(iOTRequest, asyncHelper));
                } else {
                    asyncHelper.countDown();
                }
            }
            if (responseHandler == null) {
                new Thread(new d(asyncHelper, eVar)).start();
            } else {
                new Thread(new d(asyncHelper, responseHandler)).start();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            if (responseHandler != null) {
                IOTResponse iOTResponse = new IOTResponse();
                iOTResponse.setStatus(IOTResponseStatus.ERROR);
                responseHandler.handle(iOTResponse);
            }
        }
    }

    @Nullable
    @Deprecated
    public String getTimezoneId() {
        Location locationG = this.f21583c.g();
        if (locationG == null || TextUtils.isEmpty(locationG.getTimezoneId())) {
            return null;
        }
        return locationG.getTimezoneId();
    }

    public void i(List<DeviceContext> list, Integer num, @Nullable AndroidResponseHandler androidResponseHandler) throws UnknownDeviceException {
        List<DeviceContext> listC = c(list);
        if (listC.isEmpty()) {
            h(androidResponseHandler);
            return;
        }
        r.a("AppSettingsManager", "setDeviceLinkieOn: " + num + "\nNeedSyncDeviceNum: " + listC.size());
        e eVar = new e(i.e());
        AsyncHelper asyncHelper = new AsyncHelper();
        asyncHelper.setCountDownLatch(listC.size());
        try {
            for (DeviceContext deviceContext : listC) {
                SetLinkieOnRequest setLinkieOnRequest = new SetLinkieOnRequest();
                setLinkieOnRequest.setLnkOn(num);
                IOTRequest iOTRequest = new IOTRequest(new IOTContextImpl(td0.c.o(zd0.a.s(this.f21582b)), deviceContext), setLinkieOnRequest);
                if (org.apache.commons.lang.b.d(deviceContext.isRemote()) || org.apache.commons.lang.b.d(deviceContext.isLocal())) {
                    ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()))).invoke(iOTRequest, new f(iOTRequest, asyncHelper));
                } else {
                    asyncHelper.countDown();
                }
            }
            if (androidResponseHandler == null) {
                new Thread(new d(asyncHelper, eVar)).start();
            } else {
                new Thread(new d(asyncHelper, androidResponseHandler)).start();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            if (androidResponseHandler != null) {
                IOTResponse iOTResponse = new IOTResponse();
                iOTResponse.setStatus(IOTResponseStatus.ERROR);
                androidResponseHandler.handle(iOTResponse);
            }
        }
    }

    public void j(List<DeviceContext> list, Location location, @Nullable AndroidResponseHandler androidResponseHandler) throws UnknownDeviceException {
        k(this.f21581a.c().getSaveTapoDevices(), location);
        if (d(list).isEmpty()) {
            h(androidResponseHandler);
            return;
        }
        e eVar = new e(i.e());
        AsyncHelper asyncHelper = new AsyncHelper();
        asyncHelper.setCountDownLatch(list.size());
        try {
            for (DeviceContext deviceContext : list) {
                SetDeviceLocationRequest setDeviceLocationRequest = new SetDeviceLocationRequest();
                setDeviceLocationRequest.setLatitude(location.getLatitude());
                setDeviceLocationRequest.setLongitude(location.getLongitude());
                IOTRequest iOTRequest = new IOTRequest(new IOTContextImpl(td0.c.o(zd0.a.s(this.f21582b)), deviceContext), setDeviceLocationRequest);
                if (!e(deviceContext)) {
                    asyncHelper.countDown();
                } else if (org.apache.commons.lang.b.d(deviceContext.isRemote()) || org.apache.commons.lang.b.d(deviceContext.isLocal())) {
                    ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()))).invoke(iOTRequest, new f(iOTRequest, asyncHelper));
                } else {
                    asyncHelper.countDown();
                }
            }
            if (androidResponseHandler == null) {
                new Thread(new d(asyncHelper, eVar)).start();
            } else {
                new Thread(new d(asyncHelper, androidResponseHandler)).start();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            if (androidResponseHandler != null) {
                IOTResponse iOTResponse = new IOTResponse();
                iOTResponse.setStatus(IOTResponseStatus.ERROR);
                androidResponseHandler.handle(iOTResponse);
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public void k(List<BaseALIoTDevice> list, Location location) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : list) {
            if (!baseALIoTDevice.isKasa()) {
                arrayList.add(baseALIoTDevice);
            }
        }
        q.Y(arrayList.toArray()).M0(new b(location));
    }

    public void l(List<DeviceContext> list, String str, @Nullable AndroidResponseHandler androidResponseHandler) throws UnknownDeviceException {
        r.a("AppSettingsManager", "setTimezone: " + str);
        Location locationG = this.f21583c.g();
        if (locationG == null) {
            locationG = new Location();
        }
        locationG.setTimezoneId(str);
        this.f21583c.e(locationG, new a(androidResponseHandler, list, str));
    }

    @SuppressLint({"CheckResult"})
    public void n(List<BaseALIoTDevice> list, String str) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : list) {
            if (!baseALIoTDevice.isKasa()) {
                arrayList.add(baseALIoTDevice);
            }
        }
        q.Y(arrayList.toArray()).M0(new c(str));
    }
}
