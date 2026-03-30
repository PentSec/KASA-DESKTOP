package gs;

import android.app.Activity;
import com.tplink.iot.kasadevices.onboarding.common.KasaOnboardingQsSuccessActivity;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;

/* JADX INFO: compiled from: KasaSoftApQuickSetupUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static void a(Activity activity, QuickSetupInfoBundle quickSetupInfoBundle) {
        CommonQuickSetupBean commonQuickSetupBean = new CommonQuickSetupBean(quickSetupInfoBundle.getDeviceIdMD5(), quickSetupInfoBundle.getComponentResult(), quickSetupInfoBundle.isSelectFollowInherit());
        commonQuickSetupBean.setFromQuickDiscovery(quickSetupInfoBundle.isFromQuickDiscovery());
        KasaOnboardingQsSuccessActivity.oh(activity, commonQuickSetupBean, null, quickSetupInfoBundle.getOnboardingStartTime());
    }
}
