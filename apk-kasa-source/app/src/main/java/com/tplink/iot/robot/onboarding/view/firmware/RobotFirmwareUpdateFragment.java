package com.tplink.iot.robot.onboarding.view.firmware;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.databinding.FragmentRobotFirmwareUpdateBinding;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.widget.ProgressBarButton;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import yf0.l;

/* JADX INFO: compiled from: RobotFirmwareUpdateFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0016J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\u0012\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/firmware/RobotFirmwareUpdateFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotFirmwareUpdateBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupFirmwareViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/FwDownloadStatus;", "status", "Lpf0/j;", "sd", "qd", "Cd", "Dd", "", FirebaseAnalytics.Param.CONTENT, "td", "", "getLayoutId", "Uc", "Vc", "Wc", "Landroid/view/View;", "v", "onClick", "", "f", "Z", "isShowingTost", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotFirmwareUpdateFragment extends RobotSetupBaseFragment<FragmentRobotFirmwareUpdateBinding, RobotSetupFirmwareViewModel> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f47737k = "RobotFirmwareUpdateFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isShowingTost;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f47739g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.firmware.RobotFirmwareUpdateFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotFirmwareUpdateFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/firmware/RobotFirmwareUpdateFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return RobotFirmwareUpdateFragment.f47737k;
        }

        private Companion() {
        }
    }

    public RobotFirmwareUpdateFragment() {
        super(RobotSetupFirmwareViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void Cd() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotUpdateFwFailFragment.INSTANCE.a(), null);
        }
    }

    private final void Dd() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotUpdateFwSuccessFragment.INSTANCE.a(), null);
        }
    }

    private final void qd() {
        getMBinding().f34228a.setVisibility(4);
        getMBinding().f34231d.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(RobotFirmwareUpdateFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Jc().p2(RobotSetupViewModel.INSTANCE.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sd(FwDownloadStatus fwDownloadStatus) {
        if (fwDownloadStatus == null) {
            Cd();
        }
        switch (fwDownloadStatus.getErrorCode()) {
            case 1:
                Cd();
                break;
            case 2:
                qd();
                ProgressBarButton progressBarButton = getMBinding().f34231d;
                p pVar = p.f81172a;
                String string = getString(R.string.fw_downloading_prefix);
                j.g(string, "getString(R.string.fw_downloading_prefix)");
                String str = String.format(string, Arrays.copyOf(new Object[]{"0%"}, 1));
                j.g(str, "format(format, *args)");
                progressBarButton.setProgressModeAndTextParams(0, str);
                break;
            case 3:
                Cd();
                break;
            case 4:
                int downloadProgress = fwDownloadStatus.getDownloadProgress();
                ProgressBarButton progressBarButton2 = getMBinding().f34231d;
                p pVar2 = p.f81172a;
                String string2 = getString(R.string.fw_downloading_prefix);
                j.g(string2, "getString(R.string.fw_downloading_prefix)");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(downloadProgress);
                sb2.append('%');
                String str2 = String.format(string2, Arrays.copyOf(new Object[]{sb2.toString()}, 1));
                j.g(str2, "format(format, *args)");
                progressBarButton2.setProgressModeAndTextParams(downloadProgress, str2);
                break;
            case 5:
                getMBinding().f34231d.setModeAndTextParams(2, getResources().getString(R.string.fw_installing));
                break;
            case 6:
                Dd();
                break;
            default:
                Cd();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void td(String str) {
        if (this.isShowingTost) {
            return;
        }
        this.isShowingTost = true;
        new TPMaterialDialogV3.Builder(getContext()).i(str).o(R.string.common_ok, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.robot.onboarding.view.firmware.d
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                RobotFirmwareUpdateFragment.ud(this.f47749a, view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(RobotFirmwareUpdateFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Cd();
        this$0.isShowingTost = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Uc() {
        Pc().X(Jc());
        Jc().K0();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Le();
        }
        getMBinding().f34232e.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.onboarding.view.firmware.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotFirmwareUpdateFragment.rd(this.f47746a, view);
            }
        });
        getMBinding().f34229b.setImageResource(hu.a.d(Jc().getCurrentDeviceModel()));
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Wc() {
        super.Wc();
        MutableLiveData<FwDownloadStatus> mutableLiveDataP = Pc().P();
        final l<FwDownloadStatus, pf0.j> lVar = new l<FwDownloadStatus, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.firmware.RobotFirmwareUpdateFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FwDownloadStatus fwDownloadStatus) {
                invoke2(fwDownloadStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FwDownloadStatus it) {
                RobotFirmwareUpdateFragment robotFirmwareUpdateFragment = this.this$0;
                j.g(it, "it");
                robotFirmwareUpdateFragment.sd(it);
            }
        };
        mutableLiveDataP.observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.firmware.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotFirmwareUpdateFragment.yd(lVar, obj);
            }
        });
        MutableLiveData<Integer> mutableLiveDataI = Pc().I();
        final l<Integer, pf0.j> lVar2 = new l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.firmware.RobotFirmwareUpdateFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                if (num != null && num.intValue() == -3004) {
                    RobotFirmwareUpdateFragment robotFirmwareUpdateFragment = this.this$0;
                    String string = robotFirmwareUpdateFragment.getString(R.string.robot_fw_update_failed);
                    j.g(string, "getString(R.string.robot_fw_update_failed)");
                    robotFirmwareUpdateFragment.td(string);
                    return;
                }
                if (num != null && num.intValue() == -3008) {
                    RobotFirmwareUpdateFragment robotFirmwareUpdateFragment2 = this.this$0;
                    String string2 = robotFirmwareUpdateFragment2.getString(R.string.robot_power_switch_turn_off);
                    j.g(string2, "getString(R.string.robot_power_switch_turn_off)");
                    robotFirmwareUpdateFragment2.td(string2);
                    return;
                }
                if (num != null && num.intValue() == -3001) {
                    RobotFirmwareUpdateFragment robotFirmwareUpdateFragment3 = this.this$0;
                    String string3 = robotFirmwareUpdateFragment3.getString(R.string.robot_operation_start_clean_failed_low_battery);
                    j.g(string3, "getString(R.string.robot…clean_failed_low_battery)");
                    robotFirmwareUpdateFragment3.td(string3);
                }
            }
        };
        mutableLiveDataI.observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.firmware.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotFirmwareUpdateFragment.Ad(lVar2, obj);
            }
        });
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47739g.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_firmware_update;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z11 = false;
        if (view != null && view.getId() == R.id.btn_update) {
            z11 = true;
        }
        if (z11) {
            Pc().Y();
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
