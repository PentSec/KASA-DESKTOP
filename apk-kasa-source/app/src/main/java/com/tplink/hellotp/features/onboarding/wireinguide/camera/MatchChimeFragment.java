package com.tplink.hellotp.features.onboarding.wireinguide.camera;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.camera.NumberOfChimeWireDataModel;
import ti.c;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class MatchChimeFragment extends PagerStaticPageFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f19999o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f20000p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f20001q = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) MatchChimeFragment.this).f18695k == null) {
                return;
            }
            NumberOfChimeWireDataModel.a().c(NumberOfChimeWireDataModel.NumberOfChimeWireHas.TWO);
            ((PagerStaticPageFragment) MatchChimeFragment.this).f18695k.Y4(view);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) MatchChimeFragment.this).f18695k == null) {
                return;
            }
            NumberOfChimeWireDataModel.a().c(NumberOfChimeWireDataModel.NumberOfChimeWireHas.THREE);
            ((PagerStaticPageFragment) MatchChimeFragment.this).f18695k.Y4(view);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) MatchChimeFragment.this).f18695k == null) {
                return;
            }
            NumberOfChimeWireDataModel.a().c(NumberOfChimeWireDataModel.NumberOfChimeWireHas.NONE);
            ((PagerStaticPageFragment) MatchChimeFragment.this).f18695k.L4(new si.c(7), view);
        }
    }

    public static MatchChimeFragment je() {
        Bundle bundle = new Bundle();
        MatchChimeFragment matchChimeFragment = new MatchChimeFragment();
        matchChimeFragment.setArguments(bundle);
        return matchChimeFragment;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f18693g = new c.b().i(new b.C0802b().f0(getString(p.kd_wire_match_your_chime_title)).I(j.view_match_chime).S(h.ic_arrow_back).O(h.ic_close_cross).E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(j.fragment_common_page_empty_template, viewGroup, false);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.findViewById(i.btn_category_wire_2).setOnClickListener(this.f19999o);
        view.findViewById(i.btn_category_wire_3).setOnClickListener(this.f20000p);
        view.findViewById(i.btn_category_electronic).setOnClickListener(this.f20001q);
    }
}
