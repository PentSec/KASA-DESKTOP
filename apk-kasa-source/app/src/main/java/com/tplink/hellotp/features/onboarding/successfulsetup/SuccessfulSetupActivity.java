package com.tplink.hellotp.features.onboarding.successfulsetup;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.onboarding.b;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SuccessfulSetupActivity extends TPActivity implements a, on.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f19710g = pn.a.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f19711i = SuccessfulSetupActivity.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f19712f;

    private b oh() {
        if (getIntent() == null) {
            return null;
        }
        return d.a(getIntent());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ph() {
        /*
            r7 = this;
            com.tplink.hellotp.features.onboarding.b r0 = r7.f19712f
            java.lang.Object r0 = r0.getData()
            com.tplinkra.iot.devices.DeviceContext r0 = (com.tplinkra.iot.devices.DeviceContext) r0
            boolean r1 = r7.qh(r0)
            if (r1 != 0) goto L1b
            com.tplink.hellotp.features.onboarding.b r1 = r7.f19712f
            com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType r1 = r1.e0()
            com.tplink.hellotp.features.onboarding.successfulsetup.SuccessfulSetupWithoutBindFragment r1 = com.tplink.hellotp.features.onboarding.successfulsetup.SuccessfulSetupWithoutBindFragment.Ad(r1)
            java.lang.String r2 = com.tplink.hellotp.features.onboarding.successfulsetup.SuccessfulSetupWithoutBindFragment.f19728q
            goto L2b
        L1b:
            com.tplink.hellotp.features.onboarding.b r1 = r7.f19712f
            com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType r1 = r1.e0()
            java.lang.String r2 = r0.getDeviceId()
            com.tplink.hellotp.features.onboarding.successfulsetup.SuccessfulSetupFragment r1 = com.tplink.hellotp.features.onboarding.successfulsetup.SuccessfulSetupFragment.yd(r1, r2)
            java.lang.String r2 = com.tplink.hellotp.features.onboarding.successfulsetup.SuccessfulSetupFragment.f19715q
        L2b:
            if (r1 != 0) goto L31
            r7.q8()
            return
        L31:
            if (r0 == 0) goto L66
            java.lang.String r3 = r0.getDeviceId()
            java.lang.String r3 = ac0.a.h(r3)
            com.tplink.hellotp.features.onboarding.b r4 = r7.f19712f
            com.tplinkra.iot.devices.common.APInfo r4 = r4.i0()
            java.lang.String r5 = ""
            if (r4 == 0) goto L5a
            com.tplink.hellotp.features.onboarding.b r4 = r7.f19712f
            com.tplinkra.iot.devices.common.APInfo r4 = r4.i0()
            java.lang.String r4 = r4.getSSID()
            boolean r6 = com.tplinkra.common.utils.TextUtils.a(r4)
            if (r6 != 0) goto L5a
            java.lang.String r4 = ac0.a.h(r4)
            goto L5b
        L5a:
            r4 = r5
        L5b:
            java.lang.String r6 = r0.getDeviceType()
            java.lang.String r0 = r0.getDeviceModel()
            l00.d.a(r3, r4, r6, r0, r5)
        L66:
            r7.L2(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.onboarding.successfulsetup.SuccessfulSetupActivity.ph():void");
    }

    private boolean qh(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return Utils.O(deviceContext.isBoundToCloud(), false) || Utils.O(deviceContext.isRemote(), false);
    }

    public static void rh(Activity activity, b bVar) {
        Intent intent = new Intent(activity, (Class<?>) SuccessfulSetupActivity.class);
        d.c(intent, bVar);
        activity.startActivityForResult(intent, f19710g);
    }

    @Override // on.a
    public void L2(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().replace(i.content, fragment, str).commit();
            }
        } catch (IllegalStateException e11) {
            r.b(f19711i, r.d(e11));
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        this.f19712f = oh();
        ph();
    }

    @Override // com.tplink.hellotp.features.onboarding.successfulsetup.a
    public void p() {
        setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.EXIT));
        finish();
    }

    @Override // com.tplink.hellotp.features.onboarding.successfulsetup.a
    public void q8() {
        setResult(-1);
        finish();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
