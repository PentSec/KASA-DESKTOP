package com.tplink.hellotp.fragment;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import cn.f;
import cn.g;
import com.tplink.hellotp.dialogfragment.ExitSetupDialogFragment;
import com.tplink.hellotp.dialogfragment.UnableToConneSPDialogFragment;
import com.tplink.hellotp.discovery.DeviceListType;
import com.tplink.hellotp.discovery.e;
import com.tplink.hellotp.features.setup.smartiotrouter.SRCannotFindRouterDialog;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.shared.DeviceListEvent;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.shared.TaskEnum;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.APInfo;
import u7.j;
import u7.k;
import u7.p;
import x7.i;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class SoftAPProgressFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceType f21507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f21508g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private APInfo f21509i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f21510k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Runnable f21511o;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SoftAPProgressFragment.this.f21519c) {
                r.b("SoftAPProgressFragment", "onboarding failed");
                SoftAPProgressFragment.this.ce();
            }
        }
    }

    class b implements ExitSetupDialogFragment.b {
        b() {
        }

        @Override // com.tplink.hellotp.dialogfragment.ExitSetupDialogFragment.b
        public void d() {
            SoftAPProgressFragment.this.me();
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f21516c;

        static {
            int[] iArr = new int[DeviceListEvent.values().length];
            f21516c = iArr;
            try {
                iArr[DeviceListEvent.DEVICE_ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21516c[DeviceListEvent.DEVICE_UPDATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[TaskEnum.values().length];
            f21515b = iArr2;
            try {
                iArr2[TaskEnum.CONNECT_TO_NEW_HOST.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr3 = new int[DeviceType.values().length];
            f21514a = iArr3;
            try {
                iArr3[DeviceType.IP_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21514a[DeviceType.SMART_SWITCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21514a[DeviceType.SMART_BULB.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21514a[DeviceType.SMART_PLUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21514a[DeviceType.SMART_ROUTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21514a[DeviceType.SMART_PLUG_MINI.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21514a[DeviceType.EXTENDER_SMART_PLUG.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public interface d {
        void Y5(DeviceContext deviceContext);
    }

    private void Ad() {
        if (getArguments() != null) {
            String string = getArguments().getString("SoftAPProgressFragment.EXTRA_DEVICE_TYPE", null);
            if (!TextUtils.isEmpty(string)) {
                this.f21507f = DeviceType.fromValue(string);
            }
            if (getArguments().containsKey("SoftAPProgressFragment.EXTRA_DEVICE_MODEL")) {
                this.f21508g = getArguments().getString("SoftAPProgressFragment.EXTRA_DEVICE_MODEL");
            }
            if (getArguments().containsKey("SoftAPProgressFragment.EXTRA_APINFO")) {
                this.f21509i = (APInfo) getArguments().getSerializable("SoftAPProgressFragment.EXTRA_APINFO");
            }
        }
    }

    private boolean Cd() {
        return !i.u().q().r();
    }

    private boolean Dd() {
        int i11;
        int i12;
        String strW = l.x().w(getActivity());
        int i13 = c.f21514a[this.f21507f.ordinal()];
        String str = "TP-LINK_Smart Plug_";
        String str2 = null;
        if (i13 != 1) {
            if (i13 != 2) {
                if (i13 != 3) {
                    if (i13 != 4 && i13 == 7) {
                        i12 = 19;
                        str = "TP-LINK_2G_EXT";
                        str2 = "TP-LINK_5G_EXT";
                        i11 = 19;
                    }
                    if (TextUtils.isEmpty(str2) && i12 > 0 && strW.toLowerCase().startsWith(str2) && strW.length() == i12) {
                        return true;
                    }
                    return TextUtils.isEmpty(strW) && strW.toLowerCase().startsWith(str.toLowerCase()) && strW.length() == i11;
                }
                str = "TP-LINK_Smart Bulb_";
            } else if (!TextUtils.isEmpty(strW)) {
                if (strW.toLowerCase().startsWith("TP-LINK_Smart Switch_".toLowerCase())) {
                    return strW.length() == 25;
                }
                if (strW.toLowerCase().startsWith("TP-LINK_HS210_".toLowerCase())) {
                    return strW.length() == 18;
                }
            }
        } else if (!TextUtils.isEmpty(strW)) {
            if (strW.toLowerCase().startsWith("Kasa_Camera_".toLowerCase())) {
                return strW.length() == 16;
            }
            if (strW.toLowerCase().startsWith("Kasa_Cam_".toLowerCase())) {
                return strW.length() == 13;
            }
        }
        i11 = 23;
        i12 = 0;
        if (TextUtils.isEmpty(str2)) {
        }
        if (TextUtils.isEmpty(strW)) {
        }
    }

    private boolean Ed() {
        APInfo aPInfo;
        String strW = l.x().w(getActivity());
        return (TextUtils.isEmpty(strW) || (aPInfo = this.f21509i) == null || !strW.equals(aPInfo.getSSID())) ? false : true;
    }

    public static SoftAPProgressFragment Gd(DeviceType deviceType, String str, APInfo aPInfo) {
        Bundle bundle = new Bundle();
        if (deviceType != null) {
            bundle.putString("SoftAPProgressFragment.EXTRA_DEVICE_TYPE", deviceType.getValue());
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("SoftAPProgressFragment.EXTRA_DEVICE_MODEL", str);
        }
        if (aPInfo != null) {
            bundle.putSerializable("SoftAPProgressFragment.EXTRA_APINFO", aPInfo);
        }
        SoftAPProgressFragment softAPProgressFragment = new SoftAPProgressFragment();
        softAPProgressFragment.setArguments(bundle);
        return softAPProgressFragment;
    }

    private String Ld(DeviceType deviceType) {
        switch (c.f21514a[deviceType.ordinal()]) {
            case 1:
                return getString(p.kc_obd_install_troubleshoot_popup_2nd_detail);
            case 2:
            case 5:
            case 6:
                return getString(p.smart_plug_mini_unable_to_connect_dialog_tip_message2);
            case 3:
                return getString(p.smart_bulb_unable_to_connect_dialog_tip_message2);
            case 4:
                return getString(p.smart_plug_unable_to_connect_dialog_tip_message2);
            case 7:
                return getString(p.extender_smart_plug_unable_to_connect_dialog_tip_message2);
            default:
                return "";
        }
    }

    private String Od(DeviceType deviceType) {
        return c.f21514a[deviceType.ordinal()] != 1 ? getString(p.smart_plug_mini_and_smart_bulb_unable_to_connect_dialog_tip_title2) : getString(p.kc_obd_install_troubleshoot_popup_2nd_title);
    }

    private void Sd() {
        String string = getResources().getString(p.connecting_progress_title, this.f21507f.getDisplayString(getContext()));
        String string2 = getResources().getString(p.connecting_progress_text);
        DeviceType deviceType = this.f21507f;
        if (deviceType != null) {
            int i11 = c.f21514a[deviceType.ordinal()];
            if (i11 == 1) {
                string = getString(p.connecting_progress_new_title, this.f21507f.getDisplayString(getContext()));
            } else if (i11 == 2 && this.f21508g.equalsIgnoreCase(DeviceRegistry.SmartPlug.HS210)) {
                string = getString(p.connecting_progress_new_title, this.f21507f.getDisplayString(getContext()));
                string2 = getString(p.tws_connecting_progress_message);
            }
        }
        ((TextView) this.f21518b.findViewById(u7.i.connecting_title)).setText(string);
        ((TextView) this.f21518b.findViewById(u7.i.connecting_text)).setText(string2);
    }

    private void Wd() {
        r.e("SoftAPProgressFragment", "show exit dialog");
        ExitSetupDialogFragment exitSetupDialogFragment = new ExitSetupDialogFragment();
        exitSetupDialogFragment.setCancelable(false);
        exitSetupDialogFragment.Pc(new b());
        exitSetupDialogFragment.show(getChildFragmentManager(), "SoftAPProgressFragment.TAG_EXIT_DIALOG_FRAGMENT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ce() {
        if (this.f21507f == DeviceType.SMART_ROUTER) {
            fe();
        } else {
            de();
        }
    }

    private void de() {
        if (((UnableToConneSPDialogFragment) getChildFragmentManager().findFragmentByTag("UnableToConneSPDialogFragment")) == null) {
            UnableToConneSPDialogFragment unableToConneSPDialogFragment = new UnableToConneSPDialogFragment();
            String string = getResources().getString(p.unable_to_connect_dialog_tip_title1, this.f21507f.getDisplayString(getContext()));
            String string2 = getResources().getString(p.smart_plug_unable_to_connect_dialog_tip_message1);
            String strOd = Od(this.f21507f);
            String strLd = Ld(this.f21507f);
            unableToConneSPDialogFragment.Pc(string);
            unableToConneSPDialogFragment.Lc(string2);
            unableToConneSPDialogFragment.Tc(strOd);
            unableToConneSPDialogFragment.Rc(strLd);
            unableToConneSPDialogFragment.show(getChildFragmentManager(), "UnableToConneSPDialogFragment");
        }
    }

    private void fe() {
        FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
        SRCannotFindRouterDialog sRCannotFindRouterDialog = (SRCannotFindRouterDialog) supportFragmentManager.findFragmentByTag(SRCannotFindRouterDialog.f20955b);
        if (sRCannotFindRouterDialog == null) {
            sRCannotFindRouterDialog = new SRCannotFindRouterDialog();
            sRCannotFindRouterDialog.setCancelable(false);
        }
        try {
            sRCannotFindRouterDialog.show(supportFragmentManager, SRCannotFindRouterDialog.f20955b);
        } catch (IllegalStateException e11) {
            r.c("SoftAPProgressFragment", "show unable find router failed", e11);
        }
    }

    private void le() {
        je();
        this.f21510k.postDelayed(this.f21511o, f.f2104o.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void me() {
        AnalyticsUtil.b(null, false);
    }

    private boolean yd(DeviceContext deviceContext) {
        return DeviceType.getDeviceTypeFrom(deviceContext).equals(this.f21507f);
    }

    public void je() {
        if (this.f21517a.c().getDiscoveryManager().t()) {
            return;
        }
        this.f21510k.postDelayed(this.f21511o, f.f2104o.intValue());
        e eVar = new e();
        eVar.c(true);
        r.a("SoftAPProgressFragment", "onboarding: softAP start discovery");
        this.f21517a.c().getDiscoveryManager().C(eVar);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Ad();
        Wc();
        setHasOptionsMenu(true);
        this.f21510k = new Handler();
        this.f21511o = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(k.menu_re_setup, menu);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_soft_ap_progress, viewGroup, false);
        Sd();
        return this.f21518b;
    }

    public void onEventMainThread(cn.p pVar) {
        TaskEnum taskEnum = pVar.f2163a;
        SubTaskEnum subTaskEnum = pVar.f2164b;
        StatusType statusType = pVar.f2165c;
        if (c.f21515b[taskEnum.ordinal()] != 1) {
            return;
        }
        if (subTaskEnum == SubTaskEnum.CONNECT_TO_AP) {
            if (Ed() || statusType == StatusType.SUCCESS) {
                r.a("SoftAPProgressFragment", "connect finished - connected to AP. start discovery");
                je();
                return;
            }
            return;
        }
        if (subTaskEnum == SubTaskEnum.SLEEP && l.x().F(getActivity())) {
            r.a("SoftAPProgressFragment", "connected to a network. start discovery");
            je();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getItemId();
        if (menuItem.getItemId() != u7.i.action_exit) {
            return super.onOptionsItemSelected(menuItem);
        }
        Wd();
        return true;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        r.a("SoftAPProgressFragment", "onboarding: SoftAP stop discovery");
        this.f21517a.c().getDiscoveryManager().D();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        r.e("SoftAPProgressFragment", "onResume");
        if (this.f21507f == DeviceType.SMART_ROUTER) {
            le();
            return;
        }
        boolean z11 = !Cd();
        if (sd()) {
            if (z11 && Ed()) {
                je();
                return;
            } else if (z11) {
                ce();
                return;
            }
        }
        if (Cd()) {
            return;
        }
        if (z11 && Dd()) {
            je();
        } else {
            ce();
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        r.e("SoftAPProgressFragment", "on start");
        ve0.c.b().n(this);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        r.e("SoftAPProgressFragment", "on stop");
        if (ve0.c.b().g(this)) {
            ve0.c.b().s(this);
        }
        this.f21510k.removeCallbacks(this.f21511o);
        super.onStop();
    }

    public void onEventMainThread(g gVar) {
        r.e("SoftAPProgressFragment", "deviceListChangedEvent: " + gVar.b() + ", " + gVar.a().getDeviceAddress());
        DeviceContext deviceContextA = gVar.a();
        DeviceListEvent deviceListEventB = gVar.b();
        if (gVar.c() == DeviceListType.DISCOVERED) {
            int i11 = c.f21516c[deviceListEventB.ordinal()];
            if (i11 == 1 || i11 == 2) {
                String strV = l.x().v(getActivity().getApplicationContext());
                if (td0.b.h0(deviceContextA.getDeviceAddress(), strV) && yd(deviceContextA)) {
                    r.a("SoftAPProgressFragment", "mac address matches: " + strV);
                    if (ve0.c.b().g(this)) {
                        ve0.c.b().s(this);
                    }
                    this.f21510k.removeCallbacks(this.f21511o);
                    if (getActivity() instanceof d) {
                        ((d) getActivity()).Y5(deviceContextA.m129clone());
                    }
                    getActivity().finish();
                    return;
                }
                r.a("SoftAPProgressFragment", "mac address not match: " + strV + " and " + deviceContextA.getDeviceAddress());
            }
        }
    }
}
