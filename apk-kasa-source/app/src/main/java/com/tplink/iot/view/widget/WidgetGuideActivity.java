package com.tplink.iot.view.widget;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.core.m;

/* JADX INFO: loaded from: classes5.dex */
public class WidgetGuideActivity extends BaseActivity {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WidgetGuideActivity.this.finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(m.i() ? R.layout.layout_kasa_widget_guide_activity : R.layout.layout_widget_guide_activity);
        ((ImageView) findViewById(R.id.widget_guide_back_button)).setOnClickListener(new a());
    }
}
