package com.tplink.hellotp.features.setup.installguide;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.setup.SoftAPSetupActivity;
import com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment;
import com.tplink.hellotp.features.setup.installguide.installguideitems.AbstractInstallItemView;
import com.tplink.hellotp.features.setup.installguide.installguideitems.BaseInstallGuideViewModel;
import com.tplink.hellotp.features.setup.installguide.installguideitems.DeviceInstallItemResolver;
import com.tplink.hellotp.features.setup.installguide.installguideitems.g;
import com.tplink.hellotp.model.DeviceType;
import java.util.List;
import u7.i;
import um.b;

/* JADX INFO: loaded from: classes3.dex */
public class KCInstallGuideFragment extends AbstractInstallGuideFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected b f20660i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SoftAPSetupActivity f20661k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f20662o = KCInstallGuideFragment.class.getSimpleName();

    class a extends AbstractInstallGuideFragment.AbstractInstallGuidePagerAdapter {

        /* JADX INFO: renamed from: com.tplink.hellotp.features.setup.installguide.KCInstallGuideFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0340a implements View.OnClickListener {
            ViewOnClickListenerC0340a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                KCInstallGuideFragment.this.yd(2);
                if (KCInstallGuideFragment.this.f20661k != null) {
                    KCInstallGuideFragment.this.f20661k.Kh(false);
                }
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                KCInstallGuideFragment.this.yd(1);
                if (KCInstallGuideFragment.this.f20661k != null) {
                    KCInstallGuideFragment.this.f20661k.Kh(true);
                }
            }
        }

        class c implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f20666a;

            c(int i11) {
                this.f20666a = i11;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                um.b bVar;
                int i11 = this.f20666a;
                if ((i11 == 3 || i11 == 4) && (bVar = KCInstallGuideFragment.this.f20660i) != null) {
                    bVar.Dd();
                } else {
                    KCInstallGuideFragment kCInstallGuideFragment = KCInstallGuideFragment.this;
                    kCInstallGuideFragment.yd(kCInstallGuideFragment.ud() + 1);
                }
            }
        }

        class d implements View.OnClickListener {
            d() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                KCInstallGuideFragment kCInstallGuideFragment = KCInstallGuideFragment.this;
                kCInstallGuideFragment.yd(kCInstallGuideFragment.ud() + 1);
            }
        }

        public a(Context context, List<BaseInstallGuideViewModel> list) {
            super(context, list);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i11) {
            BaseInstallGuideViewModel baseInstallGuideViewModel = (BaseInstallGuideViewModel) this.f20640b.get(i11);
            ViewPager viewPager = (ViewPager) viewGroup;
            View viewInflate = ((LayoutInflater) this.f20639a.getSystemService("layout_inflater")).inflate(DeviceInstallItemResolver.q(baseInstallGuideViewModel), viewGroup, false);
            ((AbstractInstallItemView) viewInflate).a(baseInstallGuideViewModel);
            if (i11 == 0 && (baseInstallGuideViewModel instanceof g)) {
                viewInflate.findViewById(i.guide_image_1).setOnClickListener(new ViewOnClickListenerC0340a());
                viewInflate.findViewById(i.guide_image_2).setOnClickListener(new b());
            } else {
                viewInflate.findViewById(i.install_guide_next_button).setOnClickListener(new c(i11));
                View viewFindViewById = viewInflate.findViewById(i.sub_text);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(new d());
                }
            }
            viewPager.addView(viewInflate);
            return viewInflate;
        }
    }

    private void Ed() {
        ((TPActivity) getActivity()).getSupportActionBar().hide();
        this.f20637f.setAdapter(Dd(getActivity(), DeviceInstallItemResolver.n(DeviceType.IP_CAMERA)));
        if (this.f20638g) {
            yd(r0.size() - 1);
        }
    }

    protected <T> AbstractInstallGuideFragment.AbstractInstallGuidePagerAdapter Dd(Context context, List<T> list) {
        return new a(context, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof b) {
            this.f20660i = (b) activity;
        }
        if (activity instanceof SoftAPSetupActivity) {
            this.f20661k = (SoftAPSetupActivity) activity;
        }
    }

    @Override // com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = super.onCreateView(layoutInflater, viewGroup, bundle);
        Ed();
        return this.f21518b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment
    public boolean td() {
        if (ud() != 2) {
            return super.td();
        }
        yd(0);
        return true;
    }
}
