package com.tplink.iot.view.smart.actionsetup.conditiondevice.robot;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.adapter.smart.DeviceTriggerSingleChoiceAdapter;
import com.tplink.iot.cloud.bean.smart.common.SmartThingStateReported;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerStateValue;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.iot.cloud.enumerate.StateOperator;
import com.tplink.iot.cloud.enumerate.StateValueDataType;
import com.tplink.iot.databinding.FragmentRobotTriggerBinding;
import com.tplink.iot.model.smart.DeviceTriggerSingleChoiceBean;
import com.tplink.iot.robot.factory.RobotViewModelFactory;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import pf0.f;
import yf0.l;

/* JADX INFO: compiled from: RobotTriggerFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 <2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b:\u0010;J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002JH\u0010\u0011\u001a\u00020\u00102\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0002J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u0012H\u0016J\b\u0010\u001e\u001a\u00020\u0010H\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0016J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0012\u0010#\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014J\u0010\u0010$\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!H\u0016R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010-\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0016\u00109\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006>"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/robot/RobotTriggerFragment;", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotTriggerBinding;", "", "Lcom/tplink/iot/model/smart/a;", "le", "", "beanList", "", "triggerId", "text", "", "data", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "subTitle", "Lpf0/j;", "Wd", "", "fe", "(Ljava/lang/String;)Ljava/lang/Integer;", "value", "key", "Lcom/tplink/iot/cloud/enumerate/StateValueDataType;", "dataType", "Lcom/tplink/iot/cloud/enumerate/StateOperator;", "op", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingStateReported;", "de", "getLayoutId", "initView", "Zc", "je", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTrigger", "sd", "jd", "Lcom/tplink/iot/adapter/smart/DeviceTriggerSingleChoiceAdapter;", "q", "Lcom/tplink/iot/adapter/smart/DeviceTriggerSingleChoiceAdapter;", "mTriggerAdapter", "r", "mTriggerExceptionAdapter", "s", "Ljava/lang/String;", "selectedTriggerId", "v", "I", "currentExceptionPosition", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/robot/RobotTriggerViewModel;", "w", "Lpf0/f;", "me", "()Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/robot/RobotTriggerViewModel;", "viewModel", "x", "Z", "isSupportDustCollection", "<init>", "()V", "z", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotTriggerFragment extends DeviceTriggerBaseFragment<FragmentRobotTriggerBinding> {

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private DeviceTriggerSingleChoiceAdapter mTriggerAdapter;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private DeviceTriggerSingleChoiceAdapter mTriggerExceptionAdapter;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int currentExceptionPosition;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportDustCollection;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f57254y = new LinkedHashMap();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private String selectedTriggerId = "vacStatus";

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final f viewModel = kotlin.b.b(new yf0.a<RobotTriggerViewModel>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.robot.RobotTriggerFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final RobotTriggerViewModel invoke() {
            RobotTriggerFragment robotTriggerFragment = this.this$0;
            RobotTriggerFragment robotTriggerFragment2 = this.this$0;
            return (RobotTriggerViewModel) new ViewModelProvider(robotTriggerFragment, new RobotViewModelFactory(robotTriggerFragment2, robotTriggerFragment2.getMDeviceIdMD5())).get(RobotTriggerViewModel.class);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.conditiondevice.robot.RobotTriggerFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotTriggerFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/robot/RobotTriggerFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/robot/RobotTriggerFragment;", "a", "", "DUST_BAG_FULL", "I", "MAIN_BRUSH_EXCEPTION", "MAIN_WHEEL_IS_STUCK", "SIDE_BRUSH_EXCEPTION", "SIGN", "Ljava/lang/String;", "START_CLEAN", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotTriggerFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            RobotTriggerFragment robotTriggerFragment = new RobotTriggerFragment();
            robotTriggerFragment.Wc(deviceIdMD5);
            return robotTriggerFragment;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentRobotTriggerBinding Cd(RobotTriggerFragment robotTriggerFragment) {
        return (FragmentRobotTriggerBinding) robotTriggerFragment.getMBinding();
    }

    private final void Wd(List<DeviceTriggerSingleChoiceBean> list, String str, String str2, Object obj, boolean z11, String str3) {
        if (pd().w(str)) {
            list.add(new DeviceTriggerSingleChoiceBean(str, str2, obj, z11, str3));
        }
    }

    static /* synthetic */ void ce(RobotTriggerFragment robotTriggerFragment, List list, String str, String str2, Object obj, boolean z11, String str3, int i11, Object obj2) {
        robotTriggerFragment.Wd(list, str, str2, (i11 & 8) != 0 ? null : obj, (i11 & 16) != 0 ? true : z11, (i11 & 32) != 0 ? null : str3);
    }

    private final SmartThingStateReported de(int value, String key, StateValueDataType dataType, StateOperator op2) {
        SmartThingStateReported smartThingStateReported = new SmartThingStateReported();
        SmartThingTriggerState smartThingTriggerState = new SmartThingTriggerState();
        SmartThingTriggerStateValue smartThingTriggerStateValue = new SmartThingTriggerStateValue();
        smartThingTriggerStateValue.setData("(\\w*)@" + value + "@(\\w*)");
        smartThingTriggerState.setValue(smartThingTriggerStateValue);
        smartThingTriggerState.setDataType(dataType);
        smartThingTriggerState.setOp(op2);
        smartThingTriggerState.setKey(key);
        smartThingStateReported.setStateList(q.d(smartThingTriggerState));
        return smartThingStateReported;
    }

    private final Integer fe(String triggerId) {
        List<DeviceTriggerSingleChoiceBean> listJe = je();
        int size = listJe.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (j.c(listJe.get(i11).getTriggerId(), triggerId)) {
                return Integer.valueOf(i11);
            }
        }
        return null;
    }

    private final List<DeviceTriggerSingleChoiceBean> le() {
        ArrayList arrayList = new ArrayList();
        String string = getString(R.string.robot_start_cleaning);
        j.g(string, "getString(R.string.robot_start_cleaning)");
        ce(this, arrayList, "vacStatus", string, null, false, null, 56, null);
        String string2 = getString(R.string.robot_trigger_an_exception);
        j.g(string2, "getString(R.string.robot_trigger_an_exception)");
        ce(this, arrayList, "errorCode", string2, null, false, null, 56, null);
        return arrayList;
    }

    private final RobotTriggerViewModel me() {
        return (RobotTriggerViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ne(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        LiveData<RobotComponent> liveDataS = me().s();
        final l<RobotComponent, pf0.j> lVar = new l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.robot.RobotTriggerFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotComponent robotComponent) {
                invoke2(robotComponent);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotComponent robotComponent) {
                this.this$0.isSupportDustCollection = robotComponent.isSupportDustCollection();
                DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter = this.this$0.mTriggerExceptionAdapter;
                if (deviceTriggerSingleChoiceAdapter != null) {
                    deviceTriggerSingleChoiceAdapter.C(this.this$0.je());
                }
                RobotTriggerFragment robotTriggerFragment = this.this$0;
                robotTriggerFragment.sd(robotTriggerFragment.getMCachedThingTrigger());
            }
        };
        liveDataS.observe(this, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.robot.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotTriggerFragment.ne(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57254y.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_trigger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        Context contextRequireContext = requireContext();
        j.g(contextRequireContext, "requireContext()");
        DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter = new DeviceTriggerSingleChoiceAdapter(contextRequireContext, le());
        deviceTriggerSingleChoiceAdapter.B(true);
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd = rd();
        if (deviceTriggerContainerFragmentRd != null) {
            deviceTriggerContainerFragmentRd.fe(deviceTriggerSingleChoiceAdapter.getItemCount() > 0);
        }
        deviceTriggerSingleChoiceAdapter.x(new yf0.q<DeviceTriggerSingleChoiceBean, Integer, Boolean, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.robot.RobotTriggerFragment$initView$1$1
            {
                super(3);
            }

            @Override // yf0.q
            public /* bridge */ /* synthetic */ pf0.j invoke(DeviceTriggerSingleChoiceBean deviceTriggerSingleChoiceBean, Integer num, Boolean bool) {
                invoke(deviceTriggerSingleChoiceBean, num.intValue(), bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(DeviceTriggerSingleChoiceBean data, int i11, boolean z11) {
                j.h(data, "data");
                this.this$0.selectedTriggerId = data.getTriggerId();
                if (i11 == 0) {
                    RobotTriggerFragment.Cd(this.this$0).f34545b.setVisibility(8);
                } else {
                    if (i11 != 1) {
                        return;
                    }
                    RobotTriggerFragment.Cd(this.this$0).f34545b.setVisibility(0);
                }
            }
        });
        this.mTriggerAdapter = deviceTriggerSingleChoiceAdapter;
        RecyclerView initView$lambda$1 = ((FragmentRobotTriggerBinding) getMBinding()).f34544a;
        initView$lambda$1.setAdapter(this.mTriggerAdapter);
        j.g(initView$lambda$1, "initView$lambda$1");
        z.m(initView$lambda$1);
        Context contextRequireContext2 = requireContext();
        j.g(contextRequireContext2, "requireContext()");
        DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter2 = new DeviceTriggerSingleChoiceAdapter(contextRequireContext2, je());
        deviceTriggerSingleChoiceAdapter2.B(true);
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd2 = rd();
        if (deviceTriggerContainerFragmentRd2 != null) {
            deviceTriggerContainerFragmentRd2.fe(deviceTriggerSingleChoiceAdapter2.getItemCount() > 0);
        }
        deviceTriggerSingleChoiceAdapter2.x(new yf0.q<DeviceTriggerSingleChoiceBean, Integer, Boolean, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.robot.RobotTriggerFragment$initView$3$1
            {
                super(3);
            }

            @Override // yf0.q
            public /* bridge */ /* synthetic */ pf0.j invoke(DeviceTriggerSingleChoiceBean deviceTriggerSingleChoiceBean, Integer num, Boolean bool) {
                invoke(deviceTriggerSingleChoiceBean, num.intValue(), bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(DeviceTriggerSingleChoiceBean deviceTriggerSingleChoiceBean, int i11, boolean z11) {
                j.h(deviceTriggerSingleChoiceBean, "<anonymous parameter 0>");
                this.this$0.currentExceptionPosition = i11;
            }
        });
        this.mTriggerExceptionAdapter = deviceTriggerSingleChoiceAdapter2;
        RecyclerView initView$lambda$3 = ((FragmentRobotTriggerBinding) getMBinding()).f34545b;
        initView$lambda$3.setAdapter(this.mTriggerExceptionAdapter);
        j.g(initView$lambda$3, "initView$lambda$3");
        z.m(initView$lambda$3);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void jd(com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger r7) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.smart.actionsetup.conditiondevice.robot.RobotTriggerFragment.jd(com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger):void");
    }

    public final List<DeviceTriggerSingleChoiceBean> je() {
        ArrayList arrayList = new ArrayList();
        if (this.isSupportDustCollection) {
            String string = getString(R.string.robot_dust_bag_full);
            j.g(string, "getString(R.string.robot_dust_bag_full)");
            arrayList.add(new DeviceTriggerSingleChoiceBean("6", string, null, false, null, 28, null));
        }
        String string2 = getString(R.string.robot_main_brush_exception);
        j.g(string2, "getString(R.string.robot_main_brush_exception)");
        arrayList.add(new DeviceTriggerSingleChoiceBean("11", string2, null, false, null, 28, null));
        String string3 = getString(R.string.robot_side_brush_exception);
        j.g(string3, "getString(R.string.robot_side_brush_exception)");
        arrayList.add(new DeviceTriggerSingleChoiceBean("10", string3, null, false, null, 28, null));
        String string4 = getString(R.string.robot_main_wheel_is_stuck);
        j.g(string4, "getString(R.string.robot_main_wheel_is_stuck)");
        arrayList.add(new DeviceTriggerSingleChoiceBean("1", string4, null, false, null, 28, null));
        return arrayList;
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    protected void sd(SmartThingTrigger smartThingTrigger) {
        List<SmartThingTriggerState> stateList;
        Integer numFe;
        Integer numFe2;
        Integer numFe3;
        SmartThingTriggerState smartThingTriggerState;
        SmartThingTriggerStateValue value;
        Object next;
        if (smartThingTrigger == null) {
            return;
        }
        ThingEventParams event = smartThingTrigger.getEvent();
        String data = null;
        if (j.c(event != null ? event.getName() : null, "prompt")) {
            List<SmartThingTriggerState> paramList = smartThingTrigger.getEvent().getParamList();
            if (paramList != null) {
                Iterator<T> it = paramList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (j.c(((SmartThingTriggerState) next).getKey(), "prompt_code")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                smartThingTriggerState = (SmartThingTriggerState) next;
            } else {
                smartThingTriggerState = null;
            }
            if (smartThingTriggerState != null && (value = smartThingTriggerState.getValue()) != null) {
                data = value.getData();
            }
            if (data == null) {
                data = "";
            }
            if (new Regex("@").split(data, 0).contains("6")) {
                DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter = this.mTriggerAdapter;
                if (deviceTriggerSingleChoiceAdapter != null) {
                    deviceTriggerSingleChoiceAdapter.y(1);
                }
                DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter2 = this.mTriggerExceptionAdapter;
                if (deviceTriggerSingleChoiceAdapter2 != null) {
                    deviceTriggerSingleChoiceAdapter2.y(0);
                }
            }
        }
        if (smartThingTrigger.getStateReported() == null || (stateList = smartThingTrigger.getStateReported().getStateList()) == null) {
            return;
        }
        for (SmartThingTriggerState smartThingTriggerState2 : stateList) {
            String key = smartThingTriggerState2.getKey();
            if (j.c(key, "vacStatus")) {
                DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter3 = this.mTriggerAdapter;
                if (deviceTriggerSingleChoiceAdapter3 != null) {
                    deviceTriggerSingleChoiceAdapter3.y(0);
                }
            } else if (j.c(key, "errorCode")) {
                DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter4 = this.mTriggerAdapter;
                if (deviceTriggerSingleChoiceAdapter4 != null) {
                    deviceTriggerSingleChoiceAdapter4.y(1);
                }
                String data2 = smartThingTriggerState2.getValue().getData();
                if (data2 == null) {
                    return;
                }
                List<String> listSplit = new Regex("@").split(data2, 0);
                if (listSplit.contains("1") && (numFe3 = fe("1")) != null) {
                    int iIntValue = numFe3.intValue();
                    DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter5 = this.mTriggerExceptionAdapter;
                    if (deviceTriggerSingleChoiceAdapter5 != null) {
                        deviceTriggerSingleChoiceAdapter5.y(iIntValue);
                    }
                }
                if (listSplit.contains("11") && (numFe2 = fe("11")) != null) {
                    int iIntValue2 = numFe2.intValue();
                    DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter6 = this.mTriggerExceptionAdapter;
                    if (deviceTriggerSingleChoiceAdapter6 != null) {
                        deviceTriggerSingleChoiceAdapter6.y(iIntValue2);
                    }
                }
                if (listSplit.contains("10") && (numFe = fe("10")) != null) {
                    int iIntValue3 = numFe.intValue();
                    DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter7 = this.mTriggerExceptionAdapter;
                    if (deviceTriggerSingleChoiceAdapter7 != null) {
                        deviceTriggerSingleChoiceAdapter7.y(iIntValue3);
                    }
                }
            } else {
                continue;
            }
        }
    }
}
