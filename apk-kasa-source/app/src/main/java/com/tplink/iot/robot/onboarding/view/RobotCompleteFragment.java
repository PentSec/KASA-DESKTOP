package com.tplink.iot.robot.onboarding.view;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.databinding.FragmentRobotCompleteBinding;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.view.firmware.RobotFirmwareUpdateFragment;
import com.tplink.iot.robot.onboarding.view.firmware.RobotUpdateFwSuccessFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.devices.common.DeviceCommonConstant;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotCompleteFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J#\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u0012\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotCompleteFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotCompleteBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupFirmwareViewModel;", "Lpf0/j;", "kd", "qd", "", DeviceCommonConstant.KEY_FW_VER, "", "isNeedUpgrade", "pd", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "", "getLayoutId", "Uc", "Vc", "Wc", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCompleteFragment extends RobotSetupBaseFragment<FragmentRobotCompleteBinding, RobotSetupFirmwareViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f47649i = "RobotCompleteFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f47650f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotCompleteFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotCompleteFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotCompleteFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotCompleteFragment.f47649i;
        }

        private Companion() {
        }
    }

    public RobotCompleteFragment() {
        super(RobotSetupFirmwareViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void kd() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotUpdateFwSuccessFragment.INSTANCE.a(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pd(String fwVer, Boolean isNeedUpgrade) {
        uo.s.l(Jc().Z0(), Jc().getCurrentDeviceModel().getValue(), Jc().X0(), fwVer, org.apache.commons.lang.b.d(isNeedUpgrade));
    }

    private final void qd() {
        uo.s.j(Jc().Z0(), Jc().getCurrentDeviceModel().getValue(), Jc().Z0(), (int) ((System.currentTimeMillis() - Jc().getOnboardingStartTime()) / 1000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Uc() {
        Pc().X(Jc());
        Pc().b0();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Le();
        }
        qd();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Wc() {
        super.Wc();
        MutableLiveData<zy.n<ThingFirmware>> mutableLiveDataO = Pc().O();
        final yf0.l<zy.n<ThingFirmware>, pf0.j> lVar = new yf0.l<zy.n<ThingFirmware>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.RobotCompleteFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<ThingFirmware> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(zy.n<ThingFirmware> nVar) {
                if (nVar == null || nVar.b() != 0) {
                    this.this$0.kd();
                    return;
                }
                ThingFirmware thingFirmwareA = nVar.a();
                boolean z11 = false;
                if (thingFirmwareA != null && thingFirmwareA.isNeedToUpgrade()) {
                    z11 = true;
                }
                if (z11) {
                    h2 stepCallback = this.this$0.getStepCallback();
                    if (stepCallback != null) {
                        stepCallback.Od(RobotFirmwareUpdateFragment.f47736i.a(), null);
                    }
                } else {
                    this.this$0.kd();
                }
                RobotCompleteFragment robotCompleteFragment = this.this$0;
                ThingFirmware thingFirmwareA2 = nVar.a();
                String fwVer = thingFirmwareA2 != null ? thingFirmwareA2.getFwVer() : null;
                ThingFirmware thingFirmwareA3 = nVar.a();
                robotCompleteFragment.pd(fwVer, thingFirmwareA3 != null ? Boolean.valueOf(thingFirmwareA3.isNeedToUpgrade()) : null);
            }
        };
        mutableLiveDataO.observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCompleteFragment.rd(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47650f.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_complete;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != null && view.getId() == R.id.quicksetup_done) {
            getMBinding().f34082e.setVisibility(0);
            getMBinding().f34078a.setImageResource(hu.a.d(Jc().getCurrentDeviceModel()));
            Pc().J();
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
