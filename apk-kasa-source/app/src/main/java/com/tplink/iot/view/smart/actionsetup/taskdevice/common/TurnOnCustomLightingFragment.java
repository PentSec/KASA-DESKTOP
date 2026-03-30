package com.tplink.iot.view.smart.actionsetup.taskdevice.common;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import ay.i;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.databinding.FragmentTurnOnCustomLightingBinding;
import com.tplink.iot.devicecommon.view.bottomsheet.IoTMVVMBaseBottomSheetFragment;
import com.tplink.iot.view.smart.model.TurnOnSetLightingType;
import com.tplink.iot.view.smart.model.TurnOnSettingType;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.viewmodel.smart.taskdevice.common.TurnOnCustomLightingViewModel;
import com.tplink.iot.widget.BulbBrightnessViewV2;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import pf0.f;

/* JADX INFO: compiled from: TurnOnCustomLightingFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u00010B\u0007¢\u0006\u0004\b-\u0010.J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0016J\u0012\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016R\u0014\u0010 \u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u00061"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/common/TurnOnCustomLightingFragment;", "Lcom/tplink/iot/devicecommon/view/bottomsheet/IoTMVVMBaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentTurnOnCustomLightingBinding;", "Landroid/view/View$OnClickListener;", "Landroid/widget/RadioGroup$OnCheckedChangeListener;", "Lpf0/j;", "pd", "sd", "", "shown", "rd", "qd", "Landroid/content/Context;", "context", "onAttach", "", "getLayoutId", "initView", "Landroid/widget/RadioGroup;", MigrationParams.Trait.GROUP, "checkedId", "onCheckedChanged", "Landroid/view/View;", "v", "onClick", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "p", "I", "mLastStatesId", "q", "mLightSettingId", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/common/a;", "r", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/common/a;", "mHost", "Lcom/tplink/iot/viewmodel/smart/taskdevice/common/TurnOnCustomLightingViewModel;", "s", "Lpf0/f;", "kd", "()Lcom/tplink/iot/viewmodel/smart/taskdevice/common/TurnOnCustomLightingViewModel;", "mViewModel", "<init>", "()V", "w", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TurnOnCustomLightingFragment extends IoTMVVMBaseBottomSheetFragment<FragmentTurnOnCustomLightingBinding> implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private a mHost;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f57540v = new LinkedHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int mLastStatesId = R.id.rb_last_states;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int mLightSettingId = R.id.rb_light_setting;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final f mViewModel = kotlin.b.b(new yf0.a<TurnOnCustomLightingViewModel>() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.common.TurnOnCustomLightingFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TurnOnCustomLightingViewModel invoke() {
            TurnOnCustomLightingFragment turnOnCustomLightingFragment = this.this$0;
            return (TurnOnCustomLightingViewModel) ((AndroidViewModel) new ViewModelProvider(turnOnCustomLightingFragment, new TPBaseDeviceViewModelFactory(turnOnCustomLightingFragment, turnOnCustomLightingFragment.getMDeviceIdMD5())).get(TurnOnCustomLightingViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.taskdevice.common.TurnOnCustomLightingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TurnOnCustomLightingFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/common/TurnOnCustomLightingFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/common/TurnOnCustomLightingFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final TurnOnCustomLightingFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            return (TurnOnCustomLightingFragment) IoTMVVMBaseBottomSheetFragment.INSTANCE.a(new TurnOnCustomLightingFragment(), deviceIdMD5);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TurnOnCustomLightingFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f57542b;

        static {
            int[] iArr = new int[TurnOnSetLightingType.values().length];
            try {
                iArr[TurnOnSetLightingType.BRIGHTNESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TurnOnSetLightingType.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f57541a = iArr;
            int[] iArr2 = new int[TurnOnSettingType.values().length];
            try {
                iArr2[TurnOnSettingType.LAST_STATES.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TurnOnSettingType.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f57542b = iArr2;
        }
    }

    private final TurnOnCustomLightingViewModel kd() {
        return (TurnOnCustomLightingViewModel) this.mViewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void pd() {
        RadioButton radioButton = ((FragmentTurnOnCustomLightingBinding) getMBinding()).f35973e;
        j.g(radioButton, "mBinding.rbLightSetting");
        radioButton.setVisibility(kd().getIsSupportBrightness() ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void qd() {
        int checkedRadioButtonId = ((FragmentTurnOnCustomLightingBinding) getMBinding()).f35971c.getCheckedRadioButtonId();
        if (checkedRadioButtonId == this.mLastStatesId) {
            a aVar = this.mHost;
            if (aVar != null) {
                aVar.o8();
                return;
            }
            return;
        }
        if (checkedRadioButtonId == this.mLightSettingId && kd().getIsSupportBrightness()) {
            LightStateBean lightStateBean = new LightStateBean();
            lightStateBean.setBrightness(((FragmentTurnOnCustomLightingBinding) getMBinding()).f35974f.getBrightness());
            a aVar2 = this.mHost;
            if (aVar2 != null) {
                aVar2.dc(new i(TurnOnSetLightingType.BRIGHTNESS, lightStateBean));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void rd(boolean z11) {
        LinearLayout linearLayout = ((FragmentTurnOnCustomLightingBinding) getMBinding()).f35970b;
        j.g(linearLayout, "mBinding.layoutLightSetting");
        linearLayout.setVisibility(z11 ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void sd() {
        a aVar = this.mHost;
        if (aVar == null) {
            return;
        }
        int i11 = b.f57542b[aVar.C1().ordinal()];
        if (i11 == 1) {
            ((FragmentTurnOnCustomLightingBinding) getMBinding()).f35971c.check(this.mLastStatesId);
            return;
        }
        if (i11 != 2) {
            return;
        }
        ((FragmentTurnOnCustomLightingBinding) getMBinding()).f35971c.check(this.mLightSettingId);
        i iVarZ7 = aVar.Z7();
        if (b.f57541a[iVarZ7.getType().ordinal()] != 1) {
            return;
        }
        ((FragmentTurnOnCustomLightingBinding) getMBinding()).f35974f.f(iVarZ7.getLightStateBean().getBrightness());
    }

    @Override // com.tplink.iot.devicecommon.view.bottomsheet.IoTMVVMBaseBottomSheetFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f57540v.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_turn_on_custom_lighting;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).skipCollapsed(true).topRoundCorner(false).noDim(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        ((FragmentTurnOnCustomLightingBinding) getMBinding()).f35971c.setOnCheckedChangeListener(this);
        ((FragmentTurnOnCustomLightingBinding) getMBinding()).d(this);
        a aVar = this.mHost;
        List<Integer> listR9 = aVar != null ? aVar.r9() : null;
        if (listR9 == null) {
            listR9 = r.i();
        }
        a aVar2 = this.mHost;
        int iP2 = aVar2 != null ? aVar2.p2() : 1;
        BulbBrightnessViewV2 bulbBrightnessViewV2 = ((FragmentTurnOnCustomLightingBinding) getMBinding()).f35974f;
        bulbBrightnessViewV2.setMinBrightness(iP2);
        bulbBrightnessViewV2.setPresets(listR9);
        pd();
        RadioGroup radioGroup = ((FragmentTurnOnCustomLightingBinding) getMBinding()).f35971c;
        j.g(radioGroup, "mBinding.radioGroup");
        z.d(radioGroup);
        sd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        a aVar = null;
        a aVar2 = context instanceof a ? (a) context : null;
        if (aVar2 == null) {
            LifecycleOwner parentFragment = getParentFragment();
            if (parentFragment instanceof a) {
                aVar = (a) parentFragment;
            }
        } else {
            aVar = aVar2;
        }
        this.mHost = aVar;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        rd(i11 == this.mLightSettingId);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            dismissAllowingStateLoss();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.bottomsheet.IoTMVVMBaseBottomSheetFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        j.h(dialog, "dialog");
        super.onDismiss(dialog);
        qd();
    }
}
