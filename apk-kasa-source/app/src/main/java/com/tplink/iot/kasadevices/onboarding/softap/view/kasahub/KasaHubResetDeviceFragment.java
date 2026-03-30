package com.tplink.iot.kasadevices.onboarding.softap.view.kasahub;

import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.iot.databinding.LayoutKasaCommonPageWithAnimationTemplateBinding;
import com.tplink.iot.devicecommon.feature.LottieAnimationViewFeature;
import com.tplink.iot.kasadevices.onboarding.softap.view.kasahub.base.KasaHubSoftApGuideBaseFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaHubResetDeviceFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/kasadevices/onboarding/softap/view/kasahub/KasaHubResetDeviceFragment;", "Lcom/tplink/iot/kasadevices/onboarding/softap/view/kasahub/base/KasaHubSoftApGuideBaseFragment;", "Lcom/tplink/iot/databinding/LayoutKasaCommonPageWithAnimationTemplateBinding;", "Lpf0/j;", "Zc", "Yc", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaHubResetDeviceFragment extends KasaHubSoftApGuideBaseFragment<LayoutKasaCommonPageWithAnimationTemplateBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f44521o = new LinkedHashMap();

    private final void Yc() {
        KasaHubSoftApGuideBaseFragment.Wc(this, KasaHubCheckLedLightFragment.class, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Zc() {
        LottieAnimationViewFeature.Companion companion = LottieAnimationViewFeature.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        j.g(viewLifecycleOwner, "viewLifecycleOwner");
        KasaLottieAnimationView kasaLottieAnimationView = ((LayoutKasaCommonPageWithAnimationTemplateBinding) getMBinding()).f37331g;
        j.g(kasaLottieAnimationView, "mBinding.viewAnimation");
        companion.b(viewLifecycleOwner, kasaLottieAnimationView, "kasa/onboarding/hub/kh100_reset.json");
    }

    @Override // com.tplink.iot.kasadevices.onboarding.softap.view.kasahub.base.KasaHubSoftApGuideBaseFragment, com.tplink.iot.kasadevicescommon.view.BasePagerFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f44521o.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.layout_kasa_common_page_with_animation_template;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        LayoutKasaCommonPageWithAnimationTemplateBinding layoutKasaCommonPageWithAnimationTemplateBinding = (LayoutKasaCommonPageWithAnimationTemplateBinding) getMBinding();
        layoutKasaCommonPageWithAnimationTemplateBinding.d(this);
        layoutKasaCommonPageWithAnimationTemplateBinding.f37330f.setText(R.string.subg_qs_pairing_mode_guide_title);
        ImageView imageMenuClose = layoutKasaCommonPageWithAnimationTemplateBinding.f37327c;
        j.g(imageMenuClose, "imageMenuClose");
        imageMenuClose.setVisibility(8);
        TextViewPlus textSubtitle = layoutKasaCommonPageWithAnimationTemplateBinding.f37329e;
        j.g(textSubtitle, "textSubtitle");
        textSubtitle.setVisibility(0);
        layoutKasaCommonPageWithAnimationTemplateBinding.f37329e.setText(getString(R.string.onboarding_reset_hub_hint_V3, 5));
        layoutKasaCommonPageWithAnimationTemplateBinding.f37326b.setText(R.string.common_next);
        TextViewPlus buttonLinkText = layoutKasaCommonPageWithAnimationTemplateBinding.f37325a;
        j.g(buttonLinkText, "buttonLinkText");
        buttonLinkText.setVisibility(4);
        Zc();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.image_nav_back) {
            onBackPressed();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.button_primary) {
            Yc();
        }
    }

    @Override // com.tplink.iot.kasadevices.onboarding.softap.view.kasahub.base.KasaHubSoftApGuideBaseFragment, com.tplink.iot.kasadevicescommon.view.BasePagerFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
