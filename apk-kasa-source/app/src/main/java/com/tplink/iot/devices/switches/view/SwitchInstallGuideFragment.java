package com.tplink.iot.devices.switches.view;

import android.os.Bundle;
import android.view.View;
import com.tplink.iot.databinding.FragmentSwitchInstallGuideBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplinkra.db.android.model.Device;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SwitchInstallGuideFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/devices/switches/view/SwitchInstallGuideFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSwitchInstallGuideBinding;", "", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "initView", "", "i", "Ljava/lang/String;", "mDeviceModel", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchInstallGuideFragment extends IoTMVVMBaseFragment<FragmentSwitchInstallGuideBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f41164k = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mDeviceModel = "";

    /* JADX INFO: renamed from: com.tplink.iot.devices.switches.view.SwitchInstallGuideFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchInstallGuideFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devices/switches/view/SwitchInstallGuideFragment$a;", "", "", Device.DEVICE_MODEL, "Lcom/tplink/iot/devices/switches/view/SwitchInstallGuideFragment;", "a", "TAG", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SwitchInstallGuideFragment a(String deviceModel) {
            kotlin.jvm.internal.j.h(deviceModel, "deviceModel");
            Bundle bundle = new Bundle();
            bundle.putString("device_model", deviceModel);
            SwitchInstallGuideFragment switchInstallGuideFragment = new SwitchInstallGuideFragment();
            switchInstallGuideFragment.setArguments(bundle);
            return switchInstallGuideFragment;
        }

        private Companion() {
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f41164k.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_switch_install_guide;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        String str = this.mDeviceModel;
        if (kotlin.jvm.internal.j.c(str, "S210")) {
            getMBinding().f35629c.setText(R.string.switch_install_guide_tip4_S210);
            getMBinding().f35627a.setImageResource(R.drawable.switch_install_step_4_s210);
            getMBinding().f35628b.setImageResource(R.mipmap.switch_install_step_7_s210);
        } else if (kotlin.jvm.internal.j.c(str, "S220")) {
            getMBinding().f35629c.setText(R.string.switch_install_guide_tip4_S220);
            getMBinding().f35627a.setImageResource(R.drawable.switch_install_step_4_s220);
            getMBinding().f35628b.setImageResource(R.mipmap.switch_install_step_7_s220);
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_model") : null;
        if (string == null) {
            string = "";
        }
        this.mDeviceModel = string;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
