package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityAntiTheftFunctionBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.AntiTheftViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class AntiTheftFunctionActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f53255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActivityAntiTheftFunctionBinding f53256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AntiTheftViewModel f53257c;

    private void ih() {
        this.f53257c.D().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54339a.jh((Boolean) obj);
            }
        });
        this.f53257c.G().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54352a.kh((Boolean) obj);
            }
        });
        this.f53257c.H().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54410a.lh((Boolean) obj);
            }
        });
    }

    private void initData() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f53255a = intent.getStringExtra("device_id_md5");
        }
        String str = this.f53255a;
        if (str == null) {
            str = "";
        }
        AntiTheftViewModel antiTheftViewModel = (AntiTheftViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, str)).get(AntiTheftViewModel.class);
        this.f53257c = antiTheftViewModel;
        antiTheftViewModel.I();
    }

    private void initView() {
        ActivityAntiTheftFunctionBinding activityAntiTheftFunctionBinding = (ActivityAntiTheftFunctionBinding) DataBindingUtil.setContentView(this, R.layout.activity_anti_theft_function);
        this.f53256b = activityAntiTheftFunctionBinding;
        activityAntiTheftFunctionBinding.f25581w.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54203a.mh(view);
            }
        });
        this.f53256b.h(this);
        this.f53256b.d(this.f53257c.f59802i);
        this.f53256b.e(this.f53257c.f59803k);
        this.f53256b.f(this.f53257c.f59804o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jh(Boolean bool) {
        this.f53256b.f25566a.setChecked(org.apache.commons.lang.b.d(bool));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            this.f53256b.f25580v.b();
        } else {
            this.f53256b.f25580v.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lh(Boolean bool) {
        if (org.apache.commons.lang.b.d(bool)) {
            TSnackbar.y(this, getString(R.string.general_failed), 3000).O();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mh(View view) {
        finish();
    }

    public static void nh(Context context, String str, int i11) {
        Intent intent = new Intent(context, (Class<?>) AntiTheftFunctionActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("detection_home_mode", i11);
        context.startActivity(intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.anti_theft_fun_switch) {
            if (g80.i.h(this.f53257c.D())) {
                this.f53256b.f25566a.setChecked(false);
            }
            this.f53257c.z();
        }
        int i11 = R.mipmap.icon_pull_up_grey;
        switch (id2) {
            case R.id.tv_question1 /* 2131369730 */:
                this.f53257c.A();
                ImageView imageView = this.f53256b.f25574k;
                if (!this.f53257c.f59802i.get()) {
                    i11 = R.mipmap.icon_pull_down_grey;
                }
                imageView.setImageResource(i11);
                break;
            case R.id.tv_question2 /* 2131369731 */:
                this.f53257c.B();
                ImageView imageView2 = this.f53256b.f25575o;
                if (!this.f53257c.f59803k.get()) {
                    i11 = R.mipmap.icon_pull_down_grey;
                }
                imageView2.setImageResource(i11);
                break;
            case R.id.tv_question3 /* 2131369732 */:
                this.f53257c.C();
                ImageView imageView3 = this.f53256b.f25576p;
                if (!this.f53257c.f59804o.get()) {
                    i11 = R.mipmap.icon_pull_down_grey;
                }
                imageView3.setImageResource(i11);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        ih();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        ImageView imageView = this.f53256b.f25574k;
        boolean z11 = this.f53257c.f59802i.get();
        int i11 = R.mipmap.icon_pull_up_grey;
        imageView.setImageResource(z11 ? R.mipmap.icon_pull_up_grey : R.mipmap.icon_pull_down_grey);
        this.f53256b.f25575o.setImageResource(this.f53257c.f59803k.get() ? R.mipmap.icon_pull_up_grey : R.mipmap.icon_pull_down_grey);
        ImageView imageView2 = this.f53256b.f25576p;
        if (!this.f53257c.f59804o.get()) {
            i11 = R.mipmap.icon_pull_down_grey;
        }
        imageView2.setImageResource(i11);
    }
}
