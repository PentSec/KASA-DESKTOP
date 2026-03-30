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
public class WireInGuideDoorbellCompatibilityFragment extends TPFragment implements g, d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private b f20020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private xk.a f20021g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private qi.d f20022i;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (WireInGuideDoorbellCompatibilityFragment.this.f20022i != null) {
                WireInGuideDoorbellCompatibilityFragment.this.f20022i.ga();
            }
        }
    }

    private void ud() {
        this.f20020f = (b) o.c(getArguments(), "EXTRA_PAGE_VIEW_MODEL", b.class);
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
        if (this.f20020f == null) {
            return;
        }
        this.f20021g = new xk.a(view);
        b bVarE = new b.C0802b(this.f20020f).R(new a()).E();
        this.f20020f = bVarE;
        this.f20021g.d(bVarE);
    }

    @Override // qi.g
    public void q8(qi.d dVar) {
        this.f20022i = dVar;
    }
}
