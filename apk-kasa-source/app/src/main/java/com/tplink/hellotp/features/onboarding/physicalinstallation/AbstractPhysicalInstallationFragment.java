package com.tplink.hellotp.features.onboarding.physicalinstallation;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment;
import com.tplink.hellotp.tpanalytics.a;
import com.tplink.hellotp.tpanalytics.b;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractPhysicalInstallationFragment extends AbstractPagerContainerFragment {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected static final String f19159w = AbstractPagerContainerFragment.f18669q + ".EXTRA_KEY_IS_FROM_ONBOARDING";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected String f19160r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f19161s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f19162v = false;

    /* JADX WARN: Removed duplicated region for block: B:7:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ce() {
        /*
            r4 = this;
            boolean r0 = r4.f19161s
            r1 = 0
            if (r0 == 0) goto Ld
            int r0 = r4.Cd()
            r2 = 1
            if (r0 < r2) goto Ld
            goto Le
        Ld:
            r2 = r1
        Le:
            if (r2 != 0) goto L14
            boolean r0 = r4.f19161s
            if (r0 != 0) goto L4a
        L14:
            r4.f19162v = r1
            x7.i r0 = r4.f21517a
            com.tplink.hellotp.model.AppManager r0 = r0.c()
            java.lang.String r1 = r4.f19160r
            com.tplinkra.iot.devices.DeviceContext r0 = r0.z(r1)
            com.tplink.hellotp.tpanalytics.b$b r1 = com.tplink.hellotp.tpanalytics.b.c()
            java.lang.String r2 = "device_wall_mount_guide_end"
            com.tplink.hellotp.tpanalytics.b$b r1 = r1.i(r2)
            boolean r2 = r4.f19161s
            if (r2 == 0) goto L33
            java.lang.String r2 = "onboarding"
            goto L35
        L33:
            java.lang.String r2 = "device_settings"
        L35:
            java.lang.String r3 = "context"
            com.tplink.hellotp.tpanalytics.b$b r1 = r1.e(r3, r2)
            com.tplink.hellotp.tpanalytics.b$b r0 = com.tplink.hellotp.tpanalytics.AnalyticsUtil.a(r0)
            com.tplink.hellotp.tpanalytics.b$b r0 = r1.g(r0)
            com.tplink.hellotp.tpanalytics.b r0 = r0.h()
            com.tplink.hellotp.tpanalytics.a.a(r0)
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.onboarding.physicalinstallation.AbstractPhysicalInstallationFragment.ce():void");
    }

    private void de(int i11) {
        if (this.f19162v) {
            return;
        }
        boolean z11 = this.f19161s;
        if (!z11) {
            this.f19162v = true;
            a.c(b.c().i("device_wall_mount_guide_begin").e("context", "device_settings").h());
            a.e(b.c().i("device_wall_mount_guide_end").h());
        } else {
            if (!z11 || i11 < 1) {
                return;
            }
            this.f19162v = true;
            a.c(b.c().i("device_wall_mount_guide_begin").e("context", ResetParams.ON_BOARDING).h());
            a.e(b.c().i("device_wall_mount_guide_end").h());
        }
    }

    protected void Wd() {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("EXTRA_DEVICE_ID")) {
            this.f19160r = arguments.getString("EXTRA_DEVICE_ID");
        }
        if (arguments != null) {
            String str = f19159w;
            if (arguments.containsKey(str)) {
                this.f19161s = arguments.getBoolean(str, true);
            }
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, pn.d
    public boolean onBackPressed() {
        return super.onBackPressed();
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i11) {
        super.onPageSelected(i11);
        if (this.f19162v) {
            return;
        }
        de(i11);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        de(Cd());
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ce();
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, qi.h
    public boolean xb(String str) {
        Fragment fragmentF = this.f18671g.f(getContext(), str);
        if (fragmentF == null) {
            return super.xb(str);
        }
        Sd(fragmentF, str);
        return true;
    }
}
