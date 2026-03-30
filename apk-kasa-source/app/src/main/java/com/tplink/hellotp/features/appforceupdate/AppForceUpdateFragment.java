package com.tplink.hellotp.features.appforceupdate;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.t;
import ga.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class AppForceUpdateFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ga.a f12127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f12128g = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnClickListener f12129i = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AppForceUpdateFragment.this.Dd();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AppForceUpdateFragment.this.Cd();
        }
    }

    private xk.b Ad() {
        b.C0802b c0802bG = new b.C0802b().f0(getString(p.app_force_update_title)).c0(getString(p.app_force_update_description)).V(getString(p.button_update)).T(this.f12128g).G(h.ic_force_update_artwork);
        if (this.f12127f.a(this.f12127f.b())) {
            c0802bG.L(getString(p.button_not_now));
            c0802bG.J(this.f12129i);
        }
        return c0802bG.E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cd() {
        ga.a aVar;
        if (getActivity() == null || (aVar = this.f12127f) == null) {
            return;
        }
        aVar.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dd() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        t.g(activity, activity.getApplicationInfo().packageName);
    }

    private ga.a yd() {
        return new ga.a(new c(getContext()));
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_with_background_image_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        xk.a aVar = new xk.a(view);
        this.f12127f = yd();
        aVar.d(Ad());
    }
}
