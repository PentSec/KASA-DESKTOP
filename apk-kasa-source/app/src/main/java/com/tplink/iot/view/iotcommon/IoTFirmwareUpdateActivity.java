package com.tplink.iot.view.iotcommon;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.v;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.devicefeature.firmware.errorstatus.RestartGuideCheckFragment;
import com.tplink.iot.kasadevices.tapoplug.view.update.TapoAutoUpdateKasaStyleActivity;
import com.tplink.iot.view.iotplug.update.AutoUpdateActivity;
import com.tplink.iot.view.ipcamera.setting.firmware.FirmwareUpdateNewIpcActivity;
import com.tplink.iot.viewmodel.iotcommon.IoTFirmwareUpdateViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.ProgressBarButton;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.r;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult;

/* JADX INFO: loaded from: classes5.dex */
public class IoTFirmwareUpdateActivity extends BaseActivity implements View.OnClickListener {
    private String A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewGroup f50966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f50967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f50968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f50969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f50970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f50971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Button f50972g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f50973i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f50974k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TPCircleProgressBar f50975o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ProgressBarButton f50976p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f50977q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f50978r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f50979s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f50980v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f50981w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f50982x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private IoTFirmwareUpdateViewModel f50984z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f50983y = 1;
    private boolean B = false;

