package com.tplink.hellotp.features.onboarding.wireinguide.camera;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import ti.c;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class CheckDoorbellAndChimeFragment extends PagerStaticPageFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AppSVGImageView f19985o;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CheckDoorbellAndChimeFragment.this.getView() == null || !CheckDoorbellAndChimeFragment.this.getView().isAttachedToWindow()) {
                return;
            }
            CheckDoorbellAndChimeFragment.this.f19985o.setImageAsset("svg/wireinguide/doorbell/locate_your_chime.svg");
        }
    }

    public static CheckDoorbellAndChimeFragment Sd() {
        Bundle bundle = new Bundle();
        CheckDoorbellAndChimeFragment checkDoorbellAndChimeFragment = new CheckDoorbellAndChimeFragment();
        checkDoorbellAndChimeFragment.setArguments(bundle);
        return checkDoorbellAndChimeFragment;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f18693g = new c.b().i(new b.C0802b().f0(getString(p.kd_check_doorbell_and_chime)).c0(getString(p.kd_check_doorbell_and_chime_message)).V(getString(p.button_next)).S(h.ic_arrow_back).O(h.ic_close_cross).W("svg/wireinguide/doorbell/check_doorbell.svg").E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(j.fragment_common_page_with_svg_template, viewGroup, false);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19985o = (AppSVGImageView) view.findViewById(i.svg_image_view);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        if (z11) {
            this.f19985o.setImageAsset("svg/wireinguide/doorbell/check_doorbell.svg");
            this.f19985o.postDelayed(new a(), 3000L);
        }
    }
}
