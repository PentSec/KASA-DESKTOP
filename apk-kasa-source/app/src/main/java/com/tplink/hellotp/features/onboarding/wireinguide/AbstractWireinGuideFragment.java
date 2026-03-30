package com.tplink.hellotp.features.onboarding.wireinguide;

import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.a;
import qi.d;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractWireinGuideFragment<T> extends AbstractPagerContainerFragment<T> implements a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected a.InterfaceC0330a f19979r;

    @Override // com.tplink.hellotp.features.onboarding.wireinguide.a
    public void I4(a.InterfaceC0330a interfaceC0330a) {
        this.f19979r = interfaceC0330a;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment
    public void Ld() {
        d dVar = this.f18672i;
        if (dVar != null) {
            dVar.ga();
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, qi.h
    public void a3() {
        d dVar = this.f18672i;
        if (dVar != null) {
            dVar.ga();
        }
        a.InterfaceC0330a interfaceC0330a = this.f19979r;
        if (interfaceC0330a != null) {
            interfaceC0330a.ta();
        }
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
