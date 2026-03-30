package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final GmsLogger f8332a = new GmsLogger("CommonUtils", "");

    @KeepForSdk
    public static String a(@NonNull Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException e11) {
            GmsLogger gmsLogger = f8332a;
            String strValueOf = String.valueOf(e11);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 48);
            sb2.append("Exception thrown when trying to get app version ");
            sb2.append(strValueOf);
            gmsLogger.e("CommonUtils", sb2.toString());
            return "";
        }
    }

    @NonNull
    @KeepForSdk
    public static String b(@NonNull Locale locale) {
        if (PlatformVersion.isAtLeastLollipop()) {
            return locale.toLanguageTag();
        }
        StringBuilder sb2 = new StringBuilder(locale.getLanguage());
        if (!TextUtils.isEmpty(locale.getCountry())) {
            sb2.append("-");
            sb2.append(locale.getCountry());
        }
        if (!TextUtils.isEmpty(locale.getVariant())) {
            sb2.append("-");
            sb2.append(locale.getVariant());
        }
        return sb2.toString();
    }
}
