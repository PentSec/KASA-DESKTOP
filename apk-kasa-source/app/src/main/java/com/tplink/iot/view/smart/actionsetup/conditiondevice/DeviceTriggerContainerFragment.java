package com.tplink.iot.view.smart.actionsetup.conditiondevice;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.databinding.FragmentDeviceTriggerContainerCardUiBinding;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.camera.CameraEventTriggerFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.camera.CameraTriggerFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.camera.CameraTriggerTypeFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.common.DeviceOnOffTriggerFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.common.EmptyDeviceTriggerFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.energy.ThermostatTriggerFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.hub.CameraHubTriggerFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.hub.IoTHubTriggerFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.robot.RobotTriggerFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.sensor.SensorEventTriggerFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.sensor.THSTriggerFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.switches.SwitchTriggerFragment;
import com.tplink.iot.view.smart.model.CameraTriggerClassifyType;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.q;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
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

/* JADX INFO: compiled from: DeviceTriggerContainerFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001WB\u0007¢\u0006\u0004\bU\u0010VJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0014\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0014\u0010\f\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u001e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0011\u001a\u00020\u0006H\u0002J\n\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u000fH\u0002J\b\u0010\u0017\u001a\u00020\u0006H\u0002J\b\u0010\u0018\u001a\u00020\u0006H\u0002J\b\u0010\u0019\u001a\u00020\u0006H\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\b\u0010\u001f\u001a\u00020\u0006H\u0016J\u0012\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016J\b\u0010$\u001a\u00020\"H\u0016J\u000e\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%J\u000e\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\"J\u000e\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\"J\b\u0010,\u001a\u0004\u0018\u00010\u0004J\u0006\u0010.\u001a\u00020-J\u000e\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\nR\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00109\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u00106\u001a\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u00106\u001a\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010O\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001c\u0010R\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001c\u0010T\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010Q¨\u0006X"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerContainerFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentDeviceTriggerContainerCardUiBinding;", "Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lpf0/j;", "qd", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerBaseFragment;", "Cd", "Lcom/tplink/iot/view/smart/model/CameraTriggerClassifyType;", "classifyType", "Ad", "fragment", "Od", "", "me", "Sd", "td", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "sd", "thingTriggerId", "Wd", "ce", "le", "pd", "", "getLayoutId", "Landroid/content/Context;", "context", "onAttach", "initView", "Landroid/view/MenuItem;", "item", "", "onMenuItemClick", "onBackPressed", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerContainerFragment$a;", "callback", "de", "visible", "je", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "fe", "yd", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "ud", "type", "rd", "Landroidx/fragment/app/FragmentActivity;", "i", "Landroidx/fragment/app/FragmentActivity;", "mActivity", "k", "Lpf0/f;", "Dd", "()Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "mActionSetupViewModel", "o", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mCurrentDevice", "p", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerContainerFragment$a;", "mDeviceTriggerSaveCallback", "Landroidx/appcompat/widget/Toolbar;", "q", "Ed", "()Landroidx/appcompat/widget/Toolbar;", "mToolbar", "Landroid/widget/TextView;", "r", "Gd", "()Landroid/widget/TextView;", "mToolbarTitle", "s", "Landroid/view/MenuItem;", "mDoneMenuBtn", "v", "Ljava/lang/String;", "mDeviceName", "w", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerBaseFragment;", "mSubFragment", "x", "mSubSecondaryFragment", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceTriggerContainerFragment extends IoTMVVMBaseFragment<FragmentDeviceTriggerContainerCardUiBinding> implements Toolbar.OnMenuItemClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private FragmentActivity mActivity;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mCurrentDevice;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private a mDeviceTriggerSaveCallback;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private MenuItem mDoneMenuBtn;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private DeviceTriggerBaseFragment<?> mSubFragment;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private DeviceTriggerBaseFragment<?> mSubSecondaryFragment;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f57202y = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final f mActionSetupViewModel = kotlin.b.b(new yf0.a<ActionSetupViewModel>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment$mActionSetupViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ActionSetupViewModel invoke() {
            FragmentActivity fragmentActivity = this.this$0.mActivity;
            if (fragmentActivity == null) {
                j.y("mActivity");
                fragmentActivity = null;
            }
            return (ActionSetupViewModel) new ViewModelProvider(fragmentActivity).get(ActionSetupViewModel.class);
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final f mToolbar = kotlin.b.b(new yf0.a<Toolbar>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment$mToolbar$2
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
    private final f mToolbarTitle = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment$mToolbarTitle$2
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

    /* JADX INFO: compiled from: DeviceTriggerContainerFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerContainerFragment$a;", "", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();
    }

    /* JADX INFO: compiled from: DeviceTriggerContainerFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57203a;

        static {
            int[] iArr = new int[CameraTriggerClassifyType.values().length];
            try {
                iArr[CameraTriggerClassifyType.EVENT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraTriggerClassifyType.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f57203a = iArr;
        }
    }

    private final DeviceTriggerBaseFragment<?> Ad(CameraTriggerClassifyType classifyType) {
        IoTMVVMBaseFragment cameraEventTriggerFragment;
        IoTMVVMBaseFragment.Companion companion = IoTMVVMBaseFragment.INSTANCE;
        int i11 = b.f57203a[classifyType.ordinal()];
        if (i11 == 1) {
            cameraEventTriggerFragment = new CameraEventTriggerFragment();
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            cameraEventTriggerFragment = new EmptyDeviceTriggerFragment();
        }
        return (DeviceTriggerBaseFragment) companion.b(cameraEventTriggerFragment, getMDeviceIdMD5());
    }

    private final DeviceTriggerBaseFragment<?> Cd(BaseALIoTDevice device) {
        SmartTrigger triggerSetting;
        List<SmartThingTrigger> things;
        SmartInfo smartInfoZ = Dd().Z();
        SmartThingTrigger smartThingTrigger = null;
        Object obj = null;
        smartThingTrigger = null;
        smartThingTrigger = null;
        if (smartInfoZ != null && (triggerSetting = smartInfoZ.getTriggerSetting()) != null && (things = triggerSetting.getThings()) != null) {
            Iterator<T> it = things.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (j.c(((SmartThingTrigger) next).getThingName(), device.getDeviceId())) {
                    obj = next;
                    break;
                }
            }
            smartThingTrigger = (SmartThingTrigger) obj;
        }
        if (smartThingTrigger == null) {
            return (DeviceTriggerBaseFragment) IoTMVVMBaseFragment.INSTANCE.b(new CameraTriggerTypeFragment(), getMDeviceIdMD5());
        }
        CameraTriggerClassifyType cameraTriggerClassifyTypeF = com.tplink.iot.view.smart.utils.f.f(smartThingTrigger);
        return cameraTriggerClassifyTypeF != CameraTriggerClassifyType.UNKNOWN ? Ad(cameraTriggerClassifyTypeF) : (DeviceTriggerBaseFragment) IoTMVVMBaseFragment.INSTANCE.b(new CameraTriggerTypeFragment(), getMDeviceIdMD5());
    }

    private final ActionSetupViewModel Dd() {
        return (ActionSetupViewModel) this.mActionSetupViewModel.getValue();
    }

    private final Toolbar Ed() {
        Object value = this.mToolbar.getValue();
        j.g(value, "<get-mToolbar>(...)");
        return (Toolbar) value;
    }

    private final TextView Gd() {
        Object value = this.mToolbarTitle.getValue();
        j.g(value, "<get-mToolbarTitle>(...)");
        return (TextView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(DeviceTriggerContainerFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Od(BaseALIoTDevice baseALIoTDevice, DeviceTriggerBaseFragment<?> deviceTriggerBaseFragment) {
        SmartTrigger triggerSetting;
        List<SmartThingTrigger> things;
        SmartTrigger triggerSetting2;
        if (deviceTriggerBaseFragment == null) {
            return;
        }
        String strMe = me(baseALIoTDevice);
        SmartThingTrigger smartThingTrigger = null;
        listD = null;
        List<SmartThingTrigger> listD = null;
        Object obj = null;
        smartThingTrigger = null;
        smartThingTrigger = null;
        if ((strMe == null || strMe.length() == 0) != true) {
            SmartInfo smartInfoZ = Dd().Z();
            if (smartInfoZ != null && (triggerSetting2 = smartInfoZ.getTriggerSetting()) != null) {
                String deviceId = baseALIoTDevice.getDeviceId();
                j.g(deviceId, "device.deviceId");
                listD = com.tplink.iot.view.smart.utils.f.d(triggerSetting2, deviceId, strMe);
            }
            List<SmartThingTrigger> list = listD;
            if (list == null || list.isEmpty()) {
                return;
            }
            deviceTriggerBaseFragment.yd(listD);
            return;
        }
        SmartInfo smartInfoZ2 = Dd().Z();
        if (smartInfoZ2 != null && (triggerSetting = smartInfoZ2.getTriggerSetting()) != null && (things = triggerSetting.getThings()) != null) {
            Iterator<T> it = things.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (j.c(((SmartThingTrigger) next).getThingName(), baseALIoTDevice.getDeviceId())) {
                    obj = next;
                    break;
                }
            }
            smartThingTrigger = (SmartThingTrigger) obj;
        }
        deviceTriggerBaseFragment.ud(smartThingTrigger);
    }

    private final void Sd() {
        String strL0 = Dd().l0();
        if (strL0 == null) {
            strL0 = td();
        }
        if (strL0 == null || strL0.length() == 0) {
            ce();
        } else {
            Wd(strL0);
        }
        Dd().w1(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void Wd(final java.lang.String r13) {
        /*
            r12 = this;
            com.tplink.libbasenetwork.base.BaseALIoTDevice r0 = r12.mCurrentDevice
            if (r0 != 0) goto L5
            return
        L5:
            com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment$saveDeviceSmartTriggerInfoForMultiTrigger$thingTriggerInitializer$1 r1 = new com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment$saveDeviceSmartTriggerInfoForMultiTrigger$thingTriggerInitializer$1
            r1.<init>()
            com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment<?> r2 = r12.mSubFragment
            if (r2 == 0) goto L14
            java.util.List r2 = r2.gd(r1)
            if (r2 != 0) goto L1e
        L14:
            com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment<?> r2 = r12.mSubSecondaryFragment
            if (r2 == 0) goto L1d
            java.util.List r2 = r2.gd(r1)
            goto L1e
        L1d:
            r2 = 0
        L1e:
            if (r2 != 0) goto L24
            java.util.List r2 = kotlin.collections.p.i()
        L24:
            com.tplink.iot.viewmodel.smart.ActionSetupViewModel r1 = r12.Dd()
            com.tplink.iot.cloud.bean.smart.common.SmartInfo r1 = r1.Z()
            java.lang.String r3 = "mActionSetupViewModel.cachedSmartInfo"
            kotlin.jvm.internal.j.g(r1, r3)
            com.tplink.iot.cloud.bean.smart.common.SmartTrigger r3 = r1.getTriggerSetting()
            if (r3 != 0) goto L3c
            com.tplink.iot.cloud.bean.smart.common.SmartTrigger r3 = new com.tplink.iot.cloud.bean.smart.common.SmartTrigger
            r3.<init>()
        L3c:
            java.util.List r4 = r3.getThings()
            if (r4 != 0) goto L46
            java.util.List r4 = kotlin.collections.p.i()
        L46:
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.List r4 = kotlin.collections.p.q0(r4)
            java.lang.String r0 = r0.getDeviceId()
            r5 = r4
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        L5c:
            boolean r7 = r5.hasNext()
            r8 = 0
            if (r7 == 0) goto L98
            java.lang.Object r7 = r5.next()
            r9 = r7
            com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger r9 = (com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger) r9
            java.lang.String r10 = r9.getThingName()
            boolean r10 = kotlin.jvm.internal.j.c(r10, r0)
            r11 = 1
            if (r10 == 0) goto L91
            java.lang.String r10 = r9.getThingTriggerId()
            if (r10 == 0) goto L84
            int r10 = r10.length()
            if (r10 != 0) goto L82
            goto L84
        L82:
            r10 = r8
            goto L85
        L84:
            r10 = r11
        L85:
            if (r10 != 0) goto L91
            java.lang.String r9 = r9.getThingTriggerId()
            boolean r9 = kotlin.jvm.internal.j.c(r9, r13)
            if (r9 != 0) goto L92
        L91:
            r8 = r11
        L92:
            if (r8 == 0) goto L5c
            r6.add(r7)
            goto L5c
        L98:
            r4.clear()
            java.util.Collection r2 = (java.util.Collection) r2
            r4.addAll(r2)
            r4.addAll(r6)
            r3.setThings(r4)
            r3.setManual(r8)
            r1.setTriggerSetting(r3)
            com.tplink.iot.viewmodel.smart.ActionSetupViewModel r13 = r12.Dd()
            r13.N1(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment.Wd(java.lang.String):void");
    }

    private final void ce() {
        BaseALIoTDevice baseALIoTDevice = this.mCurrentDevice;
        if (baseALIoTDevice == null) {
            return;
        }
        SmartThingTrigger smartThingTriggerSd = sd(baseALIoTDevice);
        DeviceTriggerBaseFragment<?> deviceTriggerBaseFragment = this.mSubFragment;
        if (deviceTriggerBaseFragment != null) {
            deviceTriggerBaseFragment.jd(smartThingTriggerSd);
        }
        DeviceTriggerBaseFragment<?> deviceTriggerBaseFragment2 = this.mSubSecondaryFragment;
        if (deviceTriggerBaseFragment2 != null) {
            deviceTriggerBaseFragment2.jd(smartThingTriggerSd);
        }
        SmartInfo smartInfoZ = Dd().Z();
        j.g(smartInfoZ, "mActionSetupViewModel.cachedSmartInfo");
        SmartTrigger triggerSetting = smartInfoZ.getTriggerSetting();
        if (triggerSetting == null) {
            triggerSetting = new SmartTrigger();
        }
        List<SmartThingTrigger> things = triggerSetting.getThings();
        if (things == null) {
            things = new ArrayList<>();
        }
        String deviceId = baseALIoTDevice.getDeviceId();
        boolean z11 = true;
        for (SmartThingTrigger smartThingTrigger : things) {
            if (j.c(deviceId, smartThingTrigger.getThingName())) {
                smartThingTrigger.setStateReported(smartThingTriggerSd.getStateReported());
                smartThingTrigger.setEvent(smartThingTriggerSd.getEvent());
                z11 = false;
            }
        }
        if (z11) {
            things.add(0, smartThingTriggerSd);
        }
        triggerSetting.setThings(things);
        triggerSetting.setManual(false);
        smartInfoZ.setTriggerSetting(triggerSetting);
        Dd().N1(smartInfoZ);
    }

    private final void le() {
        pd();
        BaseALIoTDevice baseALIoTDevice = this.mCurrentDevice;
        if (baseALIoTDevice == null) {
            return;
        }
        Od(baseALIoTDevice, this.mSubSecondaryFragment);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a A[EDGE_INSN: B:39:0x006a->B:35:0x006a BREAK  A[LOOP:0: B:18:0x003a->B:43:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[LOOP:0: B:18:0x003a->B:43:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String me(com.tplink.libbasenetwork.base.BaseALIoTDevice r8) {
        /*
            r7 = this;
            com.tplink.iot.viewmodel.smart.ActionSetupViewModel r0 = r7.Dd()
            java.lang.String r0 = r0.l0()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L15
            int r3 = r0.length()
            if (r3 != 0) goto L13
            goto L15
        L13:
            r3 = r1
            goto L16
        L15:
            r3 = r2
        L16:
            if (r3 != 0) goto L19
            return r0
        L19:
            java.lang.String r8 = r8.getDeviceId()
            com.tplink.iot.viewmodel.smart.ActionSetupViewModel r0 = r7.Dd()
            com.tplink.iot.cloud.bean.smart.common.SmartInfo r0 = r0.Z()
            r3 = 0
            if (r0 == 0) goto L72
            com.tplink.iot.cloud.bean.smart.common.SmartTrigger r0 = r0.getTriggerSetting()
            if (r0 == 0) goto L72
            java.util.List r0 = r0.getThings()
            if (r0 == 0) goto L72
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L3a:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L69
            java.lang.Object r4 = r0.next()
            r5 = r4
            com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger r5 = (com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger) r5
            java.lang.String r6 = r5.getThingName()
            boolean r6 = kotlin.jvm.internal.j.c(r6, r8)
            if (r6 == 0) goto L65
            java.lang.String r5 = r5.getThingTriggerId()
            if (r5 == 0) goto L60
            int r5 = r5.length()
            if (r5 != 0) goto L5e
            goto L60
        L5e:
            r5 = r1
            goto L61
        L60:
            r5 = r2
        L61:
            if (r5 != 0) goto L65
            r5 = r2
            goto L66
        L65:
            r5 = r1
        L66:
            if (r5 == 0) goto L3a
            goto L6a
        L69:
            r4 = r3
        L6a:
            com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger r4 = (com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger) r4
            if (r4 == 0) goto L72
            java.lang.String r3 = r4.getThingTriggerId()
        L72:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment.me(com.tplink.libbasenetwork.base.BaseALIoTDevice):java.lang.String");
    }

    private final void pd() {
        DeviceTriggerBaseFragment<?> deviceTriggerBaseFragment = this.mSubSecondaryFragment;
        if (deviceTriggerBaseFragment == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        j.g(fragmentTransactionBeginTransaction, "childFragmentManager.beginTransaction()");
        DeviceTriggerBaseFragment<?> deviceTriggerBaseFragment2 = this.mSubFragment;
        if (deviceTriggerBaseFragment2 != null) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right).hide(deviceTriggerBaseFragment2);
        }
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right).add(R.id.fragment_container, deviceTriggerBaseFragment, m.b(deviceTriggerBaseFragment.getClass()).b()).addToBackStack(null).commit();
    }

    private final void qd(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice.isTapoSensor()) {
            this.mSubFragment = rr.a.e(baseALIoTDevice) ? THSTriggerFragment.INSTANCE.a(getMDeviceIdMD5()) : SensorEventTriggerFragment.INSTANCE.a(getMDeviceIdMD5());
        } else if (baseALIoTDevice.isTapoSwitch()) {
            this.mSubFragment = SwitchTriggerFragment.INSTANCE.a(getMDeviceIdMD5());
        } else if (baseALIoTDevice.isTapoProtocolHub()) {
            this.mSubFragment = baseALIoTDevice.isCameraHub() ? CameraHubTriggerFragment.INSTANCE.a(getMDeviceIdMD5()) : IoTHubTriggerFragment.INSTANCE.a(getMDeviceIdMD5());
        } else if (baseALIoTDevice.isTapoCamera()) {
            this.mSubFragment = Cd(baseALIoTDevice);
        } else if (baseALIoTDevice.isTapoEnergy()) {
            this.mSubFragment = ThermostatTriggerFragment.INSTANCE.a(getMDeviceIdMD5());
        } else if (baseALIoTDevice.isRobot()) {
            this.mSubFragment = RobotTriggerFragment.INSTANCE.a(getMDeviceIdMD5());
        } else if (baseALIoTDevice.isTapoProtocolPlug() || baseALIoTDevice.isTapoBulb()) {
            this.mSubFragment = DeviceOnOffTriggerFragment.INSTANCE.a(getMDeviceIdMD5());
        } else if (baseALIoTDevice.isKasaCamera()) {
            this.mSubFragment = CameraTriggerFragment.INSTANCE.a(getMDeviceIdMD5());
        } else if (baseALIoTDevice.isKasaPlug() || baseALIoTDevice.isKasaBulb() || baseALIoTDevice.isTapoRemodelKasaSwitch()) {
            this.mSubFragment = DeviceOnOffTriggerFragment.INSTANCE.a(getMDeviceIdMD5());
        } else if (baseALIoTDevice.isTapoRemodelKasaEnergy()) {
            this.mSubFragment = THSTriggerFragment.INSTANCE.a(getMDeviceIdMD5());
        }
        if (baseALIoTDevice.isRobot()) {
            int iA = q.a(R.color.robot_common_bg_color);
            getMBinding().getRoot().setBackgroundColor(iA);
            Ed().setBackgroundColor(iA);
        }
        DeviceTriggerBaseFragment<?> deviceTriggerBaseFragment = this.mSubFragment;
        if (deviceTriggerBaseFragment == null) {
            return;
        }
        getChildFragmentManager().beginTransaction().add(R.id.fragment_container, deviceTriggerBaseFragment, "SubFragment").commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SmartThingTrigger sd(BaseALIoTDevice device) {
        String deviceName;
        String deviceIcon;
        String category;
        String deviceType;
        String deviceModel;
        String deviceHwVer;
        SmartThingTrigger smartThingTrigger = new SmartThingTrigger();
        smartThingTrigger.setThingName(device.getDeviceId());
        ThingInfo thingInfoR = Dd().R(device.getDeviceId());
        if (thingInfoR == null || (deviceName = thingInfoR.getNickname()) == null) {
            deviceName = device.getDeviceName();
        }
        smartThingTrigger.setNickname(deviceName);
        if (thingInfoR == null || (deviceIcon = thingInfoR.getAvatarUrl()) == null) {
            deviceIcon = device.getDeviceIcon();
        }
        smartThingTrigger.setAvatarUrl(deviceIcon);
        smartThingTrigger.setSubThing(thingInfoR != null ? thingInfoR.isSubThing() : device.isSubDevice());
        if (thingInfoR == null || (category = thingInfoR.getCategory()) == null) {
            category = device.getCategory();
        }
        smartThingTrigger.setCategory(category);
        if (thingInfoR == null || (deviceType = thingInfoR.getDeviceType()) == null) {
            deviceType = device.getDeviceType();
        }
        smartThingTrigger.setDeviceType(deviceType);
        if (thingInfoR == null || (deviceModel = thingInfoR.getModel()) == null) {
            deviceModel = device.getDeviceModel();
        }
        smartThingTrigger.setModel(deviceModel);
        if (thingInfoR == null || (deviceHwVer = thingInfoR.getHwVer()) == null) {
            deviceHwVer = device.getDeviceHwVer();
        }
        smartThingTrigger.setHwVer(deviceHwVer);
        return smartThingTrigger;
    }

    private final String td() {
        String strKd;
        DeviceTriggerBaseFragment<?> deviceTriggerBaseFragment = this.mSubFragment;
        if (deviceTriggerBaseFragment != null && (strKd = deviceTriggerBaseFragment.kd()) != null) {
            return strKd;
        }
        DeviceTriggerBaseFragment<?> deviceTriggerBaseFragment2 = this.mSubSecondaryFragment;
        if (deviceTriggerBaseFragment2 != null) {
            return deviceTriggerBaseFragment2.kd();
        }
        return null;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57202y.clear();
    }

    public final void de(a callback) {
        j.h(callback, "callback");
        this.mDeviceTriggerSaveCallback = callback;
    }

    public final void fe(boolean z11) {
        MenuItem menuItem = this.mDoneMenuBtn;
        if (menuItem == null) {
            return;
        }
        menuItem.setEnabled(z11);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_device_trigger_container_card_ui;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        FragmentActivity fragmentActivity = this.mActivity;
        FragmentActivity fragmentActivity2 = null;
        if (fragmentActivity == null) {
            j.y("mActivity");
            fragmentActivity = null;
        }
        com.tplink.iot.view.quicksetup.base.j.P(fragmentActivity, Ed());
        setHasOptionsMenu(true);
        BaseALIoTDevice baseALIoTDevice = Dd().getBaseALIoTDevice();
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
        Toolbar toolbarEd = Ed();
        toolbarEd.inflateMenu(R.menu.menu_done);
        toolbarEd.setOnMenuItemClickListener(this);
        toolbarEd.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceTriggerContainerFragment.Ld(this.f57204a, view);
            }
        });
        this.mDoneMenuBtn = toolbarEd.getMenu().findItem(R.id.action_done);
        TextView textViewGd = Gd();
        FragmentActivity fragmentActivity3 = this.mActivity;
        if (fragmentActivity3 == null) {
            j.y("mActivity");
        } else {
            fragmentActivity2 = fragmentActivity3;
        }
        String it = com.tplink.iot.Utils.iot.q.h(fragmentActivity2, baseALIoTDevice.getDeviceType(), baseALIoTDevice.getDeviceName(), baseALIoTDevice.getDeviceModel());
        j.g(it, "it");
        this.mDeviceName = it;
        textViewGd.setText(it);
        qd(baseALIoTDevice);
        Od(baseALIoTDevice, this.mSubFragment);
    }

    public final void je(boolean z11) {
        MenuItem menuItem = this.mDoneMenuBtn;
        if (menuItem == null) {
            return;
        }
        menuItem.setVisible(z11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        if (context instanceof FragmentActivity) {
            this.mActivity = (FragmentActivity) context;
        } else {
            Lc();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        boolean zOnBackPressed;
        DeviceTriggerBaseFragment<?> deviceTriggerBaseFragment = this.mSubSecondaryFragment;
        boolean z11 = false;
        if (deviceTriggerBaseFragment != null) {
            zOnBackPressed = deviceTriggerBaseFragment.onBackPressed();
            if (!zOnBackPressed) {
                getChildFragmentManager().popBackStackImmediate();
                zOnBackPressed = true;
            }
        } else {
            zOnBackPressed = false;
        }
        if (!zOnBackPressed) {
            DeviceTriggerBaseFragment<?> deviceTriggerBaseFragment2 = this.mSubFragment;
            if (!(deviceTriggerBaseFragment2 != null ? deviceTriggerBaseFragment2.onBackPressed() : false)) {
                getParentFragmentManager().popBackStackImmediate();
            }
        }
        DeviceTriggerBaseFragment<?> deviceTriggerBaseFragment3 = this.mSubFragment;
        if (deviceTriggerBaseFragment3 != null && deviceTriggerBaseFragment3.isVisible()) {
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
        if (z11 && this.mDeviceTriggerSaveCallback != null) {
            Sd();
            a aVar = this.mDeviceTriggerSaveCallback;
            if (aVar != null) {
                aVar.a();
            }
        }
        return true;
    }

    public final void rd(CameraTriggerClassifyType type) {
        j.h(type, "type");
        this.mSubSecondaryFragment = Ad(type);
        le();
    }

    public final ActionSetupViewModel ud() {
        return Dd();
    }

    /* JADX INFO: renamed from: yd, reason: from getter */
    public final BaseALIoTDevice getMCurrentDevice() {
        return this.mCurrentDevice;
    }
}
