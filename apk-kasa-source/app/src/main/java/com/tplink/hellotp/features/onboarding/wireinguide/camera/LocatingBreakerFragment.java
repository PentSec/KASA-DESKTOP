package com.tplink.hellotp.features.onboarding.wireinguide.camera;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.o;
import pn.d;
import qi.g;
import u7.j;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class LocatingBreakerFragment extends TPFragment implements g, d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private b f19991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private xk.a f19992g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private qi.d f19993i;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LocatingBreakerFragment.this.f19993i != null) {
                LocatingBreakerFragment.this.f19993i.ga();
            }
        }
    }

    private void ud() {
        this.f19991f = (b) o.c(getArguments(), "EXTRA_PAGE_VIEW_MODEL", b.class);
    }

    public static LocatingBreakerFragment yd(b bVar) {
        Bundle bundle = new Bundle();
        o.g(bundle, "EXTRA_PAGE_VIEW_MODEL", bVar);
        LocatingBreakerFragment locatingBreakerFragment = new LocatingBreakerFragment();
        locatingBreakerFragment.setArguments(bundle);
        return locatingBreakerFragment;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ud();
        return layoutInflater.inflate(j.fragment_common_page_empty_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f19991f == null) {
            return;
        }
        this.f19992g = new xk.a(view);
        b bVarE = new b.C0802b(this.f19991f).R(new a()).E();
        this.f19991f = bVarE;
        this.f19992g.d(bVarE);
    }

    @Override // qi.g
    public void q8(qi.d dVar) {
        this.f19993i = dVar;
    }
}
