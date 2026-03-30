package com.tplink.iot.view.quicksetup.sub.camera;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentSubCameraLedStillOffBinding;
import com.tplink.iot.view.quicksetup.sub.SubGBaseFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SubCameraLedStillOffFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0005\u001a\u00020\u0004H\u0003J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\u001a\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camera/SubCameraLedStillOffFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraLedStillOffBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "", "Dd", "Lpf0/j;", "Ed", "Landroid/view/View;", "v", "onClick", "getLayoutId", "cd", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraLedStillOffFragment extends SubGBaseFragment<FragmentSubCameraLedStillOffBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f56616e = new LinkedHashMap();

    @StringRes
    private final int Dd() {
        SubDeviceModel subDeviceModelJ0 = this.f56518d.J0();
        j.g(subDeviceModelJ0, "subGViewModel.currentModel");
        return sx.e.a(subDeviceModelJ0) ? R.string.onboarding_sub_camera_doorbell_led_still_off : R.string.onboarding_sub_camera_led_still_off;
    }

    private final void Ed() {
        String string = getString(R.string.technical_support_upper);
        j.g(string, "getString(R.string.technical_support_upper)");
        String string2 = getString(R.string.if_the_problem_persists_please_contact, string);
        j.g(string2, "getString(R.string.if_th…ct, technicalSupportText)");
        w0.g(((FragmentSubCameraLedStillOffBinding) this.f56515a).f35076b, string2, string, ContextCompat.getColor(requireContext(), R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.quicksetup.sub.camera.a
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                SubCameraLedStillOffFragment.Gd(this.f56634a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(SubCameraLedStillOffFragment this$0) {
        j.h(this$0, "this$0");
        com.tplink.iot.view.quicksetup.base.j.J(this$0.getActivity(), this$0.f56518d.J0().value());
    }

    public void _$_clearFindViewByIdCache() {
        this.f56616e.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public SubGBaseViewModel cd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_led_still_off;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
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
        ((FragmentSubCameraLedStillOffBinding) this.f56515a).f35077c.setText(Dd());
        Ed();
    }
}
