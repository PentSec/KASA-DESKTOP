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
public class AdditionalMountingHelpFragment extends TPFragment implements g, d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private b f19981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private xk.a f19982g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private qi.d f19983i;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AdditionalMountingHelpFragment.this.f19983i != null) {
                AdditionalMountingHelpFragment.this.f19983i.ga();
            }
        }
    }

    private void ud() {
        this.f19981f = (b) o.c(getArguments(), "EXTRA_PAGE_VIEW_MODEL", b.class);
    }

    public static AdditionalMountingHelpFragment yd(b bVar) {
        Bundle bundle = new Bundle();
        o.g(bundle, "EXTRA_PAGE_VIEW_MODEL", bVar);
        AdditionalMountingHelpFragment additionalMountingHelpFragment = new AdditionalMountingHelpFragment();
        additionalMountingHelpFragment.setArguments(bundle);
        return additionalMountingHelpFragment;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ud();
        return layoutInflater.inflate(j.fragment_common_page_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f19981f == null) {
            return;
        }
        this.f19982g = new xk.a(view);
        b bVarE = new b.C0802b(this.f19981f).R(new a()).E();
        this.f19981f = bVarE;
        this.f19982g.d(bVarE);
    }

    @Override // qi.g
    public void q8(qi.d dVar) {
        this.f19983i = dVar;
    }
}
