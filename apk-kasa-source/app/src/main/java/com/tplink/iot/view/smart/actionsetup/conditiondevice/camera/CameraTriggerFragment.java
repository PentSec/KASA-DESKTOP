package com.tplink.iot.view.smart.actionsetup.conditiondevice.camera;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.adapter.smart.DeviceTriggerSingleChoiceAdapter;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.iot.databinding.FragmentCameraTriggerBinding;
import com.tplink.iot.devices.camerahub.utils.RxJavaTransformersKt;
import com.tplink.iot.model.smart.DeviceTriggerSingleChoiceBean;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.viewmodel.smart.conditiondevice.camera.CameraTriggerViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.events.EventConstants;
import g80.o;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import pf0.f;
import yf0.l;

/* JADX INFO: compiled from: CameraTriggerFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b%\u0010&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002JH\u0010\u0011\u001a\u00020\u00102\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\u0012\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0016R\u001b\u0010 \u001a\u00020\u001b8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/camera/CameraTriggerFragment;", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraTriggerBinding;", "", "Lcom/tplink/iot/model/smart/a;", "Sd", "", "beanList", "", "triggerId", "text", "", "data", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "subTitle", "Lpf0/j;", "Ld", "", "getLayoutId", "initView", "Vc", "Zc", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTrigger", "sd", "jd", "Lcom/tplink/iot/viewmodel/smart/conditiondevice/camera/CameraTriggerViewModel;", "q", "Lpf0/f;", "Wd", "()Lcom/tplink/iot/viewmodel/smart/conditiondevice/camera/CameraTriggerViewModel;", "mBaseViewModel", "Lcom/tplink/iot/adapter/smart/DeviceTriggerSingleChoiceAdapter;", "r", "Lcom/tplink/iot/adapter/smart/DeviceTriggerSingleChoiceAdapter;", "mTriggerAdapter", "<init>", "()V", "v", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraTriggerFragment extends DeviceTriggerBaseFragment<FragmentCameraTriggerBinding> {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private DeviceTriggerSingleChoiceAdapter mTriggerAdapter;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f57212s = new LinkedHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final f mBaseViewModel = kotlin.b.b(new yf0.a<CameraTriggerViewModel>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.camera.CameraTriggerFragment$mBaseViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CameraTriggerViewModel invoke() {
            CameraTriggerFragment cameraTriggerFragment = this.this$0;
            return (CameraTriggerViewModel) ((AndroidViewModel) new ViewModelProvider(cameraTriggerFragment, new TPBaseDeviceViewModelFactory(cameraTriggerFragment, cameraTriggerFragment.getMDeviceIdMD5())).get(CameraTriggerViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.conditiondevice.camera.CameraTriggerFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraTriggerFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/camera/CameraTriggerFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/camera/CameraTriggerFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final CameraTriggerFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            CameraTriggerFragment cameraTriggerFragment = new CameraTriggerFragment();
            cameraTriggerFragment.Wc(deviceIdMD5);
            return cameraTriggerFragment;
        }

        private Companion() {
        }
    }

    private final void Ld(List<DeviceTriggerSingleChoiceBean> list, String str, String str2, Object obj, boolean z11, String str3) {
        if (Wd().v(str)) {
            if (!o.f(str)) {
                list.add(new DeviceTriggerSingleChoiceBean(str, str2, obj, z11, str3));
            } else {
                boolean z12 = z11 && o.a(str, getMDeviceIdMD5());
                list.add(new DeviceTriggerSingleChoiceBean(str, str2, obj, z12, z12 ? null : getString(R.string.smart_action_tapo_care_exclusive_hint)));
            }
        }
    }

    static /* synthetic */ void Od(CameraTriggerFragment cameraTriggerFragment, List list, String str, String str2, Object obj, boolean z11, String str3, int i11, Object obj2) {
        cameraTriggerFragment.Ld(list, str, str2, (i11 & 8) != 0 ? null : obj, (i11 & 16) != 0 ? true : z11, (i11 & 32) != 0 ? null : str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DeviceTriggerSingleChoiceBean> Sd() {
        ArrayList arrayList = new ArrayList();
        String string = getString(R.string.camera_motion_title);
        j.g(string, "getString(R.string.camera_motion_title)");
        Od(this, arrayList, NotificationMsgBean.MsgType.MOTION, string, null, false, null, 56, null);
        String string2 = getString(R.string.smart_trigger_camera_baby_crying_detected);
        j.g(string2, "getString(R.string.smart…era_baby_crying_detected)");
        Od(this, arrayList, NotificationMsgBean.MsgType.CRYING, string2, null, false, null, 56, null);
        String string3 = getString(R.string.camera_person_detection);
        j.g(string3, "getString(R.string.camera_person_detection)");
        Od(this, arrayList, NotificationMsgBean.MsgType.PERSON_DETECTED, string3, null, false, null, 56, null);
        String string4 = getString(R.string.smart_trigger_camera_area_intrusion_detected);
        j.g(string4, "getString(R.string.smart…_area_intrusion_detected)");
        Od(this, arrayList, "tapoCameraAreaIntrusionDetection", string4, null, false, null, 56, null);
        String string5 = getString(R.string.smart_trigger_camera_line_crossing_detected);
        j.g(string5, "getString(R.string.smart…a_line_crossing_detected)");
        Od(this, arrayList, "tapoCameraLinecrossingDetection", string5, null, false, null, 56, null);
        String string6 = getString(R.string.smart_trigger_camera_camera_tampering_detected);
        j.g(string6, "getString(R.string.smart…amera_tampering_detected)");
        Od(this, arrayList, "tapoCameraCameraTampering", string6, null, false, null, 56, null);
        String string7 = getString(R.string.smart_trigger_camera_camera_pet_detected);
        j.g(string7, "getString(R.string.smart…mera_camera_pet_detected)");
        Od(this, arrayList, "PetDetected", string7, null, false, null, 56, null);
        String string8 = getString(R.string.smart_trigger_camera_camera_vehicle_detected);
        j.g(string8, "getString(R.string.smart…_camera_vehicle_detected)");
        Od(this, arrayList, "VehicleDetected", string8, null, false, null, 56, null);
        String string9 = getString(R.string.notification_package_delivery_detected_title);
        j.g(string9, "getString(R.string.notif…_delivery_detected_title)");
        Od(this, arrayList, "deliverPackageDetected", string9, null, false, null, 56, null);
        String string10 = getString(R.string.notification_package_pickup_detected_title);
        j.g(string10, "getString(R.string.notif…ge_pickup_detected_title)");
        Od(this, arrayList, "pickUpPackageDetected", string10, null, false, null, 56, null);
        String string11 = getString(R.string.smart_trigger_camera_camera_meow_detected);
        j.g(string11, "getString(R.string.smart…era_camera_meow_detected)");
        Od(this, arrayList, "tapoMeowDetected", string11, null, false, null, 56, null);
        String string12 = getString(R.string.smart_trigger_camera_camera_bark_detected);
        j.g(string12, "getString(R.string.smart…era_camera_bark_detected)");
        Od(this, arrayList, "tapoBarkDetected", string12, null, false, null, 56, null);
        String string13 = getString(R.string.smart_trigger_camera_camera_glass_detected);
        j.g(string13, "getString(R.string.smart…ra_camera_glass_detected)");
        Od(this, arrayList, "tapoGlassBreakingDetected", string13, null, false, null, 56, null);
        String string14 = getString(R.string.smart_trigger_camera_camera_alarm_detected);
        j.g(string14, "getString(R.string.smart…ra_camera_alarm_detected)");
        Od(this, arrayList, "tapoSmokeAlarmDetected", string14, null, false, null, 56, null);
        String string15 = getString(R.string.camera_motion_title);
        j.g(string15, "getString(R.string.camera_motion_title)");
        Od(this, arrayList, "motion", string15, null, false, null, 56, null);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ce(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Vc() {
        Wd().z();
    }

    protected CameraTriggerViewModel Wd() {
        return (CameraTriggerViewModel) this.mBaseViewModel.getValue();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        MutableLiveData<p20.a<Integer>> mutableLiveDataY = Wd().y();
        final l<p20.a<Integer>, pf0.j> lVar = new l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.camera.CameraTriggerFragment$subscribeToViewModel$1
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
                    final CameraTriggerFragment cameraTriggerFragment = this.this$0;
                    RxJavaTransformersKt.j(activity, aVar, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.camera.CameraTriggerFragment$subscribeToViewModel$1.1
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
                            ThingEventParams event;
                            DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter = cameraTriggerFragment.mTriggerAdapter;
                            if (deviceTriggerSingleChoiceAdapter == null) {
                                j.y("mTriggerAdapter");
                                deviceTriggerSingleChoiceAdapter = null;
                            }
                            deviceTriggerSingleChoiceAdapter.C(cameraTriggerFragment.Sd());
                            SmartThingTrigger mCachedThingTrigger = cameraTriggerFragment.getMCachedThingTrigger();
                            if (mCachedThingTrigger == null || (event = mCachedThingTrigger.getEvent()) == null) {
                                return;
                            }
                            DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter2 = cameraTriggerFragment.mTriggerAdapter;
                            if (deviceTriggerSingleChoiceAdapter2 == null) {
                                j.y("mTriggerAdapter");
                                deviceTriggerSingleChoiceAdapter2 = null;
                            }
                            String name = event.getName();
                            j.g(name, "event.name");
                            deviceTriggerSingleChoiceAdapter2.A(name, null);
                        }
                    });
                }
            }
        };
        mutableLiveDataY.observe(this, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.camera.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraTriggerFragment.ce(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57212s.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_trigger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        Context contextRequireContext = requireContext();
        j.g(contextRequireContext, "requireContext()");
        DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter = new DeviceTriggerSingleChoiceAdapter(contextRequireContext, Sd());
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd = rd();
        if (deviceTriggerContainerFragmentRd != null) {
            deviceTriggerContainerFragmentRd.fe(deviceTriggerSingleChoiceAdapter.getItemCount() > 0);
        }
        this.mTriggerAdapter = deviceTriggerSingleChoiceAdapter;
        RecyclerView initView$lambda$1 = ((FragmentCameraTriggerBinding) getMBinding()).f31869a;
        DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter2 = this.mTriggerAdapter;
        if (deviceTriggerSingleChoiceAdapter2 == null) {
            j.y("mTriggerAdapter");
            deviceTriggerSingleChoiceAdapter2 = null;
        }
        initView$lambda$1.setAdapter(deviceTriggerSingleChoiceAdapter2);
        j.g(initView$lambda$1, "initView$lambda$1");
        z.m(initView$lambda$1);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    public void jd(SmartThingTrigger thingTrigger) {
        j.h(thingTrigger, "thingTrigger");
        DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter = this.mTriggerAdapter;
        if (deviceTriggerSingleChoiceAdapter == null) {
            j.y("mTriggerAdapter");
            deviceTriggerSingleChoiceAdapter = null;
        }
        DeviceTriggerSingleChoiceBean deviceTriggerSingleChoiceBeanT = deviceTriggerSingleChoiceAdapter.t();
        if (deviceTriggerSingleChoiceBeanT == null) {
            return;
        }
        thingTrigger.setEvent(new ThingEventParams(deviceTriggerSingleChoiceBeanT.getTriggerId()));
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    protected void sd(SmartThingTrigger smartThingTrigger) {
        ThingEventParams event;
        if (smartThingTrigger == null || (event = smartThingTrigger.getEvent()) == null) {
            return;
        }
        DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter = this.mTriggerAdapter;
        if (deviceTriggerSingleChoiceAdapter == null) {
            j.y("mTriggerAdapter");
            deviceTriggerSingleChoiceAdapter = null;
        }
        String name = event.getName();
        j.g(name, "eventParams.name");
        deviceTriggerSingleChoiceAdapter.A(name, null);
    }
}
