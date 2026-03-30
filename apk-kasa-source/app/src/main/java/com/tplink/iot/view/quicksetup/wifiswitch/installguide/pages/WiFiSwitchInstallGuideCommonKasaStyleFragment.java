package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.ui.CustomTypefaceSpan;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.o;
import com.tplink.iot.Utils.extension.w;
import com.tplink.iot.databinding.FragmentWifiSwitchInstallGuideCommonKasaStyleBinding;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import ux.WiFiSwitchInstallGuideKasaViewData;

/* JADX INFO: compiled from: WiFiSwitchInstallGuideCommonKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0017J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u001c\u0010\u000f\u001a\u00020\u00052\b\b\u0001\u0010\r\u001a\u00020\u00072\b\b\u0001\u0010\u000e\u001a\u00020\u0007H\u0004J\b\u0010\u0010\u001a\u00020\u0005H&J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonKasaStyleFragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideBaseFragment;", "Lcom/tplink/iot/databinding/FragmentWifiSwitchInstallGuideCommonKasaStyleBinding;", "Lux/a;", "viewData", "Lpf0/j;", "Cd", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "mainTextId", "redTextId", "Ad", "td", "ud", "sd", "o", "Lux/a;", "yd", "()Lux/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class WiFiSwitchInstallGuideCommonKasaStyleFragment extends WiFiSwitchInstallGuideBaseFragment<FragmentWifiSwitchInstallGuideCommonKasaStyleBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final WiFiSwitchInstallGuideKasaViewData mViewData;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f56843p = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    private final void Cd(WiFiSwitchInstallGuideKasaViewData wiFiSwitchInstallGuideKasaViewData) {
        FragmentWifiSwitchInstallGuideCommonKasaStyleBinding fragmentWifiSwitchInstallGuideCommonKasaStyleBinding = (FragmentWifiSwitchInstallGuideCommonKasaStyleBinding) getMBinding();
        fragmentWifiSwitchInstallGuideCommonKasaStyleBinding.f36083k.setText(wiFiSwitchInstallGuideKasaViewData.getTitleId());
        if (wiFiSwitchInstallGuideKasaViewData.getDescriptionId() != 0) {
            fragmentWifiSwitchInstallGuideCommonKasaStyleBinding.f36082i.setText(wiFiSwitchInstallGuideKasaViewData.getDescriptionId());
            fragmentWifiSwitchInstallGuideCommonKasaStyleBinding.f36082i.setVisibility(0);
        }
        if (wiFiSwitchInstallGuideKasaViewData.getSvgPath().length() > 0) {
            fragmentWifiSwitchInstallGuideCommonKasaStyleBinding.f36081g.setImageAsset(wiFiSwitchInstallGuideKasaViewData.getSvgPath());
            fragmentWifiSwitchInstallGuideCommonKasaStyleBinding.f36081g.setVisibility(0);
        }
        if (wiFiSwitchInstallGuideKasaViewData.getAnimationPath().length() > 0) {
            fragmentWifiSwitchInstallGuideCommonKasaStyleBinding.f36084o.setVisibility(0);
            fragmentWifiSwitchInstallGuideCommonKasaStyleBinding.f36084o.setAnimation(wiFiSwitchInstallGuideKasaViewData.getAnimationPath());
            fragmentWifiSwitchInstallGuideCommonKasaStyleBinding.f36084o.setProgress(0.0f);
            fragmentWifiSwitchInstallGuideCommonKasaStyleBinding.f36084o.q();
        }
        fragmentWifiSwitchInstallGuideCommonKasaStyleBinding.f36076b.setText(wiFiSwitchInstallGuideKasaViewData.getPrimaryButtonTextId());
        Integer secondaryButtonTextId = wiFiSwitchInstallGuideKasaViewData.getSecondaryButtonTextId();
        TextViewPlus setupViewsByViewData$lambda$3$lambda$2 = ((FragmentWifiSwitchInstallGuideCommonKasaStyleBinding) getMBinding()).f36077c;
        j.g(setupViewsByViewData$lambda$3$lambda$2, "setupViewsByViewData$lambda$3$lambda$2");
        setupViewsByViewData$lambda$3$lambda$2.setVisibility(secondaryButtonTextId != null ? 0 : 8);
        if (secondaryButtonTextId != null) {
            setupViewsByViewData$lambda$3$lambda$2.setText(secondaryButtonTextId.intValue());
        }
        Integer linkButtonTextId = wiFiSwitchInstallGuideKasaViewData.getLinkButtonTextId();
        if (linkButtonTextId != null) {
            ((FragmentWifiSwitchInstallGuideCommonKasaStyleBinding) getMBinding()).f36075a.setText(linkButtonTextId.intValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void Ad(@StringRes int i11, @StringRes int i12) {
        String string = getString(i12);
        j.g(string, "getString(redTextId)");
        String string2 = getString(i11, string);
        j.g(string2, "getString(mainTextId, redText)");
        int color = ContextCompat.getColor(requireContext(), R.color.common_iot_red);
        int iQ = StringsKt__StringsKt.Q(string2, string, 0, false, 6, null);
        int iQ2 = StringsKt__StringsKt.Q(string2, string, 0, false, 6, null) + string.length();
        SpannableString spannableString = new SpannableString(string2);
        if (iQ >= 0 && iQ < iQ2) {
            spannableString.setSpan(new ForegroundColorSpan(color), iQ, iQ2, 33);
        }
        CustomTypefaceSpan customTypefaceSpan = new CustomTypefaceSpan("", o.a(getContext(), "Roboto/Roboto-Medium.ttf"));
        customTypefaceSpan.c("Roboto/Roboto-Medium.ttf");
        spannableString.setSpan(customTypefaceSpan, iQ, iQ2, 33);
        w.c(((FragmentWifiSwitchInstallGuideCommonKasaStyleBinding) getMBinding()).f36082i, spannableString);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56843p.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_wifi_switch_install_guide_common_kasa_style;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    @CallSuper
    public void initView() {
        ((FragmentWifiSwitchInstallGuideCommonKasaStyleBinding) getMBinding()).d(this);
        WiFiSwitchInstallGuideKasaViewData mViewData = getMViewData();
        if (mViewData != null) {
            Cd(mViewData);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.image_nav_back) {
            onBackPressed();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.image_menu_close) {
            gd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.button_primary) {
            td();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.button_secondary) {
            ud();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.button_link_text) {
            sd();
        }
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public abstract void td();

    /* JADX INFO: renamed from: yd, reason: from getter */
    protected WiFiSwitchInstallGuideKasaViewData getMViewData() {
        return this.mViewData;
    }

    public void sd() {
    }

    public void ud() {
    }
}
