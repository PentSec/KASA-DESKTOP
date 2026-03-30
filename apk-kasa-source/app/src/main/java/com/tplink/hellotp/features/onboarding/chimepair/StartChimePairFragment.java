package com.tplink.hellotp.features.onboarding.chimepair;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.onboarding.chimepair.a;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.iot.devices.DeviceContext;
import qi.h;
import si.c;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class StartChimePairFragment extends PagerStaticPageFragment implements a.b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f18658v = StartChimePairFragment.class.getSimpleName() + ".EXTRA_KEY_DEVICE_ID";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f18659o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.chimepair.a f18660p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f18661q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f18662r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f18663s = new View.OnClickListener() { // from class: oi.b
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f84180a.me(view);
        }
    };

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StartChimePairFragment.this.f18661q = view;
            if (((PagerStaticPageFragment) StartChimePairFragment.this).f18695k == null || StartChimePairFragment.this.f18660p == null) {
                StartChimePairFragment.this.s4();
                return;
            }
            DeviceContext deviceContextZ = ((TPFragment) StartChimePairFragment.this).f21517a.c().z(StartChimePairFragment.this.f18659o);
            if (StartChimePairFragment.this.f18660p != null) {
                StartChimePairFragment.this.f18660p.b(deviceContextZ);
            }
            StartChimePairFragment.this.pe();
        }
    }

    private void je() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = f18658v;
            if (arguments.containsKey(str)) {
                this.f18659o = arguments.getString(str);
            }
        }
    }

    private void le() {
        h hVar = this.f18695k;
        if (hVar != null) {
            hVar.L4(new c(3), this.f18661q);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void me(View view) {
        h hVar = this.f18695k;
        if (hVar == null) {
            return;
        }
        hVar.L4(new c(2), view);
    }

    public static Fragment ne(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f18658v, str);
        StartChimePairFragment startChimePairFragment = new StartChimePairFragment();
        startChimePairFragment.setArguments(bundle);
        return startChimePairFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        je();
        this.f18660p = new com.tplink.hellotp.features.onboarding.chimepair.a(zd0.a.s(getContext()), this);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f18693g = new c.b().i(new b.C0802b().f0(getString(p.kd_settings_setup_pair_your_chime_title)).c0(getString(p.doorbell_pair_chime_msg1)).V(getString(p.button_pair)).L(getString(p.kd_setting_chime_pair_not_ring)).W("svg/chimepair/start_pair_chime.svg").T(this.f18662r).J(this.f18663s).S(u7.h.ic_arrow_back).E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(j.fragment_common_page_with_svg_template, viewGroup, false);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    public void pe() {
        le();
    }

    @Override // com.tplink.hellotp.features.onboarding.chimepair.a.b
    public void s4() {
        le();
    }
}
