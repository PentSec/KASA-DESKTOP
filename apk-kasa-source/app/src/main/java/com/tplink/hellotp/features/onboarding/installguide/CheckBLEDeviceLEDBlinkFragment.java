package com.tplink.hellotp.features.onboarding.installguide;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.ble.KasaBleAllowActivity;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.util.o;
import ni.d;
import qi.h;
import u7.j;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class CheckBLEDeviceLEDBlinkFragment extends PagerStaticPageFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private xk.b f18976o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private xk.b f18977p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private xk.a f18978q;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) CheckBLEDeviceLEDBlinkFragment.this).f18695k != null) {
                ((PagerStaticPageFragment) CheckBLEDeviceLEDBlinkFragment.this).f18695k.xb("MODAL_SCREEN_RESET_DEVICE");
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CheckBLEDeviceLEDBlinkFragment.this.getActivity() == null) {
                return;
            }
            CheckBLEDeviceLEDBlinkFragment.this.getActivity().onBackPressed();
        }
    }

    class c implements View.OnClickListener {

        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                d.e(CheckBLEDeviceLEDBlinkFragment.this.getActivity());
                CheckBLEDeviceLEDBlinkFragment.this.j();
            }
        }

        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (d.d(CheckBLEDeviceLEDBlinkFragment.this.getActivity())) {
                CheckBLEDeviceLEDBlinkFragment.this.j();
            } else if (z70.b.d()) {
                CheckBLEDeviceLEDBlinkFragment.this.startActivityForResult(new Intent(CheckBLEDeviceLEDBlinkFragment.this.getActivity(), (Class<?>) KasaBleAllowActivity.class), 101);
            } else {
                d.f(CheckBLEDeviceLEDBlinkFragment.this.getActivity(), new a());
            }
        }
    }

    private void ce() {
        Bundle arguments = getArguments();
        this.f18976o = (xk.b) o.c(arguments, "EXTRA_BLINK_PAGE_VIEW_MODEL", xk.b.class);
        this.f18977p = (xk.b) o.c(arguments, "EXTRA_RESET_PAGE_VIEW_MODEL", xk.b.class);
    }

    @Nullable
    public static CheckBLEDeviceLEDBlinkFragment de(xk.b bVar, xk.b bVar2) {
        Bundle bundle = new Bundle();
        o.g(bundle, "EXTRA_BLINK_PAGE_VIEW_MODEL", bVar);
        o.g(bundle, "EXTRA_RESET_PAGE_VIEW_MODEL", bVar2);
        CheckBLEDeviceLEDBlinkFragment checkBLEDeviceLEDBlinkFragment = new CheckBLEDeviceLEDBlinkFragment();
        checkBLEDeviceLEDBlinkFragment.setArguments(bundle);
        return checkBLEDeviceLEDBlinkFragment;
    }

    private int fe() {
        return j.fragment_common_page_with_animation_template;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        h hVar = this.f18695k;
        if (hVar != null) {
            hVar.Y4(this.f21518b);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 101 && i12 == -1) {
            j();
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ce();
        return layoutInflater.inflate(fe(), viewGroup, false);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f18976o == null) {
            return;
        }
        this.f18978q = new xk.a(view);
        xk.b bVarE = new b.C0802b(this.f18976o).T(new c()).R(new b()).J(new a()).E();
        this.f18976o = bVarE;
        this.f18978q.d(bVarE);
    }
}
