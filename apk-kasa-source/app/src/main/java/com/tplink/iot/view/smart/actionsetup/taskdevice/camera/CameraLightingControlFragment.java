package com.tplink.iot.view.smart.actionsetup.taskdevice.camera;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.fragment.app.FragmentManager;
import ay.i;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.databinding.FragmentCameraLightingControlBinding;
import com.tplink.iot.view.smart.actionsetup.taskdevice.common.TurnOnCustomDurationFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.common.TurnOnCustomLightingFragment;
import com.tplink.iot.view.smart.model.CameraActionType;
import com.tplink.iot.view.smart.model.TurnOnSetLightingType;
import com.tplink.iot.view.smart.model.TurnOnSettingType;
import com.tplink.iot.view.smart.utils.e;
import com.tplink.iot.viewmodel.smart.taskdevice.camera.CameraControlViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraLightingControlFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b>\u0010?J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0002J\b\u0010\u000f\u001a\u00020\u0006H\u0002J\b\u0010\u0010\u001a\u00020\u0006H\u0002J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0002J\b\u0010\u0015\u001a\u00020\u0011H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0012\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014J\u0010\u0010 \u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\u0011H\u0016J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110#H\u0016J\b\u0010%\u001a\u00020\u0011H\u0016J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00110#H\u0016J\b\u0010'\u001a\u00020\u0011H\u0016J\u0010\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0011H\u0016J\b\u0010+\u001a\u00020*H\u0016J\b\u0010-\u001a\u00020,H\u0016J\b\u0010.\u001a\u00020\u0006H\u0016J\u0010\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020,H\u0016R\u0014\u00103\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00105\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b4\u00102R\u0014\u00106\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u00102R\u0014\u00108\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b7\u00102R\u0014\u0010:\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u00102R\u0018\u0010=\u001a\u00020\u0011*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/CameraLightingControlFragment;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/CameraControlBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraLightingControlBinding;", "Landroid/view/View$OnClickListener;", "Landroid/widget/RadioGroup$OnCheckedChangeListener;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/common/a;", "Lpf0/j;", "Ad", "", "Ed", "Gd", "Dd", "Cd", "shown", "Wd", "Sd", "Od", "", "checkedId", "condition", "ud", "getLayoutId", "initView", "Landroid/widget/RadioGroup;", MigrationParams.Trait.GROUP, "onCheckedChanged", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "thingAction", "qd", "gd", "rc", "j6", "", "j9", "j7", "r9", "p2", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "u9", "Lcom/tplink/iot/view/smart/model/TurnOnSettingType;", "C1", "Lay/i;", "Z7", "o8", "lightingData", "dc", "r", "I", "mTurnOnId", "s", "mTurnOffId", "mTurnReverseId", "w", "mIncreaseBrightnessId", "x", "mDecreaseBrightnessId", "yd", "(I)I", "min", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraLightingControlFragment extends CameraControlBaseFragment<FragmentCameraLightingControlBinding> implements View.OnClickListener, RadioGroup.OnCheckedChangeListener, com.tplink.iot.view.smart.actionsetup.taskdevice.common.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f57455y = new LinkedHashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int mTurnOnId = R.id.rb_turn_on;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final int mTurnOffId = R.id.rb_turn_off;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final int mTurnReverseId = R.id.rb_turn_reverse;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final int mIncreaseBrightnessId = R.id.rb_increase_brightness;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final int mDecreaseBrightnessId = R.id.rb_decrease_brightness;

    /* JADX INFO: compiled from: CameraLightingControlFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f57457b;

        static {
            int[] iArr = new int[CameraActionType.values().length];
            try {
                iArr[CameraActionType.TURN_ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraActionType.TURN_ON_DURATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraActionType.TURN_ON_TO_BRIGHTNESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CameraActionType.TURN_ON_TO_BRIGHTNESS_DURATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CameraActionType.TURN_OFF.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CameraActionType.REVERSE_ON_OFF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CameraActionType.INCREASE_BRIGHTNESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CameraActionType.DECREASE_BRIGHTNESS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f57456a = iArr;
            int[] iArr2 = new int[TurnOnSettingType.values().length];
            try {
                iArr2[TurnOnSettingType.LAST_STATES.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[TurnOnSettingType.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            f57457b = iArr2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ad() {
        FragmentCameraLightingControlBinding fragmentCameraLightingControlBinding = (FragmentCameraLightingControlBinding) getMBinding();
        RadioButton rbTurnOn = fragmentCameraLightingControlBinding.f31775k;
        j.g(rbTurnOn, "rbTurnOn");
        rbTurnOn.setVisibility(Ed() ? 0 : 8);
        RadioButton rbTurnOff = fragmentCameraLightingControlBinding.f31774i;
        j.g(rbTurnOff, "rbTurnOff");
        rbTurnOff.setVisibility(Ed() ? 0 : 8);
        RadioButton rbTurnReverse = fragmentCameraLightingControlBinding.f31776o;
        j.g(rbTurnReverse, "rbTurnReverse");
        rbTurnReverse.setVisibility(Gd() ? 0 : 8);
        LinearLayout layoutTurnReverseHint = fragmentCameraLightingControlBinding.f31769c;
        j.g(layoutTurnReverseHint, "layoutTurnReverseHint");
        layoutTurnReverseHint.setVisibility(Gd() ? 0 : 8);
        RadioButton rbIncreaseBrightness = fragmentCameraLightingControlBinding.f31773g;
        j.g(rbIncreaseBrightness, "rbIncreaseBrightness");
        rbIncreaseBrightness.setVisibility(Dd() ? 0 : 8);
        RadioButton rbDecreaseBrightness = fragmentCameraLightingControlBinding.f31772f;
        j.g(rbDecreaseBrightness, "rbDecreaseBrightness");
        rbDecreaseBrightness.setVisibility(Cd() ? 0 : 8);
        ItemSettingLayout itemOnDuration = fragmentCameraLightingControlBinding.f31768b;
        j.g(itemOnDuration, "itemOnDuration");
        itemOnDuration.setVisibility(Ed() ? 0 : 8);
        ItemSettingLayout itemBrightness = fragmentCameraLightingControlBinding.f31767a;
        j.g(itemBrightness, "itemBrightness");
        itemBrightness.setVisibility(td().getIsSupportBrightness() ? 0 : 8);
    }

    private final boolean Cd() {
        return td().getIsSupportDecreaseBrightness();
    }

    private final boolean Dd() {
        return td().getIsSupportIncreaseBrightness();
    }

    private final boolean Ed() {
        return td().getIsSupportPropertyOn();
    }

    private final boolean Gd() {
        return td().getIsSupportReverseFloodLight();
    }

    private static final void Ld(CameraLightingControlFragment cameraLightingControlFragment) {
        cameraLightingControlFragment.ud(cameraLightingControlFragment.mTurnOnId, cameraLightingControlFragment.Ed());
    }

    private final void Od() {
        TurnOnCustomDurationFragment turnOnCustomDurationFragmentA = TurnOnCustomDurationFragment.INSTANCE.a(getMDeviceIdMD5());
        FragmentManager childFragmentManager = getChildFragmentManager();
        j.g(childFragmentManager, "childFragmentManager");
        turnOnCustomDurationFragmentA.showSingle(childFragmentManager);
    }

    private final void Sd() {
        TurnOnCustomLightingFragment turnOnCustomLightingFragmentA = TurnOnCustomLightingFragment.INSTANCE.a(getMDeviceIdMD5());
        FragmentManager childFragmentManager = getChildFragmentManager();
        j.g(childFragmentManager, "childFragmentManager");
        turnOnCustomLightingFragmentA.showSingle(childFragmentManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Wd(boolean z11) {
        LinearLayout linearLayout = ((FragmentCameraLightingControlBinding) getMBinding()).f31770d;
        j.g(linearLayout, "mBinding.llTurnOnSetting");
        linearLayout.setVisibility(z11 ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ud(int i11, boolean z11) {
        if (z11) {
            ((FragmentCameraLightingControlBinding) getMBinding()).f31771e.check(i11);
        }
    }

    private final int yd(int i11) {
        return i11 * 60;
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.common.a
    public TurnOnSettingType C1() {
        return td().getTurnOnSettingType();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.common.a
    public i Z7() {
        LightStateBean lightStateBean = new LightStateBean();
        lightStateBean.setBrightness(td().getTurnOnBrightness());
        return new i(TurnOnSetLightingType.BRIGHTNESS, lightStateBean);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57455y.clear();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.common.a
    public void dc(i lightingData) {
        j.h(lightingData, "lightingData");
        td().d0(TurnOnSettingType.CUSTOM);
        if (lightingData.getType() == TurnOnSetLightingType.BRIGHTNESS) {
            td().b0(lightingData.getLightStateBean().getBrightness());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    public void gd(SmartThingAction thingAction) {
        j.h(thingAction, "thingAction");
        int checkedRadioButtonId = ((FragmentCameraLightingControlBinding) getMBinding()).f31771e.getCheckedRadioButtonId();
        if (checkedRadioButtonId == this.mTurnOnId) {
            int i11 = a.f57457b[td().getTurnOnSettingType().ordinal()];
            if (i11 == 1) {
                e.x(thingAction);
                e.a(thingAction, td().getTurnOnDuration());
                return;
            } else {
                if (i11 != 2) {
                    return;
                }
                e.y(thingAction, td().getTurnOnBrightness());
                e.a(thingAction, td().getTurnOnDuration());
                return;
            }
        }
        if (checkedRadioButtonId == this.mTurnOffId) {
            e.w(thingAction);
            return;
        }
        if (checkedRadioButtonId == this.mTurnReverseId) {
            e.l(thingAction);
        } else if (checkedRadioButtonId == this.mIncreaseBrightnessId) {
            e.n(thingAction);
        } else if (checkedRadioButtonId == this.mDecreaseBrightnessId) {
            e.m(thingAction);
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_lighting_control;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        FragmentCameraLightingControlBinding fragmentCameraLightingControlBinding = (FragmentCameraLightingControlBinding) getMBinding();
        fragmentCameraLightingControlBinding.d(this);
        fragmentCameraLightingControlBinding.e(td());
        fragmentCameraLightingControlBinding.f31771e.setOnCheckedChangeListener(this);
        Ad();
        RadioGroup radioGroup = ((FragmentCameraLightingControlBinding) getMBinding()).f31771e;
        j.g(radioGroup, "mBinding.radioGroup");
        z.d(radioGroup);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.common.a
    public int j6() {
        return 30;
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.common.a
    public int j7() {
        return td().getTurnOnDuration();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.common.a
    public List<Integer> j9() {
        return r.l(15, 30, Integer.valueOf(yd(1)), Integer.valueOf(yd(3)), Integer.valueOf(yd(5)), Integer.valueOf(yd(10)), Integer.valueOf(yd(15)), Integer.valueOf(yd(30)), Integer.valueOf(yd(60)));
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.common.a
    public void o8() {
        td().d0(TurnOnSettingType.LAST_STATES);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        Wd(i11 == this.mTurnOnId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_brightness) {
            Sd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.item_on_duration) {
            Od();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.layout_turn_reverse_hint) {
            ((FragmentCameraLightingControlBinding) getMBinding()).f31771e.check(this.mTurnReverseId);
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.common.a
    public int p2() {
        return 5;
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    protected void qd(SmartThingAction smartThingAction) {
        switch (a.f57456a[e.D(smartThingAction).ordinal()]) {
            case 1:
                Ld(this);
                td().d0(TurnOnSettingType.LAST_STATES);
                break;
            case 2:
                Ld(this);
                CameraControlViewModel cameraControlViewModelTd = td();
                cameraControlViewModelTd.d0(TurnOnSettingType.LAST_STATES);
                Integer numD = e.d(smartThingAction);
                cameraControlViewModelTd.c0(numD != null ? numD.intValue() : 15);
                break;
            case 3:
                Ld(this);
                CameraControlViewModel cameraControlViewModelTd2 = td();
                cameraControlViewModelTd2.d0(TurnOnSettingType.CUSTOM);
                Integer numG = e.g(smartThingAction);
                cameraControlViewModelTd2.b0(numG != null ? numG.intValue() : 100);
                break;
            case 4:
                Ld(this);
                CameraControlViewModel cameraControlViewModelTd3 = td();
                cameraControlViewModelTd3.d0(TurnOnSettingType.CUSTOM);
                Integer numG2 = e.g(smartThingAction);
                cameraControlViewModelTd3.b0(numG2 != null ? numG2.intValue() : 100);
                Integer numD2 = e.d(smartThingAction);
                cameraControlViewModelTd3.c0(numD2 != null ? numD2.intValue() : 15);
                break;
            case 5:
                ud(this.mTurnOffId, Ed());
                break;
            case 6:
                ud(this.mTurnReverseId, Gd());
                break;
            case 7:
                ud(this.mIncreaseBrightnessId, Dd());
                break;
            case 8:
                ud(this.mDecreaseBrightnessId, Cd());
                break;
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.common.a
    public List<Integer> r9() {
        return r.l(5, 25, 50, 75, 100);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.common.a
    public boolean rc() {
        return true;
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.common.a
    public void u9(int i11) {
        td().c0(i11);
    }
}
