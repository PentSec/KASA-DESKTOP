package com.tplink.iot.view.ifttt;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.LayoutIftttLinkBinding;
import com.tplink.iot.viewmodel.ifttt.IftttViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import q10.a;

/* JADX INFO: loaded from: classes5.dex */
public class IftttSetUpActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LayoutIftttLinkBinding f50943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IftttViewModel f50944b;

    private void fh() {
        try {
            getPackageManager().getPackageInfo("com.ifttt.ifttt", 0);
            Intent intent = a.A() ? new Intent("android.intent.action.VIEW", Uri.parse("https://ifttt.com/services/tplink_tapo")) : new Intent("android.intent.action.VIEW", Uri.parse("https://ifttt.com/services/tplink_tapo_uat_test_staging "));
            intent.addFlags(268435456);
            intent.setPackage("com.ifttt.ifttt");
            startActivity(intent);
        } catch (PackageManager.NameNotFoundException unused) {
            startActivity(a.A() ? new Intent("android.intent.action.VIEW", Uri.parse("https://ifttt.com/tplink_tapo")) : new Intent("android.intent.action.VIEW", Uri.parse("https://ifttt.com/tplink_tapo_uat_test_staging")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gh(View view) {
        fh();
    }

    private void initView() {
        for (int i11 = 1; i11 < 5; i11++) {
            View viewInflate = View.inflate(this, R.layout.fragment_camera_v2_ifttt_guide_item_layout, null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.install_guide_page_no);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_content);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_content);
            textView.setText("" + i11);
            textView2.setText(this.f50944b.p(i11));
            imageView.setImageResource(this.f50944b.o(i11));
            this.f50943a.f37289a.addView(viewInflate);
        }
        this.f50943a.f37291c.setOnClickListener(new View.OnClickListener() { // from class: qv.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f87303a.gh(view);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        LayoutIftttLinkBinding layoutIftttLinkBindingD = LayoutIftttLinkBinding.d(getLayoutInflater());
        this.f50943a = layoutIftttLinkBindingD;
        setContentView(layoutIftttLinkBindingD.getRoot());
        this.f50944b = (IftttViewModel) ViewModelProviders.of(this).get(IftttViewModel.class);
        initView();
    }
}
