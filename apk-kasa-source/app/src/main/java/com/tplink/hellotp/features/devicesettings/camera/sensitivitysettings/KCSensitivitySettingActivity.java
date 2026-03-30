package com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings;

import ag.g;
import ag.h;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.v2.SDCardKCSensitivitySettingFragmentV2;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCSensitivitySettingActivity extends AbstractMvpActivity<h, g> implements h, ag.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f16630k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private AbstractKCSensitivitySettingFragment f16631o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f16632p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f16633q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TitleBarView f16634r;

    private void Ah() {
        this.f16634r = (TitleBarView) findViewById(i.toolbar);
        Dh("");
        Fh(true, true);
        getPresenter().U1();
    }

    private boolean Bh() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    private boolean Ch(DeviceContext deviceContext) {
        return t8.a.INSTANCE.c(deviceContext);
    }

    private void Eh() {
        if (td0.b.W(this.f16630k)) {
            L2(DetectionListFragment.INSTANCE.a(this.f16630k.getDeviceId(), this.f16633q), "DetectionListFragment");
        } else {
            th(this.f16633q);
        }
    }

    private void Fh(boolean z11, boolean z12) {
        if (this.f10593e || z12) {
            if (z11) {
                ln.b.d(this, ln.b.f82009a, true);
            } else {
                ln.b.g(this, ln.b.f82009a);
            }
        }
    }

    private void Gh(a aVar) {
        SDCardKCSensitivitySettingFragmentV2 sDCardKCSensitivitySettingFragmentV2A = SDCardKCSensitivitySettingFragmentV2.INSTANCE.a(this.f16630k, aVar, this.f16632p);
        this.f16631o = sDCardKCSensitivitySettingFragmentV2A;
        L2(sDCardKCSensitivitySettingFragmentV2A, AbstractKCSensitivitySettingFragment.f16604w);
    }

    public static void Hh(Activity activity, DeviceContext deviceContext) {
        Intent intent = new Intent(activity, (Class<?>) KCSensitivitySettingActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        activity.startActivity(intent);
    }

    private void th(a aVar) {
        if (this.f16630k == null) {
            return;
        }
        L2(wh(aVar), AbstractKCSensitivitySettingFragment.f16604w);
    }

    private void vh() {
        if (getIntent() != null) {
            x7.i iVarU = x7.i.u();
            String stringExtra = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
            if (TextUtils.a(stringExtra)) {
                return;
            }
            this.f16630k = iVarU.c().z(stringExtra);
        }
    }

    private Fragment wh(a aVar) {
        if (td0.b.m(this.f16630k, "traits.devices.ContinuousVideoRecording")) {
            this.f16631o = SDCardKCSensitivitySettingFragment.INSTANCE.a(this.f16630k, aVar);
        } else if (Utils.O(aVar.n(), false)) {
            this.f16631o = MultiLevelMotionSensitivitySettingFragment.me(this.f16630k, aVar);
        } else {
            this.f16631o = KCSensitivitySettingFragment.me(this.f16630k, aVar);
        }
        return this.f16631o;
    }

    public static Intent xh(Activity activity, DeviceContext deviceContext) {
        Intent intent = new Intent(activity, (Class<?>) KCSensitivitySettingActivity.class);
        intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        return intent;
    }

    private String yh() {
        return Ch(this.f16630k) ? getString(p.kc_detection_sensitivity_title) : getString(p.kc_sensitivity_title);
    }

    @Override // ag.b
    public void C4(int i11) {
        this.f16632p = i11;
        a aVar = this.f16633q;
        if (aVar != null) {
            Gh(aVar);
        }
    }

    public void Dh(String str) {
        if (!TextUtils.a(str)) {
            this.f16634r.setTitleText(str);
        } else if (td0.b.m(this.f16630k, "traits.devices.ContinuousVideoRecording")) {
            this.f16634r.setTitleText(yh());
        }
    }

    @Override // ag.h
    public void G3(a aVar) {
        if (this.f10593e) {
            Fh(false, true);
            this.f16633q = aVar;
            Eh();
        }
    }

    public void L2(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (fragment.isAdded()) {
            supportFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            supportFragmentManager.beginTransaction().add(i.content, fragment, str).addToBackStack(str).commit();
        }
    }

    @Override // ag.h
    public void M4(a aVar, boolean z11) {
        Fh(false, false);
        if (!Bh()) {
            Intent intent = new Intent();
            intent.putExtra("EXTRA_MOTION_ENABLED", aVar.f());
            setResult(-1, intent);
            finish();
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.findFragmentById(i.activity_zone_content) != null) {
            getSupportFragmentManager().popBackStackImmediate();
        }
        getSupportFragmentManager().popBackStackImmediate();
        g8("");
        if (z11) {
            this.f16633q = aVar;
            DetectionListFragment detectionListFragment = (DetectionListFragment) supportFragmentManager.findFragmentByTag("DetectionListFragment");
            if (detectionListFragment != null) {
                detectionListFragment.Wd(this.f16633q);
            }
        }
    }

    @Override // ag.h
    public void b(String str) {
        if (this.f10593e) {
            Fh(false, false);
            if (TextUtils.a(str)) {
                Toast.makeText(this, "Request failed", 0).show();
            } else {
                Toast.makeText(this, str, 0).show();
            }
        }
    }

    @Override // ag.b
    public void g8(@NonNull String str) {
        Dh(str);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f10593e) {
            TPFragment tPFragment = (TPFragment) getSupportFragmentManager().findFragmentById(i.content);
            if (tPFragment == null) {
                finish();
            }
            zh(true);
            if (tPFragment instanceof AbstractKCSensitivitySettingFragment) {
                Fh(true, false);
                if (this.f16631o != null) {
                    getPresenter().C2(this.f16631o.Ad());
                    return;
                }
                return;
            }
            if (Bh()) {
                getSupportFragmentManager().popBackStackImmediate();
                return;
            }
            if (this.f16633q != null) {
                Intent intent = new Intent();
                intent.putExtra("EXTRA_MOTION_ENABLED", this.f16633q.f());
                setResult(-1, intent);
            }
            finish();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        vh();
        super.onCreate(bundle);
        setContentView(j.activity_kc_sensitivity_setting);
        Ah();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: uh, reason: merged with bridge method [inline-methods] */
    public g i1() {
        return new b(zd0.a.t(this.f10589a), this.f16630k);
    }

    public void zh(boolean z11) {
        this.f16634r.setVisibility(z11 ? 0 : 8);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    protected void onSaveInstanceState(Bundle bundle) {
    }
}
