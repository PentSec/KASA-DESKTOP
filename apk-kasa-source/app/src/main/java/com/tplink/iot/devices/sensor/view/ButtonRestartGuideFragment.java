package com.tplink.iot.devices.sensor.view;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.iot.databinding.FragmentButtonRestartGuideBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.kasa_android.R;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGView;

/* JADX INFO: compiled from: SensorRestartGuideFragments.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/ButtonRestartGuideFragment;", "Lcom/tplink/iot/devicecommon/view/subg/BaseRestartGuideFragment;", "Lcom/tplink/iot/databinding/FragmentButtonRestartGuideBinding;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "o", "Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "mDeviceModel", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ButtonRestartGuideFragment extends BaseRestartGuideFragment<FragmentButtonRestartGuideBinding> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f40852p = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private SubDeviceModel mDeviceModel = SubDeviceModel.BUTTON_S200B;

    /* JADX INFO: renamed from: com.tplink.iot.devices.sensor.view.ButtonRestartGuideFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SensorRestartGuideFragments.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/ButtonRestartGuideFragment$a;", "", "", Device.DEVICE_MODEL, "Lcom/tplink/iot/devices/sensor/view/ButtonRestartGuideFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final ButtonRestartGuideFragment a(String deviceModel) {
            ButtonRestartGuideFragment buttonRestartGuideFragment = new ButtonRestartGuideFragment();
            buttonRestartGuideFragment.setArguments(sx.f.a(deviceModel));
            return buttonRestartGuideFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(ButtonRestartGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(ButtonRestartGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        sx.f.n(this$0.getActivity(), this$0.mDeviceModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(ButtonRestartGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        sx.f.o(this$0.getActivity(), this$0.mDeviceModel);
    }

    public static final ButtonRestartGuideFragment rd(String str) {
        return INSTANCE.a(str);
    }

    @Override // com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f40852p.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_button_restart_guide;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).topRoundCorner(true).skipCollapsed(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentButtonRestartGuideBinding fragmentButtonRestartGuideBinding = (FragmentButtonRestartGuideBinding) getMBinding();
        TextView tvTitle = fragmentButtonRestartGuideBinding.f31560k;
        kotlin.jvm.internal.j.g(tvTitle, "tvTitle");
        tvTitle.setVisibility(getMIsShowTopContent() ? 0 : 8);
        ImageView imgClose = fragmentButtonRestartGuideBinding.f31554c;
        kotlin.jvm.internal.j.g(imgClose, "imgClose");
        imgClose.setVisibility(getMIsShowTopContent() ? 0 : 8);
        com.tplink.iot.Utils.w0.b(fragmentButtonRestartGuideBinding.f31559i, getString(R.string.subg_restart_guide_remove_battery_and_wait_power_off, 3), String.valueOf(3), 1.3f);
        fragmentButtonRestartGuideBinding.f31558g.setText(R.string.subg_restart_guide_insert_button_battery_back);
        fragmentButtonRestartGuideBinding.f31554c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ButtonRestartGuideFragment.kd(this.f40990a, view);
            }
        });
        fragmentButtonRestartGuideBinding.f31552a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ButtonRestartGuideFragment.pd(this.f40993a, view);
            }
        });
        fragmentButtonRestartGuideBinding.f31553b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.sensor.view.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ButtonRestartGuideFragment.qd(this.f40995a, view);
            }
        });
        if (com.tplink.libbaseui.base.core.m.i()) {
            fragmentButtonRestartGuideBinding.f31555d.setImageResource(R.drawable.remove_battery_s200b_kasaui);
            fragmentButtonRestartGuideBinding.f31556e.setImageResource(R.drawable.insert_battery_s200b_kasaui);
        }
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        PAGView pAGView = ((FragmentButtonRestartGuideBinding) getMBinding()).f31557f;
        kotlin.jvm.internal.j.g(pAGView, "mBinding.pagRemoveCover");
        PAGViewFeature.Companion.d(companion, this, pAGView, com.tplink.libbaseui.base.core.m.i() ? "subg/s200b_open_kasaui.pag" : "subg/s200b_open.pag", null, 8, null);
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
