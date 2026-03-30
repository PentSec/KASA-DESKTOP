package com.tplink.iot.view.smart.actionsetup.taskdevice.camera;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.databinding.FragmentCameraControlTypeBinding;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlContainerFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.camera.patrol.PatrolModeUserGuideFragment;
import com.tplink.iot.view.smart.model.CameraActionClassifyType;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.viewmodel.smart.taskdevice.camera.CameraControlViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import df0.g;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import pf0.f;
import pf0.j;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: CameraControlTypeFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b*\u0010+J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006H\u0016J\u0012\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0016R\u001b\u0010%\u001a\u00020 8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010)\u001a\u0004\u0018\u00010&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/CameraControlTypeFragment;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraControlTypeBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "Sd", "", "fe", "je", "Wd", "le", "de", "ce", "Lcom/tplink/libbaseui/base/widget/ItemSettingLayout;", "itemView", IoTSubDevice.STATUS_ONLINE, "me", "Cd", "available", "ne", "", "getLayoutId", "initView", "hidden", "onHiddenChanged", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "thingAction", "qd", "gd", "Lcom/tplink/iot/viewmodel/smart/taskdevice/camera/CameraControlViewModel;", "p", "Lpf0/f;", "Od", "()Lcom/tplink/iot/viewmodel/smart/taskdevice/camera/CameraControlViewModel;", "mBaseViewModel", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "Ld", "()Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "mActionSetupViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraControlTypeFragment extends DeviceControlBaseFragment<FragmentCameraControlTypeBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f57449q = new LinkedHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final f mBaseViewModel = kotlin.b.b(new yf0.a<CameraControlViewModel>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlTypeFragment$mBaseViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CameraControlViewModel invoke() {
            CameraControlTypeFragment cameraControlTypeFragment = this.this$0;
            return (CameraControlViewModel) ((AndroidViewModel) new ViewModelProvider(cameraControlTypeFragment, new CameraViewModelFactory(cameraControlTypeFragment, cameraControlTypeFragment.getMDeviceIdMD5())).get(CameraControlViewModel.class));
        }
    });

    private final void Cd() {
        ActionSetupViewModel actionSetupViewModelLd;
        if (de() && (actionSetupViewModelLd = Ld()) != null) {
            q<Boolean> qVarO0 = actionSetupViewModelLd.E(Od().getBaseALIoTDevice()).o0(bf0.a.a());
            final l<io.reactivex.disposables.b, j> lVar = new l<io.reactivex.disposables.b, j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlTypeFragment$checkPatrolModeAvailableIfNeeded$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(io.reactivex.disposables.b bVar) {
                    invoke2(bVar);
                    return j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(io.reactivex.disposables.b bVar) {
                    FragmentActivity activity = this.this$0.getActivity();
                    if (activity != null) {
                        com.tplink.iot.Utils.extension.l.x(activity, null, 1, null);
                    }
                }
            };
            q<Boolean> qVarH = qVarO0.H(new g() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.a
                @Override // df0.g
                public final void accept(Object obj) {
                    CameraControlTypeFragment.Dd(lVar, obj);
                }
            });
            final l<Boolean, j> lVar2 = new l<Boolean, j>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlTypeFragment$checkPatrolModeAvailableIfNeeded$2
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(Boolean bool) {
                    invoke2(bool);
                    return j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Boolean it) {
                    CameraControlTypeFragment cameraControlTypeFragment = this.this$0;
                    kotlin.jvm.internal.j.g(it, "it");
                    cameraControlTypeFragment.ne(it.booleanValue());
                }
            };
            qVarH.G(new g() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.b
                @Override // df0.g
                public final void accept(Object obj) {
                    CameraControlTypeFragment.Ed(lVar2, obj);
                }
            }).A(new df0.a() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.camera.c
                @Override // df0.a
                public final void run() {
                    CameraControlTypeFragment.Gd();
                }
            }).L0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd() {
        com.tplink.iot.Utils.extension.l.j();
    }

    private final ActionSetupViewModel Ld() {
        DeviceControlContainerFragment deviceControlContainerFragmentPd = pd();
        if (deviceControlContainerFragmentPd != null) {
            return deviceControlContainerFragmentPd.rd();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Sd() {
        FragmentCameraControlTypeBinding fragmentCameraControlTypeBinding = (FragmentCameraControlTypeBinding) getMBinding();
        ItemSettingLayout itemPrivacyMode = fragmentCameraControlTypeBinding.f31662e;
        kotlin.jvm.internal.j.g(itemPrivacyMode, "itemPrivacyMode");
        itemPrivacyMode.setVisibility(fe() ? 0 : 8);
        ItemSettingLayout itemSoundAlarm = fragmentCameraControlTypeBinding.f31663f;
        kotlin.jvm.internal.j.g(itemSoundAlarm, "itemSoundAlarm");
        itemSoundAlarm.setVisibility(je() ? 0 : 8);
        ItemSettingLayout itemLightingControl = fragmentCameraControlTypeBinding.f31659b;
        kotlin.jvm.internal.j.g(itemLightingControl, "itemLightingControl");
        itemLightingControl.setVisibility(Wd() ? 0 : 8);
        ItemSettingLayout itemTargetTrack = fragmentCameraControlTypeBinding.f31664g;
        kotlin.jvm.internal.j.g(itemTargetTrack, "itemTargetTrack");
        itemTargetTrack.setVisibility(le() ? 0 : 8);
        ConstraintLayout itemPatrolMode = fragmentCameraControlTypeBinding.f31661d;
        kotlin.jvm.internal.j.g(itemPatrolMode, "itemPatrolMode");
        itemPatrolMode.setVisibility(de() ? 0 : 8);
        ItemSettingLayout itemPanTilt = fragmentCameraControlTypeBinding.f31660c;
        kotlin.jvm.internal.j.g(itemPanTilt, "itemPanTilt");
        itemPanTilt.setVisibility(ce() ? 0 : 8);
        boolean zR = Od().r();
        ne(true);
        ItemSettingLayout itemPanTilt2 = fragmentCameraControlTypeBinding.f31660c;
        kotlin.jvm.internal.j.g(itemPanTilt2, "itemPanTilt");
        me(itemPanTilt2, zR);
    }

    private final boolean Wd() {
        return Od().getIsSupportPropertyOn() || Od().getIsSupportReverseFloodLight() || Od().getIsSupportIncreaseBrightness() || Od().getIsSupportDecreaseBrightness();
    }

    private final boolean ce() {
        return Od().getIsSupportMotorMove();
    }

    private final boolean de() {
        return Od().getIsSupportPatrolMode() || Od().getIsSupportReversePatrolMode();
    }

    private final boolean fe() {
        return Od().getIsSupportPrivacyMask() || Od().getIsSupportReversePrivacyMode();
    }

    private final boolean je() {
        return Od().getIsSupportSoundAlarm();
    }

    private final boolean le() {
        return Od().getIsSupportTargetTrack() || Od().getIsSupportReverseTargetTrack();
    }

    private final void me(ItemSettingLayout itemSettingLayout, boolean z11) {
        if (z11) {
            itemSettingLayout.setEnabled(true);
            itemSettingLayout.setAlpha(1.0f);
            itemSettingLayout.setItemInfo(null);
        } else {
            itemSettingLayout.setEnabled(false);
            itemSettingLayout.setAlpha(0.5f);
            itemSettingLayout.setItemInfo(getString(R.string.smart_action_device_offline_and_unable_to_set));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ne(boolean z11) {
        if (!Od().r()) {
            FragmentCameraControlTypeBinding fragmentCameraControlTypeBinding = (FragmentCameraControlTypeBinding) getMBinding();
            fragmentCameraControlTypeBinding.f31667o.setEnabled(false);
            fragmentCameraControlTypeBinding.f31667o.setAlpha(0.5f);
            fragmentCameraControlTypeBinding.f31668p.setText(R.string.smart_action_device_offline_and_unable_to_set);
            TextView tvPatrolModeHint = fragmentCameraControlTypeBinding.f31668p;
            kotlin.jvm.internal.j.g(tvPatrolModeHint, "tvPatrolModeHint");
            tvPatrolModeHint.setVisibility(0);
            ImageView ivPatrolModeIcon = fragmentCameraControlTypeBinding.f31666k;
            kotlin.jvm.internal.j.g(ivPatrolModeIcon, "ivPatrolModeIcon");
            ivPatrolModeIcon.setVisibility(8);
            return;
        }
        if (z11) {
            FragmentCameraControlTypeBinding fragmentCameraControlTypeBinding2 = (FragmentCameraControlTypeBinding) getMBinding();
            fragmentCameraControlTypeBinding2.f31667o.setEnabled(true);
            fragmentCameraControlTypeBinding2.f31667o.setAlpha(1.0f);
            TextView tvPatrolModeHint2 = fragmentCameraControlTypeBinding2.f31668p;
            kotlin.jvm.internal.j.g(tvPatrolModeHint2, "tvPatrolModeHint");
            tvPatrolModeHint2.setVisibility(8);
            ImageView ivPatrolModeIcon2 = fragmentCameraControlTypeBinding2.f31666k;
            kotlin.jvm.internal.j.g(ivPatrolModeIcon2, "ivPatrolModeIcon");
            ivPatrolModeIcon2.setVisibility(8);
            return;
        }
        FragmentCameraControlTypeBinding fragmentCameraControlTypeBinding3 = (FragmentCameraControlTypeBinding) getMBinding();
        fragmentCameraControlTypeBinding3.f31667o.setEnabled(false);
        fragmentCameraControlTypeBinding3.f31667o.setAlpha(0.5f);
        fragmentCameraControlTypeBinding3.f31668p.setText(R.string.smart_action_patrol_mode_not_set);
        TextView tvPatrolModeHint3 = fragmentCameraControlTypeBinding3.f31668p;
        kotlin.jvm.internal.j.g(tvPatrolModeHint3, "tvPatrolModeHint");
        tvPatrolModeHint3.setVisibility(0);
        ImageView ivPatrolModeIcon3 = fragmentCameraControlTypeBinding3.f31666k;
        kotlin.jvm.internal.j.g(ivPatrolModeIcon3, "ivPatrolModeIcon");
        ivPatrolModeIcon3.setVisibility(0);
    }

    protected CameraControlViewModel Od() {
        return (CameraControlViewModel) this.mBaseViewModel.getValue();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57449q.clear();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    public void gd(SmartThingAction thingAction) {
        kotlin.jvm.internal.j.h(thingAction, "thingAction");
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_control_type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        ((FragmentCameraControlTypeBinding) getMBinding()).d(this);
        DeviceControlContainerFragment deviceControlContainerFragmentPd = pd();
        if (deviceControlContainerFragmentPd != null) {
            deviceControlContainerFragmentPd.Wd(false);
        }
        Sd();
        Cd();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_privacy_mode) {
            DeviceControlContainerFragment deviceControlContainerFragmentPd = pd();
            if (deviceControlContainerFragmentPd != null) {
                deviceControlContainerFragmentPd.qd(CameraActionClassifyType.PRIVACY_MODE);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_sound_alarm) {
            DeviceControlContainerFragment deviceControlContainerFragmentPd2 = pd();
            if (deviceControlContainerFragmentPd2 != null) {
                deviceControlContainerFragmentPd2.qd(CameraActionClassifyType.SOUND_ALARM);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_lighting_control) {
            DeviceControlContainerFragment deviceControlContainerFragmentPd3 = pd();
            if (deviceControlContainerFragmentPd3 != null) {
                deviceControlContainerFragmentPd3.qd(CameraActionClassifyType.LIGHTING_CONTROL);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_target_track) {
            DeviceControlContainerFragment deviceControlContainerFragmentPd4 = pd();
            if (deviceControlContainerFragmentPd4 != null) {
                deviceControlContainerFragmentPd4.qd(CameraActionClassifyType.TARGET_TRACK);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_patrol_mode) {
            DeviceControlContainerFragment deviceControlContainerFragmentPd5 = pd();
            if (deviceControlContainerFragmentPd5 != null) {
                deviceControlContainerFragmentPd5.qd(CameraActionClassifyType.PATROL_MODE);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_pan_tilt) {
            DeviceControlContainerFragment deviceControlContainerFragmentPd6 = pd();
            if (deviceControlContainerFragmentPd6 != null) {
                deviceControlContainerFragmentPd6.qd(CameraActionClassifyType.PAN_TILT);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_patrol_mode_icon) {
            PatrolModeUserGuideFragment patrolModeUserGuideFragment = new PatrolModeUserGuideFragment();
            FragmentManager childFragmentManager = getChildFragmentManager();
            kotlin.jvm.internal.j.g(childFragmentManager, "childFragmentManager");
            patrolModeUserGuideFragment.showSingle(childFragmentManager);
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        DeviceControlContainerFragment deviceControlContainerFragmentPd = pd();
        if (deviceControlContainerFragmentPd != null) {
            deviceControlContainerFragmentPd.Wd(false);
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    protected void qd(SmartThingAction smartThingAction) {
    }
}
