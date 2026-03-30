package com.tplink.iot.devices.sensor.view;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.databinding.FragmentTempHmdtSensorRestartGuideBinding;
import com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.kasa_android.R;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorRestartGuideFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/TempHmdtSensorRestartGuideFragment;", "Lcom/tplink/iot/devicecommon/view/subg/BaseRestartGuideFragment;", "Lcom/tplink/iot/databinding/FragmentTempHmdtSensorRestartGuideBinding;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "o", "Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "mDeviceModel", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempHmdtSensorRestartGuideFragment extends BaseRestartGuideFragment<FragmentTempHmdtSensorRestartGuideBinding> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f40964p = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private SubDeviceModel mDeviceModel = SubDeviceModel.SENSOR_T310;

    /* JADX INFO: renamed from: com.tplink.iot.devices.sensor.view.TempHmdtSensorRestartGuideFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SensorRestartGuideFragments.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/TempHmdtSensorRestartGuideFragment$a;", "", "", Device.DEVICE_MODEL, "Lcom/tplink/iot/devices/sensor/view/TempHmdtSensorRestartGuideFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final TempHmdtSensorRestartGuideFragment a(String deviceModel) {
            TempHmdtSensorRestartGuideFragment tempHmdtSensorRestartGuideFragment = new TempHmdtSensorRestartGuideFragment();
            tempHmdtSensorRestartGuideFragment.setArguments(sx.f.a(deviceModel));
            return tempHmdtSensorRestartGuideFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(TempHmdtSensorRestartGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    public static final TempHmdtSensorRestartGuideFragment jd(String str) {
        return INSTANCE.a(str);
    }

    @Override // com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f40964p.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_temp_hmdt_sensor_restart_guide;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).topRoundCorner(true).skipCollapsed(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentTempHmdtSensorRestartGuideBinding fragmentTempHmdtSensorRestartGuideBinding = (FragmentTempHmdtSensorRestartGuideBinding) getMBinding();
        TextView tvTitle = fragmentTempHmdtSensorRestartGuideBinding.f35790f;
        kotlin.jvm.internal.j.g(tvTitle, "tvTitle");
        tvTitle.setVisibility(getMIsShowTopContent() ? 0 : 8);
        ImageView imgClose = fragmentTempHmdtSensorRestartGuideBinding.f35785a;
        kotlin.jvm.internal.j.g(imgClose, "imgClose");
        imgClose.setVisibility(getMIsShowTopContent() ? 0 : 8);
        fragmentTempHmdtSensorRestartGuideBinding.f35785a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TempHmdtSensorRestartGuideFragment.gd(this.f41021a, view);
            }
        });
        if (com.tplink.libbaseui.base.core.m.i()) {
            ((FragmentTempHmdtSensorRestartGuideBinding) getMBinding()).f35786b.setImageResource(R.drawable.t310_remove_cover_kasaui);
        }
        SubDeviceModel subDeviceModel = this.mDeviceModel;
        if (subDeviceModel != SubDeviceModel.SENSOR_T315 && subDeviceModel != SubDeviceModel.TRV_KE110) {
            com.tplink.iot.Utils.w0.b(((FragmentTempHmdtSensorRestartGuideBinding) getMBinding()).f35787c, getString(R.string.subg_restart_guide_remove_battery_and_wait_power_off, 3), String.valueOf(3), 1.3f);
            return;
        }
        FragmentTempHmdtSensorRestartGuideBinding fragmentTempHmdtSensorRestartGuideBinding2 = (FragmentTempHmdtSensorRestartGuideBinding) getMBinding();
        fragmentTempHmdtSensorRestartGuideBinding2.f35788d.setText(R.string.t315_restart_step_1);
        fragmentTempHmdtSensorRestartGuideBinding2.f35786b.setImageResource(com.tplink.libbaseui.base.core.m.i() ? R.drawable.t315_remove_cover_kasaui : R.mipmap.t315_remove_cover);
        com.tplink.iot.Utils.w0.b(fragmentTempHmdtSensorRestartGuideBinding2.f35787c, getString(R.string.t315_restart_step_2, 3), ExifInterface.GPS_MEASUREMENT_3D, 1.3f);
        fragmentTempHmdtSensorRestartGuideBinding2.f35789e.setText(R.string.subg_restart_guide_insert_two_batteries_back);
    }

    @Override // com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SubDeviceModel subDeviceModelB = sx.f.b(getArguments(), this.mDeviceModel);
        kotlin.jvm.internal.j.g(subDeviceModelB, "extractSubDeviceModelFrom(arguments, mDeviceModel)");
        this.mDeviceModel = subDeviceModelB;
    }

    @Override // com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
