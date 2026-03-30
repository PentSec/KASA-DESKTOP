package com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.a;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.camerapreview.LegacyCameraPreviewFragment;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy.physicalinstallationhelpflow.PhysicalInstallationHelpFragment;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy.physicalinstallationmainflow.PhysicalInstallationMainFragment;
import com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import u7.i;
import u7.j;
import zj.b;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class LegacyPhysicalInstallationActivity extends TPActivity implements b {
    public static final String A;
    public static final String B;
    public static final String H;
    public static final String I;
    public static final String L;
    public static final String M;
    public static final String P;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f19201p = "LegacyPhysicalInstallationActivity";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f19202q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static String f19203r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f19204s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f19205v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f19206w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f19207x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f19208y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f19209z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f19210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f19211g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceContext f19212i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f19213k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map<String, String> f19214o = new LinkedHashMap();

    static {
        String simpleName = LegacyPhysicalInstallationActivity.class.getSimpleName();
        f19202q = simpleName + ".EXTRA_KEY_DEVICE_ID";
        f19203r = simpleName + ".EXTRA_KEY_IS_FROM_ONBOARDING";
        f19204s = pn.a.a();
        f19205v = simpleName + ".PAGE_COS2";
        f19206w = simpleName + ".PAGE_COP1";
        f19207x = simpleName + ".PAGE_COP2";
        f19208y = simpleName + ".PAGE_COP4";
        f19209z = simpleName + ".PAGE_COP5";
        A = simpleName + ".PAGE_COP6";
        B = simpleName + ".PAGE_COP7";
        H = simpleName + ".PAGE_COP8";
        I = simpleName + ".OTHER_HELPFUL_ITEMS_FRAGMENT";
        L = simpleName + ".PREVIEW_HELP_FRAGMENT";
        M = simpleName + ".ALTERNATIVE_MOUNTING_ANGLE_FRAGMENT";
        P = simpleName + ".ATTACH_CAM_HELP_FRAGMENT";
    }

    public static void Ah(Activity activity, String str, boolean z11) {
        Intent intent = new Intent(activity, (Class<?>) LegacyPhysicalInstallationActivity.class);
        intent.putExtra(f19202q, str);
        intent.putExtra(f19203r, z11);
        if (z11) {
            activity.startActivityForResult(intent, f19204s);
        } else {
            activity.startActivity(intent);
        }
    }

    private void L2(Fragment fragment, String str) {
        try {
            getSupportFragmentManager().beginTransaction().replace(i.content, fragment, str).addToBackStack(null).commit();
        } catch (IllegalStateException e11) {
            r.b(f19201p, r.d(e11));
        }
    }

    private void oh() {
        if (new a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC200).equals(this.f19213k)) {
            this.f19214o.put(f19206w, I);
            this.f19214o.put(f19207x, ".LOCATION_TIPS_FRAGMENT");
            this.f19214o.put(f19208y, L);
            this.f19214o.put(f19209z, null);
            this.f19214o.put(A, M);
            this.f19214o.put(B, P);
            this.f19214o.put(H, null);
        } else if (new a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC420WS).equals(this.f19213k)) {
            this.f19214o.put(f19206w, I);
            this.f19214o.put(f19207x, ".LOCATION_TIPS_FRAGMENT");
            this.f19214o.put(f19208y, L);
            this.f19214o.put(f19209z, null);
            this.f19214o.put(A, null);
            this.f19214o.put(H, null);
            this.f19214o.put(B, null);
        }
        if (!new a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC420WS).equals(this.f19213k)) {
            this.f19214o.put(f19206w, I);
            this.f19214o.put(f19207x, ".LOCATION_TIPS_FRAGMENT");
            this.f19214o.put(f19208y, L);
            this.f19214o.put(f19209z, null);
            this.f19214o.put(B, P);
            this.f19214o.put(H, null);
            return;
        }
        this.f19214o.put(f19206w, I);
        this.f19214o.put(f19207x, ".LOCATION_TIPS_FRAGMENT");
        this.f19214o.put(f19208y, L);
        this.f19214o.put(f19209z, null);
        this.f19214o.put(A, null);
        this.f19214o.put(H, null);
        this.f19214o.put(B, null);
    }

    private Fragment ph(String str) {
        if (f19205v.equals(str) || f19206w.equals(str) || f19207x.equals(str) || f19209z.equals(str) || A.equals(str) || H.equals(str)) {
            return PhysicalInstallationMainFragment.yd(str, this.f19210f);
        }
        if (f19208y.equals(str) || B.equals(str)) {
            Bundle bundle = new Bundle();
            bundle.putString(LegacyCameraPreviewFragment.B, this.f19210f);
            bundle.putString("EXTRA_KEY_FRAGMENT_TAG", str);
            return LegacyCameraPreviewFragment.Sd(bundle);
        }
        if (I.equals(str) || L.equals(str) || M.equals(str)) {
            return PhysicalInstallationHelpFragment.Lc(str, this.f19213k);
        }
        if (".LOCATION_TIPS_FRAGMENT".equals(str) || P.equals(str)) {
            return PhysicalInstallationTutorialFragment.Pc(str, this.f19210f);
        }
        return null;
    }

    private void qh() {
        if (getIntent() != null && getIntent().getExtras().containsKey(f19202q)) {
            this.f19210f = getIntent().getStringExtra(f19202q);
        }
        if (getIntent() == null || !getIntent().getExtras().containsKey(f19203r)) {
            return;
        }
        this.f19211g = getIntent().getBooleanExtra(f19203r, true);
    }

    private int rh() {
        String strSh = sh();
        if (TextUtils.isEmpty(strSh)) {
            return -1;
        }
        try {
            int iIndexOf = uh().indexOf(strSh);
            if (iIndexOf < 0) {
                return -1;
            }
            return iIndexOf;
        } catch (IndexOutOfBoundsException e11) {
            r.b(f19201p, r.d(e11));
            return -1;
        }
    }

    private String sh() {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
        return fragmentFindFragmentById == null ? "" : fragmentFindFragmentById.getTag();
    }

    private String th() {
        String strSh = sh();
        if (this.f19214o.containsKey(strSh)) {
            return this.f19214o.get(strSh);
        }
        return null;
    }

    private List<String> uh() {
        return new ArrayList(this.f19214o.keySet());
    }

    private void vh() {
        DeviceContext deviceContextZ = this.f10589a.c().z(this.f19210f);
        this.f19212i = deviceContextZ;
        if (deviceContextZ == null) {
            finish();
            return;
        }
        this.f19213k = new a(deviceContextZ.getDeviceType(), this.f19212i.getModel());
        if (this.f19211g) {
            this.f19214o.put(f19205v, null);
        }
        oh();
        String str = uh().get(0);
        Fragment fragmentPh = ph(str);
        if (fragmentPh == null) {
            return;
        }
        getSupportFragmentManager().beginTransaction().add(i.content, fragmentPh, str).addToBackStack(null).commit();
    }

    private boolean wh(int i11) {
        return i11 + 1 >= uh().size();
    }

    private void xh() {
        if (this.f19211g) {
            setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.NAVIGATE_END_OF_PREV_STEP));
        }
        finish();
    }

    private void yh() {
        setResult(-1);
        finish();
    }

    private void zh() {
        int iRh = rh();
        if (wh(iRh)) {
            yh();
            return;
        }
        String str = uh().get(iRh + 1);
        L2(ph(str), str);
    }

    @Override // zj.b
    public void Da() {
        Bundle bundle = new Bundle();
        bundle.putString(InstallGuideWithWebViewFragment.f20750b, "https://www.tp-link.com/en/faq-2333.html");
        InstallGuideWithWebViewFragment.Jc(bundle).show(getSupportFragmentManager(), InstallGuideWithWebViewFragment.f20749a);
    }

    @Override // zj.b
    public void E4() {
        String strTh = th();
        Fragment fragmentPh = ph(strTh);
        if (fragmentPh instanceof DialogFragment) {
            ((DialogFragment) fragmentPh).show(getSupportFragmentManager(), strTh);
        }
    }

    @Override // zj.b
    public void K() {
        zh();
    }

    @Override // zj.b
    public void Ye() {
        yh();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() == 1) {
            xh();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        qh();
        vh();
    }
}
