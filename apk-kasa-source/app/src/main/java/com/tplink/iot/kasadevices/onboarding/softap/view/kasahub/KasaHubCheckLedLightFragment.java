package com.tplink.iot.kasadevices.onboarding.softap.view.kasahub;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.iot.databinding.LayoutKasaCommonPageWithAnimationTemplateProgressButtonBinding;
import com.tplink.iot.devicecommon.feature.LottieAnimationViewFeature;
import com.tplink.iot.kasadevices.onboarding.softap.view.kasahub.base.KasaHubSoftApGuideBaseFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaHubCheckLedLightFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u0006\u0010\u0011\u001a\u00020\u0003R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/softap/view/kasahub/KasaHubCheckLedLightFragment;", "Lcom/tplink/iot/kasadevices/onboarding/softap/view/kasahub/base/KasaHubSoftApGuideBaseFragment;", "Lcom/tplink/iot/databinding/LayoutKasaCommonPageWithAnimationTemplateProgressButtonBinding;", "Lpf0/j;", "cd", "Yc", "Zc", "Landroid/content/Context;", "context", "onAttach", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "onStop", "gd", "Lcom/tplink/iot/kasadevices/onboarding/softap/view/kasahub/KasaHubSoftApStartGuideActivity;", "o", "Lcom/tplink/iot/kasadevices/onboarding/softap/view/kasahub/KasaHubSoftApStartGuideActivity;", "mHost", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaHubCheckLedLightFragment extends KasaHubSoftApGuideBaseFragment<LayoutKasaCommonPageWithAnimationTemplateProgressButtonBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private KasaHubSoftApStartGuideActivity mHost;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f44517p = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    private final void Yc() {
        ButtonWithProgress buttonWithProgress = ((LayoutKasaCommonPageWithAnimationTemplateProgressButtonBinding) getMBinding()).f37340c;
        buttonWithProgress.c(true);
        buttonWithProgress.setEnabled(false);
        KasaHubSoftApStartGuideActivity kasaHubSoftApStartGuideActivity = this.mHost;
        if (kasaHubSoftApStartGuideActivity != null) {
            kasaHubSoftApStartGuideActivity.zh();
        }
    }

    private final void Zc() {
        KasaHubSoftApGuideBaseFragment.Wc(this, KasaHubResetDeviceFragment.class, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void cd() {
        LottieAnimationViewFeature.Companion companion = LottieAnimationViewFeature.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        j.g(viewLifecycleOwner, "viewLifecycleOwner");
        KasaLottieAnimationView kasaLottieAnimationView = ((LayoutKasaCommonPageWithAnimationTemplateProgressButtonBinding) getMBinding()).f37346k;
        j.g(kasaLottieAnimationView, "mBinding.viewAnimation");
        companion.b(viewLifecycleOwner, kasaLottieAnimationView, "kasa/onboarding/hub/kh100_check_led.json");
    }

    @Override // com.tplink.iot.kasadevices.onboarding.softap.view.kasahub.base.KasaHubSoftApGuideBaseFragment, com.tplink.iot.kasadevicescommon.view.BasePagerFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f44517p.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gd() {
        ButtonWithProgress buttonWithProgress = ((LayoutKasaCommonPageWithAnimationTemplateProgressButtonBinding) getMBinding()).f37340c;
        buttonWithProgress.c(false);
        buttonWithProgress.setEnabled(true);
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.layout_kasa_common_page_with_animation_template_progress_button;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        LayoutKasaCommonPageWithAnimationTemplateProgressButtonBinding layoutKasaCommonPageWithAnimationTemplateProgressButtonBinding = (LayoutKasaCommonPageWithAnimationTemplateProgressButtonBinding) getMBinding();
        layoutKasaCommonPageWithAnimationTemplateProgressButtonBinding.d(this);
        layoutKasaCommonPageWithAnimationTemplateProgressButtonBinding.f37345i.setText(R.string.subg_qs_check_led_title);
        ImageView imageMenuClose = layoutKasaCommonPageWithAnimationTemplateProgressButtonBinding.f37341d;
        j.g(imageMenuClose, "imageMenuClose");
        imageMenuClose.setVisibility(8);
        TextViewPlus textSubtitle = layoutKasaCommonPageWithAnimationTemplateProgressButtonBinding.f37344g;
        j.g(textSubtitle, "textSubtitle");
        textSubtitle.setVisibility(0);
        layoutKasaCommonPageWithAnimationTemplateProgressButtonBinding.f37344g.setText(R.string.onboarding_look_at_led_and_check_blinking_orange_and_blue);
        layoutKasaCommonPageWithAnimationTemplateProgressButtonBinding.f37339b.setText(R.string.onboarding_check_led_already_orange_blue);
        layoutKasaCommonPageWithAnimationTemplateProgressButtonBinding.f37338a.setText(R.string.hub_qs_led_not_blink_orange_and_blue);
        TextViewPlus buttonLinkText = layoutKasaCommonPageWithAnimationTemplateProgressButtonBinding.f37338a;
        j.g(buttonLinkText, "buttonLinkText");
        buttonLinkText.setVisibility(0);
        cd();
    }

    @Override // com.tplink.iot.kasadevicescommon.view.BasePagerFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        if (context instanceof KasaHubSoftApStartGuideActivity) {
            this.mHost = (KasaHubSoftApStartGuideActivity) context;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.image_nav_back) {
            onBackPressed();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.button_with_progress) {
            Yc();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.button_link_text) {
            Zc();
        }
    }

    @Override // com.tplink.iot.kasadevices.onboarding.softap.view.kasahub.base.KasaHubSoftApGuideBaseFragment, com.tplink.iot.kasadevicescommon.view.BasePagerFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        gd();
        KasaHubSoftApStartGuideActivity kasaHubSoftApStartGuideActivity = this.mHost;
        if (kasaHubSoftApStartGuideActivity != null) {
            kasaHubSoftApStartGuideActivity.Bh();
        }
    }
}
