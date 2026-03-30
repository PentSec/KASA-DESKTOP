package com.tplink.hellotp.features.setup;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.r;
import u7.p;

/* JADX INFO: compiled from: AutoConnectErrorPrompter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20588a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f20589b = a.class.getSimpleName() + "_TAG_UNABLE_TO_AUTO_CONNECT_DIALOG";

    /* JADX INFO: renamed from: com.tplink.hellotp.features.setup.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoConnectErrorPrompter.java */
    class DialogInterfaceOnClickListenerC0338a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AppCompatActivity f20590a;

        DialogInterfaceOnClickListenerC0338a(AppCompatActivity appCompatActivity) {
            this.f20590a = appCompatActivity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            try {
                this.f20590a.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
            } catch (ActivityNotFoundException e11) {
                r.b(a.f20588a, r.d(e11));
            }
            dialogInterface.dismiss();
        }
    }

    public static void b(AppCompatActivity appCompatActivity) {
        c(appCompatActivity);
    }

    private static void c(AppCompatActivity appCompatActivity) {
        AlertStyleDialogFragment alertStyleDialogFragment = (AlertStyleDialogFragment) appCompatActivity.getSupportFragmentManager().findFragmentByTag(f20589b);
        if (alertStyleDialogFragment != null) {
            try {
                alertStyleDialogFragment.dismiss();
            } catch (IllegalStateException e11) {
                r.g(f20588a, Log.getStackTraceString(e11));
            }
        }
    }

    public static void d(AppCompatActivity appCompatActivity, AddDeviceViewType addDeviceViewType) {
        f(appCompatActivity, addDeviceViewType.getDisplayString(appCompatActivity));
    }

    @Deprecated
    public static void e(AppCompatActivity appCompatActivity, DeviceType deviceType) {
        f(appCompatActivity, deviceType.getDisplayString(appCompatActivity));
    }

    private static void f(AppCompatActivity appCompatActivity, String str) {
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        String str2 = f20589b;
        if (((AlertStyleDialogFragment) supportFragmentManager.findFragmentByTag(str2)) == null) {
            Bundle bundleA = new AlertStyleDialogFragment.e().b(Boolean.FALSE).d(appCompatActivity.getString(p.wifi_setup_need_user_help_title)).c(appCompatActivity.getString(p.wifi_setup_need_user_help_text, str)).a();
            AlertDialog.Builder builder = new AlertDialog.Builder(appCompatActivity);
            builder.setPositiveButton(p.button_open_settings_uppercase, new DialogInterfaceOnClickListenerC0338a(appCompatActivity));
            AlertStyleDialogFragment alertStyleDialogFragmentZc = AlertStyleDialogFragment.Zc(bundleA, builder);
            if (appCompatActivity.getSupportFragmentManager() == null || appCompatActivity.isFinishing()) {
                return;
            }
            alertStyleDialogFragmentZc.sd(appCompatActivity, str2);
            appCompatActivity.getSupportFragmentManager().executePendingTransactions();
        }
    }
}
