package com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.smartplug.impl.AddWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.AddWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.DeleteWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.DeleteWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.EditWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.EditWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetDefaultManualActionRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetDefaultManualActionResponse;
import com.tplinkra.iot.devices.smartplug.impl.model.ManualAction;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import u7.p;

/* JADX INFO: compiled from: CreateEditSmartModePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.b> implements com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f13638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f13639c;

    /* JADX INFO: compiled from: CreateEditSmartModePresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            GetDefaultManualActionResponse getDefaultManualActionResponse;
            if (td0.c.c(iOTResponse, GetDefaultManualActionResponse.class) && (getDefaultManualActionResponse = (GetDefaultManualActionResponse) iOTResponse.getData()) != null && c.this.C8()) {
                ManualAction manualAction = getDefaultManualActionResponse.getManualAction();
                SmartModeDataManager.INSTANCE.setDefaultManualAction(manualAction);
                c.this.B8().Ha(manualAction);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            Log.e("CreateEditSmartModePresenter", "onException: " + iOTResponse.getException().getMessage());
            if (c.this.B8() != null) {
                c.this.B8().i();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            Log.e("CreateEditSmartModePresenter", "onFailed: " + iOTResponse.getMsg());
            if (c.this.B8() != null) {
                c.this.B8().i();
            }
        }
    }

    /* JADX INFO: compiled from: CreateEditSmartModePresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, DeleteWeekdayRoutineResponse.class) && c.this.C8()) {
                c.this.B8().Q0(true);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            Log.e("CreateEditSmartModePresenter", "onException: " + iOTResponse.getException().getMessage());
            if (c.this.B8() != null) {
                c.this.B8().a1();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            Log.e("CreateEditSmartModePresenter", "onFailed: " + iOTResponse.getMsg());
            if (c.this.B8() != null) {
                c.this.B8().a1();
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CreateEditSmartModePresenter.java */
    class C0254c extends AndroidResponseHandler {
        C0254c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            EditWeekdayRoutineResponse editWeekdayRoutineResponse;
            if (td0.c.c(iOTResponse, EditWeekdayRoutineResponse.class) && (editWeekdayRoutineResponse = (EditWeekdayRoutineResponse) iOTResponse.getData()) != null && c.this.C8()) {
                if (editWeekdayRoutineResponse.getConflictId() != null) {
                    c.this.B8().Ca();
                } else {
                    c.this.B8().s3(true);
                }
                c.this.B8().f1(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            Log.e("CreateEditSmartModePresenter", "onException: " + iOTResponse.getException().getMessage());
            if (c.this.B8() != null) {
                c.this.B8().i();
                c.this.B8().f1(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            Log.e("CreateEditSmartModePresenter", "onFailed: " + iOTResponse.getMsg());
            if (c.this.B8() != null) {
                if (iOTResponse.getErrorCode() == null || iOTResponse.getErrorCode().intValue() != -10) {
                    c.this.B8().i();
                } else {
                    c.this.B8().a(c.this.f13639c.getString(p.smart_mode_in_conflict_remind_title));
                }
                c.this.B8().f1(false);
            }
        }
    }

    /* JADX INFO: compiled from: CreateEditSmartModePresenter.java */
    class d extends AndroidResponseHandler {
        d() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            AddWeekdayRoutineResponse addWeekdayRoutineResponse;
            if (td0.c.c(iOTResponse, AddWeekdayRoutineResponse.class) && (addWeekdayRoutineResponse = (AddWeekdayRoutineResponse) iOTResponse.getData()) != null && c.this.C8()) {
                if (addWeekdayRoutineResponse.getConflictId() != null) {
                    c.this.B8().Ca();
                } else {
                    c.this.B8().s3(true);
                }
                c.this.B8().f1(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            Log.e("CreateEditSmartModePresenter", "onException: " + iOTResponse.getException().getMessage());
            if (c.this.B8() != null) {
                c.this.B8().i();
                c.this.B8().f1(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            Log.e("CreateEditSmartModePresenter", "onFailed: " + iOTResponse.getMsg());
            if (c.this.B8() != null) {
                if (iOTResponse.getErrorCode() == null || iOTResponse.getErrorCode().intValue() != -10) {
                    c.this.B8().i();
                } else {
                    c.this.B8().a(c.this.f13639c.getString(p.smart_mode_in_conflict_remind_title));
                }
                c.this.B8().f1(false);
            }
        }
    }

    public c(zd0.a aVar, Context context) {
        this.f13638b = aVar;
        this.f13639c = context;
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.a
    public void B1(DeviceContext deviceContext) {
        SmartMode currentSmartMode = SmartModeDataManager.INSTANCE.getCurrentSmartMode();
        if (B8() != null) {
            if (currentSmartMode != null) {
                B8().w7(currentSmartMode);
            } else {
                B8().i();
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.a
    @SuppressLint({"LongLogTag"})
    public void N1(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.f13638b, deviceContext);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(new GetDefaultManualActionRequest()).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            Log.e("CreateEditSmartModePresenter", Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            Log.e("CreateEditSmartModePresenter", "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new a());
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.a
    @SuppressLint({"LongLogTag"})
    public void a4(DeviceContext deviceContext, SmartMode smartMode) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.f13638b, deviceContext);
        AddWeekdayRoutineRequest addWeekdayRoutineRequest = new AddWeekdayRoutineRequest();
        addWeekdayRoutineRequest.setSmartMode(smartMode);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(addWeekdayRoutineRequest).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            Log.e("CreateEditSmartModePresenter", Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            Log.e("CreateEditSmartModePresenter", "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new d());
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.a
    @SuppressLint({"LongLogTag"})
    public void m(DeviceContext deviceContext, String str) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.f13638b, deviceContext);
        DeleteWeekdayRoutineRequest deleteWeekdayRoutineRequest = new DeleteWeekdayRoutineRequest();
        deleteWeekdayRoutineRequest.setId(str);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(deleteWeekdayRoutineRequest).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            Log.e("CreateEditSmartModePresenter", Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            Log.e("CreateEditSmartModePresenter", "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new b());
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.a
    @SuppressLint({"LongLogTag"})
    public void t5(DeviceContext deviceContext, SmartMode smartMode) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.f13638b, deviceContext);
        EditWeekdayRoutineRequest editWeekdayRoutineRequest = new EditWeekdayRoutineRequest();
        editWeekdayRoutineRequest.setSmartMode(smartMode);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(editWeekdayRoutineRequest).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            Log.e("CreateEditSmartModePresenter", Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            Log.e("CreateEditSmartModePresenter", "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new C0254c());
        }
    }
}
