package com.tplink.iot.robot.onboarding.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentRobotNotFoundBinding;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupEmptyViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.quicksetup.ble.BleAllowActivity;
import com.tplink.iot.view.quicksetup.ble.LocationAllowActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotNotFoundFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00142\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\"\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotNotFoundFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotNotFoundBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupEmptyViewModel;", "Lpf0/j;", "cd", "gd", "", "getLayoutId", "Vc", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotNotFoundFragment extends RobotSetupBaseFragment<FragmentRobotNotFoundBinding, RobotSetupEmptyViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f47686i = "RobotNotFoundFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f47687f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotNotFoundFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotNotFoundFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotNotFoundFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "", "REQUEST_BLE", "I", "REQUEST_LOCATION", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotNotFoundFragment.f47686i;
        }

        private Companion() {
        }
    }

    public RobotNotFoundFragment() {
        super(RobotSetupEmptyViewModel.class);
    }

    private final void cd() {
        if (!com.tplink.iot.view.quicksetup.base.ble.d.f(getActivity())) {
            startActivityForResult(new Intent(getActivity(), (Class<?>) BleAllowActivity.class), 501);
        } else if (com.tplink.iot.view.quicksetup.base.ble.d.b(getActivity())) {
            gd();
        } else {
            startActivityForResult(new Intent(getActivity(), (Class<?>) LocationAllowActivity.class), 500);
        }
    }

    private final void gd() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotConnectDeviceFragment.INSTANCE.a(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(RobotNotFoundFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        RobotUtils.n(fragmentActivityRequireActivity, this$0.Jc().getCurrentDeviceModel().getValue());
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Le();
        }
        PointTextView pointTextView = (PointTextView) getMBinding().f34423e.findViewById(R.id.point_tv_press_button);
        TextView contentTextView = pointTextView != null ? pointTextView.getContentTextView() : null;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        RobotUtils.p(contextRequireContext, contentTextView, R.string.robot_vac_onboarding_not_found_press_button);
        getMBinding().f34424f.setVisibility(0);
        com.tplink.iot.view.quicksetup.base.j.o0(getActivity(), getMBinding().f34424f, Jc().getCurrentDeviceModel().getValue(), new w0.i() { // from class: com.tplink.iot.robot.onboarding.view.s
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                RobotNotFoundFragment.jd(this.f47762a);
            }
        }, null);
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47687f.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_not_found;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 500 && i12 == -1) {
            gd();
        } else {
            super.onActivityResult(i11, i12, intent);
        }
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_try_again) {
            cd();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            Jc().p2(RobotSetupViewModel.INSTANCE.d());
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
