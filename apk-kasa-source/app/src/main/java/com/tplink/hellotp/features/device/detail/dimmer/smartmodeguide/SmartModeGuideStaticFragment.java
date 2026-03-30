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
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SmartModeGuideStaticFragment extends TPFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f13800i = "SmartModeGuideStaticFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f13801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SmartModeGuidePagerViewModel f13802g;

    private void Ad(View view) {
        TextView textView;
        if (this.f13802g.getButtonTextId() == 0 || this.f13802g.getButtonClickListener() == null || (textView = (TextView) view.findViewById(i.button_primary)) == null) {
            return;
        }
        textView.setText(this.f13802g.getButtonTextId());
        textView.setOnClickListener(this.f13802g.getButtonClickListener());
    }

    private void Cd(View view) {
        TextView textView;
        if (this.f13802g.getDescriptionTextId() == 0 || (textView = (TextView) view.findViewById(i.tv_description)) == null) {
            return;
        }
        textView.setText(this.f13802g.getDescriptionTextId());
    }

    private void Dd(View view) {
        AppSVGImageView appSVGImageView;
        if (this.f13802g.getSvgPath() == null || (appSVGImageView = (AppSVGImageView) view.findViewById(i.svg_image_view)) == null) {
            return;
        }
        appSVGImageView.setImageAsset(this.f13802g.getSvgPath());
        if (this.f13802g.getSvgClickListener() != null) {
            appSVGImageView.setOnClickListener(this.f13802g.getSvgClickListener());
        }
    }

    private void td() {
        this.f13802g = null;
        if (getArguments() == null || !getArguments().containsKey("EXTRA_PAGER_VIEW_MODEL")) {
            return;
        }
        this.f13802g = (SmartModeGuidePagerViewModel) getArguments().getSerializable("EXTRA_PAGER_VIEW_MODEL");
    }

    public static SmartModeGuideStaticFragment ud(SmartModeGuidePagerViewModel smartModeGuidePagerViewModel) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("EXTRA_PAGER_VIEW_MODEL", smartModeGuidePagerViewModel);
        SmartModeGuideStaticFragment smartModeGuideStaticFragment = new SmartModeGuideStaticFragment();
        smartModeGuideStaticFragment.setArguments(bundle);
        return smartModeGuideStaticFragment;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof SmartModeGuideActivity) {
            this.f13801f = (SmartModeGuideActivity) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        td();
        SmartModeGuidePagerViewModel smartModeGuidePagerViewModel = this.f13802g;
        return smartModeGuidePagerViewModel == null ? super.onCreateView(layoutInflater, viewGroup, bundle) : layoutInflater.inflate(smartModeGuidePagerViewModel.getLayoutResourceId(), viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f13802g == null) {
            return;
        }
        Dd(view);
        Cd(view);
        Ad(view);
        yd(view);
    }

    public void yd(View view) {
        KasaLottieAnimationView kasaLottieAnimationView;
        if (this.f13802g.getFirstAnimationPath() == null || (kasaLottieAnimationView = (KasaLottieAnimationView) view.findViewById(i.view_animation)) == null) {
            return;
        }
        kasaLottieAnimationView.setVisibility(0);
        kasaLottieAnimationView.setAnimation(this.f13802g.getFirstAnimationPath());
    }
}
