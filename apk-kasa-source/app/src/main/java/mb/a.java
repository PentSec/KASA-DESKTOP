package mb;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.tplink.common.i;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.dialogfragment.InfoDialogFragment;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.SmartDevice;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.RebootRequest;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import td0.c;
import u7.p;

/* JADX INFO: compiled from: CloudBindUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f82684a = "CloudBindUtils";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f82685b = "CloudBindUtils.TAG_FAILED_CONNECT_SERVER_DIALOG";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f82686c = "CloudBindUtils.TAG_ACCOUNT_BOUND_TO_OTHER_ACCOUNT_DIALOG";

    /* JADX INFO: renamed from: mb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CloudBindUtils.java */
    class ViewOnClickListenerC0605a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActionDialogFragment f82687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TPActivity f82688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f82689c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ zd0.a f82690d;

        ViewOnClickListenerC0605a(ActionDialogFragment actionDialogFragment, TPActivity tPActivity, DeviceContext deviceContext, zd0.a aVar) {
            this.f82687a = actionDialogFragment;
            this.f82688b = tPActivity;
            this.f82689c = deviceContext;
            this.f82690d = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f82687a.dismiss();
            a.k(this.f82688b, this.f82689c, this.f82690d);
        }
    }

    /* JADX INFO: compiled from: CloudBindUtils.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.b(a.f82684a, "reboot succeed");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(a.f82684a, "reboot exception");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f82684a, "reboot failed");
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0165  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Boolean c(java.lang.String r4, java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mb.a.c(java.lang.String, java.lang.String):java.lang.Boolean");
    }

    public static boolean d(DeviceContext deviceContext) {
        return c(c.u(deviceContext.getModel()), deviceContext.getHardwareVersion()) != null ? !r0.booleanValue() : "IOT.SMARTBULB".equals(deviceContext.getDeviceType());
    }

    public static void e(int i11, TPActivity tPActivity, DeviceContext deviceContext, zd0.a aVar) {
        if (i11 == -30) {
            l(tPActivity);
        } else {
            if (i11 != -21) {
                return;
            }
            m(tPActivity, deviceContext, aVar);
        }
    }

    public static boolean f(DeviceContext deviceContext, String str) {
        return g(deviceContext, str);
    }

    public static boolean g(DeviceContext deviceContext, String str) {
        if (deviceContext == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(deviceContext.getBoundEmail())) {
            return false;
        }
        return str.equalsIgnoreCase(deviceContext.getBoundEmail()) || str.equalsIgnoreCase(i.g(deviceContext.getBoundEmail()));
    }

    public static boolean h(Integer num) {
        return num != null && (num.intValue() == -30 || num.intValue() == -20580);
    }

    public static boolean i(Integer num) {
        return num != null && (num.intValue() == -21 || num.intValue() == -30);
    }

    public static boolean j(DeviceContext deviceContext, String str) {
        if (deviceContext == null) {
            return false;
        }
        if (TextUtils.isEmpty(deviceContext.getBoundEmail())) {
            return true;
        }
        return deviceContext.getBoundEmail().equalsIgnoreCase(str) || i.g(deviceContext.getBoundEmail()).equalsIgnoreCase(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void k(TPActivity tPActivity, DeviceContext deviceContext, zd0.a aVar) {
        String model = deviceContext.getModel();
        if (DeviceRegistry.SmartPlug.HS200.equals(model) || DeviceRegistry.SmartPlug.KS200M.equals(model) || DeviceRegistry.SmartPlug.KS200.equals(model)) {
            model = DeviceRegistry.SmartPlug.HS100;
        }
        SmartDevice smartDeviceB = zd0.c.i().b();
        if (smartDeviceB != null) {
            smartDeviceB.setLocalOnline(false);
            smartDeviceB.setCloudOnline(false);
        }
        IOTRequest iOTRequest = new IOTRequest(c.i(aVar, deviceContext), new RebootRequest());
        com.tplinkra.iot.devices.SmartDevice smartDeviceN = c.n(deviceContext.getDeviceType(), DiscoveryUtils.a(model, deviceContext.getHardwareVersion()));
        if (smartDeviceN == null) {
            return;
        }
        smartDeviceN.invoke(iOTRequest, new b());
        tPActivity.hh();
    }

    private static void l(TPActivity tPActivity) {
        if (tPActivity == null) {
            return;
        }
        FragmentManager supportFragmentManager = tPActivity.getSupportFragmentManager();
        InfoDialogFragment infoDialogFragment = (InfoDialogFragment) supportFragmentManager.findFragmentByTag(f82686c);
        if (infoDialogFragment == null) {
            infoDialogFragment = new InfoDialogFragment();
        }
        if (infoDialogFragment.isAdded()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", tPActivity.getString(p.alert_remote_control_disabled_title));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", tPActivity.getString(p.remote_disabled_dialog_message));
        infoDialogFragment.setCancelable(false);
        infoDialogFragment.setArguments(bundle);
        infoDialogFragment.show(supportFragmentManager, f82686c);
    }

    private static void m(TPActivity tPActivity, DeviceContext deviceContext, zd0.a aVar) {
        if (tPActivity == null) {
            return;
        }
        FragmentManager supportFragmentManager = tPActivity.getSupportFragmentManager();
        ActionDialogFragment actionDialogFragment = (ActionDialogFragment) supportFragmentManager.findFragmentByTag(f82685b);
        if (actionDialogFragment == null) {
            actionDialogFragment = new ActionDialogFragment();
        }
        if (actionDialogFragment.isAdded()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", tPActivity.getString(p.alert_device_no_internet_title));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", tPActivity.getString(p.alert_device_no_internet_message));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Pc(p.button_retry_uppercase);
        actionDialogFragment.Lc(new ViewOnClickListenerC0605a(actionDialogFragment, tPActivity, deviceContext, aVar));
        actionDialogFragment.show(supportFragmentManager, f82685b);
    }

    public static boolean n(DeviceContext deviceContext) {
        return p(deviceContext) || o(deviceContext);
    }

    public static boolean o(DeviceContext deviceContext) {
        if (td0.b.y(deviceContext)) {
            return true;
        }
        Boolean boolC = c(c.u(deviceContext.getModel()), deviceContext.getHardwareVersion());
        return boolC != null ? boolC.booleanValue() : td0.b.l0(deviceContext);
    }

    public static boolean p(DeviceContext deviceContext) {
        if ("IOT.ROUTER".equals(deviceContext.getDeviceType())) {
            return true;
        }
        return (DeviceRegistry.IOT_CAMERA.equals(deviceContext.getDeviceType()) && !td0.b.l0(deviceContext)) || DeviceRegistry.IOT_HUB.equals(deviceContext.getDeviceType());
    }

    public static boolean q(DeviceContext deviceContext) {
        return n(deviceContext) || d(deviceContext);
    }
}
