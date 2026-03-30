package com.tplink.iot.robot.onboarding.view.firmware;

import android.view.View;
import android.widget.TextView;
import com.tplink.iot.databinding.FragmentRobotAutoUpdateBinding;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.view.RobotMapHintFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.ipcamera.setting.firmware.AutoUpdateTimePickerDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.widget.v;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotAutoUpdateFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \"2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001#B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0007H\u0016R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/firmware/RobotAutoUpdateFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotAutoUpdateBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetupFirmwareViewModel;", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog$a;", "Lpf0/j;", "Zc", "", "getLayoutId", "Uc", "Landroid/view/View;", "v", "onClick", "Vc", "startTimeIndex", "J2", "", "f", "Z", "is24HourFormat", "", "", "g", "[Ljava/lang/String;", "mTimeRangeArr", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog;", "i", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog;", "mTimePickerDialog", "k", "I", "mTime", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotAutoUpdateFragment extends RobotSetupBaseFragment<FragmentRobotAutoUpdateBinding, RobotSetupFirmwareViewModel> implements AutoUpdateTimePickerDialog.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f47730q = "RobotAutoUpdateFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean is24HourFormat;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String[] mTimeRangeArr;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private AutoUpdateTimePickerDialog mTimePickerDialog;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mTime;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f47735o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.firmware.RobotAutoUpdateFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotAutoUpdateFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/firmware/RobotAutoUpdateFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return RobotAutoUpdateFragment.f47730q;
        }

        private Companion() {
        }
    }

    public RobotAutoUpdateFragment() {
        super(RobotSetupFirmwareViewModel.class);
        this.mTime = 180;
    }

    private final void Zc() {
        AutoUpdateTimePickerDialog autoUpdateTimePickerDialog = this.mTimePickerDialog;
        if (autoUpdateTimePickerDialog != null) {
            j.e(autoUpdateTimePickerDialog);
            if (autoUpdateTimePickerDialog.isVisible()) {
                return;
            }
        }
        AutoUpdateTimePickerDialog autoUpdateTimePickerDialogJc = AutoUpdateTimePickerDialog.Jc(this.mTime, this.is24HourFormat);
        this.mTimePickerDialog = autoUpdateTimePickerDialogJc;
        if (autoUpdateTimePickerDialogJc != null) {
            autoUpdateTimePickerDialogJc.Lc(this);
        }
        AutoUpdateTimePickerDialog autoUpdateTimePickerDialog2 = this.mTimePickerDialog;
        if (autoUpdateTimePickerDialog2 != null) {
            autoUpdateTimePickerDialog2.show(getParentFragmentManager(), (String) null);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.setting.firmware.AutoUpdateTimePickerDialog.a
    public void J2(int i11) {
        this.mTime = i11 * 60;
        TextView textView = getMBinding().f33991a;
        String[] strArr = this.mTimeRangeArr;
        if (strArr == null) {
            j.y("mTimeRangeArr");
            strArr = null;
        }
        textView.setText(strArr[i11]);
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Uc() {
        String[] strArrE;
        Pc().X(Jc());
        boolean zU = y.u(requireActivity());
        this.is24HourFormat = zU;
        if (zU) {
            strArrE = v.f();
            j.g(strArrE, "getAutoUpdateTimeRangeList24Hour()");
        } else {
            strArrE = v.e();
            j.g(strArrE, "getAutoUpdateTimeRangeList()");
        }
        this.mTimeRangeArr = strArrE;
        Jc().K0();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Le();
        }
        FragmentRobotAutoUpdateBinding mBinding = getMBinding();
        TextView textView = mBinding.f33991a;
        String[] strArr = this.mTimeRangeArr;
        if (strArr == null) {
            j.y("mTimeRangeArr");
            strArr = null;
        }
        textView.setText(strArr[3]);
        mBinding.f33991a.setOnClickListener(this);
        mBinding.f33992b.setOnClickListener(this);
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47735o.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_auto_update;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.btn_got_it) {
            if (numValueOf != null && numValueOf.intValue() == R.id.auto_update_time) {
                Zc();
                return;
            }
            return;
        }
        if (!Jc().G1()) {
            Pc().U(this.mTime);
            getMBinding().f33992b.h();
            Tc();
        } else {
            h2 stepCallback = getStepCallback();
            if (stepCallback != null) {
                stepCallback.Od(RobotMapHintFragment.INSTANCE.a(), null);
            }
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
