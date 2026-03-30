package com.tplink.iot.robot.onboarding.view;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.FragmentRobotRoomCustomBinding;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetRoomViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotRoomCustomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\b\t*\u0001\u001d\u0018\u0000 #2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001$B\u0007¢\u0006\u0004\b!\u0010\"J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\u0012\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0018\u001a\u00020\bH\u0016R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotRoomCustomFragment;", "Lcom/tplink/iot/robot/onboarding/base/RobotSetupBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotRoomCustomBinding;", "Lcom/tplink/iot/robot/onboarding/viewmodel/RobotSetRoomViewModel;", "Lcom/tplink/iot/widget/FlowTagLayout$c;", "Ljava/util/ArrayList;", "", "td", "Lpf0/j;", "Ad", "yd", "ud", "Gd", "", "isFailed", "Ed", "", "getLayoutId", "Vc", "Landroid/view/View;", "v", "onClick", "tag", "gc", "onDestroyView", "", "f", "Ljava/lang/CharSequence;", "charSequence", "com/tplink/iot/robot/onboarding/view/RobotRoomCustomFragment$b", "g", "Lcom/tplink/iot/robot/onboarding/view/RobotRoomCustomFragment$b;", "mTextWatcher", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotRoomCustomFragment extends RobotSetupBaseFragment<FragmentRobotRoomCustomBinding, RobotSetRoomViewModel> implements FlowTagLayout.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f47695o = "RobotRoomCustomFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private CharSequence charSequence;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final b mTextWatcher;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f47698i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.onboarding.view.RobotRoomCustomFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotRoomCustomFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/onboarding/view/RobotRoomCustomFragment$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return RobotRoomCustomFragment.f47695o;
        }

        private Companion() {
        }
    }

    public RobotRoomCustomFragment() {
        super(RobotSetRoomViewModel.class);
        this.mTextWatcher = new b();
    }

    private final void Ad() {
        MutableLiveData<p20.a<Boolean>> mutableLiveDataT1 = Jc().t1();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.RobotRoomCustomFragment$initObservable$1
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
                this.this$0.Ed(zBooleanValue);
                this.this$0.Jc().S1(this.this$0.Jc().getCurrentBleMac());
                this.this$0.Jc().F0();
            }
        };
        mutableLiveDataT1.observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRoomCustomFragment.Cd(lVar, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataA1 = Jc().a1();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar2 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.onboarding.view.RobotRoomCustomFragment$initObservable$2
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
                RobotRoomCustomFragment.gd(this.this$0).f34468a.h();
                if (zBooleanValue) {
                    this.this$0.yd();
                } else {
                    this.this$0.ud();
                }
            }
        };
        mutableLiveDataA1.observe(this, new Observer() { // from class: com.tplink.iot.robot.onboarding.view.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotRoomCustomFragment.Dd(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ed(boolean z11) {
        if (z11) {
            uo.s.z(Jc().Z0(), Jc().getCurrentDeviceModel().getValue(), Jc().X0());
        } else {
            uo.s.A(Jc().Z0(), Jc().getCurrentDeviceModel().getValue(), Jc().X0());
        }
    }

    private final void Gd() {
        if (Jc().getIsSetFamilyRoom().get()) {
            return;
        }
        Pc().q(Jc().n1().get(), Jc().getCurrentDeviceId());
        Jc().getIsSetFamilyRoom().set(true);
    }

    public static final /* synthetic */ FragmentRobotRoomCustomBinding gd(RobotRoomCustomFragment robotRoomCustomFragment) {
        return robotRoomCustomFragment.getMBinding();
    }

    private final ArrayList<String> td() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (EnumDeviceNicknameType enumDeviceNicknameType : EnumDeviceNicknameType.values()) {
            if (enumDeviceNicknameType != EnumDeviceNicknameType.CUSTOM) {
                arrayList.add(EnumDeviceNicknameType.fromType(enumDeviceNicknameType));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ud() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotConnectWifiPairFragment.INSTANCE.a(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yd() {
        h2 stepCallback = getStepCallback();
        if (stepCallback != null) {
            stepCallback.Od(RobotCompleteFragment.INSTANCE.a(), null);
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void Vc() {
        FragmentRobotRoomCustomBinding mBinding = getMBinding();
        mBinding.f34468a.setText(getString(R.string.common_save));
        DrawableEditText drawableEditText = mBinding.f34469b;
        drawableEditText.f(this.mTextWatcher);
        drawableEditText.m();
        mBinding.f34470c.setFlowTagLayout(td(), this);
        Ad();
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f47698i.clear();
    }

    @Override // com.tplink.iot.widget.FlowTagLayout.c
    public void gc(String str) {
        com.tplink.iot.Utils.iot.q.q(getMBinding().f34469b, str);
        com.tplink.iot.view.quicksetup.base.j.O(getActivity());
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_room_custom;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_back) {
            if (getMBinding().f34468a.d()) {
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
            Jc().n1().set(getMBinding().f34469b.getText().toString());
            Jc().a2();
            Gd();
        }
    }

    @Override // com.tplink.iot.robot.onboarding.base.RobotSetupBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        com.tplink.iot.view.quicksetup.base.j.O(getActivity());
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: compiled from: RobotRoomCustomFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/robot/onboarding/view/RobotRoomCustomFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            byte[] bytes = String.valueOf(editable).getBytes(kotlin.text.d.UTF_8);
            kotlin.jvm.internal.j.g(bytes, "this as java.lang.String).getBytes(charset)");
            if (bytes.length > 64) {
                kotlin.jvm.internal.j.e(editable);
                CharSequence charSequence = RobotRoomCustomFragment.this.charSequence;
                kotlin.jvm.internal.j.e(charSequence);
                int length = charSequence.length() - 1;
                CharSequence charSequence2 = RobotRoomCustomFragment.this.charSequence;
                kotlin.jvm.internal.j.e(charSequence2);
                editable.delete(length, charSequence2.length());
                RobotRoomCustomFragment.gd(RobotRoomCustomFragment.this).f34469b.setText(editable);
                RobotRoomCustomFragment.gd(RobotRoomCustomFragment.this).f34469b.setSelection(editable.length());
            }
            RobotRoomCustomFragment.gd(RobotRoomCustomFragment.this).f34468a.setEnabled(!TextUtils.isEmpty(editable));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            RobotRoomCustomFragment.this.charSequence = charSequence;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
