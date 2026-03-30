package com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.util.o;
import pn.d;
import qi.g;
import u7.j;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class UnExpectedWiresDeadEndFragment extends TPFragment implements g, d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f20069i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f20070k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private qi.d f20071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f20072g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UnExpectedWiresDeadEndFragment.this.f20071f != null) {
                UnExpectedWiresDeadEndFragment.this.f20071f.o8();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UnExpectedWiresDeadEndFragment.this.f20071f != null) {
                UnExpectedWiresDeadEndFragment.this.f20071f.ga();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TextUtils.isEmpty(UnExpectedWiresDeadEndFragment.this.f20072g)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString(InstallGuideWithWebViewFragment.f20750b, UnExpectedWiresDeadEndFragment.this.f20072g);
            InstallGuideWithWebViewFragment.Jc(bundle).show(UnExpectedWiresDeadEndFragment.this.getChildFragmentManager(), InstallGuideWithWebViewFragment.f20749a);
        }
    }

    static {
        String simpleName = UnExpectedWiresDeadEndFragment.class.getSimpleName();
        f20069i = simpleName + ".EXTRA_PAGE_VIEW_MODEL";
        f20070k = simpleName + ".EXTRA_EXTERNAL_URL";
    }

    public static UnExpectedWiresDeadEndFragment Ad(xk.b bVar, String str) {
        Bundle bundle = new Bundle();
        o.g(bundle, f20069i, bVar);
        bundle.putString(f20070k, str);
        UnExpectedWiresDeadEndFragment unExpectedWiresDeadEndFragment = new UnExpectedWiresDeadEndFragment();
        unExpectedWiresDeadEndFragment.setArguments(bundle);
        return unExpectedWiresDeadEndFragment;
    }

    private xk.b yd() {
        xk.b bVar = (xk.b) o.c(getArguments(), f20069i, xk.b.class);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f20070k;
            if (arguments.containsKey(str)) {
                this.f20072g = getArguments().getString(str);
            }
        }
        return bVar;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_with_svg_dual_buttons_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        xk.b bVarYd = yd();
        if (bVarYd == null) {
            return;
        }
        new xk.a(view).d(new b.C0802b(bVarYd).T(new c()).Z(new b()).J(new a()).E());
    }

    @Override // qi.g
    public void q8(qi.d dVar) {
        this.f20071f = dVar;
    }
}
