package com.tplink.iot.kasadevices.tapoplug.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.kasadevices.common.view.TapoIoTDeviceInfoCommonActivity;
import com.tplink.iot.kasadevices.common.view.TapoIoTSettingAvatarActivity;
import com.tplink.iot.kasadevices.common.view.TapoIoTSettingLocationSelectActivity;
import com.tplink.iot.kasadevices.common.view.TapoIoTSettingNameActivity;
import com.tplink.iot.kasadevices.tapoplug.view.autooff.AutoOffFeatureKasaStyle;
import com.tplink.iot.kasadevices.tapoplug.view.ledcontrol.TapoLedStatusKasaStyleActivity;
import com.tplink.iot.kasadevicescommon.iotcommon.view.KasaIoTFirmwareUpdateActivity;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.iot.view.deviceshare.ShareDeviceUserListActivity;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.view.feedback.HelpAndFeedbackActivity;
import com.tplink.iot.view.group.device.DeviceShowGroupListActivity;
import com.tplink.iot.view.iotplug.settings.PlugSettingLocationActivity;
import com.tplink.iot.viewmodel.iotplug.PlugDetailViewModel;
import com.tplink.iot.viewmodel.iotplug.PlugSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedNightModeBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.PowerProtectionConfig;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumPowerOnState;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class TapoPlugSettingsKasaStyleActivity extends BaseActivity implements View.OnClickListener {
    private BaseALIoTDevice A;
    private boolean B = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ItemSettingLayout2 f44950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ItemSettingLayout2 f44951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ItemSettingLayout2 f44952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ItemSettingLayout2 f44953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ItemSettingLayout2 f44954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ItemSettingLayout2 f44955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ItemSettingLayout2 f44956g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ItemSettingLayout2 f44957i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ItemSettingLayout2 f44958k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ItemSettingLayout2 f44959o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TPSwitchCompat f44960p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f44961q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TPSwitchCompat f44962r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ItemSettingLayout2 f44963s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ItemSettingLayout2 f44964v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f44965w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f44966x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private PlugSettingViewModel f44967y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PlugDetailViewModel f44968z;

    class a implements TPSwitchCompat.a {
        a() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (z12) {
                TapoPlugSettingsKasaStyleActivity.this.f44968z.C(z11);
                uo.i.G(TapoPlugSettingsKasaStyleActivity.this.f44966x, z11);
                if (z11) {
                    return;
                }
                TapoPlugSettingsKasaStyleActivity.this.Vh();
            }
        }
    }

    class b implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f44970a;

        b(boolean z11) {
            this.f44970a = z11;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            if (this.f44970a) {
                TapoPlugSettingsKasaStyleActivity.this.ih();
            } else {
                TapoPlugSettingsKasaStyleActivity.this.ai();
            }
        }
    }

    class c implements TPMaterialDialogV2.d {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            TapoPlugSettingsKasaStyleActivity.this.f44960p.setChecked(true);
        }
    }

    class d implements Observer<IoTPlugDevice> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable IoTPlugDevice ioTPlugDevice) {
            TapoPlugSettingsKasaStyleActivity.this.fi(ioTPlugDevice);
        }
    }

    class e implements Observer<ThingFirmware> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingFirmware thingFirmware) {
            if (thingFirmware != null) {
                TapoPlugSettingsKasaStyleActivity.this.f44953d.setNotificationVisible(thingFirmware.isNeedToUpgrade());
            }
        }
    }

    class f implements Observer<LedInfoBean> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LedInfoBean ledInfoBean) {
            TapoPlugSettingsKasaStyleActivity.this.di(ledInfoBean);
        }
    }

    class g implements Observer<BaseALIoTDevice> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable BaseALIoTDevice baseALIoTDevice) {
            if (baseALIoTDevice != null) {
                TapoPlugSettingsKasaStyleActivity.this.A = baseALIoTDevice;
                TapoPlugSettingsKasaStyleActivity.this.f44952c.setRightAnnotationTv(y.l(TapoPlugSettingsKasaStyleActivity.this.A));
                TapoPlugSettingsKasaStyleActivity.this.ei(baseALIoTDevice);
                TapoPlugSettingsKasaStyleActivity tapoPlugSettingsKasaStyleActivity = TapoPlugSettingsKasaStyleActivity.this;
                tapoPlugSettingsKasaStyleActivity.Uh(tapoPlugSettingsKasaStyleActivity.A);
                TapoPlugSettingsKasaStyleActivity tapoPlugSettingsKasaStyleActivity2 = TapoPlugSettingsKasaStyleActivity.this;
                tapoPlugSettingsKasaStyleActivity2.bi(tapoPlugSettingsKasaStyleActivity2.A);
                TapoPlugSettingsKasaStyleActivity tapoPlugSettingsKasaStyleActivity3 = TapoPlugSettingsKasaStyleActivity.this;
                tapoPlugSettingsKasaStyleActivity3.ci(tapoPlugSettingsKasaStyleActivity3.A);
            }
        }
    }

    class h implements Observer<zy.n<CloudResult<Void>>> {
        h() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<CloudResult<Void>> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 0) {
                TapoPlugSettingsKasaStyleActivity.this.Th();
            } else {
                TapoPlugSettingsKasaStyleActivity.this.gotoMainActivity();
            }
        }
    }

    class i implements Observer<zy.n<Void>> {
        i() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable zy.n<Void> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 0) {
                TapoPlugSettingsKasaStyleActivity.this.Th();
            } else {
                TapoPlugSettingsKasaStyleActivity.this.gotoMainActivity();
            }
        }
    }

    class j implements Observer<List<GroupInfo>> {
        j() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            TapoPlugSettingsKasaStyleActivity.this.f44956g.setRightAnnotationTv(TapoPlugSettingsKasaStyleActivity.this.f44967y.z(list, TapoPlugSettingsKasaStyleActivity.this.f44966x) + "");
        }
    }

    class k implements Observer<PowerProtectionConfig> {
        k() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(PowerProtectionConfig powerProtectionConfig) {
            TapoPlugSettingsKasaStyleActivity tapoPlugSettingsKasaStyleActivity;
            int i11;
            if (powerProtectionConfig != null) {
                ItemSettingLayout2 itemSettingLayout2 = TapoPlugSettingsKasaStyleActivity.this.f44957i;
                if (powerProtectionConfig.getEnabled()) {
                    tapoPlugSettingsKasaStyleActivity = TapoPlugSettingsKasaStyleActivity.this;
                    i11 = R.string.common_on;
                } else {
                    tapoPlugSettingsKasaStyleActivity = TapoPlugSettingsKasaStyleActivity.this;
                    i11 = R.string.common_off;
                }
                itemSettingLayout2.setRightAnnotationTv(tapoPlugSettingsKasaStyleActivity.getString(i11));
            }
        }
    }

    class l implements TPSwitchCompat.a {
        l() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (!z12 || z11) {
                return;
            }
            TapoPlugSettingsKasaStyleActivity.this.Wh();
        }
    }

    private void Eh() {
        tq.b.b(this.f44967y.f58850p, new yf0.a() { // from class: com.tplink.iot.kasadevices.tapoplug.view.s
            @Override // yf0.a
            public final Object invoke() {
                return this.f45367a.Qh();
            }
        });
    }

    private String Fh(String str, String str2) {
        return getString(R.string.status_off) + "(" + str + "-" + str2 + ")";
    }

    private String Gh() {
        TCAccountBean tCAccountBeanE;
        return (u10.a.g() == null || u10.a.g().e() == null || (tCAccountBeanE = u10.a.g().e()) == null || tCAccountBeanE.getCloudUserName() == null) ? "" : tCAccountBeanE.getCloudUserName();
    }

    private int Hh() {
        BaseALIoTDevice baseALIoTDevice = this.A;
        if (baseALIoTDevice == null || baseALIoTDevice.getDeviceManagerInfo() == null || this.A.getDeviceManagerInfo().getUserInfo() == null) {
            return 0;
        }
        return this.A.getDeviceManagerInfo().getUserInfo().size() - 1;
    }

    private String Ih(LedInfoBean ledInfoBean) {
        LedNightModeBean nightMode;
        if (TextUtils.equals(ledInfoBean.getLedRule(), "always")) {
            return getString(R.string.kc_vision_mode_auto);
        }
        if (TextUtils.equals(ledInfoBean.getLedRule(), "never")) {
            return getString(R.string.always_off);
        }
        if (TextUtils.equals(ledInfoBean.getLedRule(), "night_mode") && (nightMode = ledInfoBean.getNightMode()) != null) {
            if (TextUtils.equals(nightMode.getNightModeType(), "custom")) {
                return Fh(com.tplink.libbaseui.base.utils.y.a(this, nightMode.getStartTime() == null ? 1200 : this.f44967y.C(nightMode.getStartTime().intValue())), com.tplink.libbaseui.base.utils.y.a(this, nightMode.getEndTime() == null ? 420 : this.f44967y.C(nightMode.getEndTime().intValue())));
            }
            if (TextUtils.equals(nightMode.getNightModeType(), "sunrise_sunset")) {
                return Fh(getString(R.string.sunset), getString(R.string.sunrise));
            }
        }
        return null;
    }

    private void Jh() {
        BaseALIoTDevice baseALIoTDevice = this.A;
        if (baseALIoTDevice != null) {
            String deviceId = baseALIoTDevice.getDeviceId();
            if (TextUtils.isEmpty(deviceId)) {
                return;
            }
            DeviceShowGroupListActivity.sh(this, deviceId);
        }
    }

    private void Kh() {
        if (this.A != null) {
            HelpAndFeedbackActivity.kh(this, com.tplink.libbaseui.base.core.i.a() + getString(R.string.plug_param) + kt.d.a(), getString(R.string.iot_plugs), this.A.getDeviceType(), this.A.getDeviceModel(), EnumFeedbackCategory.PLUG);
        }
    }

    private void Lh() {
        setToolbarTitle(R.string.common_device_settings);
        this.f44950a = (ItemSettingLayout2) findViewById(R.id.item_avatar);
        this.f44951b = (ItemSettingLayout2) findViewById(R.id.item_name);
        this.f44952c = (ItemSettingLayout2) findViewById(R.id.item_location);
        this.f44953d = (ItemSettingLayout2) findViewById(R.id.item_fw_version);
        this.f44954e = (ItemSettingLayout2) findViewById(R.id.item_led);
        this.f44958k = (ItemSettingLayout2) findViewById(R.id.item_user_manual);
        this.f44954e.setRightAnnotationTv(getString(R.string.kc_vision_mode_auto));
        ItemSettingLayout2 itemSettingLayout2 = (ItemSettingLayout2) findViewById(R.id.item_power_on_again);
        this.f44955f = itemSettingLayout2;
        itemSettingLayout2.setRightAnnotationTv(getString(R.string.last_on_state));
        this.f44955f.setBottomLineVisible(this.f44967y.f58854v);
        this.f44957i = (ItemSettingLayout2) findViewById(R.id.item_power_protection);
        Button button = (Button) findViewById(R.id.btn_remove);
        View viewFindViewById = findViewById(R.id.item_remote_control);
        this.f44961q = (TextView) findViewById(R.id.item_info);
        if (Mh()) {
            this.f44961q.setText(getString(R.string.pse_remote_control_disable_user_tips));
        } else {
            this.f44961q.setText(getString(R.string.pse_disable_remote_control_disable));
        }
        TPSwitchCompat tPSwitchCompat = (TPSwitchCompat) findViewById(R.id.switch_remote_control);
        this.f44960p = tPSwitchCompat;
        tPSwitchCompat.setChecked(true);
        this.f44960p.setOnSwitchCheckedChangeListener(new l());
        this.f44959o = (ItemSettingLayout2) findViewById(R.id.item_auto_off);
        this.f44950a.setOnClickListener(this);
        this.f44951b.setOnClickListener(this);
        this.f44952c.setOnClickListener(this);
        this.f44953d.setOnClickListener(this);
        this.f44954e.setOnClickListener(this);
        this.f44958k.setOnClickListener(this);
        this.f44955f.setOnClickListener(this);
        this.f44957i.setOnClickListener(this);
        button.setOnClickListener(this);
        findViewById(R.id.item_device_info).setOnClickListener(this);
        this.f44954e.setVisibility(so.a.m(this.f44966x) ? 0 : 8);
        this.f44955f.setVisibility(so.a.i(this.f44966x) ? 0 : 8);
        this.f44957i.setVisibility(so.a.h(this.f44966x, EnumIoTComponent.POWER_PROTECTION) ? 0 : 8);
        viewFindViewById.setVisibility(so.a.c(this.f44966x) ? 0 : 8);
        AutoOffFeatureKasaStyle.j(this, this.f44966x, this.f44959o);
        ItemSettingLayout2 itemSettingLayout22 = (ItemSettingLayout2) findViewById(R.id.item_group);
        this.f44956g = itemSettingLayout22;
        itemSettingLayout22.setOnClickListener(this);
        TPSwitchCompat tPSwitchCompat2 = (TPSwitchCompat) findViewById(R.id.switch_favorite);
        this.f44962r = tPSwitchCompat2;
        tPSwitchCompat2.setOnSwitchCheckedChangeListener(new a());
        this.f44965w = findViewById(R.id.rl_common_device);
        ItemSettingLayout2 itemSettingLayout23 = (ItemSettingLayout2) findViewById(R.id.item_device_share);
        this.f44963s = itemSettingLayout23;
        itemSettingLayout23.setOnClickListener(this);
        ItemSettingLayout2 itemSettingLayout24 = (ItemSettingLayout2) findViewById(R.id.item_faq_feedback);
        this.f44964v = itemSettingLayout24;
        itemSettingLayout24.setOnClickListener(this);
    }

    private boolean Mh() {
        BaseALIoTDevice baseALIoTDevice = this.A;
        return baseALIoTDevice != null && baseALIoTDevice.isUserRoleTypeDevice();
    }

    private boolean Nh(@NonNull BaseALIoTDevice baseALIoTDevice) {
        return ((baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isSupportIoTCloudComponent()) ? baseALIoTDevice.getThingDevice() == null : baseALIoTDevice.getThingDevice() == null && baseALIoTDevice.getCloudIoTDevice() == null;
    }

    private boolean Oh() {
        BaseALIoTDevice baseALIoTDevice = this.A;
        return baseALIoTDevice != null && baseALIoTDevice.isUserRoleTypeDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ph() {
        this.f44958k.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ pf0.j Qh() {
        runOnUiThread(new Runnable() { // from class: com.tplink.iot.kasadevices.tapoplug.view.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f45368a.Ph();
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ pf0.j Rh() {
        ai();
        return pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ pf0.j Sh() {
        ih();
        return pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Th() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Uh(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        if (!so.a.j(baseALIoTDevice.getDeviceIdMD5())) {
            this.f44956g.setEnabled(false);
            this.f44956g.setAlpha(0.5f);
            return;
        }
        if (baseALIoTDevice.isUserRoleTypeDevice()) {
            this.f44950a.setEnabled(false);
            this.f44951b.setEnabled(false);
            this.f44952c.setEnabled(false);
            this.f44953d.setEnabled(false);
            this.f44954e.setEnabled(false);
            this.f44955f.setEnabled(false);
            this.f44957i.setEnabled(false);
            this.f44950a.setAlpha(0.5f);
            this.f44951b.setAlpha(0.5f);
            this.f44952c.setAlpha(0.5f);
            this.f44953d.setAlpha(0.5f);
            this.f44954e.setAlpha(0.5f);
            this.f44955f.setAlpha(0.5f);
            this.f44957i.setAlpha(0.5f);
        } else {
            this.f44950a.setEnabled(true);
            this.f44951b.setEnabled(true);
            this.f44952c.setEnabled(true);
            this.f44953d.setEnabled(true);
            this.f44954e.setEnabled(true);
            this.f44955f.setEnabled(true);
            this.f44957i.setEnabled(true);
            this.f44950a.setAlpha(1.0f);
            this.f44951b.setAlpha(1.0f);
            this.f44952c.setAlpha(1.0f);
            this.f44953d.setAlpha(1.0f);
            this.f44954e.setAlpha(1.0f);
            this.f44955f.setAlpha(1.0f);
            this.f44957i.setAlpha(1.0f);
        }
        if (Nh(baseALIoTDevice)) {
            this.f44952c.setEnabled(false);
            this.f44952c.setAlpha(0.5f);
            this.f44953d.setEnabled(false);
            this.f44953d.setAlpha(0.5f);
        } else {
            this.f44952c.setEnabled(true);
            this.f44952c.setAlpha(1.0f);
            this.f44953d.setEnabled(true);
            this.f44953d.setAlpha(1.0f);
        }
        if (baseALIoTDevice.isUserRoleTypeDevice()) {
            this.f44959o.setEnabled(false);
            this.f44959o.setAlpha(0.5f);
            this.f44957i.setEnabled(false);
            this.f44957i.setAlpha(0.5f);
        } else {
            this.f44959o.setEnabled(true);
            this.f44959o.setAlpha(1.0f);
            this.f44957i.setEnabled(true);
            this.f44957i.setAlpha(1.0f);
        }
        if (baseALIoTDevice.isSupportIoTCloud()) {
            this.f44956g.setEnabled(true);
            this.f44956g.setAlpha(1.0f);
        } else {
            this.f44956g.setEnabled(false);
            this.f44956g.setAlpha(0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Vh() {
        com.tplink.iot.viewmodel.home.m.s(this, Gh());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wh() {
        String string;
        boolean zMh = Mh();
        if (zMh) {
            string = getString(R.string.pse_disable_remote_control_warn_dialog_content);
        } else {
            int iHh = Hh();
            if (iHh <= 0) {
                string = getString(R.string.pse_disable_remote_control_dialog_no_user_disable);
            } else if (iHh == 1) {
                string = getString(R.string.pse_disable_remote_control_dialog_disable, iHh + "");
            } else {
                string = getString(R.string.pse_disable_remote_control_dialog_users_disable, iHh + "");
            }
        }
        new TPMaterialDialogV2.Builder(this).j(string).l(R.string.pse_cancel, R.color.common_iot_light_black, new c()).o(R.string.pse_disable, R.color.common_iot_main_blue, new b(zMh)).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void Xh() {
        BaseALIoTDevice baseALIoTDevice = this.A;
        ss.d.b(baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : "", getSupportFragmentManager(), new yf0.a() { // from class: com.tplink.iot.kasadevices.tapoplug.view.q
            @Override // yf0.a
            public final Object invoke() {
                return this.f45365a.Rh();
            }
        });
    }

    private void Yh() {
        BaseALIoTDevice baseALIoTDevice = this.A;
        ss.d.b(baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : "", getSupportFragmentManager(), new yf0.a() { // from class: com.tplink.iot.kasadevices.tapoplug.view.r
            @Override // yf0.a
            public final Object invoke() {
                return this.f45366a.Sh();
            }
        });
    }

    private void Zh() {
        this.f44967y.J().observe(this, new d());
        this.f44967y.E().observe(this, new e());
        this.f44967y.H().observe(this, new f());
        this.f44967y.y().observe(this, new g());
        this.f44967y.w().observe(this, new h());
        this.f44967y.M().observe(this, new i());
        this.f44967y.F().observe(this, new j());
        this.f44967y.L().observe(this, new k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ai() {
        f0.w(this);
        this.f44967y.N(this.f44966x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bi(BaseALIoTDevice baseALIoTDevice) {
        this.f44962r.setChecked(baseALIoTDevice.isCommonDevice());
        this.f44963s.setRightAnnotationTv(Integer.toString(Hh()));
        this.f44963s.setVisibility(Oh() ? 8 : 0);
        this.f44965w.setVisibility(so.a.j(this.f44966x) ? 0 : 8);
        if (baseALIoTDevice.isSupportIoTCloud()) {
            this.f44962r.setEnabled(true);
            this.f44965w.setAlpha(1.0f);
        } else {
            this.f44962r.setEnabled(false);
            this.f44965w.setAlpha(0.5f);
        }
        if (Nh(baseALIoTDevice) || Oh()) {
            this.f44963s.setEnabled(false);
            this.f44963s.setAlpha(0.5f);
        } else {
            this.f44963s.setEnabled(true);
            this.f44963s.setAlpha(1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ci(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice.isTapoRemodelKasaPlug()) {
            this.f44963s.setVisibility(8);
            this.f44964v.setVisibility(8);
            this.f44965w.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void di(LedInfoBean ledInfoBean) {
        if (ledInfoBean != null) {
            this.f44954e.setRightAnnotationTv(Ih(ledInfoBean));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ei(@NonNull BaseALIoTDevice baseALIoTDevice) {
        this.f44950a.setRightImage(y.o(EnumIoTAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getSpecs()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fi(IoTPlugDevice ioTPlugDevice) {
        if (ioTPlugDevice != null) {
            this.f44951b.setRightAnnotationTv(com.tplink.iot.Utils.iot.q.g(this, EnumDeviceType.TAPO_PLUG.getDeviceType(), this.f44967y.A()));
            DefaultStatesBean defaultStates = ioTPlugDevice.getDefaultStates();
            if (defaultStates == null || EnumPowerOnState.LAST_STATES.getType().equals(defaultStates.getType())) {
                this.f44955f.setRightAnnotationTv(getString(R.string.last_on_state));
                return;
            }
            if (defaultStates.getLightState() == null) {
                this.f44955f.setRightAnnotationTv(getString(R.string.last_on_state));
            } else if (defaultStates.getLightState().isOn()) {
                this.f44955f.setRightAnnotationTv(getString(R.string.status_on));
            } else {
                this.f44955f.setRightAnnotationTv(getString(R.string.status_off));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ih() {
        f0.w(this);
        this.f44967y.o(this.f44966x);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_remove /* 2131362504 */:
                if (!Mh()) {
                    Xh();
                } else {
                    Yh();
                }
                break;
            case R.id.item_avatar /* 2131364674 */:
                gotoActivityByDeviceIdMD5(TapoIoTSettingAvatarActivity.class, this.f44966x);
                uo.i.S();
                break;
            case R.id.item_device_info /* 2131364714 */:
                gotoActivityByDeviceIdMD5(TapoIoTDeviceInfoCommonActivity.class, this.f44966x);
                break;
            case R.id.item_device_share /* 2131364716 */:
                BaseALIoTDevice baseALIoTDevice = this.A;
                if (baseALIoTDevice != null) {
                    ShareDeviceUserListActivity.uh(this, baseALIoTDevice.getDeviceIdMD5());
                }
                uo.i.T();
                break;
            case R.id.item_faq_feedback /* 2131364732 */:
                Kh();
                uo.i.F();
                break;
            case R.id.item_fw_version /* 2131364742 */:
                gotoActivityByDeviceIdMD5(KasaIoTFirmwareUpdateActivity.class, this.f44966x);
                break;
            case R.id.item_group /* 2131364745 */:
                Jh();
                break;
            case R.id.item_led /* 2131364760 */:
                TapoLedStatusKasaStyleActivity.nh(this, this.f44966x);
                break;
            case R.id.item_location /* 2131364771 */:
                BaseALIoTDevice baseALIoTDevice2 = this.A;
                if (baseALIoTDevice2 != null && baseALIoTDevice2.isSupportIoTCloud()) {
                    TapoIoTSettingLocationSelectActivity.mh(this, this.A.getDeviceId());
                } else {
                    gotoActivityByDeviceIdMD5(PlugSettingLocationActivity.class, this.f44966x);
                }
                break;
            case R.id.item_name /* 2131364784 */:
                gotoActivityByDeviceIdMD5(TapoIoTSettingNameActivity.class, this.f44966x);
                break;
            case R.id.item_power_on_again /* 2131364808 */:
                gotoActivityByDeviceIdMD5(TapoPlugSettingPowerOnAgainKasaStyleActivity.class, this.f44966x);
                break;
            case R.id.item_power_protection /* 2131364809 */:
                gotoActivityByDeviceIdMD5(PowerProtectionKasaStyleActivity.class, this.f44966x);
                break;
            case R.id.item_user_manual /* 2131364902 */:
                AboutWebActivity.lh(this, this.f44967y.f58850p);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_plug_settings_kasa_style);
        com.tplink.iot.view.quicksetup.base.j.P(this, findViewById(R.id.toolbar));
        this.f44966x = getIntent().getStringExtra("device_id_md5");
        this.f44967y = (PlugSettingViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f44966x)).get(PlugSettingViewModel.class);
        this.f44968z = (PlugDetailViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f44966x)).get(PlugDetailViewModel.class);
        Lh();
        Zh();
        Eh();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f44967y.B();
        if (so.a.m(this.f44966x)) {
            this.f44967y.G();
        }
        if (so.a.h(this.f44966x, EnumIoTComponent.POWER_PROTECTION)) {
            this.f44967y.K();
            this.f44967y.I();
        }
        if (this.B) {
            this.f44967y.D();
            this.B = false;
        }
    }
}
