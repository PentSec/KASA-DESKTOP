package com.tplink.iot.view.quicksetup.sub.camera;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.Utils.extension.u;
import com.tplink.iot.databinding.FragmentSubCameraCompleteBinding;
import com.tplink.iot.view.quicksetup.sub.SubGBaseFragment;
import com.tplink.iot.view.quicksetup.sub.SubGOnBoardingActivity;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import uo.g;

/* JADX INFO: compiled from: SubCameraCompleteFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0003J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0003J\u0012\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u001a\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camera/SubCameraCompleteFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraCompleteBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "", "Gd", "", "skip", "Lpf0/j;", "Ld", "Od", "Ed", "Landroid/view/View;", "v", "onClick", "getLayoutId", "cd", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraCompleteFragment extends SubGBaseFragment<FragmentSubCameraCompleteBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f56612e = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    @StringRes
    public final int Ed() {
        SubDeviceModel subDeviceModelJ0 = this.f56518d.J0();
        j.g(subDeviceModelJ0, "subGViewModel.currentModel");
        return sx.e.a(subDeviceModelJ0) ? R.string.onboarding_sub_camera_doorbell_exit_install_guide_dialog_message : R.string.onboarding_sub_camera_exit_install_guide_dialog_message;
    }

    @StringRes
    private final int Gd() {
        SubDeviceModel subDeviceModelJ0 = this.f56518d.J0();
        j.g(subDeviceModelJ0, "subGViewModel.currentModel");
        return sx.e.a(subDeviceModelJ0) ? R.string.onboarding_sub_camera_doorbell_mount_doorbell : R.string.onboarding_sub_camera_mount_on_wall;
    }

    private final void Ld(boolean z11) {
        if (z11) {
            g.v(this.f56518d.F0(), true);
        } else {
            g.v(this.f56518d.F0(), false);
        }
    }

    private final void Od() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            l.I(activity, new yf0.l<u, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.camera.SubCameraCompleteFragment$showExitInstallGuideDialog$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(u uVar) {
                    invoke2(uVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(u showTPMaterialDialogV3) {
                    j.h(showTPMaterialDialogV3, "$this$showTPMaterialDialogV3");
                    showTPMaterialDialogV3.m(R.string.onboarding_sub_camera_exit_install_guide_dialog_title);
                    showTPMaterialDialogV3.l(this.this$0.Ed());
                    int btnColorBlue = showTPMaterialDialogV3.getBtnColorBlue();
                    final SubCameraCompleteFragment subCameraCompleteFragment = this.this$0;
                    showTPMaterialDialogV3.i(R.string.action_got_it, btnColorBlue, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.quicksetup.sub.camera.SubCameraCompleteFragment$showExitInstallGuideDialog$1.1
                        {
                            super(0);
                        }

                        @Override // yf0.a
                        public /* bridge */ /* synthetic */ pf0.j invoke() {
                            invoke2();
                            return pf0.j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            subCameraCompleteFragment.gd();
                        }
                    });
                }
            });
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f56612e.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public SubGBaseViewModel cd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_complete;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.btn_install_guide) {
            if (numValueOf != null && numValueOf.intValue() == R.id.btn_done) {
                Ld(true);
                Od();
                return;
            }
            return;
        }
        Ld(false);
        FragmentActivity activity = getActivity();
        SubGOnBoardingActivity subGOnBoardingActivity = activity instanceof SubGOnBoardingActivity ? (SubGOnBoardingActivity) activity : null;
        if (subGOnBoardingActivity != null) {
            subGOnBoardingActivity.jh();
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
        ((FragmentSubCameraCompleteBinding) this.f56515a).f34895c.setImageResource(this.f56518d.Y0().v());
        ((FragmentSubCameraCompleteBinding) this.f56515a).f34894b.setText(Gd());
    }
}
