package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.ActivityWhitelampBrightnessConfigBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment;
import com.tplink.iot.view.ipcamera.setting.battery.BatteryPowerSaveSettingActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.WhitelampConfigV3ViewModel;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.kasa_android.R;
import com.tplink.libmediaapi.live.LiveMediaAPI;
import com.tplink.libtapocameranetwork.model.WhiteLampConfigV3;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes5.dex */
public class WhiteLampBrightnessConfigActivity extends IoTMVVMBaseActivity<ActivityWhitelampBrightnessConfigBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WhitelampConfigV3ViewModel f53762a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    RelayLimitDialogFragment f53764c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f53767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f53768g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f53769i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final PublishSubject<Integer> f53763b = PublishSubject.x1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f53765d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    io.reactivex.disposables.a f53766e = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Integer f53770k = null;

    class a implements Observer<Boolean> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (org.apache.commons.lang.b.d(bool)) {
                WhiteLampBrightnessConfigActivity.this.Qh();
            } else {
                WhiteLampBrightnessConfigActivity.this.Ph();
            }
        }
    }

    class b implements Observer<Integer> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer num) {
            if (num == null || num.intValue() <= 5) {
                return;
            }
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30618q.setVisibility(8);
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30616o.setVisibility(0);
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30620s.setAllGears(num.intValue());
            WhiteLampBrightnessConfigActivity.this.f53770k = num;
            WhiteLampBrightnessConfigActivity.this.f53762a.v().postValue(WhiteLampBrightnessConfigActivity.this.f53762a.v().getValue());
        }
    }

    class c implements Observer<WhiteLampConfigV3> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(WhiteLampConfigV3 whiteLampConfigV3) {
            if (whiteLampConfigV3 == null || whiteLampConfigV3.getWtlIntensityLevel() == null) {
                return;
            }
            int i11 = Integer.parseInt(whiteLampConfigV3.getWtlIntensityLevel());
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30619r.setVisibleProgress(i11);
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30610d.setTextColor(i11 == 1 ? WhiteLampBrightnessConfigActivity.this.f53769i : WhiteLampBrightnessConfigActivity.this.f53768g);
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30612f.setTextColor(i11 == 2 ? WhiteLampBrightnessConfigActivity.this.f53769i : WhiteLampBrightnessConfigActivity.this.f53768g);
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30611e.setTextColor(i11 == 3 ? WhiteLampBrightnessConfigActivity.this.f53769i : WhiteLampBrightnessConfigActivity.this.f53768g);
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30609c.setTextColor(i11 == 4 ? WhiteLampBrightnessConfigActivity.this.f53769i : WhiteLampBrightnessConfigActivity.this.f53768g);
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30608b.setTextColor(i11 == 5 ? WhiteLampBrightnessConfigActivity.this.f53769i : WhiteLampBrightnessConfigActivity.this.f53768g);
            if (WhiteLampBrightnessConfigActivity.this.f53770k != null) {
                ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30620s.setVisibleProgress(i11);
                ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30621v.setText("" + i11);
                WhiteLampBrightnessConfigActivity whiteLampBrightnessConfigActivity = WhiteLampBrightnessConfigActivity.this;
                whiteLampBrightnessConfigActivity.Sh(i11, whiteLampBrightnessConfigActivity.f53770k.intValue());
            }
        }
    }

    class d implements VideoSurfaceViewLayout.g {
        d() {
        }

        @Override // com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout.g
        public void a() {
            WhiteLampBrightnessConfigActivity whiteLampBrightnessConfigActivity = WhiteLampBrightnessConfigActivity.this;
            com.tplink.libbaseui.base.utils.f0.y(whiteLampBrightnessConfigActivity, whiteLampBrightnessConfigActivity.getString(R.string.common_waiting));
        }

        @Override // com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout.g
        public void b() {
            com.tplink.libbaseui.base.utils.f0.j();
        }
    }

    class e implements SmoothSeekbar.b {
        e() {
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void a(int i11) {
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30610d.setTextColor(i11 == 1 ? WhiteLampBrightnessConfigActivity.this.f53769i : WhiteLampBrightnessConfigActivity.this.f53768g);
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30612f.setTextColor(i11 == 2 ? WhiteLampBrightnessConfigActivity.this.f53769i : WhiteLampBrightnessConfigActivity.this.f53768g);
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30611e.setTextColor(i11 == 3 ? WhiteLampBrightnessConfigActivity.this.f53769i : WhiteLampBrightnessConfigActivity.this.f53768g);
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30609c.setTextColor(i11 == 4 ? WhiteLampBrightnessConfigActivity.this.f53769i : WhiteLampBrightnessConfigActivity.this.f53768g);
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30608b.setTextColor(i11 == 5 ? WhiteLampBrightnessConfigActivity.this.f53769i : WhiteLampBrightnessConfigActivity.this.f53768g);
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void b(int i11) {
            uo.h.m(WhiteLampBrightnessConfigActivity.this.getMDeviceIdMD5(), i11);
            WhiteLampBrightnessConfigActivity.this.f53762a.D(Integer.valueOf(i11), null);
        }
    }

    class f implements SmoothSeekbar.b {
        f() {
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void a(int i11) {
            ((ActivityWhitelampBrightnessConfigBinding) ((IoTMVVMBaseActivity) WhiteLampBrightnessConfigActivity.this).mBinding).f30621v.setText("" + i11);
            WhiteLampBrightnessConfigActivity whiteLampBrightnessConfigActivity = WhiteLampBrightnessConfigActivity.this;
            whiteLampBrightnessConfigActivity.Sh(i11, whiteLampBrightnessConfigActivity.f53770k.intValue());
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void b(int i11) {
            uo.h.m(WhiteLampBrightnessConfigActivity.this.getMDeviceIdMD5(), i11);
            WhiteLampBrightnessConfigActivity.this.f53762a.D(Integer.valueOf(i11), null);
        }
    }

    private void Jh() {
        this.f53762a.f60358g.observe(this, new a());
        this.f53762a.u().observe(this, new b());
    }

    private void Kh() {
        this.f53762a.v().observe(this, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Lh(Integer num) throws Exception {
        if (num.intValue() == LiveMediaAPI.getMultiDeviceTimeoutSeconds()) {
            Th(getString(R.string.live_page_relay_timeout_minutes_without_operation, Integer.valueOf(LiveMediaAPI.getMultiDeviceTimeoutSeconds() / 60)));
        } else if (num.intValue() == LiveMediaAPI.getSingleDeviceTimeoutSeconds()) {
            Th(getString(R.string.live_page_relay_timeout_minutes_without_operation, Integer.valueOf(LiveMediaAPI.getSingleDeviceTimeoutSeconds() / 60)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Mh() {
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30625z.H0();
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30625z.I0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Nh(String str) {
        TSnackbar.y(this, str, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Oh(DialogInterface dialogInterface) {
        this.f53765d = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ph() {
        Rh();
        Kh();
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30617p.setVisibility(8);
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30619r.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Qh() {
        Rh();
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30617p.setVisibility(0);
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30610d.setTextColor(this.f53768g);
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30612f.setTextColor(this.f53768g);
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30611e.setTextColor(this.f53768g);
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30609c.setTextColor(this.f53768g);
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30608b.setTextColor(this.f53768g);
        WhiteLampConfigV3 value = this.f53762a.v().getValue();
        if (value == null || value.getWtlIntensityLevel() == null || TextUtils.isEmpty(value.getWtlIntensityLevel()) || Integer.parseInt(value.getWtlIntensityLevel()) <= 2) {
            ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30619r.setVisibleProgress(1);
            ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30610d.setTextColor(this.f53769i);
        } else {
            ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30619r.setVisibleProgress(2);
            ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30612f.setTextColor(this.f53769i);
        }
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30619r.setEnabled(false);
    }

    private void Rh() {
        this.f53762a.v().removeObservers(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sh(int i11, int i12) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30621v.getLayoutParams();
        getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        layoutParams.setMarginStart((int) (((com.tplink.iot.Utils.j.a(this, 20.0f) + (((r1.widthPixels - com.tplink.iot.Utils.j.a(this, 48.0f)) * i11) / i12)) - (layoutParams.width / 2.0f)) - (com.tplink.iot.Utils.j.a(this, 10.0f) / 2.0f)));
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30621v.setLayoutParams(layoutParams);
    }

    private void Th(String str) {
        if (this.f53765d) {
            return;
        }
        this.f53765d = true;
        RelayLimitDialogFragment relayLimitDialogFragment = new RelayLimitDialogFragment();
        this.f53764c = relayLimitDialogFragment;
        relayLimitDialogFragment.Yc(new g());
        this.f53764c.Wc(new DialogInterface.OnDismissListener() { // from class: com.tplink.iot.view.ipcamera.setting.oc
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f54505a.Oh(dialogInterface);
            }
        });
        this.f53764c.Vc(str);
        this.f53764c.show(getSupportFragmentManager(), "main.RelayLimitDialogFragment");
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_whitelamp_brightness_config;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(getString(R.string.brightness));
        com.tplink.iot.Utils.iot.m.H(this, ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30625z.getLayoutParams(), getMDeviceIdMD5());
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30625z.setPrivacyOnTextHint(R.string.privacy_mode_enable_live_view_tip);
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30625z.setDisablePrivacyModeText(R.string.smart_action_enable);
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30625z.setWhiteLampCallback(new d());
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30619r.setVisibleProgressListener(new e());
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f30620s.setVisibleProgressListener(new f());
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).d(getMDeviceIdMD5());
        this.f53766e.c(this.f53763b.M0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.mc
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54478a.Lh((Integer) obj);
            }
        }));
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).f(this.f53763b);
        new Handler().post(new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.nc
            @Override // java.lang.Runnable
            public final void run() {
                this.f54491a.Mh();
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.rl_power_save_mode) {
            return;
        }
        Intent intent = new Intent(this.f53767f, (Class<?>) BatteryPowerSaveSettingActivity.class);
        intent.putExtra("device_id_md5", getMDeviceIdMD5());
        startActivity(intent);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).e(this);
        this.f53767f = this;
        WhitelampConfigV3ViewModel whitelampConfigV3ViewModel = (WhitelampConfigV3ViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(WhitelampConfigV3ViewModel.class);
        this.f53762a = whitelampConfigV3ViewModel;
        ((ActivityWhitelampBrightnessConfigBinding) this.mBinding).h(whitelampConfigV3ViewModel);
        this.f53762a.t().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.setting.lc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f54463a.Nh((String) obj);
            }
        });
        this.f53768g = getResources().getColor(R.color.transparent_grey);
        this.f53769i = getResources().getColor(R.color.common_iot_dark_black);
        Jh();
        this.f53762a.w();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f53766e.e();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        if (this.f53762a.z()) {
            Qh();
        } else {
            Ph();
        }
    }

    class g implements RelayLimitDialogFragment.a {
        g() {
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void b() {
            WhiteLampBrightnessConfigActivity.this.f53763b.onNext(-1);
        }

        @Override // com.tplink.iot.view.ipcamera.play.RelayLimitDialogFragment.a
        public void a() {
        }
    }
}
