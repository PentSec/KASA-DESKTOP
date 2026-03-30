package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.view.View;
import android.view.ViewStub;
import androidx.annotation.CallSuper;
import com.tplink.iot.databinding.FragmentWifiSwitchInstallGuideCommonStubPageBinding;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: WiFiSwitchInstallGuideCommonStubFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0017J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonStubFragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideBaseFragment;", "Lcom/tplink/iot/databinding/FragmentWifiSwitchInstallGuideCommonStubPageBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "td", "sd", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class WiFiSwitchInstallGuideCommonStubFragment extends WiFiSwitchInstallGuideBaseFragment<FragmentWifiSwitchInstallGuideCommonStubPageBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f56844o = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56844o.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_wifi_switch_install_guide_common_stub_page;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    @CallSuper
    public void initView() {
        ((FragmentWifiSwitchInstallGuideCommonStubPageBinding) getMBinding()).d(this);
        ((FragmentWifiSwitchInstallGuideCommonStubPageBinding) getMBinding()).f36093d.setText(td());
        ViewStub viewStub = ((FragmentWifiSwitchInstallGuideCommonStubPageBinding) getMBinding()).f36095f.getViewStub();
        if (viewStub != null) {
            viewStub.setLayoutResource(sd());
        }
        ViewStub viewStub2 = ((FragmentWifiSwitchInstallGuideCommonStubPageBinding) getMBinding()).f36095f.getViewStub();
        if (viewStub2 != null) {
            viewStub2.inflate();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            onBackPressed();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            gd();
        }
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public abstract int sd();

    public abstract int td();
}
