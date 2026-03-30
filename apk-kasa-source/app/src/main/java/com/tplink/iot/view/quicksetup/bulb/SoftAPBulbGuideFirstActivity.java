package com.tplink.iot.view.quicksetup.bulb;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.w0;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class SoftAPBulbGuideFirstActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f55897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f55898b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f55900d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f55899c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f55901e = 0;

    class a implements w0.i {
        a() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            SoftAPBulbGuideFirstActivity.this.ih();
        }
    }

    private void fh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55900d = extras.getString("device_model");
    }

    private void gh() {
        ((ImageView) findViewById(R.id.iv_install)).setImageResource(com.tplink.iot.view.quicksetup.base.a.c(this.f55900d));
    }

    public static void hh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SoftAPBulbGuideFirstActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device_model", str);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih() {
        this.f55897a.setVisibility(8);
        this.f55898b.setVisibility(0);
        this.f55899c = true;
    }

    private void jh() {
        this.f55897a.setVisibility(0);
        this.f55898b.setVisibility(8);
        this.f55899c = false;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f55899c) {
            jh();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.img_back) {
            onBackPressed();
        } else {
            if (id2 != R.id.quicksetup_introduce_commmon_next) {
                return;
            }
            SoftAPBulbGuideSecondActivity.Jh(this, this.f55900d, this.f55901e);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_softap_bulb_guide_first);
        fh();
        this.f55897a = findViewById(R.id.layout_bulb_install);
        this.f55898b = findViewById(R.id.layout_bulb_install_help);
        findViewById(R.id.quicksetup_introduce_commmon_next).setOnClickListener(this);
        findViewById(R.id.img_back).setOnClickListener(this);
        w0.o((TextView) findViewById(R.id.tv_bottom_tip), getString(R.string.quicksetup_first_introduce_btn_bottom_content), ContextCompat.getColor(this, R.color.common_iot_purple), new a());
        gh();
        this.f55901e = System.currentTimeMillis();
    }
}
