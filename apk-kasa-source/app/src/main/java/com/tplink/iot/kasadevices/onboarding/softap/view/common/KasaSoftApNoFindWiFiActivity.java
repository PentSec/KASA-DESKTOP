package com.tplink.iot.kasadevices.onboarding.softap.view.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;

/* JADX INFO: loaded from: classes4.dex */
public class KasaSoftApNoFindWiFiActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBundle f44438a;

    class a implements w0.i {
        a() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            KasaSoftApNoFindWiFiActivity.this.gh();
        }
    }

    private void fh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44438a = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gh() {
        Intent intent = new Intent(this, (Class<?>) KasaSoftApWiFiNamePasswordInputActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", this.f44438a);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public static void hh(Context context, QuickSetupInfoBundle quickSetupInfoBundle) {
        Intent intent = new Intent(context, (Class<?>) KasaSoftApNoFindWiFiActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void initView() {
        ((ImageView) findViewById(R.id.image_nav_back)).setOnClickListener(this);
        w0.h(this, (TextView) findViewById(R.id.tv_other), R.string.quicksetup_ap_can_not_find_wifi_name, getString(R.string.quicksetup_ap_other), new a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.image_nav_back) {
            return;
        }
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_kasa_softap_no_find_wifi);
        fh();
        initView();
    }
}
