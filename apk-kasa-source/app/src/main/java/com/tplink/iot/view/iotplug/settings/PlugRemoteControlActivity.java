package com.tplink.iot.view.iotplug.settings;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.iot.viewmodel.iotplug.PlugSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class PlugRemoteControlActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PlugSettingViewModel f51587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BaseALIoTDevice f51588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f51589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPSwitchCompat f51590d;

    class a implements TPSwitchCompat.a {
        a() {
        }

        @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
        public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
            if (!z12 || z11) {
                return;
            }
            PlugRemoteControlActivity.this.ph();
        }
    }

    class b implements TPMaterialDialogV2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f51592a;

        b(boolean z11) {
            this.f51592a = z11;
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            if (this.f51592a) {
                PlugRemoteControlActivity.this.eh();
            } else {
                PlugRemoteControlActivity.this.rh();
            }
        }
    }

    class c implements TPMaterialDialogV2.d {
        c() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            PlugRemoteControlActivity.this.f51590d.setChecked(true);
        }
    }

    class d implements Observer<BaseALIoTDevice> {
        d() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable BaseALIoTDevice baseALIoTDevice) {
            if (baseALIoTDevice != null) {
                PlugRemoteControlActivity.this.f51588b = baseALIoTDevice;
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
                PlugRemoteControlActivity.this.oh();
            } else {
                PlugRemoteControlActivity.this.gotoMainActivity();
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
                PlugRemoteControlActivity.this.oh();
            } else {
                PlugRemoteControlActivity.this.gotoMainActivity();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eh() {
        f0.w(this);
        this.f51587a.o(this.f51589c);
    }

    private int lh() {
        BaseALIoTDevice baseALIoTDevice = this.f51588b;
        if (baseALIoTDevice == null || baseALIoTDevice.getDeviceManagerInfo() == null || this.f51588b.getDeviceManagerInfo().getUserInfo() == null) {
            return 0;
        }
        return this.f51588b.getDeviceManagerInfo().getUserInfo().size() - 1;
    }

    private void mh() {
        setToolbarTitle(getString(R.string.pse_remote_control));
        TextView textView = (TextView) findViewById(R.id.item_info);
        if (nh()) {
            textView.setText(getString(R.string.pse_remote_control_disable_user_tips));
        } else {
            textView.setText(getString(R.string.pse_disable_remote_control_disable));
        }
        TPSwitchCompat tPSwitchCompat = (TPSwitchCompat) findViewById(R.id.switch_remote_control);
        this.f51590d = tPSwitchCompat;
        tPSwitchCompat.setChecked(true);
        this.f51590d.setOnSwitchCheckedChangeListener(new a());
    }

    private boolean nh() {
        BaseALIoTDevice baseALIoTDevice = this.f51588b;
        return baseALIoTDevice != null && baseALIoTDevice.isUserRoleTypeDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oh() {
        this.f51590d.setChecked(true);
        f0.C(this, getString(R.string.common_operation_failed));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ph() {
        String string;
        boolean zNh = nh();
        if (zNh) {
            string = getString(R.string.pse_disable_remote_control_warn_dialog_content);
        } else {
            int iLh = lh();
            if (iLh <= 0) {
                string = getString(R.string.pse_disable_remote_control_dialog_no_user_disable);
            } else if (iLh == 1) {
                string = getString(R.string.pse_disable_remote_control_dialog_disable, iLh + "");
            } else {
                string = getString(R.string.pse_disable_remote_control_dialog_users_disable, iLh + "");
            }
        }
        new TPMaterialDialogV2.Builder(this).j(string).l(R.string.pse_cancel, R.color.common_iot_light_black, new c()).o(R.string.pse_disable, R.color.common_iot_main_blue, new b(zNh)).g(8, 8).setCancelable(false).c(false).create().show();
    }

    private void qh() {
        this.f51587a.y().observe(this, new d());
        this.f51587a.w().observe(this, new e());
        this.f51587a.M().observe(this, new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rh() {
        f0.w(this);
        this.f51587a.N(this.f51589c);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_plug_remote_control);
        this.f51589c = getIntent().getStringExtra("device_id_md5");
        this.f51587a = (PlugSettingViewModel) ViewModelProviders.of(this, new IoTViewModelFactory(this, this.f51589c)).get(PlugSettingViewModel.class);
        mh();
        qh();
    }
}
