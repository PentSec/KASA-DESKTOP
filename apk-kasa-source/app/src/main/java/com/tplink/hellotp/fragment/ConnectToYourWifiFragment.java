package com.tplink.hellotp.fragment;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.hellotp.dialogfragment.ConfigSucceedDialogFragment;
import com.tplink.hellotp.dialogfragment.InstallFailedDialogFragment;
import com.tplink.hellotp.dialogfragment.InstallationFailedDialogFragment;
import com.tplink.hellotp.discovery.DeviceListType;
import com.tplink.hellotp.features.setup.smartre.SmartREQuickSetupActivity;
import com.tplink.hellotp.features.setup.smartre.SmartREQuickSetupPresenter;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.shared.DeviceListEvent;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.r;
import com.tplink.softapconfig.TPScanResult;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import gm.g;
import u7.i;
import u7.j;
import u7.p;
import x7.f;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class ConnectToYourWifiFragment extends TPFragment implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPScanResult f21246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f21247g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f21248i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g f21249k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f21250o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Activity f21251p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f21252q = false;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ConnectToYourWifiFragment.this.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        }
    }

    class b implements View.OnClickListener {

        class a implements InstallationFailedDialogFragment.c {
            a() {
            }

            @Override // com.tplink.hellotp.dialogfragment.InstallationFailedDialogFragment.c
            public void d() {
                AnalyticsUtil.b(ConnectToYourWifiFragment.this.f21250o, false);
            }
        }

        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ConnectToYourWifiFragment.this.f21250o != null && DeviceType.getDeviceTypeFrom(ConnectToYourWifiFragment.this.f21250o) == DeviceType.EXTENDER_SMART_PLUG && (ConnectToYourWifiFragment.this.f21251p instanceof SmartREQuickSetupActivity)) {
                SmartREQuickSetupActivity smartREQuickSetupActivity = (SmartREQuickSetupActivity) ConnectToYourWifiFragment.this.f21251p;
                String string = ConnectToYourWifiFragment.this.getString(p.re_install_setup_fail_title);
                String string2 = ConnectToYourWifiFragment.this.getString(p.installation_failed_text);
                ConnectToYourWifiFragment connectToYourWifiFragment = ConnectToYourWifiFragment.this;
                InstallFailedDialogFragment.Wc(smartREQuickSetupActivity, string, string2, connectToYourWifiFragment.getString(p.installation_failed_sub_text, connectToYourWifiFragment.getString(p.wifi_extender)), ConnectToYourWifiFragment.this.getString(p.installation_start_over)).show(ConnectToYourWifiFragment.this.getChildFragmentManager(), "InstallFailedDialogFragment");
                return;
            }
            if (ConnectToYourWifiFragment.this.f21250o != null) {
                Bundle bundle = new Bundle();
                bundle.putString("InstallationFailedDialogFragment.ARG_TEXT_TOP", ConnectToYourWifiFragment.this.getString(p.installation_failed_text));
                bundle.putString("InstallationFailedDialogFragment.ARG_TEXT_BOTTOM", String.format(ConnectToYourWifiFragment.this.getString(p.installation_failed_sub_text), DeviceType.getDeviceTypeFrom(ConnectToYourWifiFragment.this.f21250o).getDisplayString(ConnectToYourWifiFragment.this.getActivity())));
                InstallationFailedDialogFragment installationFailedDialogFragment = new InstallationFailedDialogFragment();
                installationFailedDialogFragment.Uc(new a());
                installationFailedDialogFragment.setArguments(bundle);
                installationFailedDialogFragment.show(ConnectToYourWifiFragment.this.getChildFragmentManager(), "InstallationFailedDialogFragment");
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((SmartREQuickSetupActivity) ConnectToYourWifiFragment.this.f21251p).z();
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21257a;

        static {
            int[] iArr = new int[DeviceListEvent.values().length];
            f21257a = iArr;
            try {
                iArr[DeviceListEvent.DEVICE_ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21257a[DeviceListEvent.DEVICE_UPDATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface e {
        void a();
    }

    private void Ad() {
        TPScanResult tPScanResult = this.f21246f;
        if (tPScanResult != null && !TextUtils.isEmpty(tPScanResult.getSSID())) {
            ((TextView) this.f21518b.findViewById(i.network_name)).setText(this.f21246f.getSSID());
        } else if (!TextUtils.isEmpty(this.f21247g)) {
            ((TextView) this.f21518b.findViewById(i.network_name)).setText(this.f21247g);
        }
        this.f21518b.findViewById(i.button_settings).setOnClickListener(new a());
        this.f21518b.findViewById(i.more_help_text_view).setOnClickListener(new b());
    }

    private void Cd() {
        TPScanResult tPScanResult;
        if (this.f21252q) {
            String strW = l.x().w(getActivity());
            if ((l.x().F(getActivity()) && !TextUtils.isEmpty(strW)) || ((!TextUtils.isEmpty(this.f21247g) && strW.equals(this.f21247g)) || ((tPScanResult = this.f21246f) != null && strW.equals(tPScanResult.getSSID())))) {
                r.e("ConnectToYourWifiFragment", "Rescan the device again");
                g gVar = this.f21249k;
                if (gVar != null) {
                    gVar.a(this.f21246f, this.f21248i);
                } else {
                    Activity activity = this.f21251p;
                    if (activity instanceof SmartREQuickSetupActivity) {
                        ((SmartREQuickSetupActivity) activity).Yh();
                        new Handler().postDelayed(new c(), 90000L);
                    } else if (getActivity() instanceof e) {
                        ((e) getActivity()).a();
                    } else {
                        r.b("ConnectToYourWifiFragment", "not sure how to handle rediscovery - interface not found");
                    }
                }
            }
        }
        this.f21252q = true;
    }

    private void Dd() {
        r.a("ConnectToYourWifiFragment", "stopDiscovery");
        this.f21517a.c().getDiscoveryManager().D();
        if (ve0.c.b().g(this)) {
            ve0.c.b().s(this);
        }
    }

    private boolean yd(DeviceContext deviceContext) {
        return deviceContext != null && Utils.O(deviceContext.isLocal(), false) && deviceContext.equals(this.f21250o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21517a = x7.i.u();
        if (activity instanceof g) {
            this.f21249k = (g) activity;
        } else if (activity instanceof SmartREQuickSetupActivity) {
            this.f21251p = activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TPScanResult tPScanResult;
        this.f21518b = layoutInflater.inflate(j.fragment_connect_to_your_wifi, viewGroup, false);
        if (getArguments() != null) {
            this.f21246f = (TPScanResult) getArguments().getSerializable("ConnectToYourWifiFragment.ARG_SCAN_RESULT");
            this.f21247g = getArguments().getString("ConnectToYourWifiFragment.ARG_SSID");
            String string = getArguments().getString("ConnectToYourWifiFragment.ARG_DEVICE");
            if (!TextUtils.isEmpty(string)) {
                this.f21250o = (DeviceContext) Utils.C(string, DeviceContextImpl.class);
            }
            if (TextUtils.isEmpty(this.f21247g) && (tPScanResult = this.f21246f) != null) {
                this.f21247g = tPScanResult.getSsid();
            }
            this.f21248i = getArguments().getString("ConnectToYourWifiFragment.ARG_PASSWORD");
        }
        AnalyticsUtil.k(this.f21250o, null, "not_connected_to_home_wifi");
        Ad();
        return this.f21518b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onEventMainThread(cn.g gVar) {
        r.e("ConnectToYourWifiFragment", "deviceListChangedEvent: " + gVar.b() + ", " + gVar.a().getDeviceAddress());
        DeviceContext deviceContextA = gVar.a();
        DeviceListEvent deviceListEventB = gVar.b();
        if (gVar.c() == DeviceListType.DISCOVERED) {
            int i11 = d.f21257a[deviceListEventB.ordinal()];
            if (i11 == 1 || i11 == 2) {
                DeviceContext deviceContext = this.f21250o;
                if (deviceContext != null && DeviceType.getDeviceTypeFrom(deviceContext) == DeviceType.EXTENDER_SMART_PLUG) {
                    ((SmartREQuickSetupPresenter) ((SmartREQuickSetupActivity) this.f21251p).getPresenter()).onEventMainThread(gVar);
                    return;
                }
                if (yd(deviceContextA)) {
                    DeviceContext deviceContext2 = this.f21250o;
                    if (deviceContext2 != null && deviceContext2.getDeviceState() != null) {
                        this.f21250o.getDeviceState().setIgnoreConnectionUnavailableTracking(Boolean.FALSE);
                    }
                    Dd();
                    if (((ConfigSucceedDialogFragment) getChildFragmentManager().findFragmentByTag("ConnectToYourWifiFragment.CONFIG_SP_SUCCEED_DIALOG")) == null) {
                        new ConfigSucceedDialogFragment().show(getChildFragmentManager(), "ConnectToYourWifiFragment.CONFIG_SP_SUCCEED_DIALOG");
                    }
                }
            }
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f21517a.c().getDiscoveryManager().D();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        r.a("ConnectToYourWifiFragment", "Here the second time: " + this.f21252q);
        com.tplink.hellotp.discovery.e eVar = new com.tplink.hellotp.discovery.e();
        eVar.c(true);
        this.f21517a.c().getDiscoveryManager().C(eVar);
        Cd();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ve0.c.b().n(this);
        l.x().g(this);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ve0.c.b().s(this);
        l.x().S(this);
    }

    @Override // x7.f
    public void y3(String str) {
        if ("Connected".equals(str)) {
            Cd();
        }
    }

    @Override // x7.f
    public void Rf(String str) {
    }
}
