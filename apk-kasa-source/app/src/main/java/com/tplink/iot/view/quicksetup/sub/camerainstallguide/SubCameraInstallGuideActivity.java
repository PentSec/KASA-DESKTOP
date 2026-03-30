package com.tplink.iot.view.quicksetup.sub.camerainstallguide;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.databinding.ActivityFragmentContainerNoToolbarBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.camerainstallguide.SubCameraInstallGuideViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
public class SubCameraInstallGuideActivity extends BaseActivity implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Stack<com.tplink.libbaseui.base.utils.o> f56655a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ActivityFragmentContainerNoToolbarBinding f56657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f56658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SubCameraInstallGuideViewModel f56659e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f56656b = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f56660f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f56661g = "";

    private void Ah(String str, Bundle bundle, int i11) {
        Fragment fragment;
        fragment = new Fragment();
        this.f56658d = str;
        str.hashCode();
        switch (str) {
            case "SubCameraInstallPreviewFragment.TAG":
                fragment = rh();
                break;
            case "SubCameraInstallDoorbellInstallationOptionFragment.TAG":
                fragment = kh(SubCameraInstallDoorbellInstallationOptionFragment.class, "SubCameraInstallDoorbellInstallationOptionFragment.TAG");
                break;
            case "SubCameraInstallTestSignalFragment.TAG":
                fragment = sh();
                break;
            case "SubCameraInstallPlaceGuideFragment.TAG":
                fragment = qh();
                break;
            case "SubCameraInstallPreviewAndTestSignalFragment.TAG":
                fragment = kh(SubCameraInstallPreviewAndTestSignalFragment.class, "SubCameraInstallPreviewAndTestSignalFragment.TAG");
                break;
            case "SubCameraFinalCompleteFragment.TAG":
                fragment = nh();
                break;
            case "SubCameraInstallInstallationOptionFragment.TAG":
                fragment = ph();
                break;
            case "SubCameraInstallChargeBatteryFragment.TAG":
                fragment = oh();
                break;
            case "SubCameraInstallMountingGuideFragment.TAG":
                fragment = kh(SubCameraInstallMountingGuideFragment.class, "SubCameraInstallMountingGuideFragment.TAG");
                break;
        }
        Fragment fragment2 = fragment;
        this.f56656b = true;
        xh(fragment2, str, bundle, i11, R.id.fragment_container);
    }

    private boolean Bh(String str) {
        return "SwitchQuickSetupGuideFragment".equalsIgnoreCase(str) || "SwitchQuickSetupNameFragment".equalsIgnoreCase(str) || "SwitchQuickSetupAvatarFragment".equalsIgnoreCase(str);
    }

    private void Ch() {
        this.f56659e.U().observe(this, new Observer() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f56691a.uh((p20.a) obj);
            }
        });
    }

    private void gh() {
        if (this.f56655a.size() <= 1) {
            finish();
            return;
        }
        this.f56655a.pop();
        com.tplink.libbaseui.base.utils.o oVarPeek = this.f56655a.peek();
        Ah(oVarPeek.b(), oVarPeek.a(), 4);
    }

    private void hh() {
        Od("SubCameraInstallChargeBatteryFragment.TAG", null);
    }

    private void ih() {
        if (!this.f56660f) {
            finish();
        } else {
            setResult(-1);
            finish();
        }
    }

    @StringRes
    private int jh() {
        return sx.e.a(this.f56659e.getSubDeviceModel()) ? R.string.onboarding_sub_camera_doorbell_exit_install_guide_dialog_message : R.string.onboarding_sub_camera_exit_install_guide_dialog_message;
    }

    private <T extends Fragment> Fragment kh(Class<T> cls, String str) {
        return lh(cls, str, false);
    }

    private <T extends Fragment> Fragment lh(Class<T> cls, String str, boolean z11) {
        yh(z11);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(str);
        if (fragmentFindFragmentByTag != null && cls.isInstance(fragmentFindFragmentByTag)) {
            return fragmentFindFragmentByTag;
        }
        try {
            return cls.newInstance();
        } catch (Exception unused) {
            return new Fragment();
        }
    }

    private void mh() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f56661g = intent.getStringExtra("device_id_md5");
            this.f56660f = intent.getBooleanExtra("Extra.FromOnboarding", false);
        }
        this.f56659e.b0(this.f56661g);
        this.f56659e.d0();
    }

    private SubCameraInstallCompleteFragment nh() {
        yh(false);
        SubCameraInstallCompleteFragment subCameraInstallCompleteFragment = (SubCameraInstallCompleteFragment) getSupportFragmentManager().findFragmentByTag("SubCameraFinalCompleteFragment.TAG");
        return subCameraInstallCompleteFragment == null ? new SubCameraInstallCompleteFragment() : subCameraInstallCompleteFragment;
    }

    private SubCameraInstallChargeBatteryFragment oh() {
        yh(false);
        SubCameraInstallChargeBatteryFragment subCameraInstallChargeBatteryFragment = (SubCameraInstallChargeBatteryFragment) getSupportFragmentManager().findFragmentByTag("SubCameraInstallChargeBatteryFragment.TAG");
        return subCameraInstallChargeBatteryFragment == null ? new SubCameraInstallChargeBatteryFragment() : subCameraInstallChargeBatteryFragment;
    }

    private SubCameraInstallInstallationOptionFragment ph() {
        yh(false);
        SubCameraInstallInstallationOptionFragment subCameraInstallInstallationOptionFragment = (SubCameraInstallInstallationOptionFragment) getSupportFragmentManager().findFragmentByTag("SubCameraInstallInstallationOptionFragment.TAG");
        return subCameraInstallInstallationOptionFragment == null ? new SubCameraInstallInstallationOptionFragment() : subCameraInstallInstallationOptionFragment;
    }

    private SubCameraInstallPlaceGuideFragment qh() {
        yh(false);
        SubCameraInstallPlaceGuideFragment subCameraInstallPlaceGuideFragment = (SubCameraInstallPlaceGuideFragment) getSupportFragmentManager().findFragmentByTag("SubCameraInstallPlaceGuideFragment.TAG");
        return subCameraInstallPlaceGuideFragment == null ? new SubCameraInstallPlaceGuideFragment() : subCameraInstallPlaceGuideFragment;
    }

    private SubCameraInstallPreviewFragment rh() {
        yh(false);
        SubCameraInstallPreviewFragment subCameraInstallPreviewFragment = (SubCameraInstallPreviewFragment) getSupportFragmentManager().findFragmentByTag("SubCameraInstallPreviewFragment.TAG");
        return subCameraInstallPreviewFragment == null ? new SubCameraInstallPreviewFragment() : subCameraInstallPreviewFragment;
    }

    private SubCameraInstallTestSignalFragment sh() {
        yh(false);
        SubCameraInstallTestSignalFragment subCameraInstallTestSignalFragment = (SubCameraInstallTestSignalFragment) getSupportFragmentManager().findFragmentByTag("SubCameraInstallTestSignalFragment.TAG");
        return subCameraInstallTestSignalFragment == null ? new SubCameraInstallTestSignalFragment() : subCameraInstallTestSignalFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void th(View view) {
        ih();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void uh(p20.a aVar) {
        Integer num;
        if (aVar == null || (num = (Integer) aVar.a()) == null) {
            return;
        }
        if (num.intValue() == 20001) {
            wh();
        } else if (num.intValue() == 20002) {
            onBackPressed();
        }
    }

    public static Intent vh(@NonNull Context context, String str, boolean z11) {
        Intent intent = new Intent(context, (Class<?>) SubCameraInstallGuideActivity.class);
        intent.putExtra("device_id_md5", str);
        intent.putExtra("Extra.FromOnboarding", z11);
        return intent;
    }

    private void wh() {
        if (this.f56660f) {
            zh();
        } else {
            ih();
        }
    }

    private void zh() {
        new TPLongMaterialDialogV2.Builder(this).setTitle(R.string.onboarding_sub_camera_exit_install_guide_dialog_title).setMessage(jh()).i(R.string.common_cancel, R.color.common_iot_light_black, null).l(R.string.action_exit, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.view.quicksetup.sub.camerainstallguide.c
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                this.f56692a.th(view);
            }
        }).show();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.q
    public void L9() {
        ih();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Le() {
        this.f56656b = false;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Od(String str, Bundle bundle) {
        boolean z11;
        com.tplink.libbaseui.base.utils.o oVar = new com.tplink.libbaseui.base.utils.o();
        oVar.d(str);
        oVar.c(bundle);
        if (this.f56655a.size() <= 0 || !TextUtils.equals(str, this.f56655a.peek().b())) {
            Iterator<com.tplink.libbaseui.base.utils.o> it = this.f56655a.iterator();
            while (it.hasNext() && !Bh(str)) {
                if (it.next().b().equalsIgnoreCase(str)) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
            if (z11) {
                while (!this.f56655a.pop().b().equalsIgnoreCase(str) && this.f56655a.size() > 0) {
                }
            }
            this.f56655a.push(oVar);
            if (z11) {
                Ah(str, bundle, 4);
            } else {
                Ah(str, bundle, 3);
            }
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void f8(String str) {
        Stack<com.tplink.libbaseui.base.utils.o> stack = this.f56655a;
        if (stack == null) {
            this.f56655a = new Stack<>();
            return;
        }
        if (stack.size() < 0) {
            return;
        }
        com.tplink.libbaseui.base.utils.o oVarPeek = this.f56655a.peek();
        while (!this.f56655a.peek().b().equalsIgnoreCase(str)) {
            this.f56655a.pop();
            if (this.f56655a.size() <= 0) {
                break;
            }
        }
        if (oVarPeek != null) {
            this.f56655a.push(oVarPeek);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f56656b) {
            gh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f56657c = (ActivityFragmentContainerNoToolbarBinding) DataBindingUtil.setContentView(this, R.layout.activity_fragment_container_no_toolbar);
        this.f56659e = (SubCameraInstallGuideViewModel) new ViewModelProvider(this).get(SubCameraInstallGuideViewModel.class);
        this.f56655a = new Stack<>();
        mh();
        Ch();
        hh();
    }

    protected void xh(Fragment fragment, String str, Bundle bundle, int i11, int i12) {
        int i13;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (bundle != null && bundle.size() > 0) {
            if (fragment.isAdded() || fragment.isVisible() || fragment.getArguments() != null) {
                for (String str2 : bundle.keySet()) {
                    if (bundle.get(str2) instanceof String) {
                        fragment.getArguments().putString(str2, bundle.getString(str2));
                    } else if (bundle.get(str2) instanceof Boolean) {
                        fragment.getArguments().putBoolean(str2, bundle.getBoolean(str2));
                    } else if (bundle.get(str2) instanceof Long) {
                        fragment.getArguments().putLong(str2, bundle.getLong(str2));
                    } else if (bundle.get(str2) instanceof Serializable) {
                        fragment.getArguments().putSerializable(str2, bundle.getSerializable(str2));
                    } else if (bundle.get(str2) instanceof Parcelable) {
                        fragment.getArguments().putParcelable(str2, bundle.getParcelable(str2));
                    }
                }
            } else {
                fragment.setArguments(bundle);
            }
        }
        int[] iArrA = com.tplink.libbaseui.base.utils.g.a(i11);
        int i14 = iArrA[0];
        if (i14 != 0 && (i13 = iArrA[1]) != 0) {
            fragmentTransactionBeginTransaction.setCustomAnimations(i14, i13);
        }
        fragmentTransactionBeginTransaction.replace(i12, fragment, str).commitAllowingStateLoss();
    }

    public void yh(boolean z11) {
        com.tplink.iot.view.quicksetup.base.j.l0(this, z11 ? R.color.common_colorAccent : R.color.white);
    }
}
