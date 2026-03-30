package com.tplink.iot.view.ipcamera.setting;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityAdvancedSettingNewIpcBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.LensMaskViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.AdvancedSettingViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.DiagnoseSettingViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.LdcSettingViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;

/* JADX INFO: loaded from: classes5.dex */
public class AdvancedSettingActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityAdvancedSettingNewIpcBinding f53194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AdvancedSettingViewModel f53195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CloudTerraceControlViewModel f53196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LensMaskViewModel f53197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LdcSettingViewModel f53198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DiagnoseSettingViewModel f53199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private UniversalDialog f53200g;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool != null) {
                AdvancedSettingActivity.this.f53195b.f59721c.set(AdvancedSettingActivity.this.getApplication().getString(bool.booleanValue() ? R.string.setting_on : R.string.setting_off));
            }
        }
    }

    class b implements df0.g<Boolean> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            AdvancedSettingActivity.this.f53196c.P();
        }

        @Override // df0.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            if (x40.c.a(bool)) {
                AdvancedSettingActivity.this.xh();
            } else {
                AdvancedSettingActivity.this.f53196c.S(true, new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54351a.c();
                    }
                });
            }
        }
    }

    class c implements TPMaterialDialogV2.d {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            AdvancedSettingActivity.this.f53195b.K();
        }
    }

    class d implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPMaterialDialogV2 f53204a;

        d(TPMaterialDialogV2 tPMaterialDialogV2) {
            this.f53204a = tPMaterialDialogV2;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            this.f53204a.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oh() {
        this.f53196c.P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ph(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qh() {
        this.f53196c.P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rh() {
        this.f53197d.y(Boolean.FALSE, new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f54338a.qh();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sh() {
        this.f53200g.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void th(p20.a aVar) {
        String str;
        if (aVar == null || (str = (String) aVar.a()) == null) {
            return;
        }
        TSnackbar.y(this, str, 0).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(p20.a aVar) {
        String str;
        if (aVar == null || (str = (String) aVar.a()) == null) {
            return;
        }
        TSnackbar.y(this, str, 0).O();
    }

    private void vh() {
        uo.h.y(this.f53195b.f59718a);
    }

    private void wh() {
        if (this.f53200g == null) {
            UniversalDialog.a aVar = new UniversalDialog.a();
            aVar.r(getString(R.string.cloud_terrace_correct_condition));
            aVar.v(getString(R.string.cloud_terrace_correct_confirm));
            aVar.t(getString(R.string.action_cancel));
            aVar.u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.setting.c
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f54153a.rh();
                }
            });
            aVar.s(new UniversalDialog.c() { // from class: com.tplink.iot.view.ipcamera.setting.d
                @Override // com.tplink.iot.widget.UniversalDialog.c
                public final void a() {
                    this.f54167a.sh();
                }
            });
            aVar.p(R.layout.dialog_cloud_terrace_correct);
            UniversalDialog universalDialogM = aVar.m();
            this.f53200g = universalDialogM;
            universalDialogM.setCancelable(false);
        }
        this.f53200g.show(getSupportFragmentManager(), "CorrectDialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xh() {
        TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this);
        TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
        builder.j(getResources().getString(R.string.close_patrol_mode_before_operate_pan_title)).l(R.string.common_cancel, R.color.common_grey, new d(tPMaterialDialogV2Create)).o(R.string.smart_action_device_turn_off, R.color.common_iot_main_blue, new c()).g(8, 8).setCancelable(false).c(false).create();
        tPMaterialDialogV2Create.show();
    }

    private void yh() {
        this.f53196c.B.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54186a.th((p20.a) obj);
            }
        });
        this.f53195b.f59737v1.observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54202a.uh((p20.a) obj);
            }
        });
        this.f53195b.L().observe(this, new a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.cloud_terrace_correct /* 2131363132 */:
                vh();
                if (g80.i.j(this.f53197d.f59109a)) {
                    wh();
                } else if (this.f53196c.g0()) {
                    TSnackbar.x(this, R.string.cloud_terrace_control_cruising, 3000).O();
                } else if (!this.f53195b.A.get()) {
                    this.f53196c.S(true, new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f53796a.oh();
                        }
                    });
                } else {
                    this.f53195b.I().G(new b()).L0();
                }
                break;
            case R.id.diagnose_mode /* 2131363616 */:
                Intent intent = new Intent(this, (Class<?>) DiagnoseSettingActivity.class);
                intent.putExtra("device_id_md5", this.f53195b.f59718a);
                startActivity(intent);
                break;
            case R.id.item_audio_mode /* 2131364668 */:
                Intent intent2 = new Intent(this, (Class<?>) AudioSpeakerModeSettingActivity.class);
                intent2.putExtra("device_id_md5", this.f53195b.f59718a);
                startActivity(intent2);
                break;
            case R.id.item_frame_rate /* 2131364738 */:
                Intent intent3 = new Intent(this, (Class<?>) FrameRateSettingActivity.class);
                intent3.putExtra("device_id_md5", this.f53195b.f59718a);
                startActivity(intent3);
                break;
            case R.id.item_video_mode /* 2131364903 */:
                Intent intent4 = new Intent(this, (Class<?>) VideoCompatibleModeSettingActivity.class);
                intent4.putExtra("device_id_md5", this.f53195b.f59718a);
                startActivity(intent4);
                break;
            case R.id.ldc_mode /* 2131365951 */:
                Intent intent5 = new Intent(this, (Class<?>) LdcSettingActivity.class);
                intent5.putExtra("device_id_md5", this.f53195b.f59718a);
                startActivity(intent5);
                break;
            case R.id.light_frequency /* 2131365969 */:
                if (this.f53195b.H()) {
                    Intent intent6 = new Intent(this, (Class<?>) LightFrequencyActivity.class);
                    intent6.putExtra("device_id_md5", this.f53195b.f59718a);
                    startActivity(intent6);
                }
                break;
            case R.id.osd /* 2131366815 */:
                Intent intent7 = new Intent(this, (Class<?>) OsdActivity.class);
                intent7.putExtra("device_id_md5", this.f53195b.f59718a);
                startActivity(intent7);
                break;
            case R.id.password /* 2131366879 */:
                if (this.f53195b.G()) {
                    Intent intent8 = new Intent(this, (Class<?>) PasswordSettingActivity.class);
                    intent8.putExtra("device_id_md5", this.f53195b.f59718a);
                    startActivity(intent8);
                }
                break;
            case R.id.privacy_mode /* 2131367187 */:
                if (this.f53196c.f0()) {
                    TSnackbar.x(this, R.string.cloud_terrace_correcting_hint, 3000).O();
                } else if (!this.f53196c.g0()) {
                    startActivity(new Intent(this, (Class<?>) LensMaskActivity.class).putExtra("device_id_md5", this.f53195b.f59718a));
                } else {
                    TSnackbar.x(this, R.string.cloud_terrace_control_cruising, 3000).O();
                }
                break;
            case R.id.record_audio /* 2131367409 */:
                Intent intent9 = new Intent(this, (Class<?>) RecordAudioSettingActivity.class);
                intent9.putExtra("device_id_md5", this.f53195b.f59718a);
                startActivity(intent9);
                break;
            case R.id.upnp_setting /* 2131370335 */:
                if (this.f53195b.J()) {
                    Intent intent10 = new Intent(this, (Class<?>) UpnpSettingActivity.class);
                    intent10.putExtra("device_id_md5", this.f53195b.f59718a);
                    startActivity(intent10);
                }
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f53194a = (ActivityAdvancedSettingNewIpcBinding) DataBindingUtil.setContentView(this, R.layout.activity_advanced_setting_new_ipc);
        this.f53195b = (AdvancedSettingViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, stringExtra)).get(AdvancedSettingViewModel.class);
        CloudTerraceControlViewModel cloudTerraceControlViewModel = (CloudTerraceControlViewModel) ViewModelProviders.of(this).get(CloudTerraceControlViewModel.class);
        this.f53196c = cloudTerraceControlViewModel;
        cloudTerraceControlViewModel.G0(false);
        this.f53196c.E0(stringExtra);
        LensMaskViewModel lensMaskViewModel = (LensMaskViewModel) ViewModelProviders.of(this).get(LensMaskViewModel.class);
        this.f53197d = lensMaskViewModel;
        lensMaskViewModel.P(stringExtra);
        LdcSettingViewModel ldcSettingViewModel = (LdcSettingViewModel) ViewModelProviders.of(this).get(LdcSettingViewModel.class);
        this.f53198e = ldcSettingViewModel;
        ldcSettingViewModel.y(stringExtra);
        this.f53198e.z(this);
        DiagnoseSettingViewModel diagnoseSettingViewModel = (DiagnoseSettingViewModel) ViewModelProviders.of(this).get(DiagnoseSettingViewModel.class);
        this.f53199f = diagnoseSettingViewModel;
        diagnoseSettingViewModel.D(stringExtra);
        this.f53199f.E(this);
        this.f53194a.j(this.f53195b);
        this.f53194a.i(this.f53197d);
        this.f53194a.e(this.f53196c);
        this.f53194a.h(this.f53198e);
        this.f53194a.f(this.f53199f);
        this.f53194a.d(this);
        this.f53194a.f25427v.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54090a.ph(view);
            }
        });
        this.f53194a.setLifecycleOwner(this);
        this.f53195b.N();
        this.f53197d.Q(this);
        yh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        UniversalDialog universalDialog = this.f53200g;
        if (universalDialog == null || !universalDialog.isVisible()) {
            return;
        }
        this.f53200g.dismiss();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.f53195b.i0();
    }
}
