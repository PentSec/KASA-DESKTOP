package com.tplink.hellotp.features.device.camera.persondetection;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.kasacare.i;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import qi.f;

/* JADX INFO: loaded from: classes3.dex */
public class KasaCareFeatureNotEnabledFragment extends PagerStaticPageFragment {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (KasaCareFeatureNotEnabledFragment.this.getActivity() != null) {
                i.c(KasaCareFeatureNotEnabledFragment.this.getActivity(), KasaCareFeatureNotEnabledFragment.this.Sd());
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (KasaCareFeatureNotEnabledFragment.this.getActivity() != null) {
                KasaCareFeatureNotEnabledFragment.this.getActivity().finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Sd() {
        return getArguments() != null ? getArguments().getString("EXTRA_UTM_CONTENT") : "";
    }

    public static KasaCareFeatureNotEnabledFragment Wd(ti.b bVar, String str) {
        Bundle bundle = new Bundle();
        f.b(bundle, bVar);
        bundle.putString("EXTRA_UTM_CONTENT", str);
        KasaCareFeatureNotEnabledFragment kasaCareFeatureNotEnabledFragment = new KasaCareFeatureNotEnabledFragment();
        kasaCareFeatureNotEnabledFragment.setArguments(bundle);
        return kasaCareFeatureNotEnabledFragment;
    }

    private void ce(View view) {
        View viewFindViewById = view.findViewById(u7.i.button_link_text);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new b());
    }

    private void de(View view) {
        View viewFindViewById = view.findViewById(u7.i.button_primary);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new a());
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        de(view);
        ce(view);
    }
}
