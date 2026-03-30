package com.tplink.hellotp.features.onboarding.common.pager.page;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.fragment.TPFragment;
import qi.f;
import qi.h;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class PagerStaticPageFragment extends TPFragment implements ti.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private View f18692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    protected ti.b f18693g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private xk.a f18694i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    protected h f18695k;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PagerStaticPageFragment.this.ud(view);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PagerStaticPageFragment.this.ud(view);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PagerStaticPageFragment.this.ud(view);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PagerStaticPageFragment.this.ud(view);
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18700a;

        static {
            int[] iArr = new int[PageNavigation.Action.values().length];
            f18700a = iArr;
            try {
                iArr[PageNavigation.Action.NAVIGATE_FORWARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18700a[PageNavigation.Action.NAVIGATE_BACKWARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18700a[PageNavigation.Action.SHOW_MODAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18700a[PageNavigation.Action.FINISH_NOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18700a[PageNavigation.Action.EXIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18700a[PageNavigation.Action.NAVIGATE_JUMP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18700a[PageNavigation.Action.CONFIRM_VERSION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private void Ad() {
        xk.a aVar;
        ti.b bVar = this.f18693g;
        if (bVar == null || TextUtils.isEmpty(bVar.b().a()) || (aVar = this.f18694i) == null) {
            return;
        }
        aVar.h();
    }

    private void Cd(View view, com.tplink.hellotp.features.onboarding.common.pager.navigation.a aVar) {
        if (aVar == null || aVar.a() == null) {
            return;
        }
        switch (e.f18700a[aVar.a().ordinal()]) {
            case 1:
                h hVar = this.f18695k;
                if (hVar != null) {
                    hVar.Y4(view);
                }
                break;
            case 2:
                h hVar2 = this.f18695k;
                if (hVar2 != null) {
                    hVar2.C8(view);
                }
                break;
            case 3:
                String str = (String) aVar.b();
                h hVar3 = this.f18695k;
                if (hVar3 != null) {
                    hVar3.xb(str);
                }
                break;
            case 4:
                h hVar4 = this.f18695k;
                if (hVar4 != null) {
                    hVar4.a3();
                }
                break;
            case 5:
                h hVar5 = this.f18695k;
                if (hVar5 != null) {
                    hVar5.Ia();
                }
                break;
            case 6:
                if (this.f18695k != null) {
                    this.f18695k.L4((si.c) aVar.b(), view);
                }
                break;
            case 7:
                h hVar6 = this.f18695k;
                if (hVar6 != null) {
                    hVar6.M6();
                }
                break;
        }
    }

    private void Dd(View view, xk.b bVar) {
        View viewFindViewById;
        if (TextUtils.isEmpty(bVar.i()) || bVar.g() != null || (viewFindViewById = view.findViewById(i.button_link_text)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new d());
    }

    private void Ed(View view, xk.b bVar) {
        if (bVar.p() != 0 && bVar.o() == null) {
            View viewFindViewById = view.findViewById(i.image_nav_back);
            this.f18692f = viewFindViewById;
            if (viewFindViewById == null) {
                return;
            }
            viewFindViewById.setOnClickListener(new a());
        }
    }

    private void Gd(View view, xk.b bVar) {
        View viewFindViewById;
        if (TextUtils.isEmpty(bVar.s()) || bVar.q() != null || (viewFindViewById = view.findViewById(i.button_primary)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new b());
    }

    private void Ld(View view, xk.b bVar) {
        View viewFindViewById;
        if (TextUtils.isEmpty(bVar.w()) || bVar.u() != null || (viewFindViewById = view.findViewById(i.button_secondary)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new c());
    }

    private ti.b td() {
        return f.a(getArguments());
    }

    public static PagerStaticPageFragment yd(ti.b bVar) {
        Bundle bundle = new Bundle();
        f.b(bundle, bVar);
        PagerStaticPageFragment pagerStaticPageFragment = new PagerStaticPageFragment();
        pagerStaticPageFragment.setArguments(bundle);
        return pagerStaticPageFragment;
    }

    @Override // ti.a
    public void m4(h hVar) {
        this.f18695k = hVar;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        h hVar;
        ti.b bVar = this.f18693g;
        if (bVar == null || bVar.b().p() == 0 || (hVar = this.f18695k) == null) {
            return false;
        }
        hVar.C8(this.f18692f);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ti.b bVarTd = td();
        this.f18693g = bVarTd;
        return bVarTd == null ? super.onCreateView(layoutInflater, viewGroup, bundle) : layoutInflater.inflate(bVarTd.a().intValue(), viewGroup, false);
    }

    @Override // ti.a
    public void onPageSelected(int i11) {
        Ad();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ti.b bVar = this.f18693g;
        if (bVar == null) {
            return;
        }
        xk.b bVarB = bVar.b();
        if (this.f18694i == null) {
            xk.a aVar = new xk.a(view);
            this.f18694i = aVar;
            aVar.d(bVarB);
            this.f18694i.n(getActivity());
            Ed(view, bVarB);
            Gd(view, bVarB);
            Dd(view, bVarB);
            Ld(view, bVarB);
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        if (getView() != null) {
            if (z11) {
                getView().setImportantForAccessibility(2);
            } else {
                getView().setImportantForAccessibility(4);
            }
        }
    }

    protected void ud(View view) {
        ti.b bVar = this.f18693g;
        if (bVar == null) {
            return;
        }
        PageNavigation pageNavigationD = bVar.d();
        int id2 = view.getId();
        Cd(view, id2 == i.button_primary ? pageNavigationD.a() : id2 == i.button_secondary ? pageNavigationD.b() : id2 == i.button_link_text ? pageNavigationD.c() : id2 == i.image_nav_back ? pageNavigationD.d() : null);
    }

    @Override // ti.a
    public void Qb(ti.b bVar) {
    }
}
