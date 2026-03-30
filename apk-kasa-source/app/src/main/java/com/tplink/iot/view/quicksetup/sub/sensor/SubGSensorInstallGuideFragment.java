package com.tplink.iot.view.quicksetup.sub.sensor;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.iot.a0;
import com.tplink.iot.databinding.FragmentSubgSwitchHowToInstallBinding;
import com.tplink.iot.devices.sensor.view.ButtonInstallSelectWayChildFragment;
import com.tplink.iot.devices.sensor.view.ContactSensorInstallGuideFragment;
import com.tplink.iot.devices.sensor.view.MotionSensorInstallGuideFragment;
import com.tplink.iot.view.quicksetup.sub.SubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.j;
import kotlin.text.t;
import pf0.f;
import yf0.a;

/* JADX INFO: compiled from: SubGSensorInstallGuideFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/sensor/SubGSensorInstallGuideFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubgSwitchHowToInstallBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "", "getLayoutId", "cd", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "", "e", "Z", "isButton", "f", "I", "selectWay", "", "g", "Lpf0/f;", "Dd", "()Ljava/lang/String;", "mDeviceModel", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubGSensorInstallGuideFragment extends SubGBaseFragment<FragmentSubgSwitchHowToInstallBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isButton;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int selectWay;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f56747i = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final f mDeviceModel = b.b(new a<String>() { // from class: com.tplink.iot.view.quicksetup.sub.sensor.SubGSensorInstallGuideFragment$mDeviceModel$2
        {
            super(0);
        }

        @Override // yf0.a
        public final String invoke() {
            return ((SubGBaseFragment) this.this$0).f56518d.J0().value();
        }
    });

    private final String Dd() {
        Object value = this.mDeviceModel.getValue();
        j.g(value, "<get-mDeviceModel>(...)");
        return (String) value;
    }

    public void _$_clearFindViewByIdCache() {
        this.f56747i.clear();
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
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_continue_add) {
            Tc();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next && this.isButton) {
            Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("SensorInstallGuide");
            j.f(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.tplink.iot.devices.sensor.view.ButtonInstallSelectWayChildFragment");
            int selectedWay = ((ButtonInstallSelectWayChildFragment) fragmentFindFragmentByTag).getSelectedWay();
            this.selectWay = selectedWay;
            if (selectedWay == 1) {
                this.f56517c.Od("ButtonInstallGuideObFragment", null);
            } else if (selectedWay == 2) {
                this.f56517c.Od("ButtonS200DInstallGuideObFragment", null);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        Fragment fragmentD = a0.d(Dd(), com.tplink.iot.view.quicksetup.base.f.a().getName());
        if (a0.x(Dd())) {
            j.f(fragmentD, "null cannot be cast to non-null type com.tplink.iot.devices.sensor.view.MotionSensorInstallGuideFragment");
            ((MotionSensorInstallGuideFragment) fragmentD).gd(true);
        } else if (a0.v(Dd())) {
            j.f(fragmentD, "null cannot be cast to non-null type com.tplink.iot.devices.sensor.view.ContactSensorInstallGuideFragment");
            ((ContactSensorInstallGuideFragment) fragmentD).gd(true);
        } else if (a0.t(Dd())) {
            ((FragmentSubgSwitchHowToInstallBinding) this.f56515a).f35550a.setVisibility(8);
            ((FragmentSubgSwitchHowToInstallBinding) this.f56515a).f35551b.setVisibility(8);
            ((FragmentSubgSwitchHowToInstallBinding) this.f56515a).f35552c.setVisibility(0);
            ((FragmentSubgSwitchHowToInstallBinding) this.f56515a).f35555f.setVisibility(0);
            this.isButton = true;
            j.f(fragmentD, "null cannot be cast to non-null type com.tplink.iot.devices.sensor.view.ButtonInstallSelectWayChildFragment");
            ButtonInstallSelectWayChildFragment buttonInstallSelectWayChildFragment = (ButtonInstallSelectWayChildFragment) fragmentD;
            if (t.C(Dd(), "S200D", false, 2, null)) {
                buttonInstallSelectWayChildFragment.ud(true);
            }
            buttonInstallSelectWayChildFragment.td(true);
        } else {
            j.f(fragmentD, "null cannot be cast to non-null type com.tplink.iot.devices.sensor.view.MotionSensorInstallGuideFragment");
            ((MotionSensorInstallGuideFragment) fragmentD).gd(true);
        }
        getChildFragmentManager().beginTransaction().add(R.id.fragment_container, fragmentD, "SensorInstallGuide").commit();
    }
}
