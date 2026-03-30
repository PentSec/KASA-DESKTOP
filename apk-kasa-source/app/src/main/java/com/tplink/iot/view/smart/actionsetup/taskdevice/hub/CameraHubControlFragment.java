package com.tplink.iot.view.smart.actionsetup.taskdevice.hub;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.gson.h;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.databinding.FragmentTaskCameraHubControlBinding;
import com.tplink.iot.devices.camerahub.adapter.SirenDurationAdapter;
import com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenDurationFragment;
import com.tplink.iot.devices.camerahub.view.siren.CameraHubSirenSoundFragment;
import com.tplink.iot.devices.camerahub.view.siren.i;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlContainerFragment;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.smart.taskdevice.hub.CameraHubControlViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.o;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtapocameranetwork.model.camerahub.SetSirenStatusResult;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusParams;
import com.tplink.libtapocameranetwork.model.camerahub.SirenTypeList;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmVolume;
import io.netty.handler.ssl.ApplicationProtocolNames;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import pf0.f;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: CameraHubControlFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 E2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001FB\u0007¢\u0006\u0004\bC\u0010DJ\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\u0014\u0010\r\u001a\u00020\u00062\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002J\u0012\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u0011H\u0016J\b\u0010\u001a\u001a\u00020\tH\u0016J\u0012\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010 \u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\u0010\u0010!\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0016J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020\u0006H\u0016J\b\u0010&\u001a\u00020\u0006H\u0016J\b\u0010'\u001a\u00020\u0006H\u0016J\u0010\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\"H\u0016J\u0010\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\"H\u0016J0\u00100\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00112\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010-2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010-H\u0016J\u001e\u00104\u001a\b\u0012\u0004\u0012\u000203022\u0006\u00101\u001a\u00020\"2\u0006\u0010*\u001a\u00020\"H\u0016J\b\u00105\u001a\u00020\tH\u0016R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001c\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0<8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u001c\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0<8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010>¨\u0006G"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/hub/CameraHubControlFragment;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlBaseFragment;", "Lcom/tplink/iot/databinding/FragmentTaskCameraHubControlBinding;", "Landroid/widget/RadioGroup$OnCheckedChangeListener;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/devices/camerahub/view/siren/i;", "Lpf0/j;", "Cd", "Gd", "", "Dd", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "fragment", "Ad", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "sirenConfig", "Ld", "", "getLayoutId", "initView", "Zc", "Vc", "Landroid/widget/RadioGroup;", MigrationParams.Trait.GROUP, "checkedId", "onCheckedChanged", "onBackPressed", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "thingAction", "qd", "gd", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "Jb", "D3", "U5", "Bb", "volume", "U1", "sirenType", "a7", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Lkotlin/Function0;", "onSuccess", "onFailure", "h9", "status", "Lze0/q;", "Lcom/tplink/libtapocameranetwork/model/camerahub/SetSirenStatusResult;", "Id", "Of", "Lcom/tplink/iot/viewmodel/smart/taskdevice/hub/CameraHubControlViewModel;", "p", "Lpf0/f;", "yd", "()Lcom/tplink/iot/viewmodel/smart/taskdevice/hub/CameraHubControlViewModel;", "mViewModel", "Landroidx/lifecycle/LiveData;", "Ec", "()Landroidx/lifecycle/LiveData;", "sirenConfigLiveData", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;", ApplicationProtocolNames.HTTP_2, "sirenTypeListLiveData", "<init>", "()V", "r", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubControlFragment extends DeviceControlBaseFragment<FragmentTaskCameraHubControlBinding> implements RadioGroup.OnCheckedChangeListener, View.OnClickListener, i {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f57555q = new LinkedHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final f mViewModel = kotlin.b.b(new yf0.a<CameraHubControlViewModel>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.hub.CameraHubControlFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CameraHubControlViewModel invoke() {
            CameraHubControlFragment cameraHubControlFragment = this.this$0;
            return (CameraHubControlViewModel) ((AndroidViewModel) new ViewModelProvider(cameraHubControlFragment, new CameraViewModelFactory(cameraHubControlFragment, cameraHubControlFragment.getMDeviceIdMD5())).get(CameraHubControlViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.taskdevice.hub.CameraHubControlFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraHubControlFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/hub/CameraHubControlFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/hub/CameraHubControlFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final CameraHubControlFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            CameraHubControlFragment cameraHubControlFragment = new CameraHubControlFragment();
            cameraHubControlFragment.Wc(deviceIdMD5);
            return cameraHubControlFragment;
        }

        private Companion() {
        }
    }

    private final void Ad(IoTMVVMBaseFragment<?> ioTMVVMBaseFragment) {
        DeviceControlContainerFragment deviceControlContainerFragmentPd = pd();
        if (deviceControlContainerFragmentPd != null) {
            deviceControlContainerFragmentPd.Wd(false);
        }
        ioTMVVMBaseFragment.Wc(getMDeviceIdMD5());
        getChildFragmentManager().beginTransaction().setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right).replace(R.id.fragment_container, ioTMVVMBaseFragment).addToBackStack(null).commitAllowingStateLoss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Cd() {
        FragmentTaskCameraHubControlBinding fragmentTaskCameraHubControlBinding = (FragmentTaskCameraHubControlBinding) getMBinding();
        boolean zT = jd().t("ring");
        RadioButton rbMuteRing = fragmentTaskCameraHubControlBinding.f35723f;
        j.g(rbMuteRing, "rbMuteRing");
        rbMuteRing.setVisibility(zT ? 0 : 8);
        RadioButton rbRing = fragmentTaskCameraHubControlBinding.f35724g;
        j.g(rbRing, "rbRing");
        rbRing.setVisibility(zT ? 0 : 8);
    }

    private final boolean Dd() {
        if (getChildFragmentManager().getBackStackEntryCount() == 0) {
            return false;
        }
        getChildFragmentManager().popBackStackImmediate();
        DeviceControlContainerFragment deviceControlContainerFragmentPd = pd();
        if (deviceControlContainerFragmentPd != null) {
            deviceControlContainerFragmentPd.de();
        }
        DeviceControlContainerFragment deviceControlContainerFragmentPd2 = pd();
        if (deviceControlContainerFragmentPd2 != null) {
            deviceControlContainerFragmentPd2.Wd(true);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Gd() {
        if (!yd().A() && yd().z().getValue() == null) {
            ItemSettingLayout itemSettingLayout = ((FragmentTaskCameraHubControlBinding) getMBinding()).f35719b;
            itemSettingLayout.setEnabled(false);
            itemSettingLayout.setAlpha(0.4f);
            itemSettingLayout.setItemInfo(getString(R.string.smart_action_device_offline_and_unable_to_edit));
            return;
        }
        ItemSettingLayout itemSettingLayout2 = ((FragmentTaskCameraHubControlBinding) getMBinding()).f35719b;
        itemSettingLayout2.setEnabled(true);
        itemSettingLayout2.setAlpha(1.0f);
        itemSettingLayout2.setItemInfo(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Ld(SirenConfig sirenConfig) {
        if (sirenConfig == null) {
            return;
        }
        SirenDurationAdapter.Companion companion = SirenDurationAdapter.INSTANCE;
        Context contextRequireContext = requireContext();
        j.g(contextRequireContext, "requireContext()");
        ((FragmentTaskCameraHubControlBinding) getMBinding()).f35720c.setItemInfo(companion.c(contextRequireContext, sirenConfig.getDuration()));
    }

    private final CameraHubControlViewModel yd() {
        return (CameraHubControlViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public void Bb() {
        Dd();
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public LiveData<SirenConfig> Ec() {
        return yd().v();
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public q<SetSirenStatusResult> Id(String status, String sirenType) {
        j.h(status, "status");
        j.h(sirenType, "sirenType");
        return yd().B(new SirenStatusParams(status, sirenType, yd().getSirenConfig().getVolume(), 0));
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public void Jb(String title) {
        j.h(title, "title");
        DeviceControlContainerFragment deviceControlContainerFragmentPd = pd();
        if (deviceControlContainerFragmentPd != null) {
            deviceControlContainerFragmentPd.ce(title);
        }
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public boolean Of() {
        return !yd().A();
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public void U1(String volume) {
        j.h(volume, "volume");
        CameraHubControlViewModel.E(yd(), null, volume, null, 5, null);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Vc() {
        yd().w();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        LiveData<SirenConfig> liveDataV = yd().v();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final CameraHubControlFragment$subscribeToViewModel$1 cameraHubControlFragment$subscribeToViewModel$1 = new CameraHubControlFragment$subscribeToViewModel$1(this);
        liveDataV.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.hub.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CameraHubControlFragment.Ed(cameraHubControlFragment$subscribeToViewModel$1, obj);
            }
        });
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57555q.clear();
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public void a7(String sirenType) {
        j.h(sirenType, "sirenType");
        CameraHubControlViewModel.E(yd(), sirenType, null, null, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    public void gd(SmartThingAction thingAction) {
        j.h(thingAction, "thingAction");
        int checkedRadioButtonId = ((FragmentTaskCameraHubControlBinding) getMBinding()).f35722e.getCheckedRadioButtonId();
        if (checkedRadioButtonId == R.id.rb_mute_ring) {
            thingAction.setService(yd().q());
        } else {
            if (checkedRadioButtonId != R.id.rb_ring) {
                return;
            }
            thingAction.setService(yd().r());
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_task_camera_hub_control;
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public LiveData<SirenTypeList> h2() {
        return yd().z();
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public void h9(int i11, yf0.a<pf0.j> aVar, yf0.a<pf0.j> aVar2) {
        CameraHubControlViewModel.E(yd(), null, null, Integer.valueOf(i11), 3, null);
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        ((FragmentTaskCameraHubControlBinding) getMBinding()).d(this);
        ((FragmentTaskCameraHubControlBinding) getMBinding()).f35722e.setOnCheckedChangeListener(this);
        Gd();
        Cd();
        RadioGroup radioGroup = ((FragmentTaskCameraHubControlBinding) getMBinding()).f35722e;
        j.g(radioGroup, "mBinding.radioGroup");
        z.d(radioGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        for (Fragment fragment : getChildFragmentManager().getFragments()) {
            if (fragment.isVisible() && (fragment instanceof o) && ((o) fragment).onBackPressed()) {
                return true;
            }
        }
        return Dd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        LinearLayout linearLayout = ((FragmentTaskCameraHubControlBinding) getMBinding()).f35721d;
        j.g(linearLayout, "mBinding.llSirenSetting");
        linearLayout.setVisibility(i11 == R.id.rb_ring ? 0 : 8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_custom_siren_sounds) {
            Ad(new CameraHubSirenSoundFragment());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_siren_duration) {
            Ad(new CameraHubSirenDurationFragment());
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    protected void qd(SmartThingAction smartThingAction) {
        ThingServiceParams service = smartThingAction != null ? smartThingAction.getService() : null;
        if (service != null && j.c(service.getServiceId(), "ring")) {
            try {
                h inputParams = service.getInputParams();
                com.google.gson.j jVarF = inputParams != null ? inputParams.f() : null;
                if (jVarF == null) {
                    return;
                }
                String strJ = jVarF.s("volume").j();
                if (AlarmVolume.INSTANCE.fromString(strJ) == AlarmVolume.MUTE) {
                    ((FragmentTaskCameraHubControlBinding) getMBinding()).f35723f.setChecked(true);
                    return;
                }
                ((FragmentTaskCameraHubControlBinding) getMBinding()).f35724g.setChecked(true);
                CameraHubControlViewModel.E(yd(), null, strJ, null, 5, null);
                if (jVarF.v("type")) {
                    CameraHubControlViewModel.E(yd(), jVarF.s("type").j(), null, null, 6, null);
                }
                if (jVarF.v(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION)) {
                    CameraHubControlViewModel.E(yd(), null, null, Integer.valueOf(jVarF.s(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION).c()), 3, null);
                }
            } catch (Exception e11) {
                qb0.a.f("Smart", "Hub SmartAction Service JsonObject error: " + e11);
            }
        }
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public void D3() {
    }

    @Override // com.tplink.iot.devices.camerahub.view.siren.i
    public void U5() {
    }
}
