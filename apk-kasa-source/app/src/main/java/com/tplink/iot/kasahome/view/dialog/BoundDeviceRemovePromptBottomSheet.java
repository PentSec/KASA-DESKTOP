package com.tplink.iot.kasahome.view.dialog;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.databinding.FragmentKasaDeviceRemoveBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.DeviceContext;
import x7.i;

/* JADX INFO: loaded from: classes4.dex */
public class BoundDeviceRemovePromptBottomSheet extends BaseBottomSheetFragment<FragmentKasaDeviceRemoveBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f45742g;

    public BoundDeviceRemovePromptBottomSheet(String str) {
        if (TextUtils.a(str)) {
            return;
        }
        this.f45742g = i.u().c().z(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void Zc() {
        /*
            r3 = this;
            com.tplinkra.iot.devices.DeviceContext r0 = r3.f45742g
            if (r0 == 0) goto L7a
            java.lang.String r1 = "IOT.ROUTER"
            java.lang.String r0 = r0.getDeviceType()
            boolean r0 = r1.equals(r0)
            r1 = 1
            if (r0 == 0) goto L1d
            com.tplinkra.iot.devices.DeviceContext r0 = r3.f45742g
            com.tplink.hellotp.features.device.devicedeleter.smartiotrouter.SRRemovePromptFragment r0 = com.tplink.hellotp.features.device.devicedeleter.smartiotrouter.SRRemovePromptFragment.Ld(r0)
            r0.Od(r1)
            java.lang.String r1 = com.tplink.hellotp.features.device.devicedeleter.smartiotrouter.SRRemovePromptFragment.f14935s
            goto L7c
        L1d:
            com.tplinkra.iot.devices.DeviceContext r0 = r3.f45742g
            java.lang.String r0 = r0.getDeviceType()
            java.lang.String r2 = "IOT.IPCAMERA"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L37
            com.tplinkra.iot.devices.DeviceContext r0 = r3.f45742g
            com.tplink.hellotp.features.device.devicedeleter.camera.CameraRemovePromptFragment r0 = com.tplink.hellotp.features.device.devicedeleter.camera.CameraRemovePromptFragment.Ad(r0)
            r0.yd(r1)
            java.lang.String r1 = com.tplink.hellotp.features.device.devicedeleter.camera.CameraRemovePromptFragment.f14887r
            goto L7c
        L37:
            com.tplinkra.iot.devices.DeviceContext r0 = r3.f45742g
            java.lang.String r0 = r0.getDeviceType()
            java.lang.String r2 = "IOT.SMARTPLUGSWITCH"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L6e
            com.tplinkra.iot.devices.DeviceContext r0 = r3.f45742g
            java.lang.String r0 = r0.getDeviceType()
            java.lang.String r2 = "IOT.SMARTBULB"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L54
            goto L6e
        L54:
            com.tplinkra.iot.devices.DeviceContext r0 = r3.f45742g
            java.lang.String r0 = r0.getDeviceType()
            java.lang.String r2 = "IOT.HUB"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L7a
            com.tplinkra.iot.devices.DeviceContext r0 = r3.f45742g
            com.tplink.hellotp.features.device.devicedeleter.hub.CameraHubRemovePromptFragment r0 = com.tplink.hellotp.features.device.devicedeleter.hub.CameraHubRemovePromptFragment.Ad(r0)
            r0.yd(r1)
            java.lang.String r1 = com.tplink.hellotp.features.device.devicedeleter.hub.CameraHubRemovePromptFragment.f14924r
            goto L7c
        L6e:
            com.tplinkra.iot.devices.DeviceContext r0 = r3.f45742g
            com.tplink.hellotp.features.device.devicedeleter.SmartDeviceRemovePromptFragment r0 = com.tplink.hellotp.features.device.devicedeleter.SmartDeviceRemovePromptFragment.ce(r0)
            r0.fe(r1)
            java.lang.String r1 = com.tplink.hellotp.features.device.devicedeleter.SmartDeviceRemovePromptFragment.L
            goto L7c
        L7a:
            r0 = 0
            r1 = r0
        L7c:
            if (r0 != 0) goto L7f
            return
        L7f:
            r3.gd(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasahome.view.dialog.BoundDeviceRemovePromptBottomSheet.Zc():void");
    }

    public static BoundDeviceRemovePromptBottomSheet cd(String str) {
        return new BoundDeviceRemovePromptBottomSheet(str);
    }

    public void gd(Fragment fragment, String str) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        if (fragment.isAdded()) {
            childFragmentManager.beginTransaction().show(fragment).commit();
        } else {
            childFragmentManager.beginTransaction().add(R.id.content, fragment, str).addToBackStack(str).commit();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_device_remove;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        BottomSheetOptions bottomSheetOptions = new BottomSheetOptions();
        bottomSheetOptions.cancelable(true);
        bottomSheetOptions.fullscreen(true);
        return bottomSheetOptions;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        Zc();
    }
}
