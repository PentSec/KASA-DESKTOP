package com.tplink.iot.devices.switches.view;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentSwitchRestartGuideBinding;
import com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.kasa_android.R;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SwitchRestartGuideFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/devices/switches/view/SwitchRestartGuideFragment;", "Lcom/tplink/iot/devicecommon/view/subg/BaseRestartGuideFragment;", "Lcom/tplink/iot/databinding/FragmentSwitchRestartGuideBinding;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "", "o", "Ljava/lang/String;", "mDeviceModel", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchRestartGuideFragment extends BaseRestartGuideFragment<FragmentSwitchRestartGuideBinding> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f41173p = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private String mDeviceModel = "";

    /* JADX INFO: renamed from: com.tplink.iot.devices.switches.view.SwitchRestartGuideFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchRestartGuideFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devices/switches/view/SwitchRestartGuideFragment$a;", "", "", Device.DEVICE_MODEL, "Lcom/tplink/iot/devices/switches/view/SwitchRestartGuideFragment;", "a", "ARG_DEVICE_MODEL", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SwitchRestartGuideFragment a(String deviceModel) {
            kotlin.jvm.internal.j.h(deviceModel, "deviceModel");
            SwitchRestartGuideFragment switchRestartGuideFragment = new SwitchRestartGuideFragment();
            Bundle bundle = new Bundle();
            bundle.putString("ArgDeviceModel", deviceModel);
            switchRestartGuideFragment.setArguments(bundle);
            return switchRestartGuideFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(SwitchRestartGuideFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    @Override // com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f41173p.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_switch_restart_guide;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true).topRoundCorner(true).skipCollapsed(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentSwitchRestartGuideBinding fragmentSwitchRestartGuideBinding = (FragmentSwitchRestartGuideBinding) getMBinding();
        TextView tvTitle = fragmentSwitchRestartGuideBinding.f35664d;
        kotlin.jvm.internal.j.g(tvTitle, "tvTitle");
        tvTitle.setVisibility(getMIsShowTopContent() ? 0 : 8);
        ImageView imgClose = fragmentSwitchRestartGuideBinding.f35661a;
        kotlin.jvm.internal.j.g(imgClose, "imgClose");
        imgClose.setVisibility(getMIsShowTopContent() ? 0 : 8);
        w0.b(fragmentSwitchRestartGuideBinding.f35663c, getString(R.string.subg_restart_guide_remove_battery_and_wait_power_off_switch, 3), String.valueOf(3), 1.3f);
        fragmentSwitchRestartGuideBinding.f35662b.setImageResource(pr.a.f86751a.b(this.mDeviceModel));
        fragmentSwitchRestartGuideBinding.f35661a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.switches.view.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SwitchRestartGuideFragment.gd(this.f41190a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("ArgDeviceModel") : null;
        if (string == null) {
            string = "S210";
        }
        this.mDeviceModel = string;
    }

    @Override // com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment, com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