    class a implements Observer<ThingFirmware> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingFirmware thingFirmware) {
            if (thingFirmware != null) {
                IoTFirmwareUpdateActivity.this.Th(thingFirmware);
            }
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            IoTFirmwareUpdateActivity.this.f50984z.T();
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool != null) {
                if (bool.booleanValue()) {
                    ((BaseActivity) IoTFirmwareUpdateActivity.this).mHandler.postDelayed(new Runnable() { // from class: com.tplink.iot.view.iotcommon.p
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f51038a.b();
                        }
                    }, 1000L);
                } else {
                    IoTFirmwareUpdateActivity.this.Oh(4);
                }
            }
        }
    }

    class c implements Observer<FirmwareDownloadState> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable FirmwareDownloadState firmwareDownloadState) {
            IoTFirmwareUpdateActivity.this.Sh(firmwareDownloadState);
        }
    }

    class d implements Observer<Integer> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            if (num != null) {
                IoTFirmwareUpdateActivity.this.Oh(num.intValue());
            }
        }
    }

    class e implements Observer<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            if (bool != null) {
                IoTFirmwareUpdateActivity.this.f50981w.setText(bool.booleanValue() ? R.string.common_on : R.string.common_off);
            }
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IoTFirmwareUpdateActivity.this.f50984z.T();
        }
    }

    private void Ah() {
        setToolbarTitle(R.string.quicksetup_plug_firmware_title);
        this.f50966a = (ViewGroup) findViewById(R.id.ll_update_loading);
        this.f50967b = (ViewGroup) findViewById(R.id.ll_update_multi_update_status);
        this.f50968c = findViewById(R.id.ll_update_device_info);
        this.f50969d = (TextView) findViewById(R.id.tv_what_new);
        this.f50982x = findViewById(R.id.ll_subg_update_hub);
        this.f50970e = (ImageView) findViewById(R.id.iv_multi_top_img);
        this.f50971f = (TextView) findViewById(R.id.tv_multi_title);
        TextView textView = (TextView) findViewById(R.id.tv_plug_name);
        TextView textView2 = (TextView) findViewById(R.id.tv_location);
        this.f50977q = (TextView) findViewById(R.id.tv_latest_fw_version);
        this.f50978r = (TextView) findViewById(R.id.tv_not_power_off_hint);
        TPCircleProgressBar tPCircleProgressBar = (TPCircleProgressBar) findViewById(R.id.circle_progress_bar);
        this.f50975o = tPCircleProgressBar;
        tPCircleProgressBar.setProgressBarColor(ContextCompat.getColor(this, R.color.common_iot_light_gray));
        this.f50972g = (Button) findViewById(R.id.btn_multi_button);
        this.f50976p = (ProgressBarButton) findViewById(R.id.progress_button);
        this.f50973i = (TextView) findViewById(R.id.tv_sub_device_hint);
        this.f50972g.setOnClickListener(this);
        textView.setText(this.f50984z.Q(this));
        if (TextUtils.isEmpty(this.f50984z.b0(this))) {
            findViewById(R.id.ll_location).setVisibility(8);
        } else {
            findViewById(R.id.ll_location).setVisibility(0);
            textView2.setText(this.f50984z.b0(this));
        }
        TextView textView3 = (TextView) findViewById(R.id.tv_restart_device);
        this.f50974k = textView3;
        w0.o(textView3, getString(R.string.how_to_restart_device), ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.iotcommon.j
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f51031a.Dh();
            }
        });
        this.f50979s = findViewById(R.id.layout_auto_update_item);
        this.f50981w = (TextView) findViewById(R.id.auto_update_status);
        this.f50980v = findViewById(R.id.item_auto_update);
        findViewById(R.id.item_auto_update).setOnClickListener(this);
        this.f50979s.setVisibility(this.f50984z.f58632g.get() ? 0 : 8);
        Uh(this.B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ pf0.j Ch() {
        this.f50984z.K();
        return pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh() {
        RestartGuideCheckFragment restartGuideCheckFragmentSd = RestartGuideCheckFragment.sd(this.A, this.f50984z.P());
        restartGuideCheckFragmentSd.td(new yf0.a() { // from class: com.tplink.iot.view.iotcommon.o
            @Override // yf0.a
            public final Object invoke() {
                return this.f51037a.Ch();
            }
        });
        restartGuideCheckFragmentSd.showSingle(getSupportFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh() {
        Oh(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh(View view) {
        String parentDeviceIDMD5 = this.f50984z.getBaseALIoTDevice() != null ? this.f50984z.getBaseALIoTDevice().getParentDeviceIDMD5() : "";
        if (this.f50984z.e0(parentDeviceIDMD5)) {
            FirmwareUpdateNewIpcActivity.ih(this, parentDeviceIDMD5, false);
        } else {
            Jh(this, parentDeviceIDMD5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh() {
        Oh(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hh(FirmwareDownloadState firmwareDownloadState) throws Exception {
        qb0.a.q("FirmwareUpdate", "startDownload WhenAutoUpgrade send cmd success. Start countdown.");
        this.mHandler.postDelayed(new Runnable() { // from class: com.tplink.iot.view.iotcommon.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f51035a.Gh();
            }
        }, ((long) (firmwareDownloadState.getUpgradeTime() + firmwareDownloadState.getRebootTime())) * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ih(Throwable th2) throws Exception {
        f0.A(this, R.string.common_operation_failed);
    }

    public static void Jh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) IoTFirmwareUpdateActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    public static void Kh(Context context, String str, boolean z11) {
        Intent intent = new Intent(context, (Class<?>) IoTFirmwareUpdateActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("FromSubGSetupExtra", z11);
        context.startActivity(intent);
    }

    private void Lh() {
        if (this.f50984z.f58634k) {
            vh();
        } else {
            Qh();
        }
    }

    private void Mh(int i11) {
        this.f50976p.setModeAndTextParams(2, getString(R.string.fw_installing));
        Oh(5);
        this.mHandler.postDelayed(new Runnable() { // from class: com.tplink.iot.view.iotcommon.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f51027a.Eh();
            }
        }, ((long) i11) * 1000);
    }

    private void Nh(int i11) {
        boolean z11 = (i11 == 3 || i11 == 5) ? false : true;
        this.f50980v.setEnabled(z11);
        this.f50980v.setAlpha(z11 ? 1.0f : 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Oh(int i11) {
        this.f50966a.setVisibility(8);
        this.f50967b.setVisibility(8);
        this.f50970e.setImageResource(R.mipmap.info_yellow);
        this.f50975o.i();
        this.f50968c.setVisibility(8);
        this.f50972g.setVisibility(8);
        this.f50973i.setVisibility(8);
        this.f50976p.setVisibility(8);
        this.f50974k.setVisibility(8);
        this.f50983y = i11;
        switch (i11) {
            case 1:
                this.f50966a.setVisibility(0);
                this.f50975o.g();
                this.f50984z.K();
                break;
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                this.f50967b.setVisibility(0);
                this.f50968c.setVisibility(0);
                this.f50970e.setImageResource(R.mipmap.info_yellow);
                this.f50971f.setText(R.string.fw_check_success_title);
                if (2 == i11) {
                    this.f50972g.setVisibility(0);
                    this.f50972g.setText(R.string.fw_update_now);
                } else if (6 == i11) {
                    this.f50971f.setText(R.string.fw_install_fail_title);
                    this.f50972g.setVisibility(0);
                    this.f50972g.setText(R.string.iot_philips_hue_bridge_try_again);
                    f0.A(this, R.string.account_login_common_failed_tip);
                    uo.l.f(this.A, false);
                } else if (7 == i11) {
                    this.f50978r.setVisibility(4);
                    this.f50984z.V();
                    this.f50984z.R();
                    this.f50970e.setImageResource(R.mipmap.info_success);
                    this.f50971f.setText(R.string.fw_install_success_title);
                    this.f50968c.setVisibility(8);
                    Uh(false);
                    uo.l.f(this.A, true);
                } else if (8 == i11) {
                    this.f50973i.setVisibility(0);
                    this.f50973i.setText(R.string.firmware_update_downloaded_but_not_transferred_desc);
                    this.f50974k.setVisibility(0);
                } else if (9 == i11) {
                    this.f50970e.setImageResource(R.mipmap.info_failed);
                    this.f50971f.setText(R.string.fw_transfer_failed);
                    this.f50974k.setVisibility(0);
                } else if (10 != i11) {
                    this.f50976p.setVisibility(0);
                    if (5 == i11) {
                        this.f50984z.r0();
                        this.f50976p.setModeAndTextParams(2, getResources().getString(R.string.fw_installing));
                    }
                } else {
                    this.f50972g.setVisibility(0);
                    this.f50972g.setText(R.string.fw_update_now);
                    DeviceLowBatteryUtils.d(this, this.f50984z.getBaseALIoTDevice());
                }
                break;
            case 4:
                this.f50967b.setVisibility(0);
                this.f50970e.setImageResource(R.mipmap.info_failed);
                this.f50971f.setText(R.string.download_failed);
                this.f50972g.setVisibility(0);
                this.f50972g.setText(R.string.iot_philips_hue_bridge_try_again);
                f0.A(this, R.string.fw_download_fail_toast_tips);
                break;
        }
        Nh(i11);
    }

    private void Ph() {
        v.o(this, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.iotcommon.n
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f51036a.Fh(view);
            }
        });
    }

    private void Qh() {
        final FirmwareDownloadState firmwareDownloadStateU = this.f50984z.U();
        if (!this.f50984z.f0() || firmwareDownloadStateU == null) {
            this.f50984z.s0();
            Oh(3);
            this.f50976p.setProgressModeAndTextParams(0, String.format(getString(R.string.fw_downloading_prefix), "0%"));
        } else {
            this.f50984z.t0().u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.view.iotcommon.k
                @Override // df0.a
                public final void run() throws Exception {
                    this.f51032a.Hh(firmwareDownloadStateU);
                }
            }).m(new df0.g() { // from class: com.tplink.iot.view.iotcommon.l
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f51034a.Ih((Throwable) obj);
                }
            }).C();
            this.f50976p.setModeAndTextParams(2, getString(R.string.fw_installing));
            Oh(5);
        }
        uo.l.e();
    }

    private void Rh() {
        this.f50984z.W().observe(this, new a());
        this.f50984z.d0().observe(this, new b());
        this.f50984z.S().observe(this, new c());
        this.f50984z.X().observe(this, new d());
        this.f50984z.M().observe(this, new e());
        this.f50984z.a0().observe(this, new Observer() { // from class: com.tplink.iot.view.iotcommon.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f51028a.yh((p20.a) obj);
            }
        });
        this.f50984z.c0().observe(this, new Observer() { // from class: com.tplink.iot.view.iotcommon.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f51029a.zh((zy.n) obj);
            }
        });
        this.f50984z.Z().observe(this, new Observer() { // from class: com.tplink.iot.view.iotcommon.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f51030a.xh((p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sh(FirmwareDownloadState firmwareDownloadState) {
        if (firmwareDownloadState != null) {
            int status = firmwareDownloadState.getStatus();
            if (status == 0) {
                if (this.f50983y == 3) {
                    Oh(4);
                }
            } else {
                if (status != 1 && status != 2) {
                    if (status != 3) {
                        return;
                    }
                    Mh(firmwareDownloadState.getUpgradeTime() + firmwareDownloadState.getRebootTime());
                    return;
                }
                this.f50976p.setProgressModeAndTextParams(firmwareDownloadState.getDownloadProgress(), String.format(getString(R.string.fw_downloading_prefix), firmwareDownloadState.getDownloadProgress() + "%"));
                this.mHandler.postDelayed(new f(), 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Th(ThingFirmware thingFirmware) {
        if (thingFirmware != null) {
            this.f50977q.setText(thingFirmware.getFwVer());
            this.f50969d.setText(thingFirmware.getReleaseNote());
        }
    }

    private void Uh(boolean z11) {
        this.f50982x.setVisibility(z11 ? 0 : 8);
    }

    private void vh() {
        f0.w(this);
        this.f50984z.H();
    }

    private void wh() {
        int i11 = this.f50983y;
        if (i11 == 3 || i11 == 5) {
            new TPMaterialDialogV2.Builder(this).g(8, 8).setMessage(R.string.fw_downloading_background_hint).o(R.string.share_device_share_device_got_it, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.iotcommon.e
                @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                public final void onClick(View view) {
                    this.f51026a.Bh(view);
                }
            }).show();
        } else {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xh(p20.a<Integer> aVar) {
        Integer numA;
        f0.j();
        if (aVar == null || (numA = aVar.a()) == null) {
            return;
        }
        if (numA.intValue() == 2) {
            f0.A(this, R.string.common_operation_failed);
            return;
        }
        if (numA.intValue() != 0) {
            if (numA.intValue() == 1) {
                Ph();
            }
        } else {
            IoTFirmwareUpdateViewModel ioTFirmwareUpdateViewModel = this.f50984z;
            if (ioTFirmwareUpdateViewModel.f58635o) {
                ioTFirmwareUpdateViewModel.I();
            } else {
                Qh();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yh(@Nullable p20.a<Boolean> aVar) {
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zh(zy.n<RealTimeBatteryInfoResult> nVar) {
        qb0.a.q("FirmwareUpdate", "handleRealTimeBatteryInfoResult");
        if (nVar == null) {
            return;
        }
        int iB = nVar.b();
        if (iB == 10) {
            qb0.a.q("FirmwareUpdate", "handleRealTimeBatteryInfoResult detecting");
            f0.w(this);
            return;
        }
        if (iB != 20) {
            if (iB == 30) {
                qb0.a.q("FirmwareUpdate", "handleRealTimeBatteryInfoResult fail");
                f0.A(this, R.string.common_operation_failed);
                return;
            }
            return;
        }
        if (nVar.a() == null) {
            qb0.a.q("FirmwareUpdate", "handleRealTimeBatteryInfoResult null result");
            f0.A(this, R.string.common_operation_failed);
            return;
        }
        qb0.a.q("FirmwareUpdate", "handleRealTimeBatteryInfoResult finish rtBatteryInfo: " + xc0.b.k(nVar.a()));
        f0.j();
        if (!nVar.a().getAllowUpgrade()) {
            DeviceLowBatteryUtils.d(this, this.f50984z.getBaseALIoTDevice());
        } else {
            qb0.a.q("FirmwareUpdate", "handleRealTimeBatteryInfoResult startDownload");
            Qh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        wh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_multi_button) {
            Lh();
        } else {
            if (id2 != R.id.item_auto_update) {
                return;
            }
            if (com.tplink.libbaseui.base.core.m.i()) {
                gotoActivityByDeviceIdMD5(TapoAutoUpdateKasaStyleActivity.class, this.A);
            } else {
                gotoActivityByDeviceIdMD5(AutoUpdateActivity.class, this.A);
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_iot_firmware_update);
        this.A = getIntent().getStringExtra("device_id_md5");
        this.B = getIntent().getBooleanExtra("FromSubGSetupExtra", false);
        this.f50984z = (IoTFirmwareUpdateViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.A)).get(IoTFirmwareUpdateViewModel.class);
        Ah();
        Rh();
        Oh(1);
        uo.l.d();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        r rVar = this.mHandler;
        if (rVar != null) {
            rVar.removeCallbacksAndMessages(null);
        }
        super.onDestroy();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        wh();
        return true;
    }
}
