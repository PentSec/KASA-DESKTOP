package com.tplink.iot.view.quicksetup.sub.camera;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentSubCameraPowerUpBinding;
import com.tplink.iot.view.quicksetup.sub.SubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SubCameraPowerUpFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u001a\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camera/SubCameraPowerUpFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraPowerUpBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "", "getLayoutId", "cd", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraPowerUpFragment extends SubGBaseFragment<FragmentSubCameraPowerUpBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f56623e = new LinkedHashMap();

    public void _$_clearFindViewByIdCache() {
        this.f56623e.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public SubGBaseViewModel cd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_power_up;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            this.f56517c.Od("SubCameraCheckLedStatusFragment.TAG", null);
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
        qx.d dVarU0 = this.f56518d.u0();
        j.g(dVarU0, "subGViewModel.childCameraGuideResources");
        FragmentSubCameraPowerUpBinding fragmentSubCameraPowerUpBinding = (FragmentSubCameraPowerUpBinding) this.f56515a;
        fragmentSubCameraPowerUpBinding.f35110p.setText(dVarU0.n());
        fragmentSubCameraPowerUpBinding.f35108k.setText(dVarU0.u());
        fragmentSubCameraPowerUpBinding.f35109o.setText(dVarU0.s());
        fragmentSubCameraPowerUpBinding.f35102c.setImageResource(dVarU0.c());
        fragmentSubCameraPowerUpBinding.f35103d.setImageResource(dVarU0.g());
        fragmentSubCameraPowerUpBinding.f35104e.setImageResource(dVarU0.q());
        fragmentSubCameraPowerUpBinding.f35105f.setImageResource(dVarU0.r());
        LinearLayout layoutStep3 = fragmentSubCameraPowerUpBinding.f35106g;
        j.g(layoutStep3, "layoutStep3");
        layoutStep3.setVisibility(dVarU0.o() ? 0 : 8);
    }
}
