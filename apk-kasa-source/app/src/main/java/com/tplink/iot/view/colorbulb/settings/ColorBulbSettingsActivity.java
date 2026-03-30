package com.tplink.iot.view.colorbulb.settings;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.view.group.device.DeviceShowGroupListActivity;
import com.tplink.iot.view.iotcommon.IoTDeviceInfoActivity;
import com.tplink.iot.view.iotcommon.IoTFirmwareUpdateActivity;
import com.tplink.iot.view.iotcommon.IoTSettingAvatarActivity;
import com.tplink.iot.view.iotcommon.IoTSettingLocationSelectActivity;
import com.tplink.iot.view.iotcommon.IoTSettingNameActivity;
import com.tplink.iot.viewmodel.iotbulb.BulbSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtapoiotnetwork.bean.bulb.IoTBulbDevice;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.colorbulb.OnOffGraduallyBean;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;
import pf0.j;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class ColorBulbSettingsActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f49808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f49809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f49810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f49811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ItemSettingLayout f49812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ItemSettingLayout f49813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ItemSettingLayout f49814g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ItemSettingLayout f49815i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f49816k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TPSwitchCompat f49817o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f49818p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BulbSettingViewModel f49819q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private BaseALIoTDevice f49820r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f49821s = true;

    class a implements Observer<IoTBulbDevice> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable IoTBulbDevice ioTBulbDevice) {
            ColorBulbSettingsActivity.this.Ih(ioTBulbDevice);
        }
    }

    class b implements Observer<BaseALIoTDevice> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable BaseALIoTDevice baseALIoTDevice) {
            ColorBulbSettingsActivity.this.f49820r = baseALIoTDevice;
            if (ColorBulbSettingsActivity.this.f49820r != null) {
                ColorBulbSettingsActivity.this.f49813f.setItemInfo(q.o(ColorBulbSettingsActivity.this.f49820r));
                if (!ColorBulbSettingsActivity.this.f49820r.isSupportIoTCloud() || ColorBulbSettingsActivity.this.f49820r.getCloudIoTDevice() == null || ColorBulbSettingsActivity.this.f49820r.isUserRoleTypeDevice()) {
                    ColorBulbSettingsActivity.this.f49810c.setEnabled(false);
                    ColorBulbSettingsActivity.this.f49812e.setEnabled(false);
                    ColorBulbSettingsActivity.this.f49813f.setEnabled(false);
                    ColorBulbSettingsActivity.this.f49814g.setEnabled(false);
                    ColorBulbSettingsActivity.this.f49811d.setEnabled(false);
                    ColorBulbSettingsActivity.this.f49816k.setEnabled(false);
                    ColorBulbSettingsActivity.this.f49817o.setEnabled(false);
                    ColorBulbSettingsActivity.this.f49810c.setAlpha(0.5f);
                    ColorBulbSettingsActivity.this.f49812e.setAlpha(0.5f);
                    ColorBulbSettingsActivity.this.f49813f.setAlpha(0.5f);
                    ColorBulbSettingsActivity.this.f49814g.setAlpha(0.5f);
                    ColorBulbSettingsActivity.this.f49811d.setAlpha(0.5f);
                    ColorBulbSettingsActivity.this.f49816k.setAlpha(0.5f);
                } else {
                    ColorBulbSettingsActivity.this.f49810c.setEnabled(true);
                    ColorBulbSettingsActivity.this.f49812e.setEnabled(true);
                    ColorBulbSettingsActivity.this.f49813f.setEnabled(true);
                    ColorBulbSettingsActivity.this.f49814g.setEnabled(true);
                    ColorBulbSettingsActivity.this.f49811d.setEnabled(true);
                    ColorBulbSettingsActivity.this.f49816k.setEnabled(true);
                    ColorBulbSettingsActivity.this.f49817o.setEnabled(true);
                    ColorBulbSettingsActivity.this.f49810c.setAlpha(1.0f);
                    ColorBulbSettingsActivity.this.f49812e.setAlpha(1.0f);
                    ColorBulbSettingsActivity.this.f49813f.setAlpha(1.0f);
                    ColorBulbSettingsActivity.this.f49814g.setAlpha(1.0f);
                    ColorBulbSettingsActivity.this.f49811d.setAlpha(1.0f);
                    ColorBulbSettingsActivity.this.f49816k.setAlpha(1.0f);
                }
                if (!ColorBulbSettingsActivity.this.f49820r.isSupportIoTCloud() || ColorBulbSettingsActivity.this.f49820r.getCloudIoTDevice() == null) {
                    ColorBulbSettingsActivity.this.f49815i.setEnabled(false);
                    ColorBulbSettingsActivity.this.f49815i.setAlpha(0.5f);
                } else {
                    ColorBulbSettingsActivity.this.f49815i.setEnabled(true);
                    ColorBulbSettingsActivity.this.f49815i.setAlpha(1.0f);
                }
            }
        }
    }

    class c implements Observer<n<CloudResult<Void>>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<CloudResult<Void>> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 0) {
                ColorBulbSettingsActivity.this.Dh();
            } else {
                ColorBulbSettingsActivity.this.gotoMainActivity();
            }
        }
    }

    class d implements Observer<n<Void>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<Void> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 0) {
                ColorBulbSettingsActivity.this.Dh();
            } else {
                ColorBulbSettingsActivity.this.gotoMainActivity();
            }
        }
    }

    class e implements Observer<ThingFirmware> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingFirmware thingFirmware) {
            ColorBulbSettingsActivity.this.f49809b.setVisibility((thingFirmware == null || !thingFirmware.isNeedToUpgrade()) ? 8 : 0);
        }
    }

    class f implements Observer<OnOffGraduallyBean> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable OnOffGraduallyBean onOffGraduallyBean) {
            if (onOffGraduallyBean != null) {
                ColorBulbSettingsActivity.this.f49817o.setChecked(onOffGraduallyBean.isEnable());
            }
        }
    }

    class g implements Observer<List<GroupInfo>> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            ColorBulbSettingsActivity.this.f49815i.setItemInfo(ColorBulbSettingsActivity.this.f49819q.B(list, ColorBulbSettingsActivity.this.f49818p) + "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ah(CompoundButton compoundButton, boolean z11, boolean z12) {
        if (z12) {
            this.f49819q.N(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ j Bh() {
        Hh();
        return j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ j Ch() {
        hh();
        return j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    private void Eh() {
        BaseALIoTDevice baseALIoTDevice = this.f49820r;
        com.tplink.iot.devicecommon.utils.c.b(baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : "", getSupportFragmentManager(), new yf0.a() { // from class: cv.b
            @Override // yf0.a
            public final Object invoke() {
                return this.f74067a.Bh();
            }
        });
    }

    private void Fh() {
        BaseALIoTDevice baseALIoTDevice = this.f49820r;
        com.tplink.iot.devicecommon.utils.c.b(baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : "", getSupportFragmentManager(), new yf0.a() { // from class: cv.c
            @Override // yf0.a
            public final Object invoke() {
                return this.f74068a.Ch();
            }
        });
    }

    private void Gh() {
        this.f49819q.A().observe(this, new a());
        this.f49819q.y().observe(this, new b());
        this.f49819q.w().observe(this, new c());
        this.f49819q.K().observe(this, new d());
        this.f49819q.F().observe(this, new e());
        this.f49819q.I().observe(this, new f());
        this.f49819q.G().observe(this, new g());
    }

    private void Hh() {
        f0.w(this);
        this.f49819q.O(this.f49818p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ih(IoTBulbDevice ioTBulbDevice) {
        if (ioTBulbDevice != null) {
            this.f49808a.setImageResource(com.tplink.iot.Utils.iot.a.f(EnumBulbAvatarType.fromString(ioTBulbDevice.getAvatar()), ioTBulbDevice.getModel()));
            this.f49812e.setItemInfo(q.g(this, EnumDeviceType.TAPO_BULB.getDeviceType(), this.f49819q.C()));
            if (ioTBulbDevice.getDefaultStates() == null) {
                this.f49814g.setItemInfo(getString(R.string.last_on_state));
            } else if (TextUtils.equals(ioTBulbDevice.getDefaultStates().getType(), "custom")) {
                this.f49814g.setItemInfo(getString(R.string.common_custom));
            } else {
                this.f49814g.setItemInfo(getString(R.string.last_on_state));
            }
        }
    }

    private void hh() {
        f0.w(this);
        this.f49819q.o(this.f49818p);
    }

    private void xh() {
        BaseALIoTDevice baseALIoTDevice = this.f49820r;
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
        this.f49808a = (ImageView) findViewById(R.id.plug_avatar);
        this.f49810c = findViewById(R.id.item_avatar);
        this.f49812e = (ItemSettingLayout) findViewById(R.id.item_name);
        this.f49813f = (ItemSettingLayout) findViewById(R.id.item_location);
        this.f49815i = (ItemSettingLayout) findViewById(R.id.item_group);
        this.f49814g = (ItemSettingLayout) findViewById(R.id.item_default_state);
        this.f49816k = findViewById(R.id.item_on_off_gradually);
        this.f49817o = (TPSwitchCompat) findViewById(R.id.switch_gradually);
        this.f49811d = findViewById(R.id.item_firmware);
        this.f49809b = (ImageView) findViewById(R.id.iv_fw_red_point);
        Button button = (Button) findViewById(R.id.btn_remove);
        findViewById(R.id.item_avatar).setOnClickListener(this);
        this.f49812e.setOnClickListener(this);
        this.f49813f.setOnClickListener(this);
        this.f49815i.setOnClickListener(this);
        this.f49814g.setOnClickListener(this);
        findViewById(R.id.item_device_info).setOnClickListener(this);
        this.f49811d.setOnClickListener(this);
        button.setOnClickListener(this);
        this.f49817o.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: cv.a
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                this.f74066a.Ah(compoundButton, z11, z12);
            }
        });
    }

    private boolean zh() {
        BaseALIoTDevice baseALIoTDevice = this.f49820r;
        return baseALIoTDevice != null && baseALIoTDevice.isUserRoleTypeDevice();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_remove /* 2131362504 */:
                if (!zh()) {
                    Eh();
                } else {
                    Fh();
                }
                break;
            case R.id.item_avatar /* 2131364674 */:
                gotoActivityByDeviceIdMD5(IoTSettingAvatarActivity.class, this.f49818p);
                break;
            case R.id.item_default_state /* 2131364706 */:
                gotoActivityByDeviceIdMD5(ColorBulbDefaultStateActivity.class, this.f49818p);
                break;
            case R.id.item_device_info /* 2131364714 */:
                gotoActivityByDeviceIdMD5(IoTDeviceInfoActivity.class, this.f49818p);
                break;
            case R.id.item_firmware /* 2131364735 */:
                gotoActivityByDeviceIdMD5(IoTFirmwareUpdateActivity.class, this.f49818p);
                break;
            case R.id.item_group /* 2131364745 */:
                xh();
                break;
            case R.id.item_location /* 2131364771 */:
                BaseALIoTDevice baseALIoTDevice = this.f49820r;
                if (baseALIoTDevice != null && baseALIoTDevice.getLocalIoTDevice() != null) {
                    IoTSettingLocationSelectActivity.mh(this, this.f49820r.getDeviceId());
                    break;
                }
                break;
            case R.id.item_name /* 2131364784 */:
                gotoActivityByDeviceIdMD5(IoTSettingNameActivity.class, this.f49818p);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_color_bulb_settings);
        this.f49818p = getIntent().getStringExtra("device_id_md5");
        this.f49819q = (BulbSettingViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f49818p)).get(BulbSettingViewModel.class);
        yh();
        Gh();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f49819q.D();
        this.f49819q.H();
        if (this.f49821s) {
            this.f49819q.E();
            this.f49821s = false;
        }
    }
}
