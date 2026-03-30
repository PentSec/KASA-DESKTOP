package com.tplink.hellotp.features.devicesettings.smartre;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.DeviceSettingSetNameFragment;
import com.tplink.hellotp.features.devicesettings.base.old.AbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.common.deviceinfo.DeviceInfoComponentView;
import com.tplink.hellotp.features.devicesettings.common.remotecontrol.RemoteControlComponentView;
import com.tplink.hellotp.features.devicesettings.common.time.DeviceTimeView;
import com.tplink.hellotp.features.devicesettings.common.time.timezone.DeviceTimeZoneView;
import com.tplink.hellotp.features.devicesettings.smartre.led.LedControlComponentView;
import com.tplink.hellotp.features.devicesettings.smartre.password.SmartREChangePasswordFragment;
import com.tplink.hellotp.features.locationassistant.IOTLocationAssistantActivity;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.smarthome.ModifyPortraitActivity;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartREDeviceSettingFragment extends AbstractDeviceSettingFragment {
    private View.OnClickListener A = new c();
    private View.OnClickListener B = new d();
    private View.OnClickListener H = new e();
    private View.OnClickListener I = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f17602q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f17603r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f17604s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f17605v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f17606w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private RemoteControlComponentView f17607x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private LedControlComponentView f17608y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private DeviceInfoComponentView f17609z;

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((AbstractDeviceSettingFragment) SmartREDeviceSettingFragment.this).f15839k != null) {
                ((AbstractDeviceSettingFragment) SmartREDeviceSettingFragment.this).f15839k.jf(DeviceSettingSetNameFragment.Wd(((AbstractDeviceSettingFragment) SmartREDeviceSettingFragment.this).f15838i), DeviceSettingSetNameFragment.f15798y);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartREDeviceSettingFragment.this.startActivity(ModifyPortraitActivity.zh(SmartREDeviceSettingFragment.this.getActivity(), DeviceType.getDeviceTypeFrom(((AbstractDeviceSettingFragment) SmartREDeviceSettingFragment.this).f15838i), ((AbstractDeviceSettingFragment) SmartREDeviceSettingFragment.this).f15838i.getDeviceId()));
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((AbstractDeviceSettingFragment) SmartREDeviceSettingFragment.this).f15838i != null) {
                if (!org.apache.commons.lang.b.d(((AbstractDeviceSettingFragment) SmartREDeviceSettingFragment.this).f15838i.isLocal()) || ((AbstractDeviceSettingFragment) SmartREDeviceSettingFragment.this).f15839k == null) {
                    SmartREDeviceSettingFragment.this.ve();
                } else {
                    ((AbstractDeviceSettingFragment) SmartREDeviceSettingFragment.this).f15839k.jf(SmartREChangePasswordFragment.pe(((AbstractDeviceSettingFragment) SmartREDeviceSettingFragment.this).f15838i), SmartREChangePasswordFragment.H);
                }
            }
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartREDeviceSettingFragment.this.startActivity(IOTLocationAssistantActivity.ph(SmartREDeviceSettingFragment.this.getActivity(), (DeviceContextImpl) ((AbstractDeviceSettingFragment) SmartREDeviceSettingFragment.this).f15838i));
        }
    }

    private void me() {
        this.f17604s.setText(this.f15838i.getDeviceAlias());
    }

    public static SmartREDeviceSettingFragment ne(Bundle bundle) {
        SmartREDeviceSettingFragment smartREDeviceSettingFragment = new SmartREDeviceSettingFragment();
        smartREDeviceSettingFragment.setArguments(bundle);
        return smartREDeviceSettingFragment;
    }

    private void pe() {
        DeviceContext deviceContext = this.f15838i;
        if (deviceContext != null) {
            this.f17608y.p(deviceContext);
        }
    }

    private void re() {
        DeviceContext deviceContext = this.f15838i;
        if (deviceContext != null) {
            this.f17607x.y(deviceContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ve() {
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", getString(p.alert_change_admin_password_not_home_network), AlertStyleDialogFragment.Tc(getContext()));
        if (!this.f21519c || alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(getActivity(), "TAG_UNABLE_CHANGE_PASSWORD_DIALOG");
    }

    @Override // on.b
    public void X() {
        this.f17609z.b(this.f15838i);
        re();
        pe();
        me();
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
        this.f17603r = viewFindViewById;
        viewFindViewById.setOnClickListener(this.A);
        this.f17604s = (TextView) this.f17603r.findViewById(i.device_name_text);
        View viewFindViewById2 = view.findViewById(i.device_setting_pic_panel);
        this.f17602q = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.B);
        View viewFindViewById3 = view.findViewById(i.device_setting_password_panel);
        this.f17606w = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this.H);
        View viewFindViewById4 = view.findViewById(i.device_location_assistant_panel);
        this.f17605v = viewFindViewById4;
        viewFindViewById4.setOnClickListener(this.I);
        this.f17608y = (LedControlComponentView) view.findViewById(i.led_control_component);
        this.f17607x = (RemoteControlComponentView) view.findViewById(i.remote_control_component);
        this.f17609z = (DeviceInfoComponentView) view.findViewById(i.device_info_component);
        DeviceTimeView deviceTimeView = (DeviceTimeView) view.findViewById(i.device_time);
        deviceTimeView.setViewGroupMvpDelegateListener(new a(deviceTimeView));
        DeviceTimeZoneView deviceTimeZoneView = (DeviceTimeZoneView) view.findViewById(i.device_time_zone);
        deviceTimeZoneView.setViewGroupMvpDelegateListener(new b(deviceTimeZoneView));
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.old.AbstractDeviceSettingFragment
    protected int ud() {
        return j.fragment_smartre_settings;
    }

    class a implements com.tplink.hellotp.ui.mvp.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceTimeView f17610a;

        a(DeviceTimeView deviceTimeView) {
            this.f17610a = deviceTimeView;
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onAttachedToWindow() {
            this.f17610a.k(((AbstractDeviceSettingFragment) SmartREDeviceSettingFragment.this).f15838i);
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onDetachedFromWindow() {
        }
    }

    class b implements com.tplink.hellotp.ui.mvp.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceTimeZoneView f17612a;

        b(DeviceTimeZoneView deviceTimeZoneView) {
            this.f17612a = deviceTimeZoneView;
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onAttachedToWindow() {
            this.f17612a.k(((AbstractDeviceSettingFragment) SmartREDeviceSettingFragment.this).f15838i);
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onDetachedFromWindow() {
        }
    }
}
