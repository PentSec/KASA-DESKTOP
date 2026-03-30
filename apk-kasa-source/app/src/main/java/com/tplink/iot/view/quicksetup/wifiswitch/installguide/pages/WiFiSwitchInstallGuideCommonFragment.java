package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.view.View;
import android.widget.Button;
import androidx.annotation.CallSuper;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentWifiSwitchInstallGuideCommonBinding;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ux.WiFiSwitchInstallGuideViewData;

/* JADX INFO: compiled from: WiFiSwitchInstallGuideCommonFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0017J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u001c\u0010\u000f\u001a\u00020\u00052\b\b\u0001\u0010\r\u001a\u00020\u00072\b\b\u0001\u0010\u000e\u001a\u00020\u0007H\u0004J\b\u0010\u0010\u001a\u00020\u0005H&J\b\u0010\u0011\u001a\u00020\u0005H\u0016R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonFragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideBaseFragment;", "Lcom/tplink/iot/databinding/FragmentWifiSwitchInstallGuideCommonBinding;", "Lux/b;", "viewData", "Lpf0/j;", "Ad", "", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "mainTextId", "redTextId", "yd", "sd", "td", "o", "Lux/b;", "ud", "()Lux/b;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class WiFiSwitchInstallGuideCommonFragment extends WiFiSwitchInstallGuideBaseFragment<FragmentWifiSwitchInstallGuideCommonBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final WiFiSwitchInstallGuideViewData mViewData;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f56841p = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ad(WiFiSwitchInstallGuideViewData wiFiSwitchInstallGuideViewData) {
        FragmentWifiSwitchInstallGuideCommonBinding fragmentWifiSwitchInstallGuideCommonBinding = (FragmentWifiSwitchInstallGuideCommonBinding) getMBinding();
        fragmentWifiSwitchInstallGuideCommonBinding.f36068k.setText(wiFiSwitchInstallGuideViewData.getTitleId());
        fragmentWifiSwitchInstallGuideCommonBinding.f36067i.setText(wiFiSwitchInstallGuideViewData.getDescriptionId());
        fragmentWifiSwitchInstallGuideCommonBinding.f36064e.setImageResource(wiFiSwitchInstallGuideViewData.getImageId());
        fragmentWifiSwitchInstallGuideCommonBinding.f36060a.setText(wiFiSwitchInstallGuideViewData.getPrimaryButtonTextId());
        fragmentWifiSwitchInstallGuideCommonBinding.f36066g.setImageAsset(wiFiSwitchInstallGuideViewData.getSvgPath());
        Integer secondaryButtonTextId = wiFiSwitchInstallGuideViewData.getSecondaryButtonTextId();
        Button button = ((FragmentWifiSwitchInstallGuideCommonBinding) getMBinding()).f36061b;
        j.g(button, "this");
        button.setVisibility(secondaryButtonTextId != null ? 0 : 8);
        if (secondaryButtonTextId != null) {
            button.setText(secondaryButtonTextId.intValue());
        }
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56841p.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_wifi_switch_install_guide_common;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    @CallSuper
    public void initView() {
        ((FragmentWifiSwitchInstallGuideCommonBinding) getMBinding()).d(this);
        WiFiSwitchInstallGuideViewData mViewData = getMViewData();
        if (mViewData != null) {
            Ad(mViewData);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            onBackPressed();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            gd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_primary) {
            sd();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_secondary) {
            td();
        }
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public abstract void sd();

    /* JADX INFO: renamed from: ud, reason: from getter */
    protected WiFiSwitchInstallGuideViewData getMViewData() {
        return this.mViewData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void yd(@StringRes int i11, @StringRes int i12) {
        String string = getString(i12);
        j.g(string, "getString(redTextId)");
        String string2 = getString(i11, string);
        j.g(string2, "getString(mainTextId, redText)");
        w0.f(((FragmentWifiSwitchInstallGuideCommonBinding) getMBinding()).f36067i, string2, string, ContextCompat.getColor(requireContext(), R.color.common_iot_red));
    }

    public void td() {
    }
}
