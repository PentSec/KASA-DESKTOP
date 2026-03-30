package ix;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.view.quicksetup.base.EnumBulbCountry;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.base.wifi.d;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.view.quicksetup.common.SetupSuccessActivity;
import com.tplink.iot.view.quicksetup.discovery.DiscoveryDeviceListActivity;
import com.tplink.iot.viewmodel.quicksetup.QuickDiscoveryViewModel;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.QuickSetupDeviceInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import g80.y;
import uo.s;

/* JADX INFO: compiled from: BulbQuickSetupUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: ix.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BulbQuickSetupUtils.java */
    class C0551a implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FragmentActivity f79627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f79628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f79629c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f79630d;

        C0551a(FragmentActivity fragmentActivity, String str, String str2, String str3) {
            this.f79627a = fragmentActivity;
            this.f79628b = str;
            this.f79629c = str2;
            this.f79630d = str3;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            y.a(this.f79627a);
            s.i(this.f79628b, this.f79629c, this.f79630d);
        }
    }

    public static String a(Context context) {
        return EnumBulbCountry.fromString(context.getResources().getConfiguration().locale.getCountry()).getName();
    }

    public static void b(Activity activity, Class cls, QuickSetupInfoBundle quickSetupInfoBundle, QuickSetupDeviceInfoBean quickSetupDeviceInfoBean) {
        if (activity == null || cls == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) cls);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        if (quickSetupDeviceInfoBean != null) {
            bundle.putSerializable("device_info", quickSetupDeviceInfoBean);
        }
        intent.putExtras(bundle);
        activity.startActivity(intent);
    }

    public static void c(Activity activity, QuickSetupInfoBundle quickSetupInfoBundle) {
        CommonQuickSetupBean commonQuickSetupBean = new CommonQuickSetupBean(quickSetupInfoBundle.getDeviceIdMD5(), quickSetupInfoBundle.getComponentResult(), quickSetupInfoBundle.isSelectFollowInherit());
        commonQuickSetupBean.setFromQuickDiscovery(quickSetupInfoBundle.isFromQuickDiscovery());
        SetupSuccessActivity.oh(activity, commonQuickSetupBean, null, quickSetupInfoBundle.getOnboardingStartTime());
    }

    public static void d(@NonNull BaseActivity baseActivity, boolean z11) {
        if (!(z11 && ((QuickDiscoveryViewModel) new ViewModelProvider(baseActivity).get(QuickDiscoveryViewModel.class)).p() && !m.i())) {
            baseActivity.gotoMainActivity();
            baseActivity.finish();
        } else {
            Intent intent = new Intent(baseActivity, (Class<?>) DiscoveryDeviceListActivity.class);
            intent.setFlags(67108864);
            baseActivity.startActivity(intent);
        }
    }

    public static boolean e(QuickSetupInfoBundle quickSetupInfoBundle) {
        return quickSetupInfoBundle != null && j.z(quickSetupInfoBundle.getComponentResult()) > 0;
    }

    public static boolean f(Activity activity, QuickSetupInfoBundle quickSetupInfoBundle) {
        if (!d.a(activity) || quickSetupInfoBundle == null || TextUtils.isEmpty(quickSetupInfoBundle.getBulbSSID())) {
            return true;
        }
        return j.T(quickSetupInfoBundle.getBulbSSID());
    }

    public static void g(boolean z11, WirelessInfoParams wirelessInfoParams) {
        if (z11) {
            g80.m.e(wirelessInfoParams);
        } else {
            g80.m.d(wirelessInfoParams);
        }
    }

    public static void h(FragmentActivity fragmentActivity, String str, String str2, String str3) {
        j.q0(fragmentActivity, new C0551a(fragmentActivity, str, str2, str3));
    }
}
