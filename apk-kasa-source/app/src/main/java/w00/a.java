package w00;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.iot.devices.common.APInfo;
import r10.d;
import rz.b;
import rz.i;

/* JADX INFO: compiled from: CommonUIActivityUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static Fragment a(Activity activity, APInfo aPInfo, String str, String str2, String str3) {
        if (activity == null) {
            return null;
        }
        uz.a aVar = new uz.a(activity, "/ob/connecting_ap");
        aVar.d("EXTRA_KEY_AP_INFO", aPInfo);
        aVar.e("EXTRA_KEY_ADD_DEVICE_TYPE", str);
        aVar.e("EXTRA_KEY_DEVICE_TYPE", str2);
        aVar.e("EXTRA_KEY_DEVICE_MODEL", str3);
        return (Fragment) aVar.k();
    }

    public static String b(BaseALIoTDevice baseALIoTDevice) {
        return (EnumDeviceType.TAPO_REMODEL_KASA_PLUG == EnumDeviceType.fromType(baseALIoTDevice.getDeviceType()) || EnumDeviceType.TAPO_REMODEL_KASA_SWITCH == EnumDeviceType.fromType(baseALIoTDevice.getDeviceType())) ? "/home/DeviceOfflineTroubleshootingRealKasaStyleActivity" : "/home/DeviceOfflineTroubleshootingKasaStyleActivity";
    }

    public static void c(Context context, String str) {
        uz.a aVar;
        if (context == null) {
            return;
        }
        boolean z11 = k.a() != 0;
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (!z11 || baseALIoTDeviceW0 == null) {
            aVar = new uz.a(context, "/welcome/startup");
            aVar.i(268435456);
            aVar.e("troubleshooting_device_id_md5", str);
        } else {
            aVar = new uz.a(context, b(baseALIoTDeviceW0));
            aVar.e("troubleshooting_device_id_md5", str);
            aVar.e("device_hw_ver", baseALIoTDeviceW0.getDeviceHwVer());
            aVar.e("device_model", baseALIoTDeviceW0.getDeviceModel());
            aVar.e("device_type", baseALIoTDeviceW0.getDeviceType());
        }
        aVar.j();
    }

    public static void d(Context context) {
        uz.a aVar = new uz.a(context, "/account/deletion");
        aVar.e("toolbar_title", context.getString(i.delete_account));
        aVar.e("url", q10.a.f());
        aVar.j();
    }

    public static void e(Context context, String str) {
        if (context == null) {
            return;
        }
        uz.a aVar = new uz.a(context, "/ob/furtherselectmodel");
        aVar.a(67108864);
        aVar.e("EXTRA_SELECT_DEVICE_MODEL", str);
        aVar.j();
    }

    public static void f(Activity activity, String str) {
        if (activity == null) {
            return;
        }
        uz.a aVar = new uz.a(activity, "/group/report");
        aVar.e("GROUP_ID", str);
        aVar.j();
    }

    public static void g(Context context) {
        if (context == null) {
            return;
        }
        uz.a aVar = new uz.a(context, "/kasalogin/welcome");
        aVar.a(67108864);
        aVar.j();
    }

    public static void h(Context context) {
        if (context == null) {
            return;
        }
        uz.a aVar = m.i() ? new uz.a(context, "/kasalogin/welcome") : new uz.a(context, "/account/login");
        String strB = z70.a.b();
        if (!TextUtils.isEmpty(strB) && d.H0().F()) {
            aVar.e("SignUpEmail", strB);
        }
        aVar.j();
    }

    public static void i(Activity activity) {
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        j(activity);
    }

    public static void j(Context context) {
        if (context == null) {
            return;
        }
        uz.a aVar = new uz.a(context, "/main/main");
        aVar.a(67108864);
        aVar.b(b.translate_between_interface_bottom_in, b.translate_between_interface_bottom_out);
        aVar.j();
    }

    public static void k(Context context, Bundle bundle) {
        if (context == null) {
            return;
        }
        uz.a aVar = new uz.a(context, "/main/main");
        aVar.a(67108864);
        if (bundle != null) {
            aVar.g(bundle);
        }
        aVar.j();
    }

    public static void l(Context context, Bundle bundle) {
        if (context == null) {
            return;
        }
        uz.a aVar = new uz.a(context, "/welcome/startup");
        aVar.i(268435456);
        aVar.a(67108864);
        if (bundle != null) {
            aVar.g(bundle);
        }
        aVar.j();
    }
}
