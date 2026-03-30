package com.tplink.iot.view.smart.actionsetup.taskdevice.camera;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.databinding.FragmentCameraPrivacyModeControlBinding;
import com.tplink.iot.view.smart.model.CameraActionType;
import com.tplink.iot.view.smart.utils.e;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraPrivacyModeControlFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R\u0014\u0010\u0018\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/CameraPrivacyModeControlFragment;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/camera/CameraControlBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraPrivacyModeControlBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "yd", "", "Ad", "Cd", "", "checkedId", "condition", "ud", "getLayoutId", "initView", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "thingAction", "qd", "gd", "r", "I", "mEnablePrivacyModeId", "s", "mDisablePrivacyModeId", "mReversePrivacyModeId", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraPrivacyModeControlFragment extends CameraControlBaseFragment<FragmentCameraPrivacyModeControlBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f57469w = new LinkedHashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int mEnablePrivacyModeId = R.id.rb_enable_privacy;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final int mDisablePrivacyModeId = R.id.rb_disable_privacy;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final int mReversePrivacyModeId = R.id.rb_reverse_privacy;

    /* JADX INFO: compiled from: CameraPrivacyModeControlFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57470a;

        static {
            int[] iArr = new int[CameraActionType.values().length];
            try {
                iArr[CameraActionType.ENABLE_PRIVACY_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraActionType.DISABLE_PRIVACY_MODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraActionType.REVERSE_PRIVACY_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f57470a = iArr;
        }
    }

    private final boolean Ad() {
        return td().getIsSupportPrivacyMask();
    }

    private final boolean Cd() {
        return td().getIsSupportReversePrivacyMode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ud(int i11, boolean z11) {
        if (z11) {
            ((FragmentCameraPrivacyModeControlBinding) getMBinding()).f31828b.check(i11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void yd() {
        FragmentCameraPrivacyModeControlBinding fragmentCameraPrivacyModeControlBinding = (FragmentCameraPrivacyModeControlBinding) getMBinding();
        RadioButton rbEnablePrivacy = fragmentCameraPrivacyModeControlBinding.f31830d;
        j.g(rbEnablePrivacy, "rbEnablePrivacy");
        rbEnablePrivacy.setVisibility(Ad() ? 0 : 8);
        RadioButton rbDisablePrivacy = fragmentCameraPrivacyModeControlBinding.f31829c;
        j.g(rbDisablePrivacy, "rbDisablePrivacy");
        rbDisablePrivacy.setVisibility(Ad() ? 0 : 8);
        RadioButton rbReversePrivacy = fragmentCameraPrivacyModeControlBinding.f31831e;
        j.g(rbReversePrivacy, "rbReversePrivacy");
        rbReversePrivacy.setVisibility(Cd() ? 0 : 8);
        LinearLayout layoutReversePrivacyHint = fragmentCameraPrivacyModeControlBinding.f31827a;
        j.g(layoutReversePrivacyHint, "layoutReversePrivacyHint");
        layoutReversePrivacyHint.setVisibility(Cd() ? 0 : 8);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57469w.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    public void gd(SmartThingAction thingAction) {
        j.h(thingAction, "thingAction");
        int checkedRadioButtonId = ((FragmentCameraPrivacyModeControlBinding) getMBinding()).f31828b.getCheckedRadioButtonId();
        if (checkedRadioButtonId == this.mEnablePrivacyModeId) {
            e.q(thingAction, true);
        } else if (checkedRadioButtonId == this.mDisablePrivacyModeId) {
            e.q(thingAction, false);
        } else if (checkedRadioButtonId == this.mReversePrivacyModeId) {
            e.s(thingAction);
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_privacy_mode_control;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        ((FragmentCameraPrivacyModeControlBinding) getMBinding()).d(this);
        yd();
        RadioGroup radioGroup = ((FragmentCameraPrivacyModeControlBinding) getMBinding()).f31828b;
        j.g(radioGroup, "mBinding.radioGroup");
        z.d(radioGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_reverse_privacy_hint) {
            ((FragmentCameraPrivacyModeControlBinding) getMBinding()).f31828b.check(this.mReversePrivacyModeId);
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.camera.CameraControlBaseFragment, com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    protected void qd(SmartThingAction smartThingAction) {
        if (smartThingAction == null) {
            return;
        }
        int i11 = a.f57470a[e.D(smartThingAction).ordinal()];
        if (i11 == 1) {
            ud(this.mEnablePrivacyModeId, Ad());
            return;
        }
        if (i11 == 2) {
            ud(this.mDisablePrivacyModeId, Ad());
        } else if (i11 != 3) {
            ((FragmentCameraPrivacyModeControlBinding) getMBinding()).f31828b.check(-1);
        } else {
            ud(this.mReversePrivacyModeId, Cd());
        }
    }
}
