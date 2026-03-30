package com.tplink.hellotp.features.onboarding.wireinguide.camera;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.camera.NumberOfChimeWireDataModel;
import gh.b;
import si.c;
import ti.c;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SelectDoorbellToReplaceFragment extends PagerStaticPageFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f20014o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f20015p = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) SelectDoorbellToReplaceFragment.this).f18695k == null) {
                return;
            }
            NumberOfChimeWireDataModel.NumberOfChimeWireHas numberOfChimeWireHasB = NumberOfChimeWireDataModel.a().b();
            if (numberOfChimeWireHasB == NumberOfChimeWireDataModel.NumberOfChimeWireHas.THREE) {
                ((PagerStaticPageFragment) SelectDoorbellToReplaceFragment.this).f18695k.L4(new c(10), view);
            } else if (numberOfChimeWireHasB == NumberOfChimeWireDataModel.NumberOfChimeWireHas.NONE) {
                ((PagerStaticPageFragment) SelectDoorbellToReplaceFragment.this).f18695k.L4(new c(12), view);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) SelectDoorbellToReplaceFragment.this).f18695k == null) {
                return;
            }
            NumberOfChimeWireDataModel.NumberOfChimeWireHas numberOfChimeWireHasB = NumberOfChimeWireDataModel.a().b();
            if (numberOfChimeWireHasB == NumberOfChimeWireDataModel.NumberOfChimeWireHas.THREE) {
                ((PagerStaticPageFragment) SelectDoorbellToReplaceFragment.this).f18695k.L4(new c(11), view);
            } else if (numberOfChimeWireHasB == NumberOfChimeWireDataModel.NumberOfChimeWireHas.NONE) {
                ((PagerStaticPageFragment) SelectDoorbellToReplaceFragment.this).f18695k.L4(new c(13), view);
            }
        }
    }

    public static SelectDoorbellToReplaceFragment je() {
        Bundle bundle = new Bundle();
        SelectDoorbellToReplaceFragment selectDoorbellToReplaceFragment = new SelectDoorbellToReplaceFragment();
        selectDoorbellToReplaceFragment.setArguments(bundle);
        return selectDoorbellToReplaceFragment;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f18693g = new c.b().i(new b.C0802b().f0(getString(p.kd_wire_guide_select_doorbell_to_replace_title)).c0(getString(p.kd_wire_guide_select_doorbell_to_replace_message)).S(h.ic_arrow_back).O(h.ic_close_cross).E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(j.fragment_select_doorbell_to_replace, viewGroup, false);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        new gh.a(view.findViewById(i.front_door)).a(new b.C0502b().o(getString(p.contact_sensor_set_name_hint_text)).p(this.f20014o).n());
        new gh.a(view.findViewById(i.rear_door)).a(new b.C0502b().o(getString(p.rear_door)).p(this.f20015p).n());
    }
}
