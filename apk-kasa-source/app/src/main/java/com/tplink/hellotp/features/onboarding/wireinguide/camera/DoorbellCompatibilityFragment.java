package com.tplink.hellotp.features.onboarding.wireinguide.camera;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import ti.c;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class DoorbellCompatibilityFragment extends PagerStaticPageFragment {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) DoorbellCompatibilityFragment.this).f18695k == null) {
                return;
            }
            ((PagerStaticPageFragment) DoorbellCompatibilityFragment.this).f18695k.Y4(view);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) DoorbellCompatibilityFragment.this).f18695k == null) {
                return;
            }
            ((PagerStaticPageFragment) DoorbellCompatibilityFragment.this).f18695k.xb("DOORBELL_COMPATIBILITY_FAQ");
        }
    }

    public static DoorbellCompatibilityFragment de() {
        Bundle bundle = new Bundle();
        DoorbellCompatibilityFragment doorbellCompatibilityFragment = new DoorbellCompatibilityFragment();
        doorbellCompatibilityFragment.setArguments(bundle);
        return doorbellCompatibilityFragment;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f18693g = new c.b().i(new b.C0802b().f0(getString(p.kd_wire_guide_check_your_existing_doorbell_button_2)).I(j.view_doorbell_compatibility).S(h.ic_arrow_back).O(h.ic_close_cross).E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(j.fragment_common_page_empty_template, viewGroup, false);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) view.findViewById(i.text_desc1);
        String string = getString(p.kd_wire_guide_doorbell_compatibility_section_message_color_voltage_value);
        String str = "1. " + getString(p.kd_wire_guide_doorbell_compatibility_section_message_1_note, string);
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf = str.indexOf(string);
        spannableString.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), iIndexOf, string.length() + iIndexOf, 33);
        textView.setText(spannableString);
        ((TextView) view.findViewById(i.text_desc2)).setText("2. " + getString(p.kd_wire_guide_doorbell_compatibility_section_message_2));
        ((TextView) view.findViewById(i.button_primary)).setOnClickListener(new a());
        ((TextView) view.findViewById(i.button_link_text)).setOnClickListener(new b());
    }
}
