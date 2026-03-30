package com.tplink.iot.view.smart.actionsetup.taskdevice;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartGroupAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartReferAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.databinding.FragmentTaskDeviceControlContainerCardUiBinding;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlTypeFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraLightingControlFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraPanTiltControlFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraPatrolModeControlFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraPrivacyModeControlFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraSoundAlarmControlFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraTargetTrackControlFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.common.EmptyDeviceControlFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.energy.ThermostatControlFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.hub.CameraHubControlFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.hub.TaskHubControlFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.kasa.KasaAutoOffTimerActionFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.robot.RobotControlFragment;
import com.tplink.iot.view.smart.model.CameraActionClassifyType;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.iot.view.smart.utils.h;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.q;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.m;
import pf0.f;

/* JADX INFO: compiled from: DeviceControlContainerFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001SB\u0007¢\u0006\u0004\bQ\u0010RJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0014\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0014\u0010\f\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0002J\b\u0010\u0011\u001a\u00020\u0006H\u0002J\b\u0010\u0012\u001a\u00020\u0006H\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\u0012\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001d\u001a\u00020\rH\u0016J\u000e\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eJ\u0010\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!J\u0006\u0010$\u001a\u00020\u0006J\u000e\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\rJ\u000e\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\rJ\b\u0010)\u001a\u0004\u0018\u00010\u0004J\u0006\u0010+\u001a\u00020*J\u000e\u0010,\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nR\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u001b\u00105\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00102\u001a\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u00102\u001a\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001c\u0010N\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001c\u0010P\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010M¨\u0006T"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlContainerFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentTaskDeviceControlContainerCardUiBinding;", "Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lpf0/j;", "pd", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlBaseFragment;", "ud", "Lcom/tplink/iot/view/smart/model/CameraActionClassifyType;", "type", "td", "", "Ed", "fragment", "Gd", "Ld", "fe", "kd", "", "getLayoutId", "Landroid/content/Context;", "context", "onAttach", "initView", "Landroid/view/MenuItem;", "item", "onMenuItemClick", "onBackPressed", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlContainerFragment$a;", "callback", "Od", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "ce", "de", "visible", "Wd", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Sd", "sd", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "rd", "qd", "Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity;", "i", "Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity;", "mActivity", "k", "Lpf0/f;", "yd", "()Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "mActionSetupViewModel", "o", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mCurrentDevice", "p", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlContainerFragment$a;", "mDeviceControlSaveCallback", "Landroidx/appcompat/widget/Toolbar;", "q", "Ad", "()Landroidx/appcompat/widget/Toolbar;", "mToolbar", "Landroid/widget/TextView;", "r", "Cd", "()Landroid/widget/TextView;", "mToolbarTitle", "s", "Landroid/view/MenuItem;", "mDoneMenuBtn", "v", "Ljava/lang/String;", "mDeviceName", "w", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlBaseFragment;", "mSubFragment", "x", "mSubSecondaryFragment", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceControlContainerFragment extends IoTMVVMBaseFragment<FragmentTaskDeviceControlContainerCardUiBinding> implements Toolbar.OnMenuItemClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private SmartActionDetailActivity mActivity;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mCurrentDevice;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private a mDeviceControlSaveCallback;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private MenuItem mDoneMenuBtn;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private DeviceControlBaseFragment<?> mSubFragment;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private DeviceControlBaseFragment<?> mSubSecondaryFragment;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f57441y = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final f mActionSetupViewModel = kotlin.b.b(new yf0.a<ActionSetupViewModel>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlContainerFragment$mActionSetupViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ActionSetupViewModel invoke() {
            SmartActionDetailActivity smartActionDetailActivity = this.this$0.mActivity;
            if (smartActionDetailActivity == null) {
                j.y("mActivity");
                smartActionDetailActivity = null;
            }
            return (ActionSetupViewModel) new ViewModelProvider(smartActionDetailActivity).get(ActionSetupViewModel.class);
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final f mToolbar = kotlin.b.b(new yf0.a<Toolbar>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlContainerFragment$mToolbar$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Toolbar invoke() {
            return (Toolbar) this.this$0.getMBinding().getRoot().findViewById(R.id.toolbar);
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final f mToolbarTitle = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlContainerFragment$mToolbarTitle$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextView invoke() {
            return (TextView) this.this$0.getMBinding().getRoot().findViewById(R.id.toolbar_title);
        }
    });

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private String mDeviceName = "";

    /* JADX INFO: compiled from: DeviceControlContainerFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlContainerFragment$a;", "", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();
    }

    /* JADX INFO: compiled from: DeviceControlContainerFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57442a;

        static {
            int[] iArr = new int[CameraActionClassifyType.values().length];
            try {
                iArr[CameraActionClassifyType.PRIVACY_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraActionClassifyType.SOUND_ALARM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraActionClassifyType.LIGHTING_CONTROL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CameraActionClassifyType.TARGET_TRACK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CameraActionClassifyType.PATROL_MODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CameraActionClassifyType.PAN_TILT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CameraActionClassifyType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f57442a = iArr;
        }
    }

    private final Toolbar Ad() {
        Object value = this.mToolbar.getValue();
        j.g(value, "<get-mToolbar>(...)");
        return (Toolbar) value;
    }

    private final TextView Cd() {
        Object value = this.mToolbarTitle.getValue();
        j.g(value, "<get-mToolbarTitle>(...)");
        return (TextView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(DeviceControlContainerFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    private final boolean Ed(BaseALIoTDevice device) {
        return h.s(device) && SmartThingTriggerUtils.A(h.h(yd().Z(), device));
    }

    private final void Gd(BaseALIoTDevice baseALIoTDevice, DeviceControlBaseFragment<?> deviceControlBaseFragment) {
        SmartInfo smartInfoZ;
        SmartAction actionSetting;
        List<SmartThingAction> things;
        Object next;
        if (deviceControlBaseFragment == null || (smartInfoZ = yd().Z()) == null || (actionSetting = smartInfoZ.getActionSetting()) == null || (things = actionSetting.getThings()) == null) {
            return;
        }
        Iterator<T> it = things.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (j.c(((SmartThingAction) next).getThingName(), baseALIoTDevice.getDeviceId())) {
                    break;
                }
            }
        }
        SmartThingAction smartThingAction = (SmartThingAction) next;
        if (smartThingAction != null) {
            deviceControlBaseFragment.rd(smartThingAction);
        }
    }

    private final void Ld() {
        String deviceName;
        String deviceIcon;
        String category;
        String deviceType;
        String deviceModel;
        String deviceHwVer;
        BaseALIoTDevice baseALIoTDevice = this.mCurrentDevice;
        if (baseALIoTDevice == null) {
            return;
        }
        SmartThingAction smartThingAction = new SmartThingAction();
        smartThingAction.setThingName(baseALIoTDevice.getDeviceId());
        smartThingAction.setDelaySeconds(yd().A0());
        ThingInfo thingInfoR = yd().R(baseALIoTDevice.getDeviceId());
        if (thingInfoR == null || (deviceName = thingInfoR.getNickname()) == null) {
            deviceName = baseALIoTDevice.getDeviceName();
        }
        smartThingAction.setNickname(deviceName);
        if (thingInfoR == null || (deviceIcon = thingInfoR.getAvatarUrl()) == null) {
            deviceIcon = baseALIoTDevice.getDeviceIcon();
        }
        smartThingAction.setAvatarUrl(deviceIcon);
        smartThingAction.setSubThing(thingInfoR != null ? thingInfoR.isSubThing() : baseALIoTDevice.isSubDevice());
        if (thingInfoR == null || (category = thingInfoR.getCategory()) == null) {
            category = baseALIoTDevice.getCategory();
        }
        smartThingAction.setCategory(category);
        if (thingInfoR == null || (deviceType = thingInfoR.getDeviceType()) == null) {
            deviceType = baseALIoTDevice.getDeviceType();
        }
        smartThingAction.setDeviceType(deviceType);
        if (thingInfoR == null || (deviceModel = thingInfoR.getModel()) == null) {
            deviceModel = baseALIoTDevice.getDeviceModel();
        }
        smartThingAction.setModel(deviceModel);
        if (thingInfoR == null || (deviceHwVer = thingInfoR.getHwVer()) == null) {
            deviceHwVer = baseALIoTDevice.getDeviceHwVer();
        }
        smartThingAction.setHwVer(deviceHwVer);
        DeviceControlBaseFragment<?> deviceControlBaseFragment = this.mSubFragment;
        if (deviceControlBaseFragment != null) {
            deviceControlBaseFragment.gd(smartThingAction);
        }
        DeviceControlBaseFragment<?> deviceControlBaseFragment2 = this.mSubSecondaryFragment;
        if (deviceControlBaseFragment2 != null) {
            deviceControlBaseFragment2.gd(smartThingAction);
        }
        SmartInfo smartInfoZ = yd().Z();
        j.g(smartInfoZ, "mActionSetupViewModel.cachedSmartInfo");
        SmartAction actionSetting = smartInfoZ.getActionSetting();
        if (actionSetting == null) {
            actionSetting = new SmartAction();
        }
        List<SmartThingAction> things = actionSetting.getThings();
        if (things == null) {
            things = new ArrayList<>();
        }
        String deviceId = baseALIoTDevice.getDeviceId();
        boolean z11 = true;
        for (SmartThingAction smartThingAction2 : things) {
            if (j.c(deviceId, smartThingAction2.getThingName())) {
                smartThingAction2.setStateDesired(smartThingAction.getStateDesired());
                smartThingAction2.setService(smartThingAction.getService());
                smartThingAction2.setDelaySeconds(smartThingAction.getDelaySeconds());
                smartThingAction2.setFutureAction(smartThingAction.getFutureAction());
                z11 = false;
            }
        }
        if (z11) {
            things.add(0, smartThingAction);
        }
        actionSetting.setThings(things);
        List<SmartReferAction> smarts = actionSetting.getSmarts();
        if (smarts != null && smarts.isEmpty()) {
            actionSetting.setSmarts(null);
        }
        List<SmartGroupAction> groups = actionSetting.getGroups();
        if (groups != null && groups.isEmpty()) {
            actionSetting.setGroups(null);
        }
        smartInfoZ.setActionSetting(actionSetting);
        yd().N1(smartInfoZ);
    }

    private final void fe() {
        kd();
        BaseALIoTDevice baseALIoTDevice = this.mCurrentDevice;
        if (baseALIoTDevice == null) {
            return;
        }
        Gd(baseALIoTDevice, this.mSubSecondaryFragment);
    }

    private final void kd() {
        DeviceControlBaseFragment<?> deviceControlBaseFragment = this.mSubSecondaryFragment;
        if (deviceControlBaseFragment == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        j.g(fragmentTransactionBeginTransaction, "childFragmentManager.beginTransaction()");
        DeviceControlBaseFragment<?> deviceControlBaseFragment2 = this.mSubFragment;
        if (deviceControlBaseFragment2 != null) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right).hide(deviceControlBaseFragment2);
        }
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right).add(R.id.fragment_container, deviceControlBaseFragment, m.b(deviceControlBaseFragment.getClass()).b()).addToBackStack(null).commit();
    }

    private final void pd(BaseALIoTDevice baseALIoTDevice) {
        DeviceControlBaseFragment<?> deviceControlBaseFragmentA;
        if (baseALIoTDevice.isTapoProtocolHub()) {
            if (baseALIoTDevice.isCameraHub()) {
                CameraHubControlFragment.Companion aVar = CameraHubControlFragment.INSTANCE;
                String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
                j.g(deviceIdMD5, "device.deviceIdMD5");
                deviceControlBaseFragmentA = aVar.a(deviceIdMD5);
            } else {
                TaskHubControlFragment.Companion aVar2 = TaskHubControlFragment.INSTANCE;
                String deviceIdMD52 = baseALIoTDevice.getDeviceIdMD5();
                j.g(deviceIdMD52, "device.deviceIdMD5");
                deviceControlBaseFragmentA = aVar2.a(deviceIdMD52);
            }
            this.mSubFragment = deviceControlBaseFragmentA;
        } else if (baseALIoTDevice.isTapoCamera()) {
            this.mSubFragment = ud(baseALIoTDevice);
        } else if (baseALIoTDevice.isTapoProtocolEnergy()) {
            ThermostatControlFragment.Companion aVar3 = ThermostatControlFragment.INSTANCE;
            String deviceIdMD53 = baseALIoTDevice.getDeviceIdMD5();
            j.g(deviceIdMD53, "device.deviceIdMD5");
            this.mSubFragment = aVar3.a(deviceIdMD53);
        } else if (baseALIoTDevice.isRobot()) {
            RobotControlFragment.Companion aVar4 = RobotControlFragment.INSTANCE;
            String deviceIdMD54 = baseALIoTDevice.getDeviceIdMD5();
            j.g(deviceIdMD54, "device.deviceIdMD5");
            String deviceModel = baseALIoTDevice.getDeviceModel();
            if (deviceModel == null) {
                deviceModel = "RV10";
            }
            this.mSubFragment = aVar4.a(deviceIdMD54, deviceModel, baseALIoTDevice.isOnline());
        } else if (Ed(baseALIoTDevice)) {
            KasaAutoOffTimerActionFragment.Companion aVar5 = KasaAutoOffTimerActionFragment.INSTANCE;
            String deviceIdMD55 = baseALIoTDevice.getDeviceIdMD5();
            j.g(deviceIdMD55, "device.deviceIdMD5");
            this.mSubFragment = aVar5.a(deviceIdMD55);
        }
        if (baseALIoTDevice.isRobot()) {
            int iA = q.a(R.color.robot_common_bg_color);
            getMBinding().getRoot().setBackgroundColor(iA);
            Ad().setBackgroundColor(iA);
        }
        DeviceControlBaseFragment<?> deviceControlBaseFragment = this.mSubFragment;
        if (deviceControlBaseFragment == null) {
            return;
        }
        getChildFragmentManager().beginTransaction().add(R.id.fragment_container, deviceControlBaseFragment, "SubFragment").commit();
    }

    private final DeviceControlBaseFragment<?> td(CameraActionClassifyType type) {
        IoTMVVMBaseFragment cameraPrivacyModeControlFragment;
        IoTMVVMBaseFragment.Companion companion = IoTMVVMBaseFragment.INSTANCE;
        switch (b.f57442a[type.ordinal()]) {
            case 1:
                cameraPrivacyModeControlFragment = new CameraPrivacyModeControlFragment();
                break;
            case 2:
                cameraPrivacyModeControlFragment = new CameraSoundAlarmControlFragment();
                break;
            case 3:
                cameraPrivacyModeControlFragment = new CameraLightingControlFragment();
                break;
            case 4:
                cameraPrivacyModeControlFragment = new CameraTargetTrackControlFragment();
                break;
            case 5:
                cameraPrivacyModeControlFragment = new CameraPatrolModeControlFragment();
                break;
            case 6:
                cameraPrivacyModeControlFragment = new CameraPanTiltControlFragment();
                break;
            case 7:
                cameraPrivacyModeControlFragment = new EmptyDeviceControlFragment();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return (DeviceControlBaseFragment) companion.b(cameraPrivacyModeControlFragment, getMDeviceIdMD5());
    }

    private final DeviceControlBaseFragment<?> ud(BaseALIoTDevice device) {
        SmartAction actionSetting;
        List<SmartThingAction> things;
        SmartInfo smartInfoZ = yd().Z();
        SmartThingAction smartThingAction = null;
        Object obj = null;
        smartThingAction = null;
        smartThingAction = null;
        if (smartInfoZ != null && (actionSetting = smartInfoZ.getActionSetting()) != null && (things = actionSetting.getThings()) != null) {
            Iterator<T> it = things.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (j.c(((SmartThingAction) next).getThingName(), device.getDeviceId())) {
                    obj = next;
                    break;
                }
            }
            smartThingAction = (SmartThingAction) obj;
        }
        if (smartThingAction == null) {
            return (DeviceControlBaseFragment) IoTMVVMBaseFragment.INSTANCE.b(new CameraControlTypeFragment(), getMDeviceIdMD5());
        }
        CameraActionClassifyType cameraActionClassifyTypeC = com.tplink.iot.view.smart.utils.e.C(smartThingAction);
        return cameraActionClassifyTypeC != CameraActionClassifyType.UNKNOWN ? td(cameraActionClassifyTypeC) : (DeviceControlBaseFragment) IoTMVVMBaseFragment.INSTANCE.b(new CameraControlTypeFragment(), getMDeviceIdMD5());
    }

    private final ActionSetupViewModel yd() {
        return (ActionSetupViewModel) this.mActionSetupViewModel.getValue();
    }

    public final void Od(a callback) {
        j.h(callback, "callback");
        this.mDeviceControlSaveCallback = callback;
    }

    public final void Sd(boolean z11) {
        MenuItem menuItem = this.mDoneMenuBtn;
        if (menuItem == null) {
            return;
        }
        menuItem.setEnabled(z11);
    }

    public final void Wd(boolean z11) {
        MenuItem menuItem = this.mDoneMenuBtn;
        if (menuItem == null) {
            return;
        }
        menuItem.setVisible(z11);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57441y.clear();
    }

    public final void ce(String str) {
        TextView textViewCd = Cd();
        if (str == null) {
            str = "";
        }
        textViewCd.setText(str);
    }

    public final void de() {
        Cd().setText(this.mDeviceName);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_task_device_control_container_card_ui;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        SmartActionDetailActivity smartActionDetailActivity = this.mActivity;
        SmartActionDetailActivity smartActionDetailActivity2 = null;
        if (smartActionDetailActivity == null) {
            j.y("mActivity");
            smartActionDetailActivity = null;
        }
        com.tplink.iot.view.quicksetup.base.j.P(smartActionDetailActivity, Ad());
        setHasOptionsMenu(true);
        BaseALIoTDevice baseALIoTDevice = yd().getBaseALIoTDevice();
        this.mCurrentDevice = baseALIoTDevice;
        if (baseALIoTDevice == null) {
            Lc();
            return;
        }
        if (baseALIoTDevice == null) {
            return;
        }
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        j.g(deviceIdMD5, "device.deviceIdMD5");
        Yc(deviceIdMD5);
        Toolbar toolbarAd = Ad();
        toolbarAd.inflateMenu(R.menu.menu_done);
        toolbarAd.setOnMenuItemClickListener(this);
        toolbarAd.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceControlContainerFragment.Dd(this.f57544a, view);
            }
        });
        this.mDoneMenuBtn = toolbarAd.getMenu().findItem(R.id.action_done);
        TextView textViewCd = Cd();
        SmartActionDetailActivity smartActionDetailActivity3 = this.mActivity;
        if (smartActionDetailActivity3 == null) {
            j.y("mActivity");
        } else {
            smartActionDetailActivity2 = smartActionDetailActivity3;
        }
        String it = com.tplink.iot.Utils.iot.q.h(smartActionDetailActivity2, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel());
        j.g(it, "it");
        this.mDeviceName = it;
        textViewCd.setText(it);
        pd(baseALIoTDevice);
        Gd(baseALIoTDevice, this.mSubFragment);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        if (context instanceof SmartActionDetailActivity) {
            this.mActivity = (SmartActionDetailActivity) context;
        } else {
            Lc();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        boolean zOnBackPressed;
        DeviceControlBaseFragment<?> deviceControlBaseFragment = this.mSubSecondaryFragment;
        boolean z11 = false;
        if (deviceControlBaseFragment != null) {
            zOnBackPressed = deviceControlBaseFragment.onBackPressed();
            if (!zOnBackPressed) {
                getChildFragmentManager().popBackStackImmediate();
                zOnBackPressed = true;
            }
        } else {
            zOnBackPressed = false;
        }
        if (!zOnBackPressed) {
            DeviceControlBaseFragment<?> deviceControlBaseFragment2 = this.mSubFragment;
            if (!(deviceControlBaseFragment2 != null ? deviceControlBaseFragment2.onBackPressed() : false)) {
                getParentFragmentManager().popBackStackImmediate();
            }
        }
        DeviceControlBaseFragment<?> deviceControlBaseFragment3 = this.mSubFragment;
        if (deviceControlBaseFragment3 != null && deviceControlBaseFragment3.isVisible()) {
            z11 = true;
        }
        if (z11) {
            this.mSubSecondaryFragment = null;
        }
        return true;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem item) {
        boolean z11 = false;
        if (item != null && item.getItemId() == R.id.action_done) {
            z11 = true;
        }
        if (z11 && this.mDeviceControlSaveCallback != null) {
            Ld();
            a aVar = this.mDeviceControlSaveCallback;
            if (aVar != null) {
                aVar.a();
            }
        }
        return true;
    }

    public final void qd(CameraActionClassifyType type) {
        j.h(type, "type");
        this.mSubSecondaryFragment = td(type);
        fe();
    }

    public final ActionSetupViewModel rd() {
        return yd();
    }

    /* JADX INFO: renamed from: sd, reason: from getter */
    public final BaseALIoTDevice getMCurrentDevice() {
        return this.mCurrentDevice;
    }
}
