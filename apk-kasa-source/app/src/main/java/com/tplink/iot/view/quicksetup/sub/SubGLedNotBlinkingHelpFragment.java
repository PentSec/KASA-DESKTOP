package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import com.tplink.iot.databinding.FragmentSubgLedNotBlinkingHelpBinding;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplinkra.db.android.model.Device;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import sx.a;

/* JADX INFO: compiled from: SubGLedNotBlinkingHelpFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/SubGLedNotBlinkingHelpFragment;", "Lcom/tplink/iot/widget/bottomsheet/dialog/BaseBottomSheetDialog;", "Lcom/tplink/iot/databinding/FragmentSubgLedNotBlinkingHelpBinding;", "Lpf0/j;", "Lc", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initView", "", "getLayoutId", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "a", "Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "mDeviceModel", "<init>", "()V", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubGLedNotBlinkingHelpFragment extends BaseBottomSheetDialog<FragmentSubgLedNotBlinkingHelpBinding> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f56529b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private SubDeviceModel mDeviceModel = SubDeviceModel.SENSOR_OTHER;

    /* JADX INFO: renamed from: com.tplink.iot.view.quicksetup.sub.SubGLedNotBlinkingHelpFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SubGLedNotBlinkingHelpFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/SubGLedNotBlinkingHelpFragment$a;", "", "Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", Device.DEVICE_MODEL, "Lcom/tplink/iot/view/quicksetup/sub/SubGLedNotBlinkingHelpFragment;", "a", "", "ARG_DEVICE_MODEL", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SubGLedNotBlinkingHelpFragment a(SubDeviceModel deviceModel) {
            kotlin.jvm.internal.j.h(deviceModel, "deviceModel");
            SubGLedNotBlinkingHelpFragment subGLedNotBlinkingHelpFragment = new SubGLedNotBlinkingHelpFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("SubDeviceModel", deviceModel);
            subGLedNotBlinkingHelpFragment.setArguments(bundle);
            return subGLedNotBlinkingHelpFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SubGLedNotBlinkingHelpFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56530a;

        static {
            int[] iArr = new int[SubDeviceModel.values().length];
            try {
                iArr[SubDeviceModel.SWITCH_S220.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubDeviceModel.SWITCH_S210.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SubDeviceModel.TRV_E100.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SubDeviceModel.TRV_KE100.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SubDeviceModel.TRV_KE110.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SubDeviceModel.SENSOR_T315.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SubDeviceModel.SENSOR_T300.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f56530a = iArr;
        }
    }

    private final void Lc() {
        switch (b.f56530a[this.mDeviceModel.ordinal()]) {
            case 1:
            case 2:
                getMBinding().f35418f.setContent(getString(R.string.switch_check_battery_end));
                getMBinding().f35419g.setContent(getString(R.string.switch_check_battery_charged));
                PointTextView customizeTipsByModel$lambda$1 = getMBinding().f35420i;
                kotlin.jvm.internal.j.g(customizeTipsByModel$lambda$1, "customizeTipsByModel$lambda$1");
                customizeTipsByModel$lambda$1.setVisibility(0);
                customizeTipsByModel$lambda$1.setContent(getString(R.string.switch_reset_and_set_up_again));
                break;
            case 3:
            case 4:
            case 5:
                getMBinding().f35418f.setContent(getString(R.string.switch_check_battery_end));
                getMBinding().f35419g.setContent(getString(R.string.switch_check_battery_charged));
                PointTextView customizeTipsByModel$lambda$2 = getMBinding().f35420i;
                kotlin.jvm.internal.j.g(customizeTipsByModel$lambda$2, "customizeTipsByModel$lambda$2");
                customizeTipsByModel$lambda$2.setVisibility(0);
                customizeTipsByModel$lambda$2.setContent(getString(R.string.switch_reset_and_set_up_again));
                break;
            case 6:
                getMBinding().f35422o.setText(R.string.connection_icon_not_blinking);
                getMBinding().f35418f.setContent(getString(R.string.switch_check_battery_end));
                getMBinding().f35419g.setContent(getString(R.string.switch_check_battery_charged));
                PointTextView customizeTipsByModel$lambda$3 = getMBinding().f35420i;
                kotlin.jvm.internal.j.g(customizeTipsByModel$lambda$3, "customizeTipsByModel$lambda$3");
                customizeTipsByModel$lambda$3.setVisibility(0);
                customizeTipsByModel$lambda$3.setContent(getString(R.string.switch_reset_and_set_up_again));
                getMBinding().f35417e.setText(getString(R.string.t315_reset, 5));
                break;
            case 7:
                getMBinding().f35422o.setText(R.string.led_is_off);
                getMBinding().f35419g.setContent(getString(R.string.switch_check_battery_end));
                PointTextView pointTextView = getMBinding().f35420i;
                kotlin.jvm.internal.j.g(pointTextView, "mBinding.tvTip3");
                pointTextView.setVisibility(0);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pc(SubGLedNotBlinkingHelpFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    public static final SubGLedNotBlinkingHelpFragment Rc(SubDeviceModel subDeviceModel) {
        return INSTANCE.a(subDeviceModel);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void _$_clearFindViewByIdCache() {
        this.f56529b.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f56529b;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public int getLayoutId() {
        return R.layout.fragment_subg_led_not_blinking_help;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).noDim(true).topRoundCorner(false);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void initView() {
        getMBinding().f35413a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.quicksetup.sub.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubGLedNotBlinkingHelpFragment.Pc(this.f56755a, view);
            }
        });
        sx.g gVarB = sx.h.b(this.mDeviceModel);
        getMBinding().f35417e.setText(gVarB.n());
        Lc();
        SubDeviceModel subDeviceModel = this.mDeviceModel;
        if (subDeviceModel != SubDeviceModel.BUTTON_S200B && subDeviceModel != SubDeviceModel.BUTTON_S200D) {
            getMBinding().f35414b.setDynamicImageResource(this, gVarB.o());
            return;
        }
        a.C0731a c0731a = a.C0731a.f89458a;
        VariousImageViewLayout variousImageViewLayout = getMBinding().f35414b;
        kotlin.jvm.internal.j.g(variousImageViewLayout, "mBinding.ivReset");
        c0731a.z(variousImageViewLayout, this);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("SubDeviceModel") : null;
        SubDeviceModel subDeviceModel = serializable instanceof SubDeviceModel ? (SubDeviceModel) serializable : null;
        if (subDeviceModel == null) {
            subDeviceModel = SubDeviceModel.SENSOR_OTHER;
        }
        this.mDeviceModel = subDeviceModel;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
