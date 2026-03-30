package com.tplink.iot.robot.onboarding.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.FragmentRobotSetNameBinding;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetNameViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotSetNameFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotSetNameFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotSetNameBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetNameViewModel;", "Lpf0/j;", "jd", "gd", "", "getLayoutId", "Landroid/view/View;", "v", "onClick", "Vc", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotSetNameFragment extends RobotSetupBaseFragment<FragmentRobotSetNameBinding, RobotSetNameViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f47713i = "RobotSetNameFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f47714f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotSetNameFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotSetNameFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotSetNameFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotSetNameFragment.f47713i;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotSetNameFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/robot/onboarding/view/RobotSetNameFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            kotlin.jvm.internal.j.h(s11, "s");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int i11, int i12, int i13) {
            kotlin.jvm.internal.j.h(s11, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int i11, int i12, int i13) {
            kotlin.jvm.internal.j.h(s11, "s");
            RobotSetNameFragment.cd(RobotSetNameFragment.this).getIsNextEnable().set(RobotSetNameFragment.cd(RobotSetNameFragment.this).o(s11.toString()));
        }
    }

    public RobotSetNameFragment() {
        super(RobotSetNameViewModel.class);
    }

    public static final /* synthetic */ RobotSetNameViewModel cd(RobotSetNameFragment robotSetNameFragment) {
        return robotSetNameFragment.Pc();
    }

    private final void gd() {
        FamilyInfo familyInfoI1 = ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).i1();
        List<RoomInfo> rooms = familyInfoI1 != null ? familyInfoI1.getRooms() : null;
        if (rooms == null || rooms.isEmpty()) {
            h2 stepCallback = getStepCallback();
            if (stepCallback != null) {
                stepCallback.Od(RobotRoomCustomFragment.INSTANCE.a(), null);
                return;
            }
            return;
        }
        h2 stepCallback2 = getStepCallback();
        if (stepCallback2 != null) {
            stepCallback2.Od(RobotRoomSelectFragment.INSTANCE.a(), null);
        }
    }

    private final void jd() {
        ObservableBoolean isNextEnable = Pc().getIsNextEnable();
        RobotSetNameViewModel robotSetNameViewModelPc = Pc();
        String str = Jc().n1().get();
        if (str == null) {
            str = "";
        }
        isNextEnable.set(robotSetNameViewModelPc.o(str));
        getMBinding().f34530b.f(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(RobotSetNameFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Jc().p2(RobotSetupViewModel.INSTANCE.d());
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Le();
        }
        getMBinding().f34532d.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.onboarding.view.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotSetNameFragment.kd(this.f47723a, view);
            }
        });
        Jc().Y0().set(getString(R.string.robot_vacuum));
        jd();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47714f.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_set_name;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z11 = false;
        if (view != null && view.getId() == R.id.btn_bottom) {
            z11 = true;
        }
        if (z11) {
            com.tplink.iot.view.quicksetup.base.j.O(getActivity());
            gd();
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
