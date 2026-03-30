package com.tplink.iot.Utils;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.tplink.iot.view.quicksetup.base.EnumCountry;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import java.util.Locale;

/* JADX INFO: compiled from: PSEUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class n0 {
    private static boolean a() {
        return EnumCountry.JP == com.tplink.iot.view.quicksetup.base.f.a();
    }

    public static boolean b() {
        return c() || a();
    }

    public static boolean c() {
        return "ja".equalsIgnoreCase(Locale.getDefault().getLanguage());
    }

    public static boolean d(Throwable th2) {
        return g80.u.a(th2) == -1012;
    }

    public static boolean e(EnumIoTAvatarType enumIoTAvatarType) {
        return enumIoTAvatarType == EnumIoTAvatarType.PLUG || enumIoTAvatarType == EnumIoTAvatarType.TABLE_LAMP || enumIoTAvatarType == EnumIoTAvatarType.CEILING_LAMP || enumIoTAvatarType == EnumIoTAvatarType.WALL_LAMP;
    }

    public static void f() {
        AppContext appContext = AppContext.f64084c;
        if (appContext != null) {
            String string = appContext.getString(R.string.pse_multi_terminal_control_error_tips_v2);
            View viewInflate = (TextUtils.isEmpty(string) || string.length() <= 14) ? LayoutInflater.from(AppContext.f64084c).inflate(R.layout.tp_loading_dialog_fail, (ViewGroup) null) : LayoutInflater.from(AppContext.f64084c).inflate(R.layout.tp_loading_dialog_fail_240, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.message);
            textView.setVisibility(0);
            textView.setText(string);
            Toast toast = new Toast(AppContext.f64084c);
            toast.setGravity(17, 0, 0);
            toast.setView(viewInflate);
            toast.setDuration(1);
            toast.show();
        }
    }
}
