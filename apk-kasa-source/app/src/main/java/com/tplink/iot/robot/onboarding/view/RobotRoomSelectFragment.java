package com.tplink.iot.robot.onboarding.view;

import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.adapter.quicksetup.RoomLocationAdapter;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.databinding.FragmentRobotRoomSelectBinding;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetRoomViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotRoomSelectFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotRoomSelectFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotRoomSelectBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetRoomViewModel;", "Lpf0/j;", "ud", "td", "sd", "Ed", "", "isFailed", "Dd", "", "getLayoutId", "Vc", "Landroid/view/View;", "v", "onClick", "Uc", "", "f", "Ljava/lang/String;", "selectedLocation", "", "Lcom/tplink/iot/cloud/bean/family/common/RoomInfo;", "g", "Ljava/util/List;", "roomList", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotRoomSelectFragment extends RobotSetupBaseFragment<FragmentRobotRoomSelectBinding, RobotSetRoomViewModel> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f47701o = "RobotRoomSelectFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String selectedLocation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<? extends RoomInfo> roomList;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f47704i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotRoomSelectFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotRoomSelectFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotRoomSelectFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "", "DEFAULT_SELECTED_POSITION", "I", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotRoomSelectFragment.f47701o;
        }

        private Companion() {
        }
    }

    public RobotRoomSelectFragment() {
        super(RobotSetRoomViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(RobotRoomSelectFragment this$0, View view, int i11) {
        h2 stepCallback;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        List<? extends RoomInfo> list = this$0.roomList;
        if (list != null) {
            if (i11 < list.size()) {
                List<? extends RoomInfo> list2 = this$0.roomList;
                kotlin.jvm.internal.j.e(list2);
                this$0.selectedLocation = list2.get(i11).getName();
            } else {
                if (i11 != list.size() || (stepCallback = this$0.getStepCallback()) == null) {
                    return;
                }
                stepCallback.Od(RobotRoomCustomFragment.INSTANCE.a(), null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dd(boolean z11) {
        if (z11) {
            uo.s.z(Jc().Z0(), Jc().getCurrentDeviceModel().getValue(), Jc().X0());
        } else {
            uo.s.A(Jc().Z0(), Jc().getCurrentDeviceModel().getValue(), Jc().X0());
        }
    }

    private final void Ed() {
        if (Jc().getIsSetFamilyRoom().get()) {
            return;
        }
        Pc().q(Jc().n1().get(), Jc().getCurrentDeviceId());
        Jc().getIsSetFamilyRoom().set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sd() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotConnectWifiPairFragment.INSTANCE.a(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void td() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotCompleteFragment.INSTANCE.a(), null);
        }
    }

    private final void ud() {
        MutableLiveData<p20.a<Boolean>> mutableLiveDataT1 = Jc().t1();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.RobotRoomSelectFragment$initObservable$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                Boolean boolA = aVar.a();
                if (boolA == null) {
                    return;
                }
                boolean zBooleanValue = boolA.booleanValue();
                if (zBooleanValue) {
                    qb0.a.f(RobotRoomSelectFragment.INSTANCE.a(), "设置成功");
                } else {
                    qb0.a.f(RobotRoomSelectFragment.INSTANCE.a(), "设置失败");
                }
                this.this$0.Dd(zBooleanValue);
                this.this$0.Jc().S1(this.this$0.Jc().getCurrentBleMac());
                this.this$0.Jc().F0();
            }
        };
        mutableLiveDataT1.observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRoomSelectFragment.yd(lVar, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataA1 = Jc().a1();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar2 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.RobotRoomSelectFragment$initObservable$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                Boolean boolA = aVar.a();
                if (boolA == null) {
                    return;
                }
                boolean zBooleanValue = boolA.booleanValue();
                this.this$0.getMBinding().f34481b.h();
                if (zBooleanValue) {
                    this.this$0.td();
                } else {
                    this.this$0.sd();
                }
            }
        };
        mutableLiveDataA1.observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRoomSelectFragment.Ad(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Uc() {
        FamilyInfo familyInfoI1 = ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).i1();
        List<RoomInfo> rooms = familyInfoI1 != null ? familyInfoI1.getRooms() : null;
        this.roomList = rooms;
        List<RoomInfo> list = rooms;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<? extends RoomInfo> list2 = this.roomList;
        kotlin.jvm.internal.j.f(list2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.tplink.iot.cloud.bean.family.common.RoomInfo>");
        this.selectedLocation = ((RoomInfo) kotlin.jvm.internal.q.c(list2).get(0)).getName();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        Uc();
        RoomLocationAdapter roomLocationAdapter = new RoomLocationAdapter(getActivity(), this.roomList, 0);
        getMBinding().f34482c.setLayoutManager(new LinearLayoutManager(getActivity()));
        getMBinding().f34482c.setAdapter(roomLocationAdapter);
        roomLocationAdapter.q(new qp.e() { // from class: com.tplink.iot.robot.onboarding.view.w
            @Override // qp.e
            public final void c(View view, int i11) {
                RobotRoomSelectFragment.Cd(this.f47766a, view, i11);
            }
        });
        ud();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47704i.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_room_select;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            if (getMBinding().f34481b.d()) {
                Jc().p2(RobotSetupViewModel.INSTANCE.d());
                return;
            } else {
                Jc().p2(RobotSetupViewModel.INSTANCE.c());
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_save) {
            h2 stepCallback = getStepCallback();
            if (stepCallback != null) {
                stepCallback.Le();
            }
            Jc().n1().set(this.selectedLocation);
            Jc().a2();
            Ed();
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
