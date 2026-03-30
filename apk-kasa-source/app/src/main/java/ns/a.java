package ns;

import android.app.Activity;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.iot.kasadevices.onboarding.softap.view.kasahub.KasaHubSoftApStartGuideActivity;
import com.tplink.iot.kasadevices.onboarding.subg.view.KasaSubGOnBoardingActivity;
import com.tplink.iot.view.quicksetup.base.d;
import com.tplink.iot.view.quicksetup.common.FurtherSelectDeviceModelActivity;

/* JADX INFO: compiled from: KasaOnboardingNavigationUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static void a(@Nullable Activity activity, @Nullable String str) {
        if (activity == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (b(str)) {
            KasaHubSoftApStartGuideActivity.Sh(activity, str);
            return;
        }
        if (e(str)) {
            KasaSubGOnBoardingActivity.Fh(activity, str);
            return;
        }
        if (c(str) || d(str)) {
            if (d.x(str)) {
                FurtherSelectDeviceModelActivity.jh(activity, str);
            } else {
                d.r(activity, str);
            }
        }
    }

    private static boolean b(@NonNull String str) {
        return d.k().contains(str);
    }

    private static boolean c(@NonNull String str) {
        return d.l().contains(str);
    }

    private static boolean d(@NonNull String str) {
        return d.m().contains(str);
    }

    private static boolean e(@NonNull String str) {
        return d.n().contains(str);
    }
}
