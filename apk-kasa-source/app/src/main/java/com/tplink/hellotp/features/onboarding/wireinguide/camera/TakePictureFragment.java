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
import si.c;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class TakePictureFragment extends PagerStaticPageFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f20018o = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) TakePictureFragment.this).f18695k == null) {
                return;
            }
            NumberOfChimeWireDataModel.NumberOfChimeWireHas numberOfChimeWireHasB = NumberOfChimeWireDataModel.a().b();
            if (numberOfChimeWireHasB == NumberOfChimeWireDataModel.NumberOfChimeWireHas.TWO) {
                ((PagerStaticPageFragment) TakePictureFragment.this).f18695k.L4(new c(8), view);
            } else if (numberOfChimeWireHasB == NumberOfChimeWireDataModel.NumberOfChimeWireHas.THREE) {
                ((PagerStaticPageFragment) TakePictureFragment.this).f18695k.L4(new c(9), view);
            } else if (numberOfChimeWireHasB == NumberOfChimeWireDataModel.NumberOfChimeWireHas.NONE) {
                ((PagerStaticPageFragment) TakePictureFragment.this).f18695k.L4(new c(9), view);
            }
        }
    }

    public static TakePictureFragment de() {
        Bundle bundle = new Bundle();
        TakePictureFragment takePictureFragment = new TakePictureFragment();
        takePictureFragment.setArguments(bundle);
        return takePictureFragment;
    }

    private String fe() {
        NumberOfChimeWireDataModel.NumberOfChimeWireHas numberOfChimeWireHasB = NumberOfChimeWireDataModel.a().b();
        return numberOfChimeWireHasB == NumberOfChimeWireDataModel.NumberOfChimeWireHas.TWO ? "svg/wireinguide/doorbell/take_a_picture_two_wires.svg" : (numberOfChimeWireHasB != NumberOfChimeWireDataModel.NumberOfChimeWireHas.THREE && numberOfChimeWireHasB == NumberOfChimeWireDataModel.NumberOfChimeWireHas.NONE) ? "svg/wireinguide/doorbell/take_a_picture_mp3.svg" : "svg/wireinguide/doorbell/take_a_picture.svg";
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f18693g = new c.b().i(new b.C0802b().f0(getString(p.kd_wire_guide_take_a_picture_title)).c0(getString(p.kd_wire_guide_take_a_picture_message)).V(getString(p.button_good_idea)).S(h.ic_arrow_back).O(h.ic_close_cross).T(this.f20018o).W(fe()).E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(j.fragment_common_page_with_svg_template, viewGroup, false);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }
}
