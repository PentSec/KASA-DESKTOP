package com.tplink.iot.view.iotcommon;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.debug.device.DeviceDebugActivity;
import com.tplink.iot.viewmodel.iotcommon.IoTDeviceInfoViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.DeviceTimeInfo;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class IoTDeviceInfoActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ItemSettingLayout f50953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ItemSettingLayout f50954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ItemSettingLayout f50955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ItemSettingLayout f50956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ItemSettingLayout f50957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ItemSettingLayout f50958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ItemSettingLayout f50959g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f50960i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private IoTDeviceInfoViewModel f50961k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LocalIoTBaseDevice f50962o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f50963p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f50964q;

    class a implements Observer<DeviceTimeInfo> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DeviceTimeInfo deviceTimeInfo) {
            if (IoTDeviceInfoActivity.this.f50961k.f58600a.get() == 1) {
                if (deviceTimeInfo == null) {
                    IoTDeviceInfoActivity.this.f50953a.setVisibility(8);
                } else if (TextUtils.isEmpty(deviceTimeInfo.getRegion())) {
                    IoTDeviceInfoActivity.this.f50953a.setVisibility(8);
                } else {
                    IoTDeviceInfoActivity.this.f50953a.setVisibility(0);
                    IoTDeviceInfoActivity.this.f50953a.setItemInfo(deviceTimeInfo.getRegion());
                }
            }
        }
    }

    private void ih() {
        setToolbarTitle(getString(R.string.device_info));
        ItemSettingLayout itemSettingLayout = (ItemSettingLayout) findViewById(R.id.item_timezone);
        this.f50953a = itemSettingLayout;
        itemSettingLayout.setVisibility(8);
        this.f50954b = (ItemSettingLayout) findViewById(R.id.item_wifi_network);
        this.f50955c = (ItemSettingLayout) findViewById(R.id.item_model);
        this.f50956d = (ItemSettingLayout) findViewById(R.id.item_ip_address);
        this.f50957e = (ItemSettingLayout) findViewById(R.id.item_mac_address);
        this.f50958f = (ItemSettingLayout) findViewById(R.id.item_hardware);
        this.f50959g = (ItemSettingLayout) findViewById(R.id.item_fw_version);
        TextView itemRightTextView = this.f50954b.getItemRightTextView();
        this.f50960i = itemRightTextView;
        itemRightTextView.setVisibility(0);
        this.f50960i.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotcommon.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f51024a.kh(view);
            }
        });
    }

    private boolean jh() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kh(View view) {
        this.f50963p = !this.f50963p;
        LocalIoTBaseDevice localIoTBaseDevice = this.f50962o;
        if (localIoTBaseDevice != null) {
            q.z(this, this.f50960i, Integer.valueOf(localIoTBaseDevice.getSignalLevel()), this.f50962o.getRssi(), this.f50963p);
        }
    }

    private void mh() {
        this.f50961k.r().observe(this, new Observer() { // from class: com.tplink.iot.view.iotcommon.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f51025a.lh((BaseALIoTDevice) obj);
            }
        });
        this.f50961k.s().observe(this, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: nh, reason: merged with bridge method [inline-methods] */
    public void lh(BaseALIoTDevice baseALIoTDevice) {
        if (!(baseALIoTDevice instanceof ALIoTDevice) || baseALIoTDevice.getLocalIoTDevice() == null) {
            return;
        }
        LocalIoTBaseDevice localIoTBaseDevice = (LocalIoTBaseDevice) baseALIoTDevice.getLocalIoTDevice();
        this.f50962o = localIoTBaseDevice;
        if (this.f50961k.f58600a.get() >= 2) {
            if (TextUtils.isEmpty(localIoTBaseDevice.getRegion())) {
                this.f50953a.setVisibility(8);
            } else {
                this.f50953a.setVisibility(0);
                this.f50953a.setItemInfo(localIoTBaseDevice.getRegion());
            }
        }
        this.f50954b.setItemInfo(localIoTBaseDevice.getSsid());
        q.z(this, this.f50960i, Integer.valueOf(localIoTBaseDevice.getSignalLevel()), localIoTBaseDevice.getRssi(), this.f50963p);
        if (localIoTBaseDevice.getModel() == null || !localIoTBaseDevice.getModel().contains("TL")) {
            this.f50955c.setItemInfo("Tapo " + localIoTBaseDevice.getModel());
        } else {
            this.f50955c.setItemInfo(localIoTBaseDevice.getModel());
        }
        this.f50956d.setItemInfo(localIoTBaseDevice.getIp());
        this.f50957e.setItemInfo(q.b(localIoTBaseDevice.getMac()));
        this.f50958f.setItemInfo(localIoTBaseDevice.getHwVer());
        this.f50959g.setItemInfo(localIoTBaseDevice.getFwVer());
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_iot_device_info);
        String stringExtra = getIntent().getStringExtra("device_id_md5");
        this.f50961k = (IoTDeviceInfoViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, stringExtra)).get(IoTDeviceInfoViewModel.class);
        this.f50964q = stringExtra;
        ih();
        mh();
        this.f50961k.t();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (!jh()) {
            return super.onCreateOptionsMenu(menu);
        }
        getMenuInflater().inflate(R.menu.menu_developer, menu);
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (!jh() || menuItem.getItemId() != R.id.item_develop) {
            return super.onOptionsItemSelected(menuItem);
        }
        gotoActivityByDeviceIdMD5(DeviceDebugActivity.class, this.f50964q);
        return true;
    }
}
