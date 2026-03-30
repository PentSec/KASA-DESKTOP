package com.tplink.iot.view.smart.actionsetup.taskdevice.camera;

import android.view.View;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.databinding.FragmentCameraPanTiltControlBinding;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlContainerFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.CameraChoosePanTiltPositionFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.k;
import com.tplink.iot.view.smart.model.CameraActionType;
import com.tplink.iot.view.smart.utils.e;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.MarkedPositionInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.m;
import pf0.f;

/* JADX INFO: compiled from: CameraPanTiltControlFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/CameraPanTiltControlFragment;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/CameraControlBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraPanTiltControlBinding;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/pantilt/k;", "Lpf0/j;", "yd", "", "getLayoutId", "initView", "", "isSelected", "w4", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "thingAction", "qd", "gd", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/pantilt/CameraChoosePanTiltPositionFragment;", "r", "Lpf0/f;", "Ad", "()Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/pantilt/CameraChoosePanTiltPositionFragment;", "mChoosePanTiltPositionFragment", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraPanTiltControlFragment extends CameraControlBaseFragment<FragmentCameraPanTiltControlBinding> implements k {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f57459s = new LinkedHashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final f mChoosePanTiltPositionFragment = kotlin.b.b(new yf0.a<CameraChoosePanTiltPositionFragment>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraPanTiltControlFragment$mChoosePanTiltPositionFragment$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CameraChoosePanTiltPositionFragment invoke() {
            return CameraChoosePanTiltPositionFragment.INSTANCE.a(this.this$0.getMDeviceIdMD5());
        }
    });

    /* JADX INFO: compiled from: CameraPanTiltControlFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57460a;

        static {
            int[] iArr = new int[CameraActionType.values().length];
            try {
                iArr[CameraActionType.PAN_TILT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f57460a = iArr;
        }
    }

    private final CameraChoosePanTiltPositionFragment Ad() {
        return (CameraChoosePanTiltPositionFragment) this.mChoosePanTiltPositionFragment.getValue();
    }

    private final void yd() {
        getChildFragmentManager().beginTransaction().add(R.id.fragment_container, Ad(), m.b(CameraChoosePanTiltPositionFragment.class).b()).commit();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57459s.clear();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    public void gd(SmartThingAction thingAction) {
        j.h(thingAction, "thingAction");
        MarkedPositionInfo markedPositionInfoVe = Ad().Ve();
        Integer numValueOf = markedPositionInfoVe != null ? Integer.valueOf(markedPositionInfoVe.getId()) : null;
        if (numValueOf != null) {
            e.o(thingAction, String.valueOf(numValueOf));
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_pan_tilt_control;
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        DeviceControlContainerFragment deviceControlContainerFragmentPd = pd();
        if (deviceControlContainerFragmentPd != null) {
            deviceControlContainerFragmentPd.Sd(false);
        }
        yd();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    protected void qd(SmartThingAction smartThingAction) {
        Integer numI;
        if (a.f57460a[e.D(smartThingAction).ordinal()] != 1 || (numI = e.i(smartThingAction)) == null) {
            return;
        }
        Ad().Bf(numI.intValue());
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.pantilt.k
    public void w4(boolean z11) {
        DeviceControlContainerFragment deviceControlContainerFragmentPd = pd();
        if (deviceControlContainerFragmentPd != null) {
            deviceControlContainerFragmentPd.Sd(z11);
        }
    }
}
