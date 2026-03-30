package com.tplink.hellotp.features.devicesettings.zdevice;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.DeviceSettingSetNameFragment;
import com.tplink.hellotp.features.devicesettings.base.old.AbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.common.devicecompatibility.DeviceCompatibilityComponentView;
import com.tplink.hellotp.features.devicesettings.common.deviceinfo.IOTDeviceInfoComponentView;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.smarthome.ModifyPortraitActivity;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ZDeviceSettingFragment extends AbstractDeviceSettingFragment {
    private static final ArrayList<String> H = new ArrayList<String>() { // from class: com.tplink.hellotp.features.devicesettings.zdevice.ZDeviceSettingFragment.1
        {
            add(DeviceRegistry.IOTROUTER_DEVICE_TEMPERATURE_DIMMABLE_LIGHT);
            add(DeviceRegistry.IOTROUTER_DEVICE_DIMMABLE_LIGHT);
            add(DeviceRegistry.IOTROUTER_DEVICE_COLORED_DIMMABLE_LIGHT);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private IOTDeviceInfoComponentView f17657q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private DeviceCompatibilityComponentView f17658r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private View f17659s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private View f17660v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f17661w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f17662x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f17663y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View.OnClickListener f17664z = new a();
    private View.OnClickListener A = new b();
    private View.OnClickListener B = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((AbstractDeviceSettingFragment) ZDeviceSettingFragment.this).f15839k != null) {
                ((AbstractDeviceSettingFragment) ZDeviceSettingFragment.this).f15839k.jf(DeviceSettingSetNameFragment.Wd(((AbstractDeviceSettingFragment) ZDeviceSettingFragment.this).f15838i), DeviceSettingSetNameFragment.f15798y);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ZDeviceSettingFragment.this.startActivity(ModifyPortraitActivity.zh(ZDeviceSettingFragment.this.getActivity(), DeviceType.getDeviceTypeFrom(((AbstractDeviceSettingFragment) ZDeviceSettingFragment.this).f15838i), ((AbstractDeviceSettingFragment) ZDeviceSettingFragment.this).f15838i.getDeviceId()));
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) ZDeviceSettingFragment.this).f15839k.jf(ce.a.c(((AbstractDeviceSettingFragment) ZDeviceSettingFragment.this).f15838i), ce.b.I2);
        }
    }

    private void Sd() {
        this.f17662x.setText(this.f15838i.getDeviceAlias());
    }

    private boolean Wd() {
        String deviceType = this.f15838i.getDeviceType();
        if (TextUtils.isEmpty(deviceType)) {
            return false;
        }
        return H.contains(deviceType);
    }

    private boolean ce(DeviceContext deviceContext) {
        String deviceModel = deviceContext.getDeviceModel();
        if (TextUtils.isEmpty(deviceModel)) {
            deviceModel = deviceContext.getModel();
        }
        return (DeviceRegistry.Sensor.CS100.equals(deviceModel) || DeviceRegistry.Sensor.MS100.equals(deviceModel)) ? false : true;
    }

    public static ZDeviceSettingFragment de(Bundle bundle) {
        ZDeviceSettingFragment zDeviceSettingFragment = new ZDeviceSettingFragment();
        zDeviceSettingFragment.setArguments(bundle);
        return zDeviceSettingFragment;
    }

    private void fe() {
        DeviceCompatibilityComponentView deviceCompatibilityComponentView = this.f17658r;
        if (deviceCompatibilityComponentView == null) {
            return;
        }
        deviceCompatibilityComponentView.a(this.f15838i);
        if (ce(this.f15838i)) {
            return;
        }
        this.f17658r.setVisibility(8);
    }

    private void je() {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(this.f15838i);
        if (deviceTypeFrom == DeviceType.CONTACT_SENSOR) {
            View view = this.f17659s;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.f17660v;
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        if (deviceTypeFrom == DeviceType.MOTION_SENSOR || deviceTypeFrom == DeviceType.DOOR_LOCK) {
            View view3 = this.f17659s;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.f17660v;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
    }

    @Override // on.b
    public void X() {
        this.f17657q.c(this.f15838i);
        fe();
        Sd();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        X();
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.old.AbstractDeviceSettingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(i.device_setting_name_panel);
        this.f17661w = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f17664z);
        this.f17662x = (TextView) this.f17661w.findViewById(i.device_name_text);
        View viewFindViewById2 = view.findViewById(i.device_setting_pic_panel);
        this.f17659s = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(this.A);
        }
        this.f17660v = view.findViewById(i.device_setting_pic_panel_divider);
        View viewFindViewById3 = view.findViewById(i.view_notifications);
        this.f17663y = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(this.B);
        }
        if (Wd()) {
            this.f17663y.setVisibility(8);
        }
        this.f17657q = (IOTDeviceInfoComponentView) view.findViewById(i.device_info_component);
        this.f17658r = (DeviceCompatibilityComponentView) view.findViewById(i.device_compatibility_component);
        Sd();
        je();
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.old.AbstractDeviceSettingFragment
    protected int ud() {
        return j.fragment_zdevice_device_settings;
    }
}
