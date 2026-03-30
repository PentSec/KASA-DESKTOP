package com.tplink.hellotp.features.onboarding.installguide.camera;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import pn.d;
import qi.g;
import u7.h;
import u7.j;
import u7.p;
import xk.a;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class RemoveDoorbellFragment extends TPFragment implements d, g {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f18995p = "RemoveDoorbellFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f18996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f18997g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private qi.d f18998i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View.OnClickListener f18999k = new View.OnClickListener() { // from class: kj.e
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f80856a.yd(view);
        }
    };

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f19000o = new View.OnClickListener() { // from class: kj.f
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f80857a.Ad(view);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(View view) {
        if (getActivity() == null) {
            return;
        }
        getActivity().onBackPressed();
    }

    public static RemoveDoorbellFragment Cd() {
        Bundle bundle = new Bundle();
        RemoveDoorbellFragment removeDoorbellFragment = new RemoveDoorbellFragment();
        removeDoorbellFragment.setArguments(bundle);
        return removeDoorbellFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd(View view) {
        if (getActivity() != null && (getActivity() instanceof on.a)) {
            try {
                ((on.a) getActivity()).L2(ResetDoorbellFragment.Cd(), ResetDoorbellFragment.f19001o);
            } catch (ClassCastException e11) {
                Log.e(f18995p, Log.getStackTraceString(e11));
            }
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f18997g = new b.C0802b().f0(getString(p.kd_install_guide_remove_doorbell_title)).c0(getString(p.kd_install_guide_remove_doorbell_message)).V(getString(p.button_next)).S(h.ic_arrow_back).F("lottie/installguide/camera/doorbell/remove_doorbell.json").T(this.f18999k).R(this.f19000o).T(this.f18999k).R(this.f19000o).E();
        return layoutInflater.inflate(j.fragment_common_page_with_animation_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        a aVar = new a(view);
        this.f18996f = aVar;
        aVar.d(this.f18997g);
    }

    @Override // qi.g
    public void q8(qi.d dVar) {
        this.f18998i = dVar;
    }
}
