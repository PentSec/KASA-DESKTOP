package com.tplink.hellotp.features.onboarding.featuretutorial.page;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import qi.f;
import qi.h;
import ti.b;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class FeatureTutorialStaticPageFragment extends TPFragment implements ti.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f18794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private xk.a f18795g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private h f18796i;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (FeatureTutorialStaticPageFragment.this.f18796i != null) {
                FeatureTutorialStaticPageFragment.this.f18796i.Y4(view);
            }
        }
    }

    private void Ad() {
        xk.a aVar;
        b bVar = this.f18794f;
        if (bVar == null || TextUtils.isEmpty(bVar.b().a()) || (aVar = this.f18795g) == null) {
            return;
        }
        aVar.h();
    }

    private void Cd(xk.b bVar) {
        ImageView imageView = (ImageView) this.f18795g.g();
        if (imageView == null || bVar.d() == 0) {
            return;
        }
        imageView.setImageResource(bVar.d());
    }

    private void Dd(View view, xk.b bVar) {
        View viewFindViewById;
        if (TextUtils.isEmpty(bVar.s()) || (viewFindViewById = view.findViewById(i.button_primary)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new a());
    }

    private b ud() {
        return f.a(getArguments());
    }

    public static FeatureTutorialStaticPageFragment yd(b bVar) {
        Bundle bundle = new Bundle();
        f.b(bundle, bVar);
        FeatureTutorialStaticPageFragment featureTutorialStaticPageFragment = new FeatureTutorialStaticPageFragment();
        featureTutorialStaticPageFragment.setArguments(bundle);
        return featureTutorialStaticPageFragment;
    }

    @Override // ti.a
    public void m4(h hVar) {
        this.f18796i = hVar;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        b bVarUd = ud();
        this.f18794f = bVarUd;
        return bVarUd == null ? super.onCreateView(layoutInflater, viewGroup, bundle) : layoutInflater.inflate(bVarUd.a().intValue(), viewGroup, false);
    }

    @Override // ti.a
    public void onPageSelected(int i11) {
        Ad();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        b bVar = this.f18794f;
        if (bVar == null) {
            return;
        }
        xk.b bVarB = bVar.b();
        xk.a aVar = new xk.a(view);
        this.f18795g = aVar;
        aVar.d(bVarB);
        Cd(bVarB);
        Dd(view, bVarB);
    }

    @Override // ti.a
    public void Qb(b bVar) {
    }
}
