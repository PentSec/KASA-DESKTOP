package com.tplink.iot.view.smart.actionsetup.taskdevice.camera;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.databinding.FragmentCameraTargetTrackControlBinding;
import com.tplink.iot.view.smart.model.CameraActionType;
import com.tplink.iot.view.smart.utils.e;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraTargetTrackControlFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R\u0014\u0010\u0018\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/CameraTargetTrackControlFragment;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/CameraControlBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraTargetTrackControlBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "yd", "", "Cd", "Ad", "", "checkedId", "condition", "ud", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "thingAction", "qd", "gd", "r", "I", "mEnableTargetTrackId", "s", "mDisableTargetTrackId", "mReverseTargetTrackId", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraTargetTrackControlFragment extends CameraControlBaseFragment<FragmentCameraTargetTrackControlBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f57477w = new LinkedHashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int mEnableTargetTrackId = R.id.rb_enable_target_track;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final int mDisableTargetTrackId = R.id.rb_disable_target_track;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final int mReverseTargetTrackId = R.id.rb_reverse_target_track;

    /* JADX INFO: compiled from: CameraTargetTrackControlFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57478a;

        static {
            int[] iArr = new int[CameraActionType.values().length];
            try {
                iArr[CameraActionType.ENABLE_TARGET_TRACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraActionType.DISABLE_TARGET_TRACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraActionType.REVERSE_TARGET_TRACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f57478a = iArr;
        }
    }

    private final boolean Ad() {
        return td().getIsSupportReverseTargetTrack();
    }

    private final boolean Cd() {
        return td().getIsSupportTargetTrack();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ud(int i11, boolean z11) {
        if (z11) {
            ((FragmentCameraTargetTrackControlBinding) getMBinding()).f31860b.check(i11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void yd() {
        FragmentCameraTargetTrackControlBinding fragmentCameraTargetTrackControlBinding = (FragmentCameraTargetTrackControlBinding) getMBinding();
        RadioButton rbEnableTargetTrack = fragmentCameraTargetTrackControlBinding.f31862d;
        j.g(rbEnableTargetTrack, "rbEnableTargetTrack");
        rbEnableTargetTrack.setVisibility(Cd() ? 0 : 8);
        RadioButton rbDisableTargetTrack = fragmentCameraTargetTrackControlBinding.f31861c;
        j.g(rbDisableTargetTrack, "rbDisableTargetTrack");
        rbDisableTargetTrack.setVisibility(Cd() ? 0 : 8);
        RadioButton rbReverseTargetTrack = fragmentCameraTargetTrackControlBinding.f31863e;
        j.g(rbReverseTargetTrack, "rbReverseTargetTrack");
        rbReverseTargetTrack.setVisibility(Ad() ? 0 : 8);
        LinearLayout layoutReverseTargetTrackHint = fragmentCameraTargetTrackControlBinding.f31859a;
        j.g(layoutReverseTargetTrackHint, "layoutReverseTargetTrackHint");
        layoutReverseTargetTrackHint.setVisibility(Ad() ? 0 : 8);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57477w.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    public void gd(SmartThingAction thingAction) {
        j.h(thingAction, "thingAction");
        int checkedRadioButtonId = ((FragmentCameraTargetTrackControlBinding) getMBinding()).f31860b.getCheckedRadioButtonId();
        if (checkedRadioButtonId == this.mEnableTargetTrackId) {
            e.v(thingAction, true);
        } else if (checkedRadioButtonId == this.mDisableTargetTrackId) {
            e.v(thingAction, false);
        } else if (checkedRadioButtonId == this.mReverseTargetTrackId) {
            e.t(thingAction);
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_target_track_control;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        ((FragmentCameraTargetTrackControlBinding) getMBinding()).d(this);
        yd();
        RadioGroup radioGroup = ((FragmentCameraTargetTrackControlBinding) getMBinding()).f31860b;
        j.g(radioGroup, "mBinding.radioGroup");
        z.d(radioGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_reverse_target_track_hint) {
            ((FragmentCameraTargetTrackControlBinding) getMBinding()).f31860b.check(this.mReverseTargetTrackId);
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    protected void qd(SmartThingAction smartThingAction) {
        int i11 = a.f57478a[e.D(smartThingAction).ordinal()];
        if (i11 == 1) {
            ud(this.mEnableTargetTrackId, Cd());
        } else if (i11 == 2) {
            ud(this.mDisableTargetTrackId, Cd());
        } else {
            if (i11 != 3) {
                return;
            }
            ud(this.mReverseTargetTrackId, Ad());
        }
    }
}
