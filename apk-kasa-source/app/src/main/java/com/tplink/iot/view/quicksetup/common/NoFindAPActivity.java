package com.tplink.iot.view.quicksetup.common;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.quicksetup.base.QuickSetupInfoBean;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class NoFindAPActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QuickSetupInfoBean f56184a;

    class a implements w0.i {
        a() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            NoFindAPActivity.this.gh();
        }
    }

    private void fh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56184a = (QuickSetupInfoBean) extras.getSerializable("device_info_bean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gh() {
        com.tplink.iot.view.quicksetup.base.j.H(this, ApNamePasswordInputActivity.class, this.f56184a, null);
        finish();
    }

    private void initView() {
        ((ImageView) findViewById(R.id.img_back)).setOnClickListener(this);
        w0.h(this, (TextView) findViewById(R.id.tv_other), R.string.quicksetup_ap_can_not_find_wifi_name, getString(R.string.quicksetup_ap_other_network), new a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.img_back) {
            return;
        }
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        setContentView(R.layout.activity_no_find_ap);
        fh();
        initView();
    }
}
