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
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.iot.databinding.FragmentCameraEventTriggerBinding;
import com.tplink.iot.devices.camerahub.utils.RxJavaTransformersKt;
import com.tplink.iot.model.smart.DeviceTriggerSingleChoiceBean;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.common.DeviceTriggerMultiChoiceAdapter;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.viewmodel.smart.conditiondevice.camera.CameraTriggerViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplinkra.iot.events.EventConstants;
import g80.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import pf0.f;
import yf0.l;

/* JADX INFO: compiled from: CameraEventTriggerFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00010B\u0007¢\u0006\u0004\b-\u0010.J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002JH\u0010\u0012\u001a\u00020\u00112\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0013H\u0016J\u0012\u0010\u001c\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\u0016\u0010\u001e\u001a\u00020\u00112\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004H\u0014J\n\u0010\u001f\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00042\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0 H\u0016R\u001b\u0010(\u001a\u00020#8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+¨\u00061"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/camera/CameraEventTriggerFragment;", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraEventTriggerBinding;", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerMultiChoiceAdapter$a;", "", "Lcom/tplink/iot/model/smart/a;", "Od", "", "beanList", "", "triggerId", "text", "", "data", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "subTitle", "Lpf0/j;", "Gd", "", "getLayoutId", "initView", "Vc", "Zc", "selectedCount", "vc", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTrigger", "sd", "thingTriggers", "td", "kd", "Lkotlin/Function0;", "thingTriggerInitializer", "gd", "Lcom/tplink/iot/viewmodel/smart/conditiondevice/camera/CameraTriggerViewModel;", "q", "Lpf0/f;", "Sd", "()Lcom/tplink/iot/viewmodel/smart/conditiondevice/camera/CameraTriggerViewModel;", "mBaseViewModel", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerMultiChoiceAdapter;", "r", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerMultiChoiceAdapter;", "mTriggerAdapter", "<init>", "()V", "v", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraEventTriggerFragment extends DeviceTriggerBaseFragment<FragmentCameraEventTriggerBinding> implements DeviceTriggerMultiChoiceAdapter.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private DeviceTriggerMultiChoiceAdapter mTriggerAdapter;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f57208s = new LinkedHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final f mBaseViewModel = kotlin.b.b(new yf0.a<CameraTriggerViewModel>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.camera.CameraEventTriggerFragment$mBaseViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CameraTriggerViewModel invoke() {
            CameraEventTriggerFragment cameraEventTriggerFragment = this.this$0;
            return (CameraTriggerViewModel) ((AndroidViewModel) new ViewModelProvider(cameraEventTriggerFragment, new TPBaseDeviceViewModelFactory(cameraEventTriggerFragment, cameraEventTriggerFragment.getMDeviceIdMD5())).get(CameraTriggerViewModel.class));
        }
    });

    private final void Gd(List<DeviceTriggerSingleChoiceBean> list, String str, String str2, Object obj, boolean z11, String str3) {
        if (Sd().v(str)) {
            if (!o.f(str)) {
                list.add(new DeviceTriggerSingleChoiceBean(str, str2, com.tplink.iot.view.smart.utils.f.c(str), obj, z11, str3));
                return;
            }
            boolean z12 = z11 && o.a(str, getMDeviceIdMD5());
            list.add(new DeviceTriggerSingleChoiceBean(str, str2, com.tplink.iot.view.smart.utils.f.c(str), obj, z12, z12 ? null : getString(R.string.smart_action_tapo_care_exclusive_hint)));
        }
    }

    static /* synthetic */ void Ld(CameraEventTriggerFragment cameraEventTriggerFragment, List list, String str, String str2, Object obj, boolean z11, String str3, int i11, Object obj2) {
        cameraEventTriggerFragment.Gd(list, str, str2, (i11 & 8) != 0 ? null : obj, (i11 & 16) != 0 ? true : z11, (i11 & 32) != 0 ? null : str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DeviceTriggerSingleChoiceBean> Od() {
        ArrayList arrayList = new ArrayList();
        String string = getString(R.string.camera_motion_title);
        j.g(string, "getString(R.string.camera_motion_title)");
        Ld(this, arrayList, NotificationMsgBean.MsgType.MOTION, string, null, false, null, 56, null);
        String string2 = getString(R.string.smart_trigger_camera_baby_crying_detected);
        j.g(string2, "getString(R.string.smart…era_baby_crying_detected)");
        Ld(this, arrayList, NotificationMsgBean.MsgType.CRYING, string2, null, false, null, 56, null);
        String string3 = getString(R.string.camera_person_detection);
        j.g(string3, "getString(R.string.camera_person_detection)");
        Ld(this, arrayList, NotificationMsgBean.MsgType.PERSON_DETECTED, string3, null, false, null, 56, null);
        String string4 = getString(R.string.smart_trigger_camera_area_intrusion_detected);
        j.g(string4, "getString(R.string.smart…_area_intrusion_detected)");
        Ld(this, arrayList, "tapoCameraAreaIntrusionDetection", string4, null, false, null, 56, null);
        String string5 = getString(R.string.smart_trigger_camera_line_crossing_detected);
        j.g(string5, "getString(R.string.smart…a_line_crossing_detected)");
        Ld(this, arrayList, "tapoCameraLinecrossingDetection", string5, null, false, null, 56, null);
        String string6 = getString(R.string.smart_trigger_camera_camera_tampering_detected);
        j.g(string6, "getString(R.string.smart…amera_tampering_detected)");
        Ld(this, arrayList, "tapoCameraCameraTampering", string6, null, false, null, 56, null);
        String string7 = getString(R.string.smart_trigger_camera_camera_pet_detected);
        j.g(string7, "getString(R.string.smart…mera_camera_pet_detected)");
        Ld(this, arrayList, "PetDetected", string7, null, false, null, 56, null);
        String string8 = getString(R.string.smart_trigger_camera_camera_vehicle_detected);
        j.g(string8, "getString(R.string.smart…_camera_vehicle_detected)");
        Ld(this, arrayList, "VehicleDetected", string8, null, false, null, 56, null);
        String string9 = getString(R.string.notification_package_delivery_detected_title);
        j.g(string9, "getString(R.string.notif…_delivery_detected_title)");
        Ld(this, arrayList, "deliverPackageDetected", string9, null, false, null, 56, null);
        String string10 = getString(R.string.notification_package_pickup_detected_title);
        j.g(string10, "getString(R.string.notif…ge_pickup_detected_title)");
        Ld(this, arrayList, "pickUpPackageDetected", string10, null, false, null, 56, null);
        String string11 = getString(R.string.smart_trigger_camera_camera_meow_detected);
        j.g(string11, "getString(R.string.smart…era_camera_meow_detected)");
        Ld(this, arrayList, "tapoMeowDetected", string11, null, false, null, 56, null);
        String string12 = getString(R.string.smart_trigger_camera_camera_bark_detected);
        j.g(string12, "getString(R.string.smart…era_camera_bark_detected)");
        Ld(this, arrayList, "tapoBarkDetected", string12, null, false, null, 56, null);
        String string13 = getString(R.string.smart_trigger_camera_camera_glass_detected);
        j.g(string13, "getString(R.string.smart…ra_camera_glass_detected)");
        Ld(this, arrayList, "tapoGlassBreakingDetected", string13, null, false, null, 56, null);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wd(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    protected CameraTriggerViewModel Sd() {
        return (CameraTriggerViewModel) this.mBaseViewModel.getValue();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Vc() {
        Sd().z();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        MutableLiveData<p20.a<Integer>> mutableLiveDataY = Sd().y();
        final l<p20.a<Integer>, pf0.j> lVar = new l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.camera.CameraEventTriggerFragment$subscribeToViewModel$1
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
                    final CameraEventTriggerFragment cameraEventTriggerFragment = this.this$0;
                    RxJavaTransformersKt.j(activity, aVar, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.camera.CameraEventTriggerFragment$subscribeToViewModel$1.1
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
                            DeviceTriggerMultiChoiceAdapter deviceTriggerMultiChoiceAdapter = cameraEventTriggerFragment.mTriggerAdapter;
                            if (deviceTriggerMultiChoiceAdapter == null) {
                                j.y("mTriggerAdapter");
                                deviceTriggerMultiChoiceAdapter = null;
                            }
                            deviceTriggerMultiChoiceAdapter.v(cameraEventTriggerFragment.Od());
                        }
                    });
                }
            }
        };
        mutableLiveDataY.observe(this, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.camera.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraEventTriggerFragment.Wd(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57208s.clear();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    public List<SmartThingTrigger> gd(yf0.a<? extends SmartThingTrigger> thingTriggerInitializer) {
        j.h(thingTriggerInitializer, "thingTriggerInitializer");
        DeviceTriggerMultiChoiceAdapter deviceTriggerMultiChoiceAdapter = this.mTriggerAdapter;
        if (deviceTriggerMultiChoiceAdapter == null) {
            j.y("mTriggerAdapter");
            deviceTriggerMultiChoiceAdapter = null;
        }
        List<DeviceTriggerSingleChoiceBean> listO = deviceTriggerMultiChoiceAdapter.o();
        if (listO.isEmpty()) {
            return r.i();
        }
        List<DeviceTriggerSingleChoiceBean> list = listO;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ThingEventParams thingEventParams = new ThingEventParams(((DeviceTriggerSingleChoiceBean) it.next()).getTriggerId());
            SmartThingTrigger smartThingTriggerInvoke = thingTriggerInitializer.invoke();
            smartThingTriggerInvoke.setEvent(thingEventParams);
            arrayList.add(smartThingTriggerInvoke);
        }
        return arrayList;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_event_trigger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd = rd();
        if (deviceTriggerContainerFragmentRd != null) {
            deviceTriggerContainerFragmentRd.je(true);
        }
        List<DeviceTriggerSingleChoiceBean> listOd = Od();
        Context contextRequireContext = requireContext();
        j.g(contextRequireContext, "requireContext()");
        DeviceTriggerMultiChoiceAdapter deviceTriggerMultiChoiceAdapter = new DeviceTriggerMultiChoiceAdapter(contextRequireContext);
        deviceTriggerMultiChoiceAdapter.v(listOd);
        deviceTriggerMultiChoiceAdapter.w(q.d(NotificationMsgBean.MsgType.MOTION));
        deviceTriggerMultiChoiceAdapter.t(this);
        this.mTriggerAdapter = deviceTriggerMultiChoiceAdapter;
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd2 = rd();
        if (deviceTriggerContainerFragmentRd2 != null) {
            deviceTriggerContainerFragmentRd2.fe(!listOd.isEmpty());
        }
        RecyclerView initView$lambda$1 = ((FragmentCameraEventTriggerBinding) getMBinding()).f31686a;
        DeviceTriggerMultiChoiceAdapter deviceTriggerMultiChoiceAdapter2 = this.mTriggerAdapter;
        if (deviceTriggerMultiChoiceAdapter2 == null) {
            j.y("mTriggerAdapter");
            deviceTriggerMultiChoiceAdapter2 = null;
        }
        initView$lambda$1.setAdapter(deviceTriggerMultiChoiceAdapter2);
        j.g(initView$lambda$1, "initView$lambda$1");
        z.m(initView$lambda$1);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    public String kd() {
        BaseALIoTDevice mCurrentDevice;
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd = rd();
        if (deviceTriggerContainerFragmentRd == null || (mCurrentDevice = deviceTriggerContainerFragmentRd.getMCurrentDevice()) == null) {
            return null;
        }
        return com.tplink.iot.view.smart.utils.f.b(mCurrentDevice);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    protected void sd(SmartThingTrigger smartThingTrigger) {
        if (smartThingTrigger == null) {
            return;
        }
        ThingEventParams event = smartThingTrigger.getEvent();
        DeviceTriggerMultiChoiceAdapter deviceTriggerMultiChoiceAdapter = null;
        String name = event != null ? event.getName() : null;
        if (name == null || name.length() == 0) {
            return;
        }
        DeviceTriggerMultiChoiceAdapter deviceTriggerMultiChoiceAdapter2 = this.mTriggerAdapter;
        if (deviceTriggerMultiChoiceAdapter2 == null) {
            j.y("mTriggerAdapter");
        } else {
            deviceTriggerMultiChoiceAdapter = deviceTriggerMultiChoiceAdapter2;
        }
        deviceTriggerMultiChoiceAdapter.w(q.d(name));
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    protected void td(List<? extends SmartThingTrigger> thingTriggers) {
        DeviceTriggerMultiChoiceAdapter deviceTriggerMultiChoiceAdapter;
        j.h(thingTriggers, "thingTriggers");
        if (thingTriggers.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = thingTriggers.iterator();
        while (true) {
            deviceTriggerMultiChoiceAdapter = null;
            if (!it.hasNext()) {
                break;
            }
            ThingEventParams event = ((SmartThingTrigger) it.next()).getEvent();
            String name = event != null ? event.getName() : null;
            if (name != null) {
                arrayList.add(name);
            }
        }
        if (!arrayList.isEmpty()) {
            DeviceTriggerMultiChoiceAdapter deviceTriggerMultiChoiceAdapter2 = this.mTriggerAdapter;
            if (deviceTriggerMultiChoiceAdapter2 == null) {
                j.y("mTriggerAdapter");
            } else {
                deviceTriggerMultiChoiceAdapter = deviceTriggerMultiChoiceAdapter2;
            }
            deviceTriggerMultiChoiceAdapter.w(arrayList);
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.common.DeviceTriggerMultiChoiceAdapter.a
    public void vc(int i11) {
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd = rd();
        if (deviceTriggerContainerFragmentRd != null) {
            deviceTriggerContainerFragmentRd.fe(i11 > 0);
        }
    }
}
