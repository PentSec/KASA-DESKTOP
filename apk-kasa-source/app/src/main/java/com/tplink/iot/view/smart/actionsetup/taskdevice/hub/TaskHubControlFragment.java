package com.tplink.iot.view.smart.actionsetup.taskdevice.hub;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.StringRes;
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
import com.tplink.iot.databinding.FragmentTaskHubControlBinding;
import com.tplink.iot.devices.iothub.adapter.AlarmDurationAdapter;
import com.tplink.iot.devices.iothub.view.alarm.HubAlarmDurationFragment;
import com.tplink.iot.devices.iothub.view.alarm.HubAlarmSoundSettingsFragment;
import com.tplink.iot.devices.iothub.view.alarm.f;
import com.tplink.iot.kasadevices.kasahub.view.alarm.KasaHubAlarmDurationFragment;
import com.tplink.iot.kasadevices.kasahub.view.alarm.KasaHubAlarmSoundSettingsFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlContainerFragment;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.viewmodel.smart.taskdevice.hub.TaskHubControlViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.o;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmConfigure;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmVolume;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: TaskHubControlFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\r\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001@B\u0007¢\u0006\u0004\b=\u0010>J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0014\u0010\u000f\u001a\u00020\u00062\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002J\u0012\u0010\u0012\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0016J\u001a\u0010\u001b\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0016J\u0012\u0010\u001e\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0016J\u0018\u0010'\u001a\u00020&2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0016J\b\u0010(\u001a\u00020&H\u0016J\u0010\u0010)\u001a\u00020\u00062\u0006\u0010%\u001a\u00020#H\u0016J\u0010\u0010*\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0016J\u0010\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0010H\u0016R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R \u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#04038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u0010:\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u001c\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u00106¨\u0006A"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/hub/TaskHubControlFragment;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlBaseFragment;", "Lcom/tplink/iot/databinding/FragmentTaskHubControlBinding;", "Landroid/view/View$OnClickListener;", "Landroid/widget/RadioGroup$OnCheckedChangeListener;", "Lcom/tplink/iot/devices/iothub/view/alarm/f;", "Lpf0/j;", "Cd", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "alarmConfigure", "Ld", "", "Dd", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "fragment", "Ad", "", "titleId", "Ed", "getLayoutId", "initView", "Vc", "Zc", "onBackPressed", "Landroid/widget/RadioGroup;", MigrationParams.Trait.GROUP, "checkedId", "onCheckedChanged", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "thingAction", "qd", "gd", "Landroid/view/View;", "v", "onClick", "", "ringtoneType", "volume", "Lze0/a;", "A4", "q9", "U1", "We", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Pb", "Lcom/tplink/iot/viewmodel/smart/taskdevice/hub/TaskHubControlViewModel;", "p", "Lpf0/f;", "yd", "()Lcom/tplink/iot/viewmodel/smart/taskdevice/hub/TaskHubControlViewModel;", "mHubControlViewModel", "Landroidx/lifecycle/LiveData;", "", "w8", "()Landroidx/lifecycle/LiveData;", "supportAlarmTypeListLiveData", "xf", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "cachedAlarmConfigure", "Zg", "alarmConfigureLiveData", "<init>", "()V", "r", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TaskHubControlFragment extends DeviceControlBaseFragment<FragmentTaskHubControlBinding> implements View.OnClickListener, RadioGroup.OnCheckedChangeListener, f {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f57558q = new LinkedHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mHubControlViewModel = kotlin.b.b(new yf0.a<TaskHubControlViewModel>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.hub.TaskHubControlFragment$mHubControlViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TaskHubControlViewModel invoke() {
            TaskHubControlFragment taskHubControlFragment = this.this$0;
            return (TaskHubControlViewModel) ((AndroidViewModel) new ViewModelProvider(taskHubControlFragment, new IoTViewModelFactory(taskHubControlFragment, taskHubControlFragment.getMDeviceIdMD5())).get(TaskHubControlViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.taskdevice.hub.TaskHubControlFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TaskHubControlFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/hub/TaskHubControlFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/hub/TaskHubControlFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final TaskHubControlFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            TaskHubControlFragment taskHubControlFragment = new TaskHubControlFragment();
            taskHubControlFragment.Wc(deviceIdMD5);
            return taskHubControlFragment;
        }

        private Companion() {
        }
    }

    private final void Ad(IoTMVVMBaseFragment<?> ioTMVVMBaseFragment) {
        ioTMVVMBaseFragment.Wc(getMDeviceIdMD5());
        getChildFragmentManager().beginTransaction().setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right).replace(R.id.fragment_container, ioTMVVMBaseFragment).addToBackStack(null).commitAllowingStateLoss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Cd() {
        FragmentTaskHubControlBinding fragmentTaskHubControlBinding = (FragmentTaskHubControlBinding) getMBinding();
        RadioButton rbMuteRing = fragmentTaskHubControlBinding.f35745f;
        j.g(rbMuteRing, "rbMuteRing");
        rbMuteRing.setVisibility(yd().getIsSupportServiceRing() ? 0 : 8);
        RadioButton rbRing = fragmentTaskHubControlBinding.f35746g;
        j.g(rbRing, "rbRing");
        rbRing.setVisibility(yd().getIsSupportServiceRing() ? 0 : 8);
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

    private final void Ed(@StringRes int i11) {
        DeviceControlContainerFragment deviceControlContainerFragmentPd = pd();
        if (deviceControlContainerFragmentPd != null) {
            deviceControlContainerFragmentPd.Wd(false);
        }
        DeviceControlContainerFragment deviceControlContainerFragmentPd2 = pd();
        if (deviceControlContainerFragmentPd2 != null) {
            deviceControlContainerFragmentPd2.ce(getString(i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Ld(AlarmConfigure alarmConfigure) {
        AlarmDurationAdapter.Companion companion = AlarmDurationAdapter.INSTANCE;
        Context contextRequireContext = requireContext();
        j.g(contextRequireContext, "requireContext()");
        ((FragmentTaskHubControlBinding) getMBinding()).f35740a.setItemInfo(companion.c(contextRequireContext, alarmConfigure.getDuration()));
    }

    private final TaskHubControlViewModel yd() {
        return (TaskHubControlViewModel) this.mHubControlViewModel.getValue();
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public ze0.a A4(String ringtoneType, String volume) {
        j.h(ringtoneType, "ringtoneType");
        j.h(volume, "volume");
        return yd().H(ringtoneType, volume, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.hub.TaskHubControlFragment$playRingtone$1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }
        });
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public void Pb(int i11) {
        yd().L(i11);
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public void U1(String volume) {
        j.h(volume, "volume");
        yd().N(volume);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Vc() {
        yd().C();
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public void We(String ringtoneType) {
        j.h(ringtoneType, "ringtoneType");
        yd().M(ringtoneType);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        LiveData<AlarmConfigure> liveDataV = yd().v();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final l<AlarmConfigure, pf0.j> lVar = new l<AlarmConfigure, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.hub.TaskHubControlFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AlarmConfigure alarmConfigure) {
                invoke2(alarmConfigure);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AlarmConfigure alarmConfigure) {
                if (alarmConfigure != null) {
                    this.this$0.Ld(alarmConfigure);
                }
            }
        };
        liveDataV.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.hub.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TaskHubControlFragment.Gd(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public LiveData<AlarmConfigure> Zg() {
        return yd().v();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57558q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    public void gd(SmartThingAction thingAction) {
        j.h(thingAction, "thingAction");
        int checkedRadioButtonId = ((FragmentTaskHubControlBinding) getMBinding()).f35744e.getCheckedRadioButtonId();
        if (checkedRadioButtonId == R.id.rb_mute_ring) {
            thingAction.setStateDesired(null);
            thingAction.setService(new ThingServiceParams("ring", yd().t()));
        } else {
            if (checkedRadioButtonId != R.id.rb_ring) {
                return;
            }
            thingAction.setStateDesired(null);
            thingAction.setService(new ThingServiceParams("ring", yd().u()));
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_task_hub_control;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        FragmentTaskHubControlBinding fragmentTaskHubControlBinding = (FragmentTaskHubControlBinding) getMBinding();
        fragmentTaskHubControlBinding.d(this);
        fragmentTaskHubControlBinding.f35744e.setOnCheckedChangeListener(this);
        Cd();
        RadioGroup radioGroup = ((FragmentTaskHubControlBinding) getMBinding()).f35744e;
        j.g(radioGroup, "mBinding.radioGroup");
        z.d(radioGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        Iterator<Fragment> it = getChildFragmentManager().getFragments().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Fragment next = it.next();
            if (next.isVisible() && (next instanceof o)) {
                ((o) next).onBackPressed();
                break;
            }
        }
        return Dd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        LinearLayout linearLayout = ((FragmentTaskHubControlBinding) getMBinding()).f35743d;
        j.g(linearLayout, "mBinding.llAlarmConfig");
        linearLayout.setVisibility(i11 == R.id.rb_ring ? 0 : 8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        switch (v11.getId()) {
            case R.id.config_alarm_duration /* 2131363213 */:
                Ed(R.string.smart_action_ring_sound_duration);
                if (!yd().getIsTapoRemodelKasaHub()) {
                    Ad(new HubAlarmDurationFragment());
                } else {
                    Ad(new KasaHubAlarmDurationFragment());
                }
                break;
            case R.id.config_alarm_sound /* 2131363214 */:
                Ed(R.string.camera_hub_siren_sound_settings);
                if (!yd().getIsTapoRemodelKasaHub()) {
                    Ad(new HubAlarmSoundSettingsFragment());
                } else {
                    Ad(new KasaHubAlarmSoundSettingsFragment());
                }
                break;
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public ze0.a q9() {
        return yd().K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    protected void qd(SmartThingAction smartThingAction) {
        if (smartThingAction == null || smartThingAction.getService() == null || !j.c("ring", smartThingAction.getService().getServiceId())) {
            return;
        }
        try {
            h inputParams = smartThingAction.getService().getInputParams();
            com.google.gson.j jVarF = inputParams != null ? inputParams.f() : null;
            if (jVarF == null) {
                return;
            }
            AlarmVolume alarmVolumeFromStringOrHigh = AlarmVolume.INSTANCE.fromStringOrHigh(jVarF.f().s("volume").j());
            if (alarmVolumeFromStringOrHigh == AlarmVolume.MUTE) {
                ((FragmentTaskHubControlBinding) getMBinding()).f35744e.check(R.id.rb_mute_ring);
                return;
            }
            ((FragmentTaskHubControlBinding) getMBinding()).f35744e.check(R.id.rb_ring);
            yd().N(alarmVolumeFromStringOrHigh.getValue());
            String alarmType = jVarF.f().s("type").j();
            TaskHubControlViewModel taskHubControlViewModelYd = yd();
            j.g(alarmType, "alarmType");
            taskHubControlViewModelYd.M(alarmType);
            yd().L(jVarF.f().s(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION).c());
        } catch (Exception unused) {
            qb0.a.f("Smart", "Hub SmartAction Service JsonObject error");
        }
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public LiveData<List<String>> w8() {
        return yd().E();
    }

    @Override // com.tplink.iot.devices.iothub.view.alarm.f
    public AlarmConfigure xf() {
        return yd().getCachedAlarmConfigure();
    }
}
