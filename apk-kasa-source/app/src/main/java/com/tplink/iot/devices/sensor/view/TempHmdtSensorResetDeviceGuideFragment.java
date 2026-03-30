package com.tplink.iot.devices.sensor.view;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.iot.databinding.FragmentTempHmdtSensorResetGuideBinding;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.iot.widget.viewgroup.StepNumberView;
import com.tplink.kasa_android.R;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorResetDeviceFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/TempHmdtSensorResetDeviceGuideFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentTempHmdtSensorResetGuideBinding;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "g", "Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "mDeviceModel", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempHmdtSensorResetDeviceGuideFragment extends BaseBottomSheetFragment<FragmentTempHmdtSensorResetGuideBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f40961i = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private SubDeviceModel mDeviceModel = SubDeviceModel.SENSOR_T310;

    /* JADX INFO: renamed from: com.tplink.iot.devices.sensor.view.TempHmdtSensorResetDeviceGuideFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SensorResetDeviceFragments.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/TempHmdtSensorResetDeviceGuideFragment$a;", "", "", Device.DEVICE_MODEL, "Lcom/tplink/iot/devices/sensor/view/TempHmdtSensorResetDeviceGuideFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final TempHmdtSensorResetDeviceGuideFragment a(String deviceModel) {
            TempHmdtSensorResetDeviceGuideFragment tempHmdtSensorResetDeviceGuideFragment = new TempHmdtSensorResetDeviceGuideFragment();
            tempHmdtSensorResetDeviceGuideFragment.setArguments(sx.f.a(deviceModel));
            return tempHmdtSensorResetDeviceGuideFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cd(TempHmdtSensorResetDeviceGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    public static final TempHmdtSensorResetDeviceGuideFragment gd(String str) {
        return INSTANCE.a(str);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f40961i.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_temp_hmdt_sensor_reset_guide;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).topRoundCorner(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        if (com.tplink.libbaseui.base.core.m.i()) {
            getMBinding().f35775b.setImageResource(R.drawable.t310_remove_cover_kasaui);
            getMBinding().f35776c.setImageResource(R.drawable.t310_reset_kasaui);
        }
        if (this.mDeviceModel == SubDeviceModel.SENSOR_T315) {
            FragmentTempHmdtSensorResetGuideBinding mBinding = getMBinding();
            mBinding.f35778e.setText(getString(R.string.t315_reset, 5));
            mBinding.f35775b.setImageResource(R.mipmap.t315_reset);
            ImageView ivStep2 = mBinding.f35776c;
            kotlin.jvm.internal.j.g(ivStep2, "ivStep2");
            ivStep2.setVisibility(8);
            StepNumberView number2 = mBinding.f35777d;
            kotlin.jvm.internal.j.g(number2, "number2");
            number2.setVisibility(8);
            TextView tvResetHint = mBinding.f35779f;
            kotlin.jvm.internal.j.g(tvResetHint, "tvResetHint");
            tvResetHint.setVisibility(8);
            if (com.tplink.libbaseui.base.core.m.i()) {
                getMBinding().f35775b.setImageResource(R.drawable.ic_t315_reset_kasa);
            }
        } else {
            getMBinding().f35779f.setText(getString(R.string.subg_qs_reset_t100, 5));
        }
        getMBinding().f35774a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TempHmdtSensorResetDeviceGuideFragment.cd(this.f41018a, view);
            }
        });
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SubDeviceModel subDeviceModelB = sx.f.b(getArguments(), this.mDeviceModel);
        kotlin.jvm.internal.j.g(subDeviceModelB, "extractSubDeviceModelFrom(arguments, mDeviceModel)");
        this.mDeviceModel = subDeviceModelB;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
