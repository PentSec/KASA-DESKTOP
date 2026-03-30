package com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.customizeicon.CustomizeIconFragment;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.settingsetup.SettingSetupFlowOrderResolver;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.List;
import qk.d;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class MultiOutletSettingSetupActivity extends AbstractMvpActivity<Object, qk.b> implements on.a, com.tplink.hellotp.ui.mvp.c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f19420x = pn.a.a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f19421y = MultiOutletSettingSetupActivity.class.getSimpleName();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f19422k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f19423o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SettingSetupFlowOrderResolver f19424p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f19425q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f19426r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private FragmentManager.OnBackStackChangedListener f19427s = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.settingsetup.a f19428v = new b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private d f19429w = new c();

    class a implements FragmentManager.OnBackStackChangedListener {
        a() {
        }

        @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
        public void onBackStackChanged() {
            int backStackEntryCount = MultiOutletSettingSetupActivity.this.getSupportFragmentManager().getBackStackEntryCount();
            boolean z11 = MultiOutletSettingSetupActivity.this.f19425q > backStackEntryCount;
            r.a(MultiOutletSettingSetupActivity.f19421y, "BackStack count lastKnown = " + MultiOutletSettingSetupActivity.this.f19425q + " latest = " + backStackEntryCount);
            MultiOutletSettingSetupActivity.this.f19425q = backStackEntryCount;
            LifecycleOwner lifecycleOwnerMh = MultiOutletSettingSetupActivity.this.Mh();
            if (lifecycleOwnerMh == null || !z11) {
                return;
            }
            try {
                if (lifecycleOwnerMh instanceof on.b) {
                    ((on.b) lifecycleOwnerMh).X();
                }
            } catch (ClassCastException e11) {
                r.b(MultiOutletSettingSetupActivity.f19421y, Log.getStackTraceString(e11));
            }
        }
    }

    class b implements com.tplink.hellotp.features.onboarding.settingsetup.a {
        b() {
        }

        @Override // com.tplink.hellotp.features.onboarding.settingsetup.a
        public void a(DeviceContext deviceContext) {
            if (deviceContext != null) {
                ((TPActivity) MultiOutletSettingSetupActivity.this).f10589a.c().i0(deviceContext);
            }
            int iIh = MultiOutletSettingSetupActivity.this.Ih();
            if (MultiOutletSettingSetupActivity.this.Oh(iIh)) {
                MultiOutletSettingSetupActivity.this.Fh();
            } else if (MultiOutletSettingSetupActivity.this.Qh() && iIh == 0) {
                MultiOutletSettingSetupActivity.this.Jh();
            } else {
                MultiOutletSettingSetupActivity.this.Rh();
            }
        }
    }

    class c implements d {
        c() {
        }

        @Override // qk.d
        public void a(int i11) {
            MultiOutletSettingSetupActivity.this.f19426r = i11;
            MultiOutletSettingSetupActivity.this.Rh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh() {
        while (Ph()) {
            getSupportFragmentManager().popBackStackImmediate();
        }
    }

    private com.tplink.hellotp.features.onboarding.b Hh() {
        if (getIntent() == null) {
            return null;
        }
        return com.tplink.hellotp.features.onboarding.d.a(getIntent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Ih() {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
        if (fragmentFindFragmentById == null) {
            return -1;
        }
        try {
            int iIndexOf = Lh().indexOf(fragmentFindFragmentById.getTag());
            if (iIndexOf < 0) {
                return -1;
            }
            return iIndexOf;
        } catch (IndexOutOfBoundsException e11) {
            r.b(f19421y, r.d(e11));
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Jh() {
        getPresenter().U4(qk.a.a(this.f10589a.c().x(this.f19423o), getResources()), td0.c.o(zd0.a.t(this.f10589a)));
        Sh();
        finish();
    }

    private String Kh() {
        return Lh().get(0);
    }

    private List<String> Lh() {
        return this.f19424p.a(this.f19423o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Fragment Mh() {
        if (getSupportFragmentManager().getBackStackEntryCount() == 1) {
            return getSupportFragmentManager().findFragmentByTag(Kh());
        }
        return null;
    }

    private void Nh() {
        getSupportFragmentManager().addOnBackStackChangedListener(this.f19427s);
        String strKh = Kh();
        L2(Th(strKh), strKh);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Oh(int i11) {
        return i11 + 1 >= Lh().size();
    }

    private boolean Ph() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Qh() {
        if (DeviceRegistry.SmartPlug.HS300.equals(this.f19423o.getModel()) || DeviceRegistry.SmartPlug.KP303.equals(this.f19423o.getModel())) {
            return true;
        }
        return qk.a.d(this.f10589a.c().x(this.f19423o));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Rh() {
        String str = Lh().get(Ih() + 1);
        Fragment fragmentTh = Th(str);
        if (fragmentTh == null) {
            return;
        }
        L2(fragmentTh, str);
    }

    private void Sh() {
        Intent intent = new Intent();
        com.tplink.hellotp.features.onboarding.d.c(intent, this.f19422k);
        setResult(-1, intent);
    }

    private Fragment Th(String str) {
        Bundle bundle = new Bundle();
        if (this.f19423o == null) {
            return null;
        }
        List<DeviceContext> listX = this.f10589a.c().x(this.f19423o);
        if (AbstractMultiOutletSettingOverviewFragment.f19413p.equals(str)) {
            bundle.putSerializable(AbstractMultiOutletSettingOverviewFragment.f19414q, (DeviceContextImpl) this.f19423o);
            AbstractMultiOutletSettingOverviewFragment abstractMultiOutletSettingOverviewFragmentLd = (DeviceRegistry.SmartPlug.HS300.equalsIgnoreCase(this.f19423o.getModel()) || DeviceRegistry.SmartPlug.KP303.equalsIgnoreCase(this.f19423o.getModel())) ? SmartPowerStripSettingOverviewFragment.Ld(bundle) : SmartPlugTwoOutletSettingOverviewFragment.Od(bundle);
            abstractMultiOutletSettingOverviewFragmentLd.Ed(this.f19428v);
            abstractMultiOutletSettingOverviewFragmentLd.Gd(this.f19429w);
            return abstractMultiOutletSettingOverviewFragmentLd;
        }
        if (MultiOutletSetDeviceNameFragment.L.equals(str)) {
            MultiOutletSetDeviceNameFragment multiOutletSetDeviceNameFragmentVe = MultiOutletSetDeviceNameFragment.Ve(listX.get(this.f19426r), this.f19426r);
            multiOutletSetDeviceNameFragmentVe.re(this.f19428v);
            return multiOutletSetDeviceNameFragmentVe;
        }
        if (!CustomizeIconFragment.I.equals(str)) {
            return null;
        }
        bundle.putSerializable("EXTRA_KEY_DEVICE_CONTEXT", (DeviceContextImpl) listX.get(this.f19426r));
        bundle.putInt(CustomizeIconFragment.L, this.f19426r);
        CustomizeIconFragment customizeIconFragmentLe = CustomizeIconFragment.Le(bundle);
        customizeIconFragmentLe.qf(this.f19428v);
        return customizeIconFragmentLe;
    }

    public static void Uh(Activity activity, com.tplink.hellotp.features.onboarding.b bVar) {
        Vh(activity, bVar, null);
    }

    public static void Vh(Activity activity, com.tplink.hellotp.features.onboarding.b bVar, OnboardingFlowControlState onboardingFlowControlState) {
        Intent intent = new Intent(activity, (Class<?>) MultiOutletSettingSetupActivity.class);
        com.tplink.hellotp.features.onboarding.d.c(intent, bVar);
        if (onboardingFlowControlState != null) {
            OnboardingFlowControlState.setFor(intent, onboardingFlowControlState);
        }
        activity.startActivityForResult(intent, f19420x);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: Gh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public qk.b i1() {
        return new qk.c(this.f10589a.c());
    }

    @Override // on.a
    public void L2(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().add(i.content, fragment, str).addToBackStack(str).commit();
            }
        } catch (IllegalStateException e11) {
            r.b(f19421y, r.d(e11));
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (Ph()) {
            getSupportFragmentManager().popBackStackImmediate();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        com.tplink.hellotp.features.onboarding.b bVarHh = Hh();
        this.f19422k = bVarHh;
        this.f19423o = (DeviceContext) bVarHh.getData();
        this.f19424p = new SettingSetupFlowOrderResolver();
        Nh();
    }
}
