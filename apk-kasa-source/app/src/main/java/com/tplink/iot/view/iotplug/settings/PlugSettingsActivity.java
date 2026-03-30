package com.tplink.iot.view.iotplug.settings;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.y;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.devicefeature.autooff.AutoOffFeature;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.iot.view.group.device.DeviceShowGroupListActivity;
import com.tplink.iot.view.iotcommon.IoTDeviceInfoActivity;
import com.tplink.iot.view.iotcommon.IoTFirmwareUpdateActivity;
import com.tplink.iot.view.iotcommon.IoTSettingAvatarActivity;
import com.tplink.iot.view.iotcommon.IoTSettingLocationSelectActivity;
import com.tplink.iot.view.iotcommon.IoTSettingNameActivity;
import com.tplink.iot.view.iotplug.settings.led.LedStatusActivity;
import com.tplink.iot.viewmodel.iotplug.PlugSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.LedInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.PowerProtectionConfig;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumPowerOnState;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class PlugSettingsActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f51621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f51622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ItemSettingLayout f51623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ItemSettingLayout f51624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ItemSettingLayout f51625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ItemSettingLayout f51626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ItemSettingLayout f51627g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ItemSettingLayout f51628i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ItemSettingLayout f51629k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ItemSettingLayout f51630o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ItemInfoLayout f51631p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f51632q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private PlugSettingViewModel f51633r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private BaseALIoTDevice f51634s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f51635v = true;

    class a implements Observer<IoTPlugDevice> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable IoTPlugDevice ioTPlugDevice) {
            PlugSettingsActivity.this.Mh(ioTPlugDevice);
        }
    }

    class b implements Observer<ThingFirmware> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingFirmware thingFirmware) {
            if (thingFirmware != null) {
                PlugSettingsActivity.this.f51625e.setNotificationVisible(thingFirmware.isNeedToUpgrade());
            }
        }
    }

    class c implements Observer<LedInfoBean> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable LedInfoBean ledInfoBean) {
            PlugSettingsActivity.this.Kh(ledInfoBean);
        }
    }

    class d implements Observer<BaseALIoTDevice> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable BaseALIoTDevice baseALIoTDevice) {
            if (baseALIoTDevice != null) {
                PlugSettingsActivity.this.f51634s = baseALIoTDevice;
                PlugSettingsActivity.this.f51624d.setItemInfo(y.l(PlugSettingsActivity.this.f51634s));
                PlugSettingsActivity.this.Lh(baseALIoTDevice);
                PlugSettingsActivity plugSettingsActivity = PlugSettingsActivity.this;
                plugSettingsActivity.Fh(plugSettingsActivity.f51634s);
            }
        }
    }

    class e implements Observer<n<CloudResult<Void>>> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<CloudResult<Void>> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 0) {
                PlugSettingsActivity.this.Eh();
            } else {
                PlugSettingsActivity.this.gotoMainActivity();
            }
        }
    }

    class f implements Observer<n<Void>> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<Void> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 0) {
                PlugSettingsActivity.this.Eh();
            } else {
                PlugSettingsActivity.this.gotoMainActivity();
            }
        }
    }

    class g implements Observer<PowerProtectionConfig> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(PowerProtectionConfig powerProtectionConfig) {
            PlugSettingsActivity plugSettingsActivity;
            int i11;
            if (powerProtectionConfig != null) {
                ItemSettingLayout itemSettingLayout = PlugSettingsActivity.this.f51629k;
                if (powerProtectionConfig.getEnabled()) {
                    plugSettingsActivity = PlugSettingsActivity.this;
                    i11 = R.string.common_on;
                } else {
                    plugSettingsActivity = PlugSettingsActivity.this;
                    i11 = R.string.common_off;
                }
                itemSettingLayout.setItemInfo(plugSettingsActivity.getString(i11));
            }
        }
    }

    class h implements Observer<List<GroupInfo>> {
        h() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            PlugSettingsActivity.this.f51630o.setItemInfo(PlugSettingsActivity.this.f51633r.z(list, PlugSettingsActivity.this.f51632q) + "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ah() {
        this.f51631p.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ pf0.j Bh() {
        runOnUiThread(new Runnable() { // from class: com.tplink.iot.view.iotplug.settings.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f51656a.Ah();
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ pf0.j Ch() {
        Jh();
        return pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ pf0.j Dh() {
        ih();
        return pf0.j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Eh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return;
        }
        if (!so.a.j(baseALIoTDevice.getDeviceIdMD5())) {
            this.f51630o.setEnabled(false);
            this.f51630o.setAlpha(0.5f);
            return;
        }
        if (!baseALIoTDevice.isSupportIoTCloud() || baseALIoTDevice.getCloudIoTDevice() == null || baseALIoTDevice.isUserRoleTypeDevice()) {
            this.f51622b.setEnabled(false);
            this.f51623c.setEnabled(false);
            this.f51624d.setEnabled(false);
            this.f51625e.setEnabled(false);
            this.f51626f.setEnabled(false);
            this.f51627g.setEnabled(false);
            this.f51629k.setEnabled(false);
            this.f51622b.setAlpha(0.5f);
            this.f51623c.setAlpha(0.5f);
            this.f51624d.setAlpha(0.5f);
            this.f51625e.setAlpha(0.5f);
            this.f51626f.setAlpha(0.5f);
            this.f51627g.setAlpha(0.5f);
            this.f51629k.setAlpha(0.5f);
        } else {
            this.f51622b.setEnabled(true);
            this.f51623c.setEnabled(true);
            this.f51624d.setEnabled(true);
            this.f51625e.setEnabled(true);
            this.f51626f.setEnabled(true);
            this.f51627g.setEnabled(true);
            this.f51629k.setEnabled(true);
            this.f51622b.setAlpha(1.0f);
            this.f51623c.setAlpha(1.0f);
            this.f51624d.setAlpha(1.0f);
            this.f51625e.setAlpha(1.0f);
            this.f51626f.setAlpha(1.0f);
            this.f51627g.setAlpha(1.0f);
            this.f51629k.setAlpha(1.0f);
        }
        if (baseALIoTDevice.isUserRoleTypeDevice()) {
            this.f51628i.setEnabled(false);
            this.f51628i.setAlpha(0.5f);
            this.f51629k.setEnabled(false);
            this.f51629k.setAlpha(0.5f);
        } else {
            this.f51628i.setEnabled(true);
            this.f51628i.setAlpha(1.0f);
            this.f51629k.setEnabled(true);
            this.f51629k.setAlpha(1.0f);
        }
        if (baseALIoTDevice.isSupportIoTCloud()) {
            this.f51630o.setEnabled(true);
            this.f51630o.setAlpha(1.0f);
        } else {
            this.f51630o.setEnabled(false);
            this.f51630o.setAlpha(0.5f);
        }
    }

    private void Gh() {
        BaseALIoTDevice baseALIoTDevice = this.f51634s;
        com.tplink.iot.devicecommon.utils.c.b(baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : "", getSupportFragmentManager(), new yf0.a() { // from class: com.tplink.iot.view.iotplug.settings.f
            @Override // yf0.a
            public final Object invoke() {
                return this.f51655a.Ch();
            }
        });
    }

    private void Hh() {
        BaseALIoTDevice baseALIoTDevice = this.f51634s;
        com.tplink.iot.devicecommon.utils.c.b(baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : "", getSupportFragmentManager(), new yf0.a() { // from class: com.tplink.iot.view.iotplug.settings.d
            @Override // yf0.a
            public final Object invoke() {
                return this.f51653a.Dh();
            }
        });
    }

    private void Ih() {
        this.f51633r.J().observe(this, new a());
        this.f51633r.E().observe(this, new b());
        this.f51633r.H().observe(this, new c());
        this.f51633r.y().observe(this, new d());
        this.f51633r.w().observe(this, new e());
        this.f51633r.M().observe(this, new f());
        this.f51633r.L().observe(this, new g());
        this.f51633r.F().observe(this, new h());
    }

    private void Jh() {
        f0.w(this);
        this.f51633r.N(this.f51632q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh(LedInfoBean ledInfoBean) {
        if (ledInfoBean != null) {
            String ledRule = ledInfoBean.getLedRule();
            if (TextUtils.equals(ledRule, "never")) {
                this.f51626f.setItemInfo(getString(R.string.status_off));
            } else if (TextUtils.equals(ledRule, "night_mode")) {
                this.f51626f.setItemInfo(getString(R.string.led_night_mode));
            } else {
                this.f51626f.setItemInfo(getString(R.string.setting_auto));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Lh(@NonNull BaseALIoTDevice baseALIoTDevice) {
        this.f51621a.setImageResource(y.o(EnumIoTAvatarType.fromString(baseALIoTDevice.getDeviceIcon()), baseALIoTDevice.getDeviceModel(), baseALIoTDevice.getSpecs()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Mh(IoTPlugDevice ioTPlugDevice) {
        if (ioTPlugDevice != null) {
            this.f51623c.setItemInfo(q.g(this, EnumDeviceType.TAPO_PLUG.getDeviceType(), this.f51633r.A()));
            this.f51625e.setItemInfo(ioTPlugDevice.getFwVer());
            DefaultStatesBean defaultStates = ioTPlugDevice.getDefaultStates();
            if (defaultStates == null || EnumPowerOnState.LAST_STATES.getType().equals(defaultStates.getType())) {
                this.f51627g.setItemInfo(getString(R.string.last_on_state));
                return;
            }
            if (defaultStates.getLightState() == null) {
                this.f51627g.setItemInfo(getString(R.string.last_on_state));
            } else if (defaultStates.getLightState().isOn()) {
                this.f51627g.setItemInfo(getString(R.string.status_on));
            } else {
                this.f51627g.setItemInfo(getString(R.string.status_off));
            }
        }
    }

    private void ih() {
        f0.w(this);
        this.f51633r.o(this.f51632q);
    }

    private void wh() {
        tq.b.b(this.f51633r.f58850p, new yf0.a() { // from class: com.tplink.iot.view.iotplug.settings.e
            @Override // yf0.a
            public final Object invoke() {
                return this.f51654a.Bh();
            }
        });
    }

    private void xh() {
        BaseALIoTDevice baseALIoTDevice = this.f51634s;
        if (baseALIoTDevice != null) {
            String deviceId = baseALIoTDevice.getDeviceId();
            if (TextUtils.isEmpty(deviceId)) {
                return;
            }
            DeviceShowGroupListActivity.sh(this, deviceId);
        }
    }

    private void yh() {
        setToolbarTitle(R.string.common_device_settings);
        this.f51621a = (ImageView) findViewById(R.id.plug_avatar);
        this.f51623c = (ItemSettingLayout) findViewById(R.id.item_name);
        this.f51624d = (ItemSettingLayout) findViewById(R.id.item_location);
        this.f51625e = (ItemSettingLayout) findViewById(R.id.item_fw_version);
        this.f51626f = (ItemSettingLayout) findViewById(R.id.item_led);
        this.f51631p = (ItemInfoLayout) findViewById(R.id.item_user_manual);
        this.f51626f.setItemInfo(getString(R.string.status_on));
        ItemSettingLayout itemSettingLayout = (ItemSettingLayout) findViewById(R.id.item_power_on_again);
        this.f51627g = itemSettingLayout;
        itemSettingLayout.setItemInfo(getString(R.string.last_on_state));
        Button button = (Button) findViewById(R.id.btn_remove);
        View viewFindViewById = findViewById(R.id.item_remote_control);
        this.f51628i = (ItemSettingLayout) findViewById(R.id.item_auto_off);
        this.f51629k = (ItemSettingLayout) findViewById(R.id.item_power_protection);
        View viewFindViewById2 = findViewById(R.id.item_avatar);
        this.f51622b = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        this.f51623c.setOnClickListener(this);
        this.f51624d.setOnClickListener(this);
        this.f51625e.setOnClickListener(this);
        this.f51626f.setOnClickListener(this);
        this.f51631p.setOnClickListener(this);
        this.f51627g.setOnClickListener(this);
        this.f51629k.setOnClickListener(this);
        button.setOnClickListener(this);
        findViewById(R.id.item_device_info).setOnClickListener(this);
        this.f51626f.setVisibility(so.a.m(this.f51632q) ? 0 : 8);
        this.f51627g.setVisibility(so.a.i(this.f51632q) ? 0 : 8);
        this.f51629k.setVisibility(so.a.h(this.f51632q, EnumIoTComponent.POWER_PROTECTION) ? 0 : 8);
        viewFindViewById.setVisibility(so.a.c(this.f51632q) ? 0 : 8);
        viewFindViewById.setOnClickListener(this);
        AutoOffFeature.j(this, this.f51632q, this.f51628i);
        ItemSettingLayout itemSettingLayout2 = (ItemSettingLayout) findViewById(R.id.item_group);
        this.f51630o = itemSettingLayout2;
        itemSettingLayout2.setOnClickListener(this);
    }

    private boolean zh() {
        BaseALIoTDevice baseALIoTDevice = this.f51634s;
        return baseALIoTDevice != null && baseALIoTDevice.isUserRoleTypeDevice();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_remove /* 2131362504 */:
                if (!zh()) {
                    Gh();
                } else {
                    Hh();
                }
                break;
            case R.id.item_avatar /* 2131364674 */:
                gotoActivityByDeviceIdMD5(IoTSettingAvatarActivity.class, this.f51632q);
                break;
            case R.id.item_device_info /* 2131364714 */:
                gotoActivityByDeviceIdMD5(IoTDeviceInfoActivity.class, this.f51632q);
                break;
            case R.id.item_fw_version /* 2131364742 */:
                gotoActivityByDeviceIdMD5(IoTFirmwareUpdateActivity.class, this.f51632q);
                break;
            case R.id.item_group /* 2131364745 */:
                xh();
                break;
            case R.id.item_led /* 2131364760 */:
                LedStatusActivity.ph(this, this.f51632q);
                break;
            case R.id.item_location /* 2131364771 */:
                BaseALIoTDevice baseALIoTDevice = this.f51634s;
                if (baseALIoTDevice != null && baseALIoTDevice.isSupportIoTCloud()) {
                    IoTSettingLocationSelectActivity.mh(this, this.f51634s.getDeviceId());
                } else {
                    gotoActivityByDeviceIdMD5(PlugSettingLocationActivity.class, this.f51632q);
                }
                break;
            case R.id.item_name /* 2131364784 */:
                gotoActivityByDeviceIdMD5(IoTSettingNameActivity.class, this.f51632q);
                break;
            case R.id.item_power_on_again /* 2131364808 */:
                gotoActivityByDeviceIdMD5(PlugSettingPowerOnAgainActivity.class, this.f51632q);
                break;
            case R.id.item_power_protection /* 2131364809 */:
                gotoActivityByDeviceIdMD5(PowerProtectionActivity.class, this.f51632q);
                break;
            case R.id.item_remote_control /* 2131364815 */:
                gotoActivityByDeviceIdMD5(PlugRemoteControlActivity.class, this.f51632q);
                break;
            case R.id.item_user_manual /* 2131364902 */:
                AboutWebActivity.lh(this, this.f51633r.f58850p);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_plug_settings);
        this.f51632q = getIntent().getStringExtra("device_id_md5");
        this.f51633r = (PlugSettingViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f51632q)).get(PlugSettingViewModel.class);
        yh();
        Ih();
        wh();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f51633r.B();
        if (so.a.m(this.f51632q)) {
            this.f51633r.G();
        }
        if (so.a.h(this.f51632q, EnumIoTComponent.POWER_PROTECTION)) {
            this.f51633r.K();
            this.f51633r.I();
        }
        if (this.f51635v) {
            this.f51633r.D();
            this.f51635v = false;
        }
    }
}
