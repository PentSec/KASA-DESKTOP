package com.tplink.iot.kasadevicescommon.iotcommon.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.devicefeature.firmware.errorstatus.RestartGuideCheckFragment;
import com.tplink.iot.kasadevices.tapoplug.view.update.TapoAutoUpdateKasaStyleActivity;
import com.tplink.iot.kasadevicescommon.widget.KasaProgressBarButton;
import com.tplink.iot.view.iotplug.update.AutoUpdateActivity;
import com.tplink.iot.viewmodel.iotcommon.IoTFirmwareUpdateViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.ListContentLongDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.r;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult;
import java.util.Collections;

/* JADX INFO: loaded from: classes4.dex */
public class KasaIoTFirmwareUpdateActivity extends BaseActivity implements View.OnClickListener {
    private String A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewGroup f45402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f45403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f45404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f45405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f45406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f45407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextViewPlus f45408g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f45409i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f45410k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TPCircleProgressBar f45411o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private KasaProgressBarButton f45412p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f45413q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f45414r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f45415s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f45416v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f45417w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f45418x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private IoTFirmwareUpdateViewModel f45420z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f45419y = 1;
    private boolean B = false;

    class a implements Observer<ThingFirmware> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingFirmware thingFirmware) {
            if (thingFirmware != null) {
                KasaIoTFirmwareUpdateActivity.this.Vh(thingFirmware);
            }
        }
    }

    class b implements Observer<Boolean> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean bool) {
            if (bool != null) {
                if (bool.booleanValue()) {
                    KasaIoTFirmwareUpdateActivity.this.f45420z.T();
                } else {
                    KasaIoTFirmwareUpdateActivity.this.Ph(4);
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
            KasaIoTFirmwareUpdateActivity.this.Uh(firmwareDownloadState);
        }
    }

    class d implements Observer<Integer> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer num) {
            if (num != null) {
                KasaIoTFirmwareUpdateActivity.this.Ph(num.intValue());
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
                KasaIoTFirmwareUpdateActivity.this.f45417w.setText(bool.booleanValue() ? R.string.common_on : R.string.common_off);
            }
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            KasaIoTFirmwareUpdateActivity.this.f45420z.T();
        }
    }

    class g implements TPMaterialDialogV3.d {
        g() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
        public void onClick(View view) {
            KasaIoTFirmwareUpdateActivity.this.Oh();
        }
    }

    private void Ah() {
        this.f45402a = (ViewGroup) findViewById(R.id.ll_update_loading);
        this.f45403b = (ViewGroup) findViewById(R.id.ll_update_multi_update_status);
        this.f45404c = findViewById(R.id.ll_update_device_info);
        this.f45405d = (TextView) findViewById(R.id.tv_what_new);
        this.f45418x = findViewById(R.id.ll_subg_update_hub);
        this.f45406e = (ImageView) findViewById(R.id.iv_multi_top_img);
        this.f45407f = (TextView) findViewById(R.id.tv_multi_title);
        TextView textView = (TextView) findViewById(R.id.tv_plug_name);
        TextView textView2 = (TextView) findViewById(R.id.tv_location);
        this.f45413q = (TextView) findViewById(R.id.tv_latest_fw_version);
        this.f45414r = (TextView) findViewById(R.id.tv_not_power_off_hint);
        if (this.f45420z.h0()) {
            this.f45414r.setVisibility(8);
        }
        if (this.f45420z.g0()) {
            this.f45414r.setText(R.string.firmware_update_not_power_off_and_restart);
        }
        TPCircleProgressBar tPCircleProgressBar = (TPCircleProgressBar) findViewById(R.id.circle_progress_bar);
        this.f45411o = tPCircleProgressBar;
        tPCircleProgressBar.setProgressBarColor(ContextCompat.getColor(this, R.color.common_iot_light_gray));
        this.f45408g = (TextViewPlus) findViewById(R.id.btn_multi_button);
        this.f45412p = (KasaProgressBarButton) findViewById(R.id.progress_button);
        this.f45409i = (TextView) findViewById(R.id.tv_sub_device_hint);
        this.f45408g.setOnClickListener(this);
        textView.setText(this.f45420z.Q(this));
        if (TextUtils.isEmpty(this.f45420z.b0(this))) {
            findViewById(R.id.ll_location).setVisibility(8);
        } else {
            findViewById(R.id.ll_location).setVisibility(0);
            textView2.setText(this.f45420z.b0(this));
        }
        TextView textView3 = (TextView) findViewById(R.id.tv_restart_device);
        this.f45410k = textView3;
        w0.o(textView3, getString(R.string.how_to_restart_device), ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.n
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f45472a.Dh();
            }
        });
        View viewFindViewById = findViewById(R.id.divider_line);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        this.f45415s = findViewById(R.id.ll_auto_update);
        this.f45417w = (TextView) findViewById(R.id.auto_update_status);
        this.f45416v = findViewById(R.id.item_auto_update);
        findViewById(R.id.item_auto_update).setOnClickListener(this);
        this.f45415s.setVisibility(this.f45420z.f58632g.get() ? 0 : 8);
        Wh(this.B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ pf0.j Ch() {
        this.f45420z.K();
        return pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Dh() {
        RestartGuideCheckFragment restartGuideCheckFragmentSd = RestartGuideCheckFragment.sd(this.A, this.f45420z.P());
        restartGuideCheckFragmentSd.td(new yf0.a() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.h
            @Override // yf0.a
            public final Object invoke() {
                return this.f45466a.Ch();
            }
        });
        restartGuideCheckFragmentSd.showSingle(getSupportFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eh() {
        Ph(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fh(String str) {
        Jh(this, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gh() {
        Ph(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hh(FirmwareDownloadState firmwareDownloadState) throws Exception {
        qb0.a.q("FirmwareUpdate", "startDownload WhenAutoUpgrade send cmd success. Start countdown.");
        this.mHandler.postDelayed(new Runnable() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f45476a.Gh();
            }
        }, ((long) (firmwareDownloadState.getUpgradeTime() + firmwareDownloadState.getRebootTime())) * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ih(Throwable th2) throws Exception {
        f0.A(this, R.string.common_operation_failed);
    }

    public static void Jh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) KasaIoTFirmwareUpdateActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    public static void Kh(Context context, String str, boolean z11) {
        Intent intent = new Intent(context, (Class<?>) KasaIoTFirmwareUpdateActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("FromSubGSetupExtra", z11);
        context.startActivity(intent);
    }

    private void Lh() {
        if (this.f45420z.f58634k) {
            vh();
        } else {
            Sh();
        }
    }

    private void Mh(int i11) {
        this.f45412p.setModeAndTextParams(2, getString(R.string.fw_installing));
        Ph(5);
        this.mHandler.postDelayed(new Runnable() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f45475a.Eh();
            }
        }, ((long) i11) * 1000);
    }

    private void Nh(int i11) {
        boolean z11 = (i11 == 3 || i11 == 5) ? false : true;
        this.f45416v.setEnabled(z11);
        this.f45416v.setAlpha(z11 ? 1.0f : 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Oh() {
        BaseALIoTDevice baseALIoTDevice = this.f45420z.getBaseALIoTDevice();
        if (baseALIoTDevice == null) {
            f0.A(this, R.string.common_unknown_device);
        } else {
            DeviceLowBatteryUtils.a(baseALIoTDevice, getSupportFragmentManager());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ph(int i11) {
        this.f45402a.setVisibility(8);
        this.f45403b.setVisibility(8);
        this.f45406e.setImageResource(R.drawable.ic_firmware_update_kasa);
        this.f45411o.i();
        this.f45404c.setVisibility(8);
        this.f45408g.setVisibility(8);
        this.f45409i.setVisibility(8);
        this.f45412p.setVisibility(8);
        this.f45410k.setVisibility(8);
        if (this.f45419y == 3 && i11 == 2) {
            f0.A(this, R.string.fw_download_fail_toast_tips);
        }
        this.f45419y = i11;
        switch (i11) {
            case 1:
                this.f45402a.setVisibility(0);
                this.f45411o.g();
                this.f45420z.K();
                break;
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                this.f45403b.setVisibility(0);
                this.f45404c.setVisibility(0);
                this.f45406e.setImageResource(R.drawable.ic_firmware_update_kasa);
                this.f45407f.setText(R.string.fw_check_success_title);
                if (2 == i11) {
                    this.f45408g.setVisibility(0);
                    this.f45408g.setText(R.string.fw_update_now);
                } else if (6 == i11) {
                    this.f45407f.setText(R.string.fw_install_fail_title);
                    this.f45408g.setVisibility(0);
                    this.f45408g.setText(R.string.iot_philips_hue_bridge_try_again);
                    this.f45406e.setImageResource(R.drawable.ic_kasa_problem_info_tip);
                    f0.A(this, R.string.account_login_common_failed_tip);
                    uo.l.f(this.A, false);
                } else if (7 == i11) {
                    this.f45414r.setVisibility(4);
                    this.f45420z.V();
                    this.f45420z.R();
                    this.f45406e.setImageResource(R.drawable.ic_selected_kasa_style);
                    this.f45407f.setText(R.string.fw_install_success_title);
                    this.f45404c.setVisibility(8);
                    Wh(false);
                    uo.l.f(this.A, true);
                } else if (8 == i11) {
                    this.f45409i.setVisibility(0);
                    this.f45409i.setText(R.string.firmware_update_downloaded_but_not_transferred_desc);
                    this.f45410k.setVisibility(0);
                } else if (9 != i11) {
                    this.f45412p.setVisibility(0);
                    if (5 == i11) {
                        this.f45420z.r0();
                        this.f45412p.setModeAndTextParams(2, getResources().getString(R.string.fw_installing));
                    }
                } else {
                    this.f45406e.setImageResource(R.mipmap.info_failed);
                    this.f45407f.setText(R.string.fw_transfer_failed);
                    this.f45410k.setVisibility(0);
                }
                break;
            case 4:
                this.f45403b.setVisibility(0);
                this.f45406e.setImageResource(R.mipmap.info_failed);
                this.f45407f.setText(R.string.download_failed);
                this.f45408g.setVisibility(0);
                this.f45408g.setText(R.string.iot_philips_hue_bridge_try_again);
                f0.A(this, R.string.fw_download_fail_toast_tips);
                break;
        }
        Nh(i11);
    }

    private void Qh() {
        new TPMaterialDialogV3.Builder(this).setMessage(R.string.disallow_update_due_to_low_battery).k(R.string.common_ok, R.color.common_iot_light_black, null).o(R.string.trv_how_to_replace_battery, new g()).show();
    }

    private void Rh() {
        final String parentDeviceIDMD5 = this.f45420z.getBaseALIoTDevice() != null ? this.f45420z.getBaseALIoTDevice().getParentDeviceIDMD5() : "";
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(parentDeviceIDMD5);
        new ListContentLongDialog.Builder(this).setTitle(getString(R.string.sensor_go_to_update_hub)).b(getString(R.string.sensor_update_low_hub_version)).e(getString(R.string.common_cancel)).g(getString(R.string.sensor_go_to_update_hub)).f(new ListContentLongDialog.e() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.o
            @Override // com.tplink.iot.widget.ListContentLongDialog.e
            public final void dismiss() {
                this.f45473a.Fh(parentDeviceIDMD5);
            }
        }).d(Collections.singletonList(baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getDeviceName() : "")).create().show();
    }

    private void Sh() {
        final FirmwareDownloadState firmwareDownloadStateU = this.f45420z.U();
        if (!this.f45420z.f0() || firmwareDownloadStateU == null) {
            this.f45420z.s0();
            Ph(3);
            this.f45412p.setProgressModeAndTextParams(0, String.format(getString(R.string.fw_downloading_prefix), "0%"));
        } else {
            this.f45420z.t0().u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.g
                @Override // df0.a
                public final void run() throws Exception {
                    this.f45464a.Hh(firmwareDownloadStateU);
                }
            }).m(new df0.g() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.i
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f45467a.Ih((Throwable) obj);
                }
            }).C();
            this.f45412p.setModeAndTextParams(2, getString(R.string.fw_installing));
            Ph(5);
        }
        uo.l.e();
    }

    private void Th() {
        this.f45420z.W().observe(this, new a());
        this.f45420z.d0().observe(this, new b());
        this.f45420z.S().observe(this, new c());
        this.f45420z.X().observe(this, new d());
        this.f45420z.M().observe(this, new e());
        this.f45420z.a0().observe(this, new Observer() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f45469a.yh((p20.a) obj);
            }
        });
        this.f45420z.c0().observe(this, new Observer() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f45470a.zh((zy.n) obj);
            }
        });
        this.f45420z.Z().observe(this, new Observer() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f45471a.xh((p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Uh(FirmwareDownloadState firmwareDownloadState) {
        if (firmwareDownloadState != null) {
            int status = firmwareDownloadState.getStatus();
            if (status == 0) {
                if (this.f45419y == 3) {
                    Ph(4);
                }
            } else {
                if (status != 1 && status != 2) {
                    if (status != 3) {
                        return;
                    }
                    Mh(firmwareDownloadState.getUpgradeTime() + firmwareDownloadState.getRebootTime());
                    return;
                }
                this.f45412p.setProgressModeAndTextParams(firmwareDownloadState.getDownloadProgress(), String.format(getString(R.string.fw_downloading_prefix), firmwareDownloadState.getDownloadProgress() + "%"));
                this.mHandler.postDelayed(new f(), 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Vh(ThingFirmware thingFirmware) {
        if (thingFirmware != null) {
            this.f45413q.setText(thingFirmware.getFwVer());
            this.f45405d.setText(thingFirmware.getReleaseNote());
        }
    }

    private void Wh(boolean z11) {
        this.f45418x.setVisibility(z11 ? 0 : 8);
    }

    private void vh() {
        f0.w(this);
        this.f45420z.H();
    }

    private void wh() {
        int i11 = this.f45419y;
        if (i11 == 3 || i11 == 5) {
            new TPMaterialDialogV2.Builder(this).g(8, 8).setMessage(R.string.fw_downloading_background_hint).o(R.string.share_device_share_device_got_it, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasadevicescommon.iotcommon.view.j
                @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                public final void onClick(View view) {
                    this.f45468a.Bh(view);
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
                Rh();
            }
        } else {
            IoTFirmwareUpdateViewModel ioTFirmwareUpdateViewModel = this.f45420z;
            if (ioTFirmwareUpdateViewModel.f58635o) {
                ioTFirmwareUpdateViewModel.I();
            } else {
                Sh();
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
        qb0.a.q("KasaFirmwareUpdate", "handleRealTimeBatteryInfoResult");
        if (nVar == null) {
            return;
        }
        int iB = nVar.b();
        if (iB == 10) {
            qb0.a.q("KasaFirmwareUpdate", "handleRealTimeBatteryInfoResult detecting");
            f0.w(this);
            return;
        }
        if (iB != 20) {
            if (iB == 30) {
                qb0.a.q("KasaFirmwareUpdate", "handleRealTimeBatteryInfoResult fail");
                f0.A(this, R.string.common_operation_failed);
                return;
            }
            return;
        }
        if (nVar.a() == null) {
            qb0.a.q("KasaFirmwareUpdate", "handleRealTimeBatteryInfoResult null result");
            f0.A(this, R.string.common_operation_failed);
            return;
        }
        qb0.a.q("KasaFirmwareUpdate", "handleRealTimeBatteryInfoResult finish rtBatteryInfo: " + xc0.b.k(nVar.a()));
        f0.j();
        if (!nVar.a().getAllowUpgrade()) {
            Qh();
        } else {
            qb0.a.q("KasaFirmwareUpdate", "handleRealTimeBatteryInfoResult startDownload");
            Sh();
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
        setContentView(R.layout.activity_kasa_iot_firmware_update);
        StatusBarUtils.m(this, R.color.grey_97);
        this.A = getIntent().getStringExtra("device_id_md5");
        this.B = getIntent().getBooleanExtra("FromSubGSetupExtra", false);
        this.f45420z = (IoTFirmwareUpdateViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.A)).get(IoTFirmwareUpdateViewModel.class);
        Ah();
        Th();
        Ph(1);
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
