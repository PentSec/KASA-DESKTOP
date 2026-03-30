package com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import u7.f;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartModeGuideInitPageFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.b f13786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f13787g = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnClickListener f13788i = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartModeGuideInitPageFragment.this.getActivity().finish();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SmartModeGuideInitPageFragment.this.f13786f != null) {
                SmartModeGuideInitPageFragment.this.f13786f.K2();
            }
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof SmartModeGuideActivity) {
            this.f13786f = (SmartModeGuideActivity) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_layout_smart_guide_empty_page, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) view.findViewById(i.text_nav_action);
        textView.setTextColor(getResources().getColor(f.title_bar_nav_action_text_color_selected));
        textView.setOnClickListener(this.f13787g);
        view.findViewById(i.image_nav_icon).setVisibility(4);
        TextView textView2 = (TextView) view.findViewById(i.button_primary);
        textView2.setText(p.kc200_wall_mount_lets_get_started_button);
        textView2.setOnClickListener(this.f13788i);
        KasaLottieAnimationView kasaLottieAnimationView = (KasaLottieAnimationView) view.findViewById(i.view_animation);
        kasaLottieAnimationView.setVisibility(0);
        com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.b bVar = this.f13786f;
        if (bVar != null) {
            kasaLottieAnimationView.setAnimation(bVar.D5());
        } else {
            kasaLottieAnimationView.setAnimation("lottie/smartmode/smart_mode_guide.json");
        }
        kasaLottieAnimationView.q();
    }
}
