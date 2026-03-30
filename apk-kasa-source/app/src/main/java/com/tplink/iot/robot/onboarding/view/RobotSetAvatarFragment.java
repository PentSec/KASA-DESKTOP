package com.tplink.iot.robot.onboarding.view;

import android.view.View;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tplink.iot.databinding.FragmentRobotSetAvatarBinding;
import com.tplink.iot.robot.onboarding.adapter.RobotAvatarAdapter;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetAvatarViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.kasa_android.R;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotSetAvatarFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotSetAvatarFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotSetAvatarBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetAvatarViewModel;", "Lpf0/j;", "ud", "td", "sd", "Ed", "", "isFailed", "Dd", "Landroid/view/View;", "v", "onClick", "", "getLayoutId", "Vc", "Uc", "onDestroyView", "", "Lot/a;", "f", "Ljava/util/List;", "mDataList", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotSetAvatarFragment extends RobotSetupBaseFragment<FragmentRobotSetAvatarBinding, RobotSetAvatarViewModel> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f47709k = "RobotSetAvatarFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private List<? extends ot.a> mDataList;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f47711g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotSetAvatarFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotSetAvatarFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotSetAvatarFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotSetAvatarFragment.f47709k;
        }

        private Companion() {
        }
    }

    public RobotSetAvatarFragment() {
        super(RobotSetAvatarViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(RobotSetAvatarFragment this$0, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i11 >= 0) {
            List<? extends ot.a> list = this$0.mDataList;
            List<? extends ot.a> list2 = null;
            if (list == null) {
                kotlin.jvm.internal.j.y("mDataList");
                list = null;
            }
            if (i11 < list.size()) {
                ObservableField<String> observableFieldV0 = this$0.Jc().V0();
                List<? extends ot.a> list3 = this$0.mDataList;
                if (list3 == null) {
                    kotlin.jvm.internal.j.y("mDataList");
                } else {
                    list2 = list3;
                }
                observableFieldV0.set(list2.get(i11).a());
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
        Pc().r(Jc().n1().get(), Jc().getCurrentDeviceId());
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
        final yf0.l<p20.a<Boolean>, pf0.j> lVar = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.RobotSetAvatarFragment$initObservable$1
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
                    qb0.a.f(RobotSetAvatarFragment.INSTANCE.a(), "设置成功");
                } else {
                    qb0.a.f(RobotSetAvatarFragment.INSTANCE.a(), "设置失败");
                }
                this.this$0.Dd(zBooleanValue);
                this.this$0.Jc().S1(this.this$0.Jc().getCurrentBleMac());
                this.this$0.Jc().F0();
            }
        };
        mutableLiveDataT1.observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSetAvatarFragment.yd(lVar, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataA1 = Jc().a1();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar2 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.RobotSetAvatarFragment$initObservable$2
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
                this.this$0.getMBinding().f34515a.h();
                if (zBooleanValue) {
                    this.this$0.td();
                } else {
                    this.this$0.sd();
                }
            }
        };
        mutableLiveDataA1.observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotSetAvatarFragment.Ad(lVar2, obj);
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
        this.mDataList = Pc().p();
        String str = Jc().V0().get();
        List<? extends ot.a> list = null;
        int i11 = 0;
        if (str != null) {
            List<? extends ot.a> list2 = this.mDataList;
            if (list2 == null) {
                kotlin.jvm.internal.j.y("mDataList");
                list2 = null;
            }
            int size = list2.size();
            int i12 = 0;
            while (true) {
                if (i12 >= size) {
                    break;
                }
                List<? extends ot.a> list3 = this.mDataList;
                if (list3 == null) {
                    kotlin.jvm.internal.j.y("mDataList");
                    list3 = null;
                }
                if (kotlin.text.t.r(str, list3.get(i12).a(), false)) {
                    i11 = i12;
                    break;
                }
                i12++;
            }
        }
        List<? extends ot.a> list4 = this.mDataList;
        if (list4 == null) {
            kotlin.jvm.internal.j.y("mDataList");
            list4 = null;
        }
        if (i11 < list4.size()) {
            List<? extends ot.a> list5 = this.mDataList;
            if (list5 == null) {
                kotlin.jvm.internal.j.y("mDataList");
                list5 = null;
            }
            list5.get(i11).c(true);
            ObservableField<String> observableFieldV0 = Jc().V0();
            List<? extends ot.a> list6 = this.mDataList;
            if (list6 == null) {
                kotlin.jvm.internal.j.y("mDataList");
            } else {
                list = list6;
            }
            observableFieldV0.set(list.get(i11).a());
        }
        Ed();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        Uc();
        getMBinding().f34516b.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        List<? extends ot.a> list = this.mDataList;
        if (list == null) {
            kotlin.jvm.internal.j.y("mDataList");
            list = null;
        }
        RobotAvatarAdapter robotAvatarAdapter = new RobotAvatarAdapter(list, EnumDeviceType.ROBOVAC, Jc().getCurrentDeviceModel().getValue(), null);
        robotAvatarAdapter.s(new RobotAvatarAdapter.c() { // from class: com.tplink.iot.robot.onboarding.view.z
            @Override // com.tplink.iot.robot.onboarding.adapter.RobotAvatarAdapter.c
            public final void x(int i11) {
                RobotSetAvatarFragment.Cd(this.f47788a, i11);
            }
        });
        getMBinding().f34516b.setAdapter(robotAvatarAdapter);
        ud();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47711g.clear();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_set_avatar;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            Jc().p2(RobotSetupViewModel.INSTANCE.d());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_bottom) {
            Jc().a2();
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Jc().S1(Jc().getCurrentBleMac());
        Jc().k0();
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
