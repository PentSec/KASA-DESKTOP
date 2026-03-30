package com.tplink.iot.robot.onboarding.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.databinding.FragmentRobotCheckStatusBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupEmptyViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.quicksetup.ble.BleAllowActivity;
import com.tplink.iot.view.quicksetup.ble.LocationAllowActivity;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGView;

/* JADX INFO: compiled from: RobotCheckStatusFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00142\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\"\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotCheckStatusFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotCheckStatusBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupEmptyViewModel;", "Lpf0/j;", "Zc", "cd", "", "getLayoutId", "Vc", "Landroid/view/View;", "v", "onClick", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCheckStatusFragment extends RobotSetupBaseFragment<FragmentRobotCheckStatusBinding, RobotSetupEmptyViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f47646i = "RobotCheckStatusFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f47647f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotCheckStatusFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotCheckStatusFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotCheckStatusFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "", "REQUEST_BLE", "I", "REQUEST_LOCATION", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotCheckStatusFragment.f47646i;
        }

        private Companion() {
        }
    }

    public RobotCheckStatusFragment() {
        super(RobotSetupEmptyViewModel.class);
    }

    private final void Zc() {
        if (!com.tplink.iot.view.quicksetup.base.ble.d.f(getActivity())) {
            startActivityForResult(new Intent(getActivity(), (Class<?>) BleAllowActivity.class), 501);
            return;
        }
        if (z70.b.d()) {
            if (r10.d.H0().c("has_refused_location_permission", false)) {
                cd();
                return;
            } else if (com.tplink.iot.view.quicksetup.base.ble.d.c(getActivity()) && com.tplink.iot.view.quicksetup.base.ble.d.h(getActivity())) {
                cd();
                return;
            } else {
                startActivityForResult(new Intent(getActivity(), (Class<?>) LocationAllowActivity.class), 500);
                return;
            }
        }
        if (com.tplink.iot.view.quicksetup.base.ble.d.b(getActivity())) {
            cd();
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) LocationAllowActivity.class);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.startActivityForResult(intent, 500);
        }
    }

    private final void cd() {
        Jc().y1();
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotConnectDeviceFragment.INSTANCE.a(), null);
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        RobotUtils.p(contextRequireContext, getMBinding().f34042f, R.string.robot_vac_onboarding_press_buttons);
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = getMBinding().f34040d;
        kotlin.jvm.internal.j.g(pAGView, "mBinding.pagSetupMode");
        PAGViewFeature.Companion.d(companion, this, pAGView, hu.a.a(Jc().getCurrentDeviceModel()), null, 8, null);
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47647f.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_check_status;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == 500 && i12 == -1) {
            Zc();
        } else if (i11 == 501 && i12 == -1) {
            Zc();
        } else {
            super.onActivityResult(i11, i12, intent);
        }
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        h2 stepCallback;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            Jc().p2(RobotSetupViewModel.INSTANCE.c());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            Zc();
        } else {
            if (numValueOf == null || numValueOf.intValue() != R.id.tv_bottom_tip || (stepCallback = getStepCallback()) == null) {
                return;
            }
            stepCallback.Od(RobotGuideResetFragment.INSTANCE.a(), null);
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
