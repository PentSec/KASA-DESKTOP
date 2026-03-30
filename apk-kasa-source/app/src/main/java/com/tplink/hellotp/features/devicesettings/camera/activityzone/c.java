package com.tplink.hellotp.features.devicesettings.camera.activityzone;

import android.util.Log;
import androidx.annotation.Nullable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.SetMotionDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.SetMotionDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.SetPersonDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.SetPersonDetectAreaResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: KCActivityZonePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.devicesettings.camera.activityzone.b> implements com.tplink.hellotp.features.devicesettings.camera.activityzone.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f15966c = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f15967b;

    /* JADX INFO: compiled from: KCActivityZonePresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, GetMotionDetectAreaResponse.class)) {
                GetMotionDetectAreaResponse getMotionDetectAreaResponse = (GetMotionDetectAreaResponse) iOTResponse.getData();
                if (c.this.C8()) {
                    List<DetectArea> detectAreaList = getMotionDetectAreaResponse.getDetectAreaList();
                    if (detectAreaList == null) {
                        detectAreaList = Collections.emptyList();
                    }
                    c.this.B8().r(detectAreaList);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f15966c, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f15966c, "onFailed to get Activity Zones");
        }
    }

    /* JADX INFO: compiled from: KCActivityZonePresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, GetPersonDetectAreaResponse.class)) {
                GetPersonDetectAreaResponse getPersonDetectAreaResponse = (GetPersonDetectAreaResponse) iOTResponse.getData();
                if (c.this.C8()) {
                    List<DetectArea> detectAreaList = getPersonDetectAreaResponse.getDetectAreaList();
                    if (detectAreaList == null) {
                        detectAreaList = Collections.emptyList();
                    }
                    c.this.B8().r(detectAreaList);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f15966c, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f15966c, "onFailed to get Activity Zones");
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KCActivityZonePresenter.java */
    class C0285c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f15970c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f15971d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Integer f15972e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContext f15973f;

        C0285c(List list, int i11, Integer num, DeviceContext deviceContext) {
            this.f15970c = list;
            this.f15971d = i11;
            this.f15972e = num;
            this.f15973f = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, SetMotionDetectAreaResponse.class) && c.this.C8()) {
                c.this.B8().r(this.f15970c);
                c.this.B8().H0(false);
                c.this.B8().u();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f15966c, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().H0(false);
                c.this.B8().l(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f15966c, "onFailed to set Activity Zones");
            if (c.this.C8()) {
                c.this.B8().H0(false);
                c.this.B8().l(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            c.this.F8(this.f15971d, this.f15972e, iOTResponse, this.f15973f);
        }
    }

    /* JADX INFO: compiled from: KCActivityZonePresenter.java */
    class d extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f15975c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f15976d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Integer f15977e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContext f15978f;

        d(List list, int i11, Integer num, DeviceContext deviceContext) {
            this.f15975c = list;
            this.f15976d = i11;
            this.f15977e = num;
            this.f15978f = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, SetPersonDetectAreaResponse.class) && c.this.C8()) {
                c.this.B8().r(this.f15975c);
                c.this.B8().H0(false);
                c.this.B8().u();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f15966c, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().H0(false);
                c.this.B8().l(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f15966c, "onFailed to set Activity Zones");
            if (c.this.C8()) {
                c.this.B8().H0(false);
                c.this.B8().l(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            c.this.F8(this.f15976d, this.f15977e, iOTResponse, this.f15978f);
        }
    }

    c(zd0.a aVar) {
        this.f15967b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8(int i11, Integer num, IOTResponse iOTResponse, DeviceContext deviceContext) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, AbstractCamera.setMotionDetectArea).c("value", i11).c("value_2", Utils.J(num, 0)).c("error_code", AnalyticsUtil.e(iOTResponse)).g(AnalyticsUtil.a(deviceContext)).h());
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.a
    public void A1(DeviceContext deviceContext, @Nullable Integer num) {
        GetPersonDetectAreaRequest getPersonDetectAreaRequest = new GetPersonDetectAreaRequest();
        IOTContext iOTContextI = td0.c.i(this.f15967b, deviceContext);
        if (num != null) {
            getPersonDetectAreaRequest.setViewPointIndex(num);
        }
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(iOTContextI).withRequest(getPersonDetectAreaRequest).build(), new b());
        } catch (UnknownDeviceException e11) {
            r.b(f15966c, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.a
    public void T4(DeviceContext deviceContext, List<DetectArea> list, @Nullable Integer num) {
        int size;
        if (C8()) {
            B8().H0(true);
        }
        SetPersonDetectAreaRequest setPersonDetectAreaRequest = new SetPersonDetectAreaRequest();
        if (num != null) {
            setPersonDetectAreaRequest.setViewPointIndex(num);
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        List<DetectArea> list2 = list;
        if (list2.isEmpty()) {
            DetectArea detectArea = new DetectArea();
            detectArea.setXCoordinates(xe.c.f92732a);
            detectArea.setYCoordinates(xe.c.f92733b);
            list2.add(detectArea);
            size = 0;
        } else {
            size = list2.size();
        }
        int i11 = size;
        setPersonDetectAreaRequest.setDetectAreaList(list2);
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(td0.c.i(this.f15967b, deviceContext)).withRequest(setPersonDetectAreaRequest).build(), new d(list2, i11, num, deviceContext));
        } catch (UnknownDeviceException e11) {
            r.b(f15966c, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.a
    public void d(DeviceContext deviceContext, Integer num) {
        GetMotionDetectAreaRequest getMotionDetectAreaRequest = new GetMotionDetectAreaRequest();
        IOTContext iOTContextI = td0.c.i(this.f15967b, deviceContext);
        if (num != null) {
            getMotionDetectAreaRequest.setViewPointIndex(num);
        }
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(iOTContextI).withRequest(getMotionDetectAreaRequest).build(), new a());
        } catch (UnknownDeviceException e11) {
            r.b(f15966c, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.a
    public void h5(DeviceContext deviceContext, List<DetectArea> list, Integer num) {
        int size;
        if (C8()) {
            B8().H0(true);
        }
        SetMotionDetectAreaRequest setMotionDetectAreaRequest = new SetMotionDetectAreaRequest();
        if (num != null) {
            setMotionDetectAreaRequest.setViewPointIndex(num);
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        List<DetectArea> list2 = list;
        if (list2.isEmpty()) {
            DetectArea detectArea = new DetectArea();
            detectArea.setXCoordinates(xe.c.f92732a);
            detectArea.setYCoordinates(xe.c.f92733b);
            list2.add(detectArea);
            size = 0;
        } else {
            size = list2.size();
        }
        int i11 = size;
        setMotionDetectAreaRequest.setDetectAreaList(list2);
        try {
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(td0.c.i(this.f15967b, deviceContext)).withRequest(setMotionDetectAreaRequest).build(), new C0285c(list2, i11, num, deviceContext));
        } catch (UnknownDeviceException e11) {
            r.b(f15966c, Log.getStackTraceString(e11));
        }
    }
}
