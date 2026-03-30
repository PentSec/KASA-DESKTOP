package com.tplink.iot.view.quicksetup.plug.powerstrip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.bulb.utils.QuickSetupInfoBundle;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.iot.view.quicksetup.common.SetupSuccessActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.quicksetup.bulb.BulbQuickSetupViewModel;
import com.tplink.iot.viewmodel.quicksetup.powerstrip.PowerStripQuickSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import uo.s;
import zy.n;

/* JADX INFO: loaded from: classes5.dex */
public class PowerStripQuickSetupActivity extends BaseActivity implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BulbQuickSetupViewModel f56447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PowerStripQuickSetupViewModel f56448b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f56450d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private QuickSetupInfoBundle f56449c = new QuickSetupInfoBundle();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f56451e = true;

    @NonNull
    private String fh() {
        String deviceIdMD5 = this.f56449c.getDeviceIdMD5();
        return deviceIdMD5 != null ? deviceIdMD5 : "";
    }

    @NonNull
    private Fragment gh(String str) {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(str);
        if (fragmentFindFragmentByTag != null) {
            qb0.a.d("enterFragmentFound", str);
            return fragmentFindFragmentByTag;
        }
        str.hashCode();
        switch (str) {
            case "PowerStripCustomizeFragment":
                return new PowerStripCustomizeFragment();
            case "PowerStripSetupNameFragment":
                return new PowerStripSetupNameFragment();
            case "PowerStripSetupLocationFragment":
                return new PowerStripSetupLocationFragment();
            case "PowerStripCustomLocationFragment":
                return new PowerStripCustomLocationFragment();
            case "PowerStripSetupAvatarFragment":
                return new PowerStripSetupAvatarFragment();
            case "PowerStripFinishSetupFragment":
                return new PowerStripFinishSetupFragment();
            default:
                return new Fragment();
        }
    }

    private void hh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56449c = (QuickSetupInfoBundle) extras.getSerializable("quick_setup_bundle");
    }

    private void ih(boolean z11) {
        CommonQuickSetupBean commonQuickSetupBean = new CommonQuickSetupBean(fh(), this.f56449c.getComponentResult());
        commonQuickSetupBean.setFromQuickDiscovery(this.f56449c.isFromQuickDiscovery());
        SetupSuccessActivity.oh(this, commonQuickSetupBean, null, this.f56449c.getOnboardingStartTime());
        kh(z11);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jh(n nVar) {
        f0.j();
        ih(nVar == null || nVar.b() != 0);
    }

    private void kh(boolean z11) {
        if (z11) {
            s.z(this.f56449c.getDeviceType(), this.f56449c.getDeviceModel(), this.f56449c.getDeviceIdMD5());
        } else {
            s.A(this.f56449c.getDeviceType(), this.f56449c.getDeviceModel(), this.f56449c.getDeviceIdMD5());
        }
    }

    public static void lh(Context context, QuickSetupInfoBundle quickSetupInfoBundle) {
        Intent intent = new Intent(context, (Class<?>) PowerStripQuickSetupActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("quick_setup_bundle", quickSetupInfoBundle);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void subscribeToViewModel() {
        this.f56448b.y().observe(this, new Observer() { // from class: com.tplink.iot.view.quicksetup.plug.powerstrip.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f56475a.jh((n) obj);
            }
        });
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Le() {
        this.f56451e = false;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Od(String str, Bundle bundle) {
        this.f56451e = true;
        Fragment fragmentGh = gh(str);
        fragmentGh.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right).replace(R.id.fragment_container, fragmentGh, str).addToBackStack(null).commit();
    }

    public void mh() {
        f0.w(this);
        this.f56448b.E(this.f56450d);
        if (this.f56450d) {
            this.f56448b.F();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f56451e) {
            super.onBackPressed();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_power_strip_quick_setup);
        hh();
        this.f56450d = j.e0(this.f56449c);
        BulbQuickSetupViewModel bulbQuickSetupViewModel = (BulbQuickSetupViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, fh())).get(BulbQuickSetupViewModel.class);
        this.f56447a = bulbQuickSetupViewModel;
        bulbQuickSetupViewModel.i1(this.f56449c.getDeviceModel());
        PowerStripQuickSetupViewModel powerStripQuickSetupViewModel = (PowerStripQuickSetupViewModel) new ViewModelProvider(this, new IoTViewModelFactory(this, fh())).get(PowerStripQuickSetupViewModel.class);
        this.f56448b = powerStripQuickSetupViewModel;
        powerStripQuickSetupViewModel.I(this.f56449c);
        this.f56448b.K(this.f56449c.getDeviceModel());
        subscribeToViewModel();
        Od("PowerStripCustomizeFragment", null);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void f8(String str) {
    }
}
