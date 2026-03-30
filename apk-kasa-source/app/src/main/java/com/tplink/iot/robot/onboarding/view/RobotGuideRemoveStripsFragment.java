package com.tplink.iot.robot.onboarding.view;

import android.view.View;
import com.tplink.iot.databinding.FragmentRobotGuideRemoveStripsBinding;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupEmptyViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: RobotGuideRemoveStripsFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotGuideRemoveStripsFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotGuideRemoveStripsBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupEmptyViewModel;", "", "Zc", "", "getLayoutId", "Lpf0/j;", "Vc", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotGuideRemoveStripsFragment extends RobotSetupBaseFragment<FragmentRobotGuideRemoveStripsBinding, RobotSetupEmptyViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f47674i = "RobotGuideRemoveStripsFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f47675f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotGuideRemoveStripsFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotGuideRemoveStripsFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotGuideRemoveStripsFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotGuideRemoveStripsFragment.f47674i;
        }

        private Companion() {
        }
    }

    public RobotGuideRemoveStripsFragment() {
        super(RobotSetupEmptyViewModel.class);
    }

    private final boolean Zc() {
        return StringsKt__StringsKt.F(Jc().getCurrentDeviceModel().getValue(), "Lite", false, 2, null);
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        getMBinding().f34271c.setImageResource(hu.a.h(Jc().getCurrentDeviceModel()));
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47675f.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_guide_remove_strips;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            Jc().p2(RobotSetupViewModel.INSTANCE.c());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_next) {
            if (Zc()) {
                h2 stepCallback = getStepCallback();
                if (stepCallback != null) {
                    stepCallback.Od(RobotPrepareFragment.INSTANCE.a(), null);
                    return;
                }
                return;
            }
            h2 stepCallback2 = getStepCallback();
            if (stepCallback2 != null) {
                stepCallback2.Od(RobotGuideInstallFragment.INSTANCE.a(), null);
            }
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
