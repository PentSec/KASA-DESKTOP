package com.tplink.iot.devices.sensor.view;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentSubgSwitchHowToInstallBinding;
import com.tplink.iot.view.quicksetup.sub.SubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorInstallGuideFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u001a\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016R$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001a\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/ButtonS200DInstallGuideObFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubgSwitchHowToInstallBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "", "getLayoutId", "cd", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "", "e", "Ljava/lang/String;", "getDeviceMode", "()Ljava/lang/String;", "setDeviceMode", "(Ljava/lang/String;)V", "deviceMode", "f", "Lpf0/f;", "getMDeviceModel", "mDeviceModel", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ButtonS200DInstallGuideObFragment extends SubGBaseFragment<FragmentSubgSwitchHowToInstallBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String deviceMode;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f40860g = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mDeviceModel = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.sensor.view.ButtonS200DInstallGuideObFragment$mDeviceModel$2
        {
            super(0);
        }

        @Override // yf0.a
        public final String invoke() {
            return ((SubGBaseFragment) this.this$0).f56518d.J0().value();
        }
    });

    public void _$_clearFindViewByIdCache() {
        this.f40860g.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public SubGBaseViewModel cd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_subg_switch_how_to_install;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_done) {
            gd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            gd();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_continue_add) {
            Tc();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        this.deviceMode = this.deviceMode;
        ((FragmentSubgSwitchHowToInstallBinding) this.f56515a).f35555f.setVisibility(0);
        com.tplink.iot.view.quicksetup.base.f.a().getName();
        ButtonS200DInstallGuideFragment buttonS200DInstallGuideFragment = new ButtonS200DInstallGuideFragment();
        buttonS200DInstallGuideFragment.Zc(true);
        getChildFragmentManager().beginTransaction().add(R.id.fragment_container, buttonS200DInstallGuideFragment, "ButtonInstallGuideFragment").commit();
    }
}
