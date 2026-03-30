package com.tplink.hellotp.util;

import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GoogleApiAvailability;

/* JADX INFO: compiled from: PlayStoreUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23017a = "t";

    @NonNull
    private static Uri a(@NonNull String str) {
        return Uri.parse("market://details?id=" + str);
    }

    @NonNull
    private static Uri b(@NonNull String str) {
        return Uri.parse("https://play.google.com/store/apps/details?id=" + str);
    }

    private static PackageInfo c(@NonNull String str, int i11, Context context) {
        try {
            return context.getPackageManager().getPackageInfo(str, i11);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private static boolean d(@NonNull String str, Context context) {
        return c(str, 1, context) != null;
    }

    public static boolean e(Context context) {
        return d("com.android.vending", context);
    }

    public static boolean f(Context context) {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        int iIsGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(context);
        String str = f23017a;
        r.a(str, "Check Play Services resultCode = " + iIsGooglePlayServicesAvailable);
        if (iIsGooglePlayServicesAvailable == 0) {
            return true;
        }
        if (googleApiAvailability.isUserResolvableError(iIsGooglePlayServicesAvailable)) {
            r.e(str, "Play Services can be resolved.");
            return false;
        }
        r.e(str, "This device is not support Play Services.");
        return false;
    }

    public static void g(@NonNull Activity activity, @Nullable String str) {
        if (str == null) {
            str = activity.getPackageName();
        }
        try {
            try {
                activity.startActivity(new Intent("android.intent.action.VIEW", a(str)));
            } catch (ActivityNotFoundException unused) {
                activity.startActivity(new Intent("android.intent.action.VIEW", b(str)));
            }
        } finally {
            activity.overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }
    }
}
