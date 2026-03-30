package com.tplink.hellotp.features.feedback;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Log;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.iot.userfeedback.impl.SendUserFeedbackRequest;
import com.tplinkra.iot.userfeedback.model.UserFeedback;
import com.tplinkra.iotclient.ClientFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import vm.f;

/* JADX INFO: compiled from: AppFeedbackPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements com.tplink.hellotp.features.feedback.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f17739i = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PackageManager f17740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PackageInfo f17741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f17742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ConnectivityManager f17743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private UserContext f17744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private m8.c f17745g;

    /* JADX INFO: compiled from: AppFeedbackPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().t6(false);
                c.this.B8().g3();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f17739i, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().t6(false);
                c.this.B8().g3();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f17739i, "Could not send feedback");
            if (c.this.C8()) {
                c.this.B8().t6(false);
                c.this.B8().g3();
            }
        }
    }

    public c(UserContext userContext, PackageManager packageManager, PackageInfo packageInfo, m8.c cVar, ConnectivityManager connectivityManager, f fVar) {
        this.f17744f = userContext;
        this.f17740b = packageManager;
        this.f17741c = packageInfo;
        this.f17745g = cVar;
        this.f17742d = fVar;
        this.f17743e = connectivityManager;
    }

    private void D8(String str) {
        UserFeedback userFeedbackA = new d().d(str).b(F8(), G8()).h(J8()).f(I8()).a();
        IOTContext iOTContextB = ContextFactory.b(L8(this.f17744f) ? this.f17744f : null, null);
        SendUserFeedbackRequest sendUserFeedbackRequest = new SendUserFeedbackRequest();
        sendUserFeedbackRequest.setFeedback(userFeedbackA);
        ClientFactory.getUserFeedbackClient().invoke(new IOTRequest(iOTContextB, sendUserFeedbackRequest), new a());
    }

    private String F8() {
        CharSequence applicationLabel = this.f17740b.getApplicationLabel(this.f17741c.applicationInfo);
        return TextUtils.isEmpty(applicationLabel) ? "" : applicationLabel.toString();
    }

    private String G8() {
        return this.f17741c.versionName;
    }

    private DeviceContextImpl H8(Device device) {
        Exception e11;
        DeviceContextImpl deviceContextImpl;
        DeviceContext deviceContextF;
        try {
            deviceContextF = this.f17745g.f(device);
        } catch (Exception e12) {
            e11 = e12;
            deviceContextImpl = null;
        }
        if (deviceContextF == null) {
            return null;
        }
        deviceContextImpl = (DeviceContextImpl) deviceContextF;
        try {
            deviceContextImpl.setPassword("");
        } catch (Exception e13) {
            e11 = e13;
            r.b(f17739i, Log.getStackTraceString(e11));
        }
        return deviceContextImpl;
        r.b(f17739i, Log.getStackTraceString(e11));
        return deviceContextImpl;
    }

    private List<DeviceContextImpl> I8() {
        List<Device> listC = this.f17745g.c();
        ArrayList arrayList = new ArrayList();
        Iterator<Device> it = listC.iterator();
        while (it.hasNext()) {
            DeviceContextImpl deviceContextImplH8 = H8(it.next());
            if (deviceContextImplH8 != null) {
                deviceContextImplH8.setDeviceData("");
                arrayList.add(deviceContextImplH8.getLightweightDeviceContext());
            }
        }
        return arrayList;
    }

    private String J8() {
        Location locationG = this.f17742d.g();
        return locationG != null ? locationG.getTimezoneId() : "";
    }

    private boolean K8() {
        NetworkInfo activeNetworkInfo = this.f17743e.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    private boolean L8(UserContext userContext) {
        return (TextUtils.isEmpty(userContext.getEmail()) || TextUtils.isEmpty(userContext.getAccountToken())) ? false : true;
    }

    @Override // com.tplink.hellotp.features.feedback.a
    public void l2(String str) {
        if (K8()) {
            if (C8()) {
                B8().t6(true);
            }
            D8(str);
        } else if (C8()) {
            B8().j4();
        }
    }
}
