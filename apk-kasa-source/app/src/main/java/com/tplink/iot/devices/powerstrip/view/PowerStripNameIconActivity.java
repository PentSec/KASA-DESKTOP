package com.tplink.iot.devices.powerstrip.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.databinding.ActivityPowerStripNameIconBinding;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripSettingsViewModel;
import com.tplink.iot.view.iotcommon.IoTSettingAvatarActivity;
import com.tplink.iot.view.iotcommon.IoTSettingNameActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;

/* JADX INFO: loaded from: classes4.dex */
public class PowerStripNameIconActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PowerStripSettingsViewModel f40732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActivityPowerStripNameIconBinding f40733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private BaseALIoTDevice f40734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f40735d = "";

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void fh(BaseALIoTDevice baseALIoTDevice) {
        this.f40734c = baseALIoTDevice;
        hh();
    }

    public static void gh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) PowerStripNameIconActivity.class);
        intent.putExtra("device_id_md5", str);
        context.startActivity(intent);
    }

    private void hh() {
        BaseALIoTDevice baseALIoTDevice = this.f40734c;
        if (baseALIoTDevice == null) {
            return;
        }
        this.f40733b.f28836c.setItemInfo(q.f(this, baseALIoTDevice));
        this.f40733b.f28837d.setImageResource(z.e(baseALIoTDevice));
    }

    private void initData() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f40735d = intent.getStringExtra("device_id_md5");
        }
    }

    private void initDataBinding() {
        this.f40733b.d(this);
    }

    private void subscribeToViewModel() {
        this.f40732a.J().observe(this, new Observer() { // from class: com.tplink.iot.devices.powerstrip.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f40776a.fh((BaseALIoTDevice) obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.item_avatar) {
            gotoActivityByDeviceIdMD5(IoTSettingAvatarActivity.class, this.f40735d);
        } else {
            if (id2 != R.id.item_name) {
                return;
            }
            gotoActivityByDeviceIdMD5(IoTSettingNameActivity.class, this.f40735d);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f40733b = (ActivityPowerStripNameIconBinding) DataBindingUtil.setContentView(this, R.layout.activity_power_strip_name_icon);
        initData();
        this.f40732a = (PowerStripSettingsViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, this.f40735d)).get(PowerStripSettingsViewModel.class);
        initDataBinding();
        subscribeToViewModel();
        setToolbarTitle(getString(R.string.name_and_icon));
    }
}
