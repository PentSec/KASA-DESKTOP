package com.tplink.iot.view.bulb.settings;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.iot.view.group.device.DeviceShowGroupListActivity;
import com.tplink.iot.view.iotcommon.IoTDeviceInfoActivity;
import com.tplink.iot.view.iotcommon.IoTFirmwareUpdateActivity;
import com.tplink.iot.view.iotcommon.IoTSettingAvatarActivity;
import com.tplink.iot.view.iotcommon.IoTSettingLocationSelectActivity;
import com.tplink.iot.view.iotcommon.IoTSettingNameActivity;
import com.tplink.iot.viewmodel.iotbulb.BulbSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtapoiotnetwork.bean.bulb.IoTBulbDevice;
import com.tplink.libtpnetwork.enumerate.EnumBulbAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;
import pf0.j;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class BulbSettingsActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f49470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f49471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f49472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f49473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ItemSettingLayout f49474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ItemSettingLayout f49475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ItemSettingLayout f49476g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ItemSettingLayout f49477i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ItemInfoLayout f49478k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f49479o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f49480p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BulbSettingViewModel f49481q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private BaseALIoTDevice f49482r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f49483s = true;

    class a implements Observer<IoTBulbDevice> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable IoTBulbDevice ioTBulbDevice) {
            BulbSettingsActivity.this.Kh(ioTBulbDevice);
        }
    }

    class b implements Observer<BaseALIoTDevice> {
        b() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable BaseALIoTDevice baseALIoTDevice) {
            BulbSettingsActivity.this.f49482r = baseALIoTDevice;
            if (BulbSettingsActivity.this.f49482r != null) {
                BulbSettingsActivity.this.f49475f.setItemInfo(q.o(BulbSettingsActivity.this.f49482r));
                if (!BulbSettingsActivity.this.f49482r.isSupportIoTCloud() || BulbSettingsActivity.this.f49482r.getCloudIoTDevice() == null || BulbSettingsActivity.this.f49482r.isUserRoleTypeDevice()) {
                    BulbSettingsActivity.this.f49472c.setEnabled(false);
                    BulbSettingsActivity.this.f49474e.setEnabled(false);
                    BulbSettingsActivity.this.f49475f.setEnabled(false);
                    BulbSettingsActivity.this.f49479o.setEnabled(false);
                    BulbSettingsActivity.this.f49476g.setEnabled(false);
                    BulbSettingsActivity.this.f49473d.setEnabled(false);
                    BulbSettingsActivity.this.f49472c.setAlpha(0.5f);
                    BulbSettingsActivity.this.f49474e.setAlpha(0.5f);
                    BulbSettingsActivity.this.f49475f.setAlpha(0.5f);
                    BulbSettingsActivity.this.f49479o.setAlpha(0.5f);
                    BulbSettingsActivity.this.f49476g.setAlpha(0.5f);
                    BulbSettingsActivity.this.f49473d.setAlpha(0.5f);
                } else {
                    BulbSettingsActivity.this.f49472c.setEnabled(true);
                    BulbSettingsActivity.this.f49474e.setEnabled(true);
                    BulbSettingsActivity.this.f49475f.setEnabled(true);
                    BulbSettingsActivity.this.f49479o.setEnabled(true);
                    BulbSettingsActivity.this.f49476g.setEnabled(true);
                    BulbSettingsActivity.this.f49473d.setEnabled(true);
                    BulbSettingsActivity.this.f49472c.setAlpha(1.0f);
                    BulbSettingsActivity.this.f49474e.setAlpha(1.0f);
                    BulbSettingsActivity.this.f49475f.setAlpha(1.0f);
                    BulbSettingsActivity.this.f49479o.setAlpha(1.0f);
                    BulbSettingsActivity.this.f49476g.setAlpha(1.0f);
                    BulbSettingsActivity.this.f49473d.setAlpha(1.0f);
                }
                if (!BulbSettingsActivity.this.f49482r.isSupportIoTCloud() || BulbSettingsActivity.this.f49482r.getCloudIoTDevice() == null) {
                    BulbSettingsActivity.this.f49477i.setEnabled(false);
                    BulbSettingsActivity.this.f49477i.setAlpha(0.5f);
                } else {
                    BulbSettingsActivity.this.f49477i.setEnabled(true);
                    BulbSettingsActivity.this.f49477i.setAlpha(1.0f);
                }
            }
        }
    }

    class d implements Observer<n<CloudResult<Void>>> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<CloudResult<Void>> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 0) {
                BulbSettingsActivity.this.Fh();
            } else {
                BulbSettingsActivity.this.gotoMainActivity();
            }
        }
    }

    class e implements Observer<n<Void>> {
        e() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable n<Void> nVar) {
            f0.j();
            if (nVar == null || nVar.b() != 0) {
                BulbSettingsActivity.this.Fh();
            } else {
                BulbSettingsActivity.this.gotoMainActivity();
            }
        }
    }

    class f implements Observer<ThingFirmware> {
        f() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ThingFirmware thingFirmware) {
            BulbSettingsActivity.this.f49471b.setVisibility((thingFirmware == null || !thingFirmware.isNeedToUpgrade()) ? 8 : 0);
        }
    }

    class g implements Observer<List<GroupInfo>> {
        g() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<GroupInfo> list) {
            BulbSettingsActivity.this.f49477i.setItemInfo(BulbSettingsActivity.this.f49481q.B(list, BulbSettingsActivity.this.f49480p) + "");
        }
    }

    private boolean Ah() {
        BaseALIoTDevice baseALIoTDevice = this.f49482r;
        return baseALIoTDevice != null && baseALIoTDevice.isUserRoleTypeDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh() {
        this.f49478k.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ j Ch() {
        runOnUiThread(new Runnable() { // from class: wu.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f92299a.Bh();
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ j Dh() {
        Jh();
        return j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ j Eh() {
        ih();
        return j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh() {
        f0.C(this, getString(R.string.common_operation_failed));
    }

    private void Gh() {
        BaseALIoTDevice baseALIoTDevice = this.f49482r;
        com.tplink.iot.devicecommon.utils.c.b(baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : "", getSupportFragmentManager(), new yf0.a() { // from class: wu.a
            @Override // yf0.a
            public final Object invoke() {
                return this.f92296a.Dh();
            }
        });
    }

    private void Hh() {
        BaseALIoTDevice baseALIoTDevice = this.f49482r;
        com.tplink.iot.devicecommon.utils.c.b(baseALIoTDevice != null ? baseALIoTDevice.getDeviceId() : "", getSupportFragmentManager(), new yf0.a() { // from class: wu.c
            @Override // yf0.a
            public final Object invoke() {
                return this.f92298a.Eh();
            }
        });
    }

    private void Ih() {
        this.f49481q.A().observe(this, new a());
        this.f49481q.y().observe(this, new b());
        this.f49481q.z().observe(this, new c());
        this.f49481q.w().observe(this, new d());
        this.f49481q.K().observe(this, new e());
        this.f49481q.F().observe(this, new f());
        this.f49481q.G().observe(this, new g());
    }

    private void Jh() {
        f0.w(this);
        this.f49481q.O(this.f49480p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Kh(IoTBulbDevice ioTBulbDevice) {
        if (ioTBulbDevice != null) {
            this.f49470a.setImageResource(com.tplink.iot.Utils.iot.a.f(EnumBulbAvatarType.fromString(ioTBulbDevice.getAvatar()), ioTBulbDevice.getModel()));
            this.f49474e.setItemInfo(q.g(this, EnumDeviceType.TAPO_BULB.getDeviceType(), this.f49481q.C()));
            if (ioTBulbDevice.getDefaultStates() == null || ioTBulbDevice.getDefaultStates().getBrightness() == null) {
                return;
            }
            if (TextUtils.equals(ioTBulbDevice.getDefaultStates().getBrightness().getType(), "custom")) {
                this.f49476g.setItemInfo(String.format("%s%%", String.valueOf(ioTBulbDevice.getDefaultStates().getBrightness().getValue())));
            } else {
                this.f49476g.setItemInfo(getString(R.string.last_on_state));
            }
        }
    }

    private void ih() {
        f0.w(this);
        this.f49481q.o(this.f49480p);
    }

    private void xh() {
        tq.b.b(this.f49481q.f58580r, new yf0.a() { // from class: wu.b
            @Override // yf0.a
            public final Object invoke() {
                return this.f92297a.Ch();
            }
        });
    }

    private void yh() {
        BaseALIoTDevice baseALIoTDevice = this.f49482r;
        if (baseALIoTDevice != null) {
            String deviceId = baseALIoTDevice.getDeviceId();
            if (TextUtils.isEmpty(deviceId)) {
                return;
            }
            DeviceShowGroupListActivity.sh(this, deviceId);
        }
    }

    private void zh() {
        setToolbarTitle(R.string.common_device_settings);
        this.f49470a = (ImageView) findViewById(R.id.plug_avatar);
        this.f49472c = findViewById(R.id.item_avatar);
        this.f49474e = (ItemSettingLayout) findViewById(R.id.item_name);
        this.f49475f = (ItemSettingLayout) findViewById(R.id.item_location);
        this.f49477i = (ItemSettingLayout) findViewById(R.id.item_group);
        this.f49478k = (ItemInfoLayout) findViewById(R.id.item_user_manual);
        this.f49479o = findViewById(R.id.item_brightness_preset);
        this.f49476g = (ItemSettingLayout) findViewById(R.id.item_default_state);
        this.f49473d = findViewById(R.id.item_firmware);
        this.f49471b = (ImageView) findViewById(R.id.iv_fw_red_point);
        Button button = (Button) findViewById(R.id.btn_remove);
        findViewById(R.id.item_avatar).setOnClickListener(this);
        this.f49474e.setOnClickListener(this);
        this.f49475f.setOnClickListener(this);
        this.f49477i.setOnClickListener(this);
        this.f49478k.setOnClickListener(this);
        this.f49479o.setOnClickListener(this);
        this.f49476g.setOnClickListener(this);
        findViewById(R.id.item_device_info).setOnClickListener(this);
        this.f49473d.setOnClickListener(this);
        button.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_remove /* 2131362504 */:
                if (!Ah()) {
                    Gh();
                } else {
                    Hh();
                }
                break;
            case R.id.item_avatar /* 2131364674 */:
                gotoActivityByDeviceIdMD5(IoTSettingAvatarActivity.class, this.f49480p);
                break;
            case R.id.item_brightness_preset /* 2131364682 */:
                gotoActivityByDeviceIdMD5(BulbBrightnessPresetActivity.class, this.f49480p);
                break;
            case R.id.item_default_state /* 2131364706 */:
                gotoActivityByDeviceIdMD5(BulbDefaultStateActivity.class, this.f49480p);
                break;
            case R.id.item_device_info /* 2131364714 */:
                gotoActivityByDeviceIdMD5(IoTDeviceInfoActivity.class, this.f49480p);
                break;
            case R.id.item_firmware /* 2131364735 */:
                gotoActivityByDeviceIdMD5(IoTFirmwareUpdateActivity.class, this.f49480p);
                break;
            case R.id.item_group /* 2131364745 */:
                yh();
                break;
            case R.id.item_location /* 2131364771 */:
                BaseALIoTDevice baseALIoTDevice = this.f49482r;
                if (baseALIoTDevice != null && baseALIoTDevice.getLocalIoTDevice() != null) {
                    IoTSettingLocationSelectActivity.mh(this, this.f49482r.getDeviceId());
                    break;
                }
                break;
            case R.id.item_name /* 2131364784 */:
                gotoActivityByDeviceIdMD5(IoTSettingNameActivity.class, this.f49480p);
                break;
            case R.id.item_user_manual /* 2131364902 */:
                AboutWebActivity.lh(this, this.f49481q.f58580r);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_bulb_settings);
        this.f49480p = getIntent().getStringExtra("device_id_md5");
        this.f49481q = (BulbSettingViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f49480p)).get(BulbSettingViewModel.class);
        zh();
        Ih();
        xh();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f49481q.D();
        this.f49481q.J();
        if (this.f49483s) {
            this.f49481q.E();
            this.f49483s = false;
        }
    }

    class c implements Observer<List<Integer>> {
        c() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Integer> list) {
        }
    }
}
