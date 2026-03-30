package com.tplink.iot.view.quicksetup.sub.switches;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentSubgSwitchHowToInstallBinding;
import com.tplink.iot.devices.switches.view.SwitchInstallGuideFragment;
import com.tplink.iot.view.quicksetup.sub.SubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.j;
import pf0.f;
import yf0.a;

/* JADX INFO: compiled from: SubGSwitchInstallGuideFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0012\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016R\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/switches/SubGSwitchInstallGuideFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubgSwitchHowToInstallBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "", "getLayoutId", "cd", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "", "e", "Lpf0/f;", "Dd", "()Ljava/lang/String;", "mDeviceModel", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubGSwitchInstallGuideFragment extends SubGBaseFragment<FragmentSubgSwitchHowToInstallBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f56750f = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f mDeviceModel = b.b(new a<String>() { // from class: com.tplink.iot.view.quicksetup.sub.switches.SubGSwitchInstallGuideFragment$mDeviceModel$2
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
        this.f56750f.clear();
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
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        getChildFragmentManager().beginTransaction().add(R.id.fragment_container, SwitchInstallGuideFragment.INSTANCE.a(Dd()), "SwitchInstallGuideFragment").commit();
    }
}
