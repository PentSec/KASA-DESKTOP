package com.tplink.iot.view.ipcamera.setting;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class DetectionRectHelpActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f53335a;

    private void eh() {
        finish();
        overridePendingTransition(0, R.anim.translate_between_interface_bottom_out);
    }

    public static void fh(Activity activity, String str, int i11) {
        Intent intent = new Intent(activity, (Class<?>) DetectionRectHelpActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        activity.startActivity(intent);
        activity.overridePendingTransition(R.anim.translate_between_interface_bottom_in, 0);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        eh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.detection_rect_help_close) {
            return;
        }
        eh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_detection_rect_help);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        getWindow().setGravity(80);
        attributes.width = -1;
        attributes.height = -1;
        attributes.y = 0;
        getWindow().setAttributes(attributes);
        ImageView imageView = (ImageView) findViewById(R.id.detection_rect_help_close);
        this.f53335a = imageView;
        imageView.setOnClickListener(this);
    }
}
