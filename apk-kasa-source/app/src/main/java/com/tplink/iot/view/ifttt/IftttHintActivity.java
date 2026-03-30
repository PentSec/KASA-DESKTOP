package com.tplink.iot.view.ifttt;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.iot.databinding.LayoutIftttHintBinding;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class IftttHintActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LayoutIftttHintBinding f50941a;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IftttHintActivity.this.gotoActivity(IftttSetUpActivity.class);
        }
    }

    private void initView() {
        this.f50941a.f37283d.setOnClickListener(new a());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        LayoutIftttHintBinding layoutIftttHintBindingD = LayoutIftttHintBinding.d(getLayoutInflater());
        this.f50941a = layoutIftttHintBindingD;
        setContentView(layoutIftttHintBindingD.getRoot());
        initView();
    }
}
