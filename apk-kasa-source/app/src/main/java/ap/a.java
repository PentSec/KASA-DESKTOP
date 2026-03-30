package ap;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.tplink.iot.Utils.NotificationUtils;
import com.tplink.iot.kasalogin.KasaLoginActivity;
import com.tplink.iot.view.login.LoginActivity;
import com.tplink.iot.view.smart.actionsetup.conditionterminal.f;
import com.tplink.iot.view.smart.actionsetup.conditionterminal.management.GeofenceTriggerManager;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.login.CloudRegionCode;
import java.util.Locale;
import kt.c;
import r10.d;

/* JADX INFO: compiled from: LoginUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static String a(Context context) {
        String country;
        if (context == null) {
            return "";
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null) {
            country = telephonyManager.getSimCountryIso();
            if (TextUtils.isEmpty(country)) {
                country = telephonyManager.getNetworkCountryIso();
            }
        } else {
            country = null;
        }
        if (TextUtils.isEmpty(country)) {
            country = context.getResources().getConfiguration().locale.getCountry();
        }
        if (TextUtils.isEmpty(country) || TextUtils.isEmpty(c(context, country))) {
            return null;
        }
        return country;
    }

    public static String b(Context context) {
        String strA = a(context);
        return strA == null ? "" : strA;
    }

    public static String c(Context context, String str) {
        try {
            int iFromSymbol = CloudRegionCode.fromSymbol(str);
            return -1 != iFromSymbol ? context.getString(iFromSymbol) : "";
        } catch (Exception unused) {
            qb0.a.f("LoginUtils", "getRegionStr error");
            return "";
        }
    }

    private static void d(Activity activity, boolean z11) {
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        Intent intent = m.i() ? new Intent(activity, (Class<?>) KasaLoginActivity.class) : new Intent(activity, (Class<?>) LoginActivity.class);
        String strB = z70.a.b();
        if (!TextUtils.isEmpty(strB) && d.H0().F()) {
            intent.putExtra("SignUpEmail", strB);
        }
        if (z11) {
            intent.putExtra("SignUpE_pwd_error", true);
        }
        activity.startActivity(intent);
    }

    public static boolean e(Context context) {
        return Locale.US.getLanguage().equalsIgnoreCase(context.getResources().getConfiguration().locale.getLanguage());
    }

    public static boolean f(String str) {
        if (str == null) {
            return false;
        }
        return CloudRegionCode.isSymbolEuRegion(str);
    }

    public static void g(Activity activity, boolean z11) {
        NotificationUtils.z(activity);
        c.d();
        vo.a.a(AppContext.f64084c);
        f.n(activity);
        GeofenceTriggerManager.INSTANCE.a(activity).A();
        d(activity, z11);
    }
}
