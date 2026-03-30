package com.tplink.iot.Utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.tplink.iot.view.ipcamera.setting.i3;

/* JADX INFO: compiled from: StringUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class y0 {
    public static String a(@NonNull Context context, @StringRes int i11) {
        i3.e(context);
        String string = context.getString(i11);
        i3.d(context);
        return string;
    }

    public static String b(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt != '-') {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString().toUpperCase();
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!str.contains("@")) {
            return str;
        }
        String[] strArrSplit = str.split("@");
        return strArrSplit.length > 0 ? strArrSplit[0] : str;
    }

    public static boolean d(String str) {
        return (TextUtils.isEmpty(str) || str.matches("^[a-zA-Z0-9@.!#$%&'*+/=?^_`{|}~\\-]+$")) ? false : true;
    }

    public static boolean e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str == null || !str.matches("^[\\x21-\\x7E]+$");
    }

    public static boolean f(String str) {
        return str != null && str.matches("[\\x21-\\x7E]{8,32}") && str.matches("^(?![A-Z]*$)(?![a-z]*$)(?![0-9]*$)(?![^a-zA-Z0-9]*$)\\S+$");
    }

    @NonNull
    public static String g(@Nullable String str) {
        return TextUtils.isEmpty(str) ? "" : String.format("\"%s\"", str);
    }
}
