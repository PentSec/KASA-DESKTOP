package com.tplink.hellotp.features.setup;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.dialogfragment.InstallationFailedDialogFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import com.tplink.hellotp.util.r;
import x7.f;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractQuickSetupActivity<V extends com.tplink.hellotp.ui.mvp.c, P extends com.tplink.hellotp.ui.mvp.b<V>> extends AbstractMvpActivity<V, P> implements f, InstallationFailedDialogFragment.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f20569o = "AbstractQuickSetupActivity";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f20570p = AbstractQuickSetupActivity.class.getSimpleName() + ".EXTRA_DEVICE_TYPE";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected OnboardingNetworkChecker f20571k;

    @NonNull
    private DeviceType th() {
        if (getIntent() == null) {
            return DeviceType.UNKNOWN;
        }
        if (getIntent().getExtras() == null) {
            return DeviceType.UNKNOWN;
        }
        Bundle extras = getIntent().getExtras();
        String str = f20570p;
        if (!extras.containsKey(str)) {
            return DeviceType.UNKNOWN;
        }
        DeviceType deviceType = (DeviceType) getIntent().getExtras().getSerializable(str);
        return deviceType == null ? DeviceType.UNKNOWN : deviceType;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f20571k = new OnboardingNetworkChecker();
        l.x().g(this);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        l.x().S(this);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f20571k.a(this)) {
            vh();
        } else {
            a.b(this);
        }
    }

    protected void uh(String... strArr) {
        this.f20571k.c(strArr);
    }

    protected void vh() {
        a.e(this, th());
    }

    @Override // x7.f
    public void y3(String str) {
        r.a(f20569o, "onWifiStatusChanged status = " + str);
        if (("Connected".equalsIgnoreCase(str) || "Obtaining IP Address".equalsIgnoreCase(str)) && this.f20571k.a(this)) {
            vh();
        }
    }

    @Override // x7.f
    public void Rf(String str) {
    }
}
