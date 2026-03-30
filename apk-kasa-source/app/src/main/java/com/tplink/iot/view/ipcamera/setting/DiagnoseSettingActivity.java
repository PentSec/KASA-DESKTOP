package com.tplink.iot.view.ipcamera.setting;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityDiagnoseStatusBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.setting.DiagnoseSettingViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes5.dex */
public class DiagnoseSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DiagnoseSettingViewModel f53349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActivityDiagnoseStatusBinding f53350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53351c;

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (compoundButton.isPressed() && z11 != ((Boolean) g80.i.f(DiagnoseSettingActivity.this.f53349a.f59990a, Boolean.FALSE)).booleanValue()) {
                DiagnoseSettingActivity.this.f53349a.t(z11);
            }
        }
    }

    class b implements Observer<p20.a<Boolean>> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable p20.a<Boolean> aVar) {
            Boolean boolA;
            if (aVar == null || aVar.b() || DiagnoseSettingActivity.this.f53349a.w() || (boolA = aVar.a()) == null || !boolA.booleanValue()) {
                return;
            }
            new UniversalDialog.a().x(DiagnoseSettingActivity.this.getString(R.string.no_sd_card_title)).r(DiagnoseSettingActivity.this.getString(R.string.no_sd_card_hint)).v(DiagnoseSettingActivity.this.getString(R.string.action_got_it)).m().show(DiagnoseSettingActivity.this.getSupportFragmentManager(), "");
        }
    }

    private void gh() {
        this.f53349a.f59996g.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.c4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54158a.hh((p20.a) obj);
            }
        });
        this.f53349a.f59997i.observe(this, new b());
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
        setTitle(R.string.diagnostics_setting);
    }

    private void initData() {
        this.f53351c = getIntent().getStringExtra("device_id_md5");
        DiagnoseSettingViewModel diagnoseSettingViewModel = (DiagnoseSettingViewModel) ViewModelProviders.of(this).get(DiagnoseSettingViewModel.class);
        this.f53349a = diagnoseSettingViewModel;
        diagnoseSettingViewModel.E(this);
        this.f53349a.D(this.f53351c);
    }

    private void initView() {
        ActivityDiagnoseStatusBinding activityDiagnoseStatusBinding = (ActivityDiagnoseStatusBinding) DataBindingUtil.setContentView(this, R.layout.activity_diagnose_status);
        this.f53350b = activityDiagnoseStatusBinding;
        activityDiagnoseStatusBinding.setLifecycleOwner(this);
        this.f53350b.d(this.f53349a);
        this.f53350b.f26511f.setText(this.f53349a.w() ? R.string.diagnostics_hint1_hub : R.string.diagnostics_hint1);
        this.f53350b.f26507b.setOnCheckedChangeListener(new a());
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
