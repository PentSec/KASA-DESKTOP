package com.tplink.iot.view.tapocare;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import gy.a;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/tapocare/trialdialog")
public class TrialDialogActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Fragment f57799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f57800b;

    public static void fh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) TrialDialogActivity.class);
        intent.putExtra("url", str);
        activity.startActivityForResult(intent, 1346);
        activity.overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.translate_between_interface_bottom_out);
    }

    public static void gh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) TrialDialogActivity.class);
        intent.putExtra("url", str);
        activity.startActivityForResult(intent, 1345);
        activity.overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.translate_between_interface_bottom_out);
    }

    public static void hh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) TrialDialogActivity.class);
        intent.putExtra("url", str);
        activity.startActivityForResult(intent, 1347);
        activity.overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.translate_between_interface_bottom_out);
    }

    private void ih() {
        setContentView(R.layout.activity_billing_fragment);
        findViewById(R.id.fl_billing_container).setBackgroundColor(getResources().getColor(R.color.color_black_40));
    }

    private void jh() {
        kh(this);
        String stringExtra = getIntent().getStringExtra("url");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f57800b = stringExtra;
    }

    private void kh(Activity activity) {
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        View decorView = activity.getWindow().getDecorView();
        if (decorView != null) {
            decorView.setSystemUiVisibility(1280);
        }
        if (activity.getResources() != null) {
            activity.getWindow().setStatusBarColor(activity.getResources().getColor(R.color.transparent));
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.translate_between_interface_fade_in, R.anim.translate_between_interface_bottom_out);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        LifecycleOwner lifecycleOwner = this.f57799a;
        if ((lifecycleOwner instanceof a) && ((a) lifecycleOwner).onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        jh();
        eh();
        ih();
        setResult(-1);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    private void eh() {
    }
}
