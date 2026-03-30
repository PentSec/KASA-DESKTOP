package com.tplink.iot.view.quicksetup.sub.camera;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentCameraV2SdHintBinding;
import com.tplink.iot.view.quicksetup.sub.SubGBaseFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.camera.SubCameraSdCardHintViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SubCameraSdCardHintFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J$\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camera/SubCameraSdCardHintFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraV2SdHintBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/camera/SubCameraSdCardHintViewModel;", "Lpf0/j;", "Ed", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "Dd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "view", "onViewCreated", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraSdCardHintFragment extends SubGBaseFragment<FragmentCameraV2SdHintBinding, SubCameraSdCardHintViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f56627e = new LinkedHashMap();

    private final void Ed() {
        this.f56517c.Od("SubCameraCompleteFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(SubCameraSdCardHintFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public SubCameraSdCardHintViewModel cd() {
        return (SubCameraSdCardHintViewModel) new ViewModelProvider(this).get(SubCameraSdCardHintViewModel.class);
    }

    public void _$_clearFindViewByIdCache() {
        this.f56627e.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_sd_hint;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_bottom) {
            Ed();
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [VDB extends androidx.databinding.ViewDataBinding, androidx.databinding.ViewDataBinding] */
    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        this.f56515a = DataBindingUtil.inflate(inflater, getLayoutId(), container, false);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        j.g(fragmentActivityRequireActivity, "requireActivity()");
        this.f56518d = (SubGViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SubGViewModel.class);
        VM vm2 = this.f56516b;
        this.f56516b = vm2 == 0 ? cd() : (SubCameraSdCardHintViewModel) vm2;
        ((FragmentCameraV2SdHintBinding) this.f56515a).setVariable(BR.presenter, this);
        View root = ((FragmentCameraV2SdHintBinding) this.f56515a).getRoot();
        j.g(root, "binding.root");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        ((FragmentCameraV2SdHintBinding) this.f56515a).f32259i.setNavigationIcon(2131231869);
        ((FragmentCameraV2SdHintBinding) this.f56515a).f32259i.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.quicksetup.sub.camera.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SubCameraSdCardHintFragment.Gd(this.f56640a, view2);
            }
        });
        DeviceModel deviceModelFromValue = DeviceModel.fromValue(this.f56518d.I0());
        DeviceModel deviceModelFromValue2 = DeviceModel.fromValue(this.f56518d.J0().value());
        ((FragmentCameraV2SdHintBinding) this.f56515a).f32253b.setImageResource(vv.c.w(deviceModelFromValue));
        String string = getString(R.string.camera_onboarding_sd_hint1, Integer.valueOf(vv.c.v(deviceModelFromValue)));
        j.g(string, "getString(R.string.camer…dCardSupportGB(hubModel))");
        ((FragmentCameraV2SdHintBinding) this.f56515a).f32255d.setContent(string);
        FragmentCameraV2SdHintBinding fragmentCameraV2SdHintBinding = (FragmentCameraV2SdHintBinding) this.f56515a;
        fragmentCameraV2SdHintBinding.f32261o.setText(vv.c.x(deviceModelFromValue2));
        TextView tvSubCameraHint = fragmentCameraV2SdHintBinding.f32261o;
        j.g(tvSubCameraHint, "tvSubCameraHint");
        tvSubCameraHint.setVisibility(0);
        TextView tvDoFollowing = fragmentCameraV2SdHintBinding.f32260k;
        j.g(tvDoFollowing, "tvDoFollowing");
        tvDoFollowing.setVisibility(8);
        fragmentCameraV2SdHintBinding.f32258g.setContent(getString(vv.c.y(deviceModelFromValue2)));
        PointTextView subCameraPointView = fragmentCameraV2SdHintBinding.f32258g;
        j.g(subCameraPointView, "subCameraPointView");
        subCameraPointView.setVisibility(0);
        PointTextView pointView3 = fragmentCameraV2SdHintBinding.f32257f;
        j.g(pointView3, "pointView3");
        pointView3.setVisibility(8);
    }
}
