package com.tplink.hellotp.features.onboarding.wireinguide.camera;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.camera.DoorbellButtonDataModel;
import si.c;
import ti.c;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class MatchButtonFragment extends PagerStaticPageFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f19995o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f19996p = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) MatchButtonFragment.this).f18695k == null) {
                return;
            }
            DoorbellButtonDataModel.b().c(DoorbellButtonDataModel.ButtonMode.NONE);
            ((PagerStaticPageFragment) MatchButtonFragment.this).f18695k.L4(new c(15), view);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) MatchButtonFragment.this).f18695k == null) {
                return;
            }
            DoorbellButtonDataModel.b().c(DoorbellButtonDataModel.ButtonMode.ONE_OR_MORE);
            ((PagerStaticPageFragment) MatchButtonFragment.this).f18695k.L4(new c(16), view);
        }
    }

    public static MatchButtonFragment de() {
        Bundle bundle = new Bundle();
        MatchButtonFragment matchButtonFragment = new MatchButtonFragment();
        matchButtonFragment.setArguments(bundle);
        return matchButtonFragment;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f18693g = new c.b().i(new b.C0802b().f0(getString(p.kd_wire_match_your_button_title)).I(j.view_match_button).S(h.ic_arrow_back).O(h.ic_close_cross).E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(j.fragment_common_page_empty_template, viewGroup, false);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        view.findViewById(i.btn_category_no_screws).setOnClickListener(this.f19995o);
        view.findViewById(i.btn_category_one_or_more_screws).setOnClickListener(this.f19996p);
    }
}
