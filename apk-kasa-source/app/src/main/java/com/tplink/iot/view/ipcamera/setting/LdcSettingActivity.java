package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityLdcSettingBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.setting.LdcSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class LdcSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LdcSettingViewModel f53408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActivityLdcSettingBinding f53409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53410c;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (compoundButton.isPressed() && z11 != ((Boolean) g80.i.f(LdcSettingActivity.this.f53408a.f60080a, Boolean.FALSE)).booleanValue()) {
                LdcSettingActivity.this.f53408a.r(z11);
            }
        }
    }

    private void gh() {
        this.f53408a.f60086g.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.s5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54681a.hh((p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hh(p20.a aVar) {
        if (aVar == null || aVar.b()) {
            return;
        }
        String str = (String) aVar.a();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TSnackbar.y(this, str, -1).O();
    }

    private void ih() {
        setTitle(R.string.distortion_correction_setting);
    }

    private void initData() {
        this.f53410c = getIntent().getStringExtra("device_id_md5");
        LdcSettingViewModel ldcSettingViewModel = (LdcSettingViewModel) ViewModelProviders.of(this).get(LdcSettingViewModel.class);
        this.f53408a = ldcSettingViewModel;
        ldcSettingViewModel.z(this);
        this.f53408a.y(this.f53410c);
    }

    private void initView() {
        ActivityLdcSettingBinding activityLdcSettingBinding = (ActivityLdcSettingBinding) DataBindingUtil.setContentView(this, R.layout.activity_ldc_setting);
        this.f53409b = activityLdcSettingBinding;
        activityLdcSettingBinding.setLifecycleOwner(this);
        this.f53409b.d(this.f53408a);
        this.f53409b.f27965b.setOnCheckedChangeListener(new a());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initView();
        gh();
        ih();
    }
}
