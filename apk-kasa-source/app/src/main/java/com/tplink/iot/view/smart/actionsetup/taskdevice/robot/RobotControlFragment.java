package com.tplink.iot.view.smart.actionsetup.taskdevice.robot;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.adapter.smart.DeviceTriggerSingleChoiceAdapter;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.databinding.FragmentRobotControlBinding;
import com.tplink.iot.model.smart.DeviceTriggerSingleChoiceBean;
import com.tplink.iot.robot.factory.RobotViewModelFactory;
import com.tplink.iot.robot.setting.viewmodel.RobotScheduleViewModel;
import com.tplink.iot.robot.widget.RobotScheduleCleanSettingView;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlContainerFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.Action;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanAttr;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CustomCleanRuleInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.datamodel.SmartAction;
import com.tplink.libtpnetwork.robotnetwork.datamodel.SmartActionCleanAttr;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.video.analytics.model.VideoAnalyticsState;
import cu.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.q;
import pf0.f;
import yf0.l;

/* JADX INFO: compiled from: RobotControlFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b6\u00107J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002JH\u0010\u0011\u001a\u00020\u00102\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\u0014\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010\u0017\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0016J\u0012\u0010\u001a\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0016\u0010/\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010*R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u0006:"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/robot/RobotControlFragment;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlBaseFragment;", "Lcom/tplink/iot/databinding/FragmentRobotControlBinding;", "", "Lcom/tplink/iot/model/smart/a;", "le", "", "beanList", "", "triggerId", "text", "", "data", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "subTitle", "Lpf0/j;", "fe", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "thingAction", "ne", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initView", "Zc", "qd", "gd", "", "getLayoutId", "Lcom/tplink/iot/adapter/smart/DeviceTriggerSingleChoiceAdapter;", "p", "Lcom/tplink/iot/adapter/smart/DeviceTriggerSingleChoiceAdapter;", "mTriggerAdapter", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "q", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "cleanAttr", "r", "I", "currentPosition", "s", "Z", VideoAnalyticsState.STATE_INIT, "v", "isSupportMap", "w", "isOnline", "Lcom/tplink/iot/robot/setting/viewmodel/RobotScheduleViewModel;", "x", "Lpf0/f;", "me", "()Lcom/tplink/iot/robot/setting/viewmodel/RobotScheduleViewModel;", "viewModel", "<init>", "()V", "z", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotControlFragment extends DeviceControlBaseFragment<FragmentRobotControlBinding> {

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private DeviceTriggerSingleChoiceAdapter mTriggerAdapter;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int currentPosition;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean init;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportMap;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f57571y = new LinkedHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private CleanAttr cleanAttr = new CleanAttr(0, 0, 0, 0, null, null, null, null, null, null, 1023, null);

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean isOnline = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final f viewModel = kotlin.b.b(new yf0.a<RobotScheduleViewModel>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.robot.RobotControlFragment$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final RobotScheduleViewModel invoke() {
            RobotControlFragment robotControlFragment = this.this$0;
            RobotControlFragment robotControlFragment2 = this.this$0;
            return (RobotScheduleViewModel) new ViewModelProvider(robotControlFragment, new RobotViewModelFactory(robotControlFragment2, robotControlFragment2.getMDeviceIdMD5())).get(RobotScheduleViewModel.class);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.taskdevice.robot.RobotControlFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotControlFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/robot/RobotControlFragment$a;", "", "", "deviceIdMD5", Device.DEVICE_MODEL, "", "isOnline", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/robot/RobotControlFragment;", "a", "DEVICE_ONLINE", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotControlFragment a(String deviceIdMD5, String deviceModel, boolean isOnline) {
            j.h(deviceIdMD5, "deviceIdMD5");
            j.h(deviceModel, "deviceModel");
            RobotControlFragment robotControlFragment = new RobotControlFragment();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putString("device_model", deviceModel);
            bundle.putBoolean("DEVICE_ONLINE", isOnline);
            robotControlFragment.setArguments(bundle);
            return robotControlFragment;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FragmentRobotControlBinding Ad(RobotControlFragment robotControlFragment) {
        return (FragmentRobotControlBinding) robotControlFragment.getMBinding();
    }

    private final void fe(List<DeviceTriggerSingleChoiceBean> list, String str, String str2, Object obj, boolean z11, String str3) {
        if (jd().s(str)) {
            list.add(new DeviceTriggerSingleChoiceBean(str, str2, obj, z11, str3));
        }
    }

    static /* synthetic */ void je(RobotControlFragment robotControlFragment, List list, String str, String str2, Object obj, boolean z11, String str3, int i11, Object obj2) {
        robotControlFragment.fe(list, str, str2, (i11 & 8) != 0 ? null : obj, (i11 & 16) != 0 ? true : z11, (i11 & 32) != 0 ? null : str3);
    }

    private final List<DeviceTriggerSingleChoiceBean> le() {
        ArrayList arrayList = new ArrayList();
        String string = getString(R.string.robot_start_cleaning);
        j.g(string, "getString(R.string.robot_start_cleaning)");
        je(this, arrayList, MigrationParams.Trait.SMART_ACTION, string, null, false, null, 56, null);
        String string2 = getString(R.string.robot_goto_charge);
        j.g(string2, "getString(R.string.robot_goto_charge)");
        je(this, arrayList, MigrationParams.Trait.SMART_ACTION, string2, null, false, null, 56, null);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotScheduleViewModel me() {
        return (RobotScheduleViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ne(SmartThingAction smartThingAction) {
        Map<String, Object> stateDesired = smartThingAction != null ? smartThingAction.getStateDesired() : null;
        if (stateDesired == null) {
            this.currentPosition = 0;
            DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter = this.mTriggerAdapter;
            if (deviceTriggerSingleChoiceAdapter != null) {
                deviceTriggerSingleChoiceAdapter.y(0);
            }
            ((FragmentRobotControlBinding) getMBinding()).f34140b.setData(new CleanAttr(0, 0, 0, 0, null, null, null, null, null, null, 1023, null), getMDeviceIdMD5(), this.isSupportMap);
            RobotScheduleCleanSettingView robotScheduleCleanSettingView = ((FragmentRobotControlBinding) getMBinding()).f34140b;
            j.g(robotScheduleCleanSettingView, "mBinding.viewCleanSetting");
            robotScheduleCleanSettingView.setVisibility(0);
            return;
        }
        Gson gson = new Gson();
        SmartAction smartAction = (SmartAction) gson.l(gson.u(stateDesired.get(MigrationParams.Trait.SMART_ACTION)), SmartAction.class);
        Action action = smartAction != null ? smartAction.getAction() : null;
        if (action != null) {
            if (action.getWorkMode() == 1) {
                RobotScheduleCleanSettingView robotScheduleCleanSettingView2 = ((FragmentRobotControlBinding) getMBinding()).f34140b;
                j.g(robotScheduleCleanSettingView2, "mBinding.viewCleanSetting");
                robotScheduleCleanSettingView2.setVisibility(0);
                if (this.isSupportMap) {
                    SmartActionCleanAttr cleanAttr = action.getCleanAttr();
                    this.cleanAttr = new CleanAttr(action.getCistern(), 0, action.getSuction(), action.getCleanNumber(), cleanAttr != null ? cleanAttr.getCleanMode() : null, cleanAttr != null ? cleanAttr.getMapId() : null, cleanAttr != null ? cleanAttr.getCleanOrder() : null, cleanAttr != null ? cleanAttr.getRoomList() : null, cleanAttr != null ? cleanAttr.getCleanItemList() : null, cleanAttr != null ? cleanAttr.getCustomRuleId() : null, 2, null);
                } else {
                    this.cleanAttr = new CleanAttr(action.getCistern(), 0, action.getSuctionLevel(), action.getCleanNumber(), null, null, null, null, null, null, PointerIconCompat.TYPE_ALIAS, null);
                }
                RobotScheduleCleanSettingView robotScheduleCleanSettingView3 = ((FragmentRobotControlBinding) getMBinding()).f34140b;
                CleanAttr cleanAttr2 = this.cleanAttr;
                j.e(cleanAttr2);
                String mDeviceIdMD5 = getMDeviceIdMD5();
                RobotComponent value = me().A0().getValue();
                robotScheduleCleanSettingView3.setData(cleanAttr2, mDeviceIdMD5, value != null ? value.isSupportMapManagement() : false);
                this.currentPosition = 0;
            } else if (action.getWorkMode() == 2) {
                RobotScheduleCleanSettingView robotScheduleCleanSettingView4 = ((FragmentRobotControlBinding) getMBinding()).f34140b;
                j.g(robotScheduleCleanSettingView4, "mBinding.viewCleanSetting");
                robotScheduleCleanSettingView4.setVisibility(8);
                this.currentPosition = 1;
            }
            DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter2 = this.mTriggerAdapter;
            if (deviceTriggerSingleChoiceAdapter2 != null) {
                deviceTriggerSingleChoiceAdapter2.y(this.currentPosition);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pe(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void re(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ve(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        LiveData<List<e>> liveDataU1 = me().U1();
        final l<List<? extends e>, pf0.j> lVar = new l<List<? extends e>, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.robot.RobotControlFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends e> list) {
                invoke2((List<e>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<e> list) {
                RobotScheduleCleanSettingView robotScheduleCleanSettingView = RobotControlFragment.Ad(this.this$0).f34140b;
                j.f(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.tplink.iot.robot.detail.model.RobotMapShortcutBean>");
                robotScheduleCleanSettingView.setRobotMapShortCuts(q.c(list));
            }
        };
        liveDataU1.observe(this, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.robot.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotControlFragment.pe(lVar, obj);
            }
        });
        LiveData<RobotComponent> liveDataA0 = me().A0();
        final l<RobotComponent, pf0.j> lVar2 = new l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.robot.RobotControlFragment$subscribeToViewModel$2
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
                this.this$0.isSupportMap = robotComponent.isSupportMapManagement();
                if (this.this$0.isSupportMap && !this.this$0.isOnline) {
                    RobotControlFragment.Ad(this.this$0).f34140b.setOffline(true);
                }
                RobotControlFragment.Ad(this.this$0).f34140b.setRobotSupportMop(robotComponent.isSupportMopMode());
                CleanAttr cleanAttr = this.this$0.cleanAttr;
                if (cleanAttr != null) {
                    RobotControlFragment robotControlFragment = this.this$0;
                    RobotControlFragment.Ad(robotControlFragment).f34140b.setData(cleanAttr, robotControlFragment.getMDeviceIdMD5(), robotControlFragment.isSupportMap);
                }
                if (this.this$0.isSupportMap) {
                    this.this$0.me().d2();
                    this.this$0.me().K1();
                    List<CustomCleanRuleInfo> value = this.this$0.me().N1().getValue();
                    if (value != null) {
                        RobotControlFragment.Ad(this.this$0).f34140b.setCustomCleanConfig(value);
                    }
                }
                RobotControlFragment robotControlFragment2 = this.this$0;
                robotControlFragment2.ne(robotControlFragment2.getMCachedThingAction());
                this.this$0.init = true;
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.robot.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotControlFragment.re(lVar2, obj);
            }
        });
        LiveData<List<CustomCleanRuleInfo>> liveDataN1 = me().N1();
        final l<List<? extends CustomCleanRuleInfo>, pf0.j> lVar3 = new l<List<? extends CustomCleanRuleInfo>, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.robot.RobotControlFragment$subscribeToViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends CustomCleanRuleInfo> list) {
                invoke2((List<CustomCleanRuleInfo>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<CustomCleanRuleInfo> it) {
                List<CustomCleanRuleInfo> list = it;
                if (list == null || list.isEmpty()) {
                    return;
                }
                RobotScheduleCleanSettingView robotScheduleCleanSettingView = RobotControlFragment.Ad(this.this$0).f34140b;
                j.g(it, "it");
                robotScheduleCleanSettingView.setCustomCleanConfig(it);
            }
        };
        liveDataN1.observe(this, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.robot.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotControlFragment.ve(lVar3, obj);
            }
        });
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57571y.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    public void gd(SmartThingAction thingAction) {
        j.h(thingAction, "thingAction");
        HashMap map = new HashMap();
        int i11 = this.currentPosition;
        if (i11 == 0) {
            CleanAttr cleanAttr = ((FragmentRobotControlBinding) getMBinding()).f34140b.getCleanAttr();
            map.put(MigrationParams.Trait.SMART_ACTION, new SmartAction(new Action(cleanAttr.getSuction(), cleanAttr.getCistern(), cleanAttr.getCleanNumber(), 1, cleanAttr.getSuction(), !this.isSupportMap ? null : new SmartActionCleanAttr(cleanAttr.getCleanMode(), cleanAttr.getMapId(), cleanAttr.getCleanOrder(), cleanAttr.getRoomList(), cleanAttr.getCleanItemList(), cleanAttr.getCustomRuleId()))));
        } else if (i11 == 1) {
            map.put(MigrationParams.Trait.SMART_ACTION, new SmartAction(new Action(1, 1, 1, 2, 0, null, 48, null)));
        }
        thingAction.setStateDesired(map);
        thingAction.setService(null);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_control;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        DeviceControlContainerFragment deviceControlContainerFragmentPd = pd();
        if (deviceControlContainerFragmentPd != null) {
            deviceControlContainerFragmentPd.Sd(true);
        }
        Context contextRequireContext = requireContext();
        j.g(contextRequireContext, "requireContext()");
        DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter = new DeviceTriggerSingleChoiceAdapter(contextRequireContext, le());
        deviceTriggerSingleChoiceAdapter.B(true);
        DeviceControlContainerFragment deviceControlContainerFragmentPd2 = pd();
        if (deviceControlContainerFragmentPd2 != null) {
            deviceControlContainerFragmentPd2.Sd(deviceTriggerSingleChoiceAdapter.getItemCount() > 0);
        }
        deviceTriggerSingleChoiceAdapter.x(new yf0.q<DeviceTriggerSingleChoiceBean, Integer, Boolean, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.robot.RobotControlFragment$initView$1$1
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
                this.this$0.currentPosition = i11;
                if (i11 == 0) {
                    RobotScheduleCleanSettingView robotScheduleCleanSettingView = RobotControlFragment.Ad(this.this$0).f34140b;
                    j.g(robotScheduleCleanSettingView, "mBinding.viewCleanSetting");
                    robotScheduleCleanSettingView.setVisibility(0);
                } else {
                    if (i11 != 1) {
                        return;
                    }
                    RobotScheduleCleanSettingView robotScheduleCleanSettingView2 = RobotControlFragment.Ad(this.this$0).f34140b;
                    j.g(robotScheduleCleanSettingView2, "mBinding.viewCleanSetting");
                    robotScheduleCleanSettingView2.setVisibility(8);
                }
            }
        });
        this.mTriggerAdapter = deviceTriggerSingleChoiceAdapter;
        RecyclerView initView$lambda$1 = ((FragmentRobotControlBinding) getMBinding()).f34139a;
        initView$lambda$1.setAdapter(this.mTriggerAdapter);
        j.g(initView$lambda$1, "initView$lambda$1");
        z.m(initView$lambda$1);
        RobotScheduleCleanSettingView robotScheduleCleanSettingView = ((FragmentRobotControlBinding) getMBinding()).f34140b;
        robotScheduleCleanSettingView.setOnMapSelected(new l<Integer, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.robot.RobotControlFragment$initView$3$1
            public final void invoke(int i11) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }
        });
        robotScheduleCleanSettingView.setSaveListener(new l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.robot.RobotControlFragment$initView$3$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(boolean z11) {
                DeviceControlContainerFragment deviceControlContainerFragmentPd3 = this.this$0.pd();
                if (deviceControlContainerFragmentPd3 != null) {
                    deviceControlContainerFragmentPd3.Sd(z11);
                }
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.isOnline = arguments != null ? arguments.getBoolean("DEVICE_ONLINE") : true;
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    protected void qd(SmartThingAction smartThingAction) {
    }
}
