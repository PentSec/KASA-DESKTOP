package com.tplink.iot.view.quicksetup.base;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: WiFiOpenDialogManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPMaterialDialogV2 f55588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPMaterialDialogV2 f55589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WeakReference<Activity> f55590c;

    /* JADX INFO: compiled from: WiFiOpenDialogManager.java */
    class a implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f55591a;

        a(Activity activity) {
            this.f55591a = activity;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            wc0.i.k().n(this.f55591a);
            if (k.this.f55589b != null) {
                k.this.f55589b.dismiss();
            }
        }
    }

    public k(Activity activity) {
        this.f55590c = new WeakReference<>(activity);
    }

    private Activity c() {
        WeakReference<Activity> weakReference = this.f55590c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void b() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f55588a;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f55588a = null;
        }
        TPMaterialDialogV2 tPMaterialDialogV22 = this.f55589b;
        if (tPMaterialDialogV22 != null) {
            tPMaterialDialogV22.dismiss();
            this.f55589b = null;
        }
    }

    public void d(String str) {
        Activity activityC = c();
        if (activityC == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(activityC).inflate(R.layout.layout_wifi_connect_lost, (ViewGroup) null, false);
        ((TextView) viewInflate.findViewById(R.id.tv_ssid)).setText(activityC.getString(R.string.quicksetup_plug_connect_ap_wifi, str));
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(activityC);
        builder.setView(viewInflate);
        builder.c(false);
        builder.setCancelable(false);
        builder.o(R.string.action_settings, R.color.common_iot_main_blue, new a(activityC));
        builder.l(R.string.common_cancel, R.color.common_iot_light_black, null);
        builder.g(8, 8);
        TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
        this.f55589b = tPMaterialDialogV2Create;
        tPMaterialDialogV2Create.show();
    }
}
