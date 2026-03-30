package com.tplink.iot.view.pse;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tplink.iot.view.quicksetup.ble.BleAddPlugActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;

/* JADX INFO: loaded from: classes5.dex */
public class PSEOnBoardingTipsActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f55527a;

    class a implements TPMaterialDialogV2.d {
        a() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            PSEOnBoardingTipsActivity.this.finish();
        }
    }

    private void eh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f55527a = extras.getString("device_model");
    }

    private void fh() {
        BleAddPlugActivity.sh(this, this.f55527a);
        finish();
    }

    public static void gh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) PSEOnBoardingTipsActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device_model", str);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void hh() {
        new TPMaterialDialogV2.Builder(this).j(getString(R.string.pse_disagree_warn_dialog_content)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.privacy_disagree, R.color.common_iot_main_blue, new a()).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void initView() {
        findViewById(R.id.iv_close).setOnClickListener(this);
        findViewById(R.id.btn_agree).setOnClickListener(this);
        findViewById(R.id.btn_disagree).setOnClickListener(this);
        ((TextView) findViewById(R.id.tv_content)).setText(getString(R.string.pse_remote_control_content_p1) + "\n" + getString(R.string.pse_remote_control_content_p2) + "\n" + getString(R.string.pse_remote_control_content_p3) + "\n" + getString(R.string.pse_remote_control_content_p4) + "\n" + getString(R.string.pse_remote_control_content_p5) + "\n" + getString(R.string.pse_remote_control_content_p6) + "\n" + getString(R.string.pse_remote_control_content_p7) + "\n" + getString(R.string.pse_remote_control_content_p8));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_agree) {
            fh();
        } else if (id2 == R.id.btn_disagree) {
            hh();
        } else {
            if (id2 != R.id.iv_close) {
                return;
            }
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_pse_onboarding_tips);
        eh();
        initView();
    }
}
