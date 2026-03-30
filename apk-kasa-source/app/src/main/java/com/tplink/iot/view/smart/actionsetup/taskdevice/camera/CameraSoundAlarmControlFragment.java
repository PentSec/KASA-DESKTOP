package com.tplink.iot.view.smart.actionsetup.taskdevice.camera;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.databinding.FragmentCameraSoundAlarmControlBinding;
import com.tplink.iot.devices.camerahub.utils.RxJavaTransformersKt;
import com.tplink.iot.view.ipcamera.setting.AlarmSoundV2Activity;
import com.tplink.iot.view.smart.actionsetup.taskdevice.camera.alarm.CameraSoundAlarmDurationFragment;
import com.tplink.iot.view.smart.model.CameraActionType;
import com.tplink.iot.view.smart.utils.e;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: CameraSoundAlarmControlFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001!B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\u0012\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0012\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\"\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u001b\u001a\u00020\nH\u0016J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\nH\u0016¨\u0006\""}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/CameraSoundAlarmControlFragment;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/CameraControlBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraSoundAlarmControlBinding;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/alarm/a;", "Landroid/view/View$OnClickListener;", "", "yd", "type", "Lpf0/j;", "Ad", "", "getLayoutId", "initView", "Zc", "Vc", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "thingAction", "qd", "gd", "Landroid/view/View;", "v", "onClick", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Q8", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "g5", "<init>", "()V", "s", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraSoundAlarmControlFragment extends CameraControlBaseFragment<FragmentCameraSoundAlarmControlBinding> implements com.tplink.iot.view.smart.actionsetup.taskdevice.camera.alarm.a, View.OnClickListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f57472r = new LinkedHashMap();

    /* JADX INFO: compiled from: CameraSoundAlarmControlFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57473a;

        static {
            int[] iArr = new int[CameraActionType.values().length];
            try {
                iArr[CameraActionType.SOUND_ALARM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f57473a = iArr;
        }
    }

    private final void Ad(String str) {
        td().a0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final String yd() {
        return td().getAlarmSoundType();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.alarm.a
    public int Q8() {
        return td().getAlarmSoundDuration();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Vc() {
        td().Y();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        MutableLiveData<p20.a<Integer>> mutableLiveDataC = td().C();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final l<p20.a<Integer>, pf0.j> lVar = new l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraSoundAlarmControlFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    final CameraSoundAlarmControlFragment cameraSoundAlarmControlFragment = this.this$0;
                    RxJavaTransformersKt.j(activity, aVar, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraSoundAlarmControlFragment$subscribeToViewModel$1.1
                        {
                            super(0);
                        }

                        @Override // yf0.a
                        public /* bridge */ /* synthetic */ pf0.j invoke() {
                            invoke2();
                            return pf0.j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            cameraSoundAlarmControlFragment.td().f0();
                        }
                    });
                }
            }
        };
        mutableLiveDataC.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraSoundAlarmControlFragment.Cd(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57472r.clear();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.alarm.a
    public void g5(int i11) {
        td().Z(i11);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    public void gd(SmartThingAction thingAction) {
        j.h(thingAction, "thingAction");
        e.u(thingAction, td().getAlarmSoundType(), td().getAlarmSoundDuration());
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_sound_alarm_control;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        ((FragmentCameraSoundAlarmControlBinding) getMBinding()).e(td());
        ((FragmentCameraSoundAlarmControlBinding) getMBinding()).d(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        String stringExtra;
        super.onActivityResult(i11, i12, intent);
        if (i12 != -1 || i11 != 37 || intent == null || (stringExtra = intent.getStringExtra("SmartExtra.CameraAlarmSoundType")) == null) {
            return;
        }
        Ad(stringExtra);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_sound) {
            startActivityForResult(AlarmSoundV2Activity.Dh(requireActivity(), getMDeviceIdMD5(), 4, yd()), 37);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.anim_fake_out);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_duration) {
            CameraSoundAlarmDurationFragment cameraSoundAlarmDurationFragmentA = CameraSoundAlarmDurationFragment.INSTANCE.a(getMDeviceIdMD5());
            FragmentManager childFragmentManager = getChildFragmentManager();
            j.g(childFragmentManager, "childFragmentManager");
            cameraSoundAlarmDurationFragmentA.showSingle(childFragmentManager);
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    protected void qd(SmartThingAction smartThingAction) {
        if (b.f57473a[e.D(smartThingAction).ordinal()] == 1) {
            String strJ = e.j(smartThingAction);
            if (strJ != null) {
                td().a0(strJ);
            }
            Integer numH = e.h(smartThingAction);
            if (numH != null) {
                td().Z(numH.intValue());
            }
        }
    }
}
