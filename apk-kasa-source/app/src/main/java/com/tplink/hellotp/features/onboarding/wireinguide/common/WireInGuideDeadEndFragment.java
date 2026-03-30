package com.tplink.hellotp.features.onboarding.wireinguide.common;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.o;
import pn.d;
import qi.g;
import u7.j;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class WireInGuideDeadEndFragment extends TPFragment implements g, d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f20024o = com.tplink.hellotp.features.onboarding.wireinguide.a.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f20025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private xk.b f20026g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private xk.a f20027i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    protected qi.d f20028k;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TextUtils.isEmpty(WireInGuideDeadEndFragment.this.f20025f)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString(InstallGuideWithWebViewFragment.f20750b, WireInGuideDeadEndFragment.this.f20025f);
            InstallGuideWithWebViewFragment.Jc(bundle).show(WireInGuideDeadEndFragment.this.getChildFragmentManager(), InstallGuideWithWebViewFragment.f20749a);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            qi.d dVar = WireInGuideDeadEndFragment.this.f20028k;
            if (dVar != null) {
                dVar.ga();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            qi.d dVar = WireInGuideDeadEndFragment.this.f20028k;
            if (dVar != null) {
                dVar.o8();
            }
        }
    }

    private void ud() {
        this.f20026g = (xk.b) o.c(getArguments(), "EXTRA_PAGE_VIEW_MODEL", xk.b.class);
        if (getArguments() == null || !getArguments().containsKey("EXTRA_EXTERNAL_URL")) {
            return;
        }
        this.f20025f = getArguments().getString("EXTRA_EXTERNAL_URL");
    }

    public static WireInGuideDeadEndFragment yd(xk.b bVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_EXTERNAL_URL", str);
        o.g(bundle, "EXTRA_PAGE_VIEW_MODEL", bVar);
        WireInGuideDeadEndFragment wireInGuideDeadEndFragment = new WireInGuideDeadEndFragment();
        wireInGuideDeadEndFragment.setArguments(bundle);
        return wireInGuideDeadEndFragment;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ud();
        return layoutInflater.inflate(j.fragment_common_page_with_svg_dual_buttons_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f20026g == null) {
            return;
        }
        this.f20027i = new xk.a(view);
        xk.b bVarTd = td(this.f20026g);
        this.f20026g = bVarTd;
        this.f20027i.d(bVarTd);
    }

    @Override // qi.g
    public void q8(qi.d dVar) {
        this.f20028k = dVar;
    }

    public xk.b td(xk.b bVar) {
        return new b.C0802b(bVar).T(new c()).Z(new b()).J(new a()).E();
    }
}
