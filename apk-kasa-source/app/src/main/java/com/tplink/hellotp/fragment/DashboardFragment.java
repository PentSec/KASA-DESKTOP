package com.tplink.hellotp.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import cn.q;
import com.tplink.hellotp.activity.LocationAssistantActivity;
import com.tplink.hellotp.activity.REDetailActivity;
import com.tplink.hellotp.activity.RENetworkDetailsActivity;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.dialogfragment.REDisconnectedFromRouterDialogFragment;
import com.tplink.hellotp.model.ClientInfo;
import com.tplink.hellotp.model.NetworkType;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.shared.ValueEnum;
import com.tplink.hellotp.util.r;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DashboardFragment extends TPFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Timer f21259g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TimerTask f21260i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f21258f = new Handler();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f21261k = 60000;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r.e("DashboardFragment", "Set Down link timed out.");
            DashboardFragment.this.f21517a.q().z();
            DashboardFragment.this.Ed();
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ REDisconnectedFromRouterDialogFragment f21263a;

        b(REDisconnectedFromRouterDialogFragment rEDisconnectedFromRouterDialogFragment) {
            this.f21263a = rEDisconnectedFromRouterDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DashboardFragment.this.startActivity(new Intent(DashboardFragment.this.getActivity(), (Class<?>) RENetworkDetailsActivity.class));
            this.f21263a.dismiss();
        }
    }

    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActionDialogFragment f21265a;

        c(ActionDialogFragment actionDialogFragment) {
            this.f21265a = actionDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DashboardFragment.this.de(Boolean.valueOf(!((Boolean) DashboardFragment.this.f21518b.findViewById(u7.i.device_switch).getTag()).booleanValue()));
            this.f21265a.dismiss();
        }
    }

    class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActionDialogFragment f21267a;

        d(ActionDialogFragment actionDialogFragment) {
            this.f21267a = actionDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean zBooleanValue = ((Boolean) DashboardFragment.this.f21518b.findViewById(u7.i.device_switch).getTag()).booleanValue();
            if (!zBooleanValue) {
                DashboardFragment.this.de(Boolean.valueOf(!zBooleanValue));
            }
            DashboardFragment.this.startActivity(new Intent(DashboardFragment.this.getActivity(), (Class<?>) LocationAssistantActivity.class));
            this.f21267a.dismiss();
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f21270b;

        static {
            int[] iArr = new int[ValueEnum.values().length];
            f21270b = iArr;
            try {
                iArr[ValueEnum.SIGNAL_DEVICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[SubTaskEnum.values().length];
            f21269a = iArr2;
            try {
                iArr2[SubTaskEnum.GET_DOWNLINK_INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21269a[SubTaskEnum.GET_CLIENT_LIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21269a[SubTaskEnum.GET_DEVICE_NAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21269a[SubTaskEnum.SET_2G_DOWNLINK_ONOFF.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21269a[SubTaskEnum.SET_5G_DOWNLINK_ONOFF.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DashboardFragment.this.startActivity(new Intent(DashboardFragment.this.getActivity(), (Class<?>) RENetworkDetailsActivity.class));
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DashboardFragment.this.Sd();
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((REDetailActivity) DashboardFragment.this.getActivity()).yh("REDetailActivity.TAG_RE_CLIENTS_LIST_FRAGMENT", null);
        }
    }

    class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DashboardFragment.this.getActivity().onBackPressed();
        }
    }

    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((REDetailActivity) DashboardFragment.this.getActivity()).yh("REDetailActivity.TAG_SETTINGS_FRAGMENT", null);
        }
    }

    class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View view2 = DashboardFragment.this.f21518b;
            int i11 = u7.i.device_switch;
            if (view2.findViewById(i11).getTag() != null) {
                boolean zBooleanValue = ((Boolean) DashboardFragment.this.f21518b.findViewById(i11).getTag()).booleanValue();
                if (!DashboardFragment.this.f21517a.l().W()) {
                    DashboardFragment dashboardFragment = DashboardFragment.this;
                    dashboardFragment.pd(dashboardFragment.getString(p.setup_config_in_progress_title), DashboardFragment.this.getString(p.setup_config_in_progress), "DashboardFragment.TAG_INFO_DIALOG");
                } else if (zBooleanValue) {
                    DashboardFragment.this.ne();
                } else {
                    DashboardFragment.this.de(Boolean.valueOf(!zBooleanValue));
                }
            }
        }
    }

    class l implements View.OnClickListener {
        l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DashboardFragment.this.Sd();
        }
    }

    class m implements View.OnClickListener {
        m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DashboardFragment.this.Sd();
        }
    }

    class n implements View.OnClickListener {
        n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DashboardFragment.this.le();
        }
    }

    private class o extends TimerTask {
        private o() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            DashboardFragment.this.f21517a.q().z();
        }

        /* synthetic */ o(DashboardFragment dashboardFragment, f fVar) {
            this();
        }
    }

    private void Dd() {
        if (((REDetailActivity) getActivity()).getSupportActionBar() != null) {
            ((REDetailActivity) getActivity()).getSupportActionBar().hide();
            r.e("DashboardFragment", "Hide Action Bar");
        }
    }

    private void De() {
        String strOptString = this.f21517a.l().f21717r.optString("KEY_DEVICE_NAME", "");
        if (TextUtils.isEmpty(strOptString)) {
            r.e("DashboardFragment", "unable to update device name");
        } else {
            ((TextView) this.f21518b.findViewById(u7.i.re_name)).setText(strOptString);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ed() {
        View view = this.f21518b;
        if (view == null) {
            return;
        }
        view.findViewById(u7.i.switch_progress).setVisibility(8);
        this.f21518b.findViewById(u7.i.device_switch).setVisibility(0);
    }

    private void Fe() {
        String string;
        int iIntValue = this.f21517a.l().getLocationManager().getSignalStrength().intValue();
        String lastLocationState = this.f21517a.l().getLastLocationState();
        if (iIntValue == -2) {
            Le();
            return;
        }
        if (iIntValue > 0) {
            if (iIntValue > 100) {
                View view = this.f21518b;
                int i11 = u7.i.position_layout;
                view.findViewById(i11).setVisibility(0);
                this.f21518b.findViewById(u7.i.network_divider).setVisibility(4);
                ((TextView) this.f21518b.findViewById(u7.i.position_desc)).setText(p.re_device_detail_poor_signal);
                ((ImageView) this.f21518b.findViewById(u7.i.position_image_view)).setImageResource(u7.h.icon_location_assistant);
                this.f21518b.findViewById(i11).setOnClickListener(new l());
                string = getString(p.dash_status_strong_title);
            } else if (iIntValue < 60) {
                View view2 = this.f21518b;
                int i12 = u7.i.position_layout;
                view2.findViewById(i12).setVisibility(0);
                this.f21518b.findViewById(u7.i.network_divider).setVisibility(4);
                ((TextView) this.f21518b.findViewById(u7.i.position_desc)).setText(p.re_device_detail_poor_signal);
                ((ImageView) this.f21518b.findViewById(u7.i.position_image_view)).setImageResource(u7.h.icon_location_assistant);
                this.f21518b.findViewById(i12).setOnClickListener(new m());
                string = getString(p.dash_status_weak_title);
            } else {
                this.f21518b.findViewById(u7.i.position_layout).setVisibility(8);
                this.f21518b.findViewById(u7.i.network_divider).setVisibility(0);
            }
            if (TextUtils.isEmpty(lastLocationState) && string.equals(lastLocationState)) {
                this.f21518b.findViewById(u7.i.position_layout).setVisibility(8);
                this.f21518b.findViewById(u7.i.network_divider).setVisibility(0);
                return;
            }
        }
        r.e("DashboardFragment", "Signal not available");
        string = "";
        if (TextUtils.isEmpty(lastLocationState)) {
        }
    }

    private void Gd(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            r.f("DashboardFragment", "get client list success");
            xe();
        } else {
            r.f("DashboardFragment", "get client list error: " + str);
        }
    }

    private void Ke() {
        org.json.b bVar = this.f21517a.l().f21717r;
        boolean zOptBoolean = bVar.optBoolean("KEY_DOWNLINK_2G_ENABLED", false);
        boolean zOptBoolean2 = bVar.optBoolean("KEY_DOWNLINK_5G_ENABLED", false);
        View viewFindViewById = this.f21518b.findViewById(u7.i.down_link_info_panel);
        if (!zOptBoolean && !zOptBoolean2) {
            ImageView imageView = (ImageView) this.f21518b.findViewById(u7.i.device_switch);
            imageView.setImageResource(u7.h.icon_wifi_off);
            imageView.setTag(Boolean.FALSE);
            Ed();
            viewFindViewById.findViewById(u7.i.down_link_panel_2_g_enable).setVisibility(8);
            viewFindViewById.findViewById(u7.i.down_link_panel_2_g_disable).setVisibility(0);
            viewFindViewById.findViewById(u7.i.down_link_panel_5_g_enable).setVisibility(8);
            viewFindViewById.findViewById(u7.i.down_link_panel_5_g_disable).setVisibility(0);
            return;
        }
        fe();
        Ed();
        if (zOptBoolean) {
            viewFindViewById.findViewById(u7.i.down_link_panel_2_g_enable).setVisibility(0);
            viewFindViewById.findViewById(u7.i.down_link_panel_2_g_disable).setVisibility(8);
            ((TextView) viewFindViewById.findViewById(u7.i.down_link_2_g_name)).setText(bVar.optString("KEY_DOWNLINK_2G_SSID", ""));
            Le();
        } else {
            viewFindViewById.findViewById(u7.i.down_link_panel_2_g_enable).setVisibility(8);
            viewFindViewById.findViewById(u7.i.down_link_panel_2_g_disable).setVisibility(0);
        }
        if (!zOptBoolean2) {
            viewFindViewById.findViewById(u7.i.down_link_panel_5_g_enable).setVisibility(8);
            viewFindViewById.findViewById(u7.i.down_link_panel_5_g_disable).setVisibility(0);
        } else {
            viewFindViewById.findViewById(u7.i.down_link_panel_5_g_enable).setVisibility(0);
            viewFindViewById.findViewById(u7.i.down_link_panel_5_g_disable).setVisibility(8);
            ((TextView) viewFindViewById.findViewById(u7.i.down_link_5_g_name)).setText(bVar.optString("KEY_DOWNLINK_5G_SSID", ""));
            Le();
        }
    }

    private void Ld(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            r.f("DashboardFragment", "get device name success");
            De();
        } else {
            r.f("DashboardFragment", "get device name error: " + str);
        }
    }

    private void Le() {
        org.json.b bVar = this.f21517a.l().f21717r;
        boolean zOptBoolean = bVar.optBoolean("KEY_UPLINK_2G_IS_CONNECTED", false);
        boolean zOptBoolean2 = bVar.optBoolean("KEY_UPLINK_5G_IS_CONNECTED", false);
        boolean zY = this.f21517a.l().Y();
        boolean Z = this.f21517a.l().Z();
        if ((!zY && !Z) || zOptBoolean || zOptBoolean2) {
            return;
        }
        View view = this.f21518b;
        int i11 = u7.i.position_layout;
        view.findViewById(i11).setVisibility(0);
        this.f21518b.findViewById(u7.i.network_divider).setVisibility(4);
        ((TextView) this.f21518b.findViewById(u7.i.position_desc)).setText(p.dash_status_disconnected);
        ((ImageView) this.f21518b.findViewById(u7.i.position_image_view)).setImageResource(u7.h.icon_disconnected_icn);
        this.f21518b.findViewById(i11).setOnClickListener(new n());
    }

    private void Od(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            r.f("DashboardFragment", "get downlink success");
            Ke();
            ce();
        } else {
            r.f("DashboardFragment", "get downlink error: " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Sd() {
        if (((Boolean) this.f21518b.findViewById(u7.i.device_switch).getTag()).booleanValue()) {
            startActivity(new Intent(getActivity(), (Class<?>) LocationAssistantActivity.class));
        } else {
            pe();
        }
    }

    private void Wd(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            r.f("DashboardFragment", "set DownLink on/off success");
            return;
        }
        r.f("DashboardFragment", "set DownLink on/off error" + str);
        Toast.makeText(getActivity(), "Switch downlink failed." + str, 0).show();
    }

    private void ce() {
        zd0.a aVarT = zd0.a.t(this.f21517a);
        org.json.b bVar = this.f21517a.l().f21717r;
        aVarT.y0(bVar.optString("KEY_DOWNLINK_2G_BSSID", ""), bVar.optString("KEY_DOWNLINK_2G_SSID", ""));
        aVarT.y0(bVar.optString("KEY_DOWNLINK_5G_BSSID", ""), bVar.optString("KEY_DOWNLINK_5G_SSID", ""));
        if (this.f21517a.l().Y()) {
            aVarT.O0(bVar.optString("KEY_DOWNLINK_2G_BSSID", ""), bVar.optString("KEY_UPLINK_2G_SSID", ""));
        }
        if (this.f21517a.l().Z()) {
            aVarT.O0(bVar.optString("KEY_DOWNLINK_5G_BSSID", ""), bVar.optString("KEY_UPLINK_5G_SSID", ""));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de(Boolean bool) {
        r.e("DashboardFragment", "Set down link" + bool.toString());
        re();
        me();
        this.f21517a.q().setDownlinkOnOffRangeExtender(bool);
    }

    private void fe() {
        org.json.b bVar = this.f21517a.l().f21717r;
        boolean zOptBoolean = bVar.optBoolean("KEY_DOWNLINK_2G_ENABLED", false);
        boolean zOptBoolean2 = bVar.optBoolean("KEY_DOWNLINK_5G_ENABLED", false);
        String strOptString = bVar.optString("KEY_DOWNLINK_2G_SSID", "");
        String strOptString2 = bVar.optString("KEY_DOWNLINK_5G_SSID", "");
        if (zOptBoolean && !strOptString.equals("TP-LINK_2G_EXT") && !strOptString.equals("")) {
            ImageView imageView = (ImageView) this.f21518b.findViewById(u7.i.device_switch);
            imageView.setImageResource(u7.h.icon_wifi_on);
            imageView.setTag(Boolean.TRUE);
        } else if (!zOptBoolean2 || strOptString2.equals("TP-LINK_5G_EXT") || strOptString2.equals("")) {
            ImageView imageView2 = (ImageView) this.f21518b.findViewById(u7.i.device_switch);
            imageView2.setImageResource(u7.h.icon_wifi_off);
            imageView2.setTag(Boolean.FALSE);
        } else {
            ImageView imageView3 = (ImageView) this.f21518b.findViewById(u7.i.device_switch);
            imageView3.setImageResource(u7.h.icon_wifi_on);
            imageView3.setTag(Boolean.TRUE);
        }
    }

    private void je() {
        this.f21518b.findViewById(u7.i.down_link_info_panel).setOnClickListener(new f());
        this.f21518b.findViewById(u7.i.position_layout).setOnClickListener(new g());
        this.f21518b.findViewById(u7.i.client_layout).setOnClickListener(new h());
        View viewFindViewById = this.f21518b.findViewById(u7.i.re_device_action_bar);
        viewFindViewById.findViewById(u7.i.back_btn).setOnClickListener(new i());
        viewFindViewById.findViewById(u7.i.oper_btn).setOnClickListener(new j());
        this.f21518b.findViewById(u7.i.device_switch).setOnClickListener(new k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void le() {
        r.e("DashboardFragment", "show disconnected from router dialog");
        REDisconnectedFromRouterDialogFragment rEDisconnectedFromRouterDialogFragment = new REDisconnectedFromRouterDialogFragment();
        rEDisconnectedFromRouterDialogFragment.Pc(new b(rEDisconnectedFromRouterDialogFragment));
        rEDisconnectedFromRouterDialogFragment.show(getChildFragmentManager(), "DashboardFragment.TAG_RE_DISCONNECTED_DIALOG_FRAGMENT");
    }

    private void me() {
        View view = this.f21518b;
        if (view == null) {
            return;
        }
        view.findViewById(u7.i.switch_progress).setVisibility(0);
        this.f21518b.findViewById(u7.i.device_switch).setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ne() {
        r.e("DashboardFragment", "show turn on/off dialog fragment");
        ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(p.re_device_detail_turn_off_title));
        actionDialogFragment.Pc(p.re_device_detail_turn_off);
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Lc(new c(actionDialogFragment));
        actionDialogFragment.show(getChildFragmentManager(), "DashboardFragment.TAG_RE_TURN_ON_OFF_DIALOG_FRAGMENT");
    }

    private void pe() {
        r.e("DashboardFragment", "show turn on extended network dialog");
        ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(p.re_device_detail_turn_on_title));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.re_device_detail_turn_on_desc));
        actionDialogFragment.Pc(p.re_device_detail_turn_on);
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Lc(new d(actionDialogFragment));
        actionDialogFragment.show(getChildFragmentManager(), "DashboardFragment.TAG_RE_TURN_ON_LOCATION_ASSISTANT_DIALOG_FRAGMENT");
    }

    private void re() {
        this.f21258f.postDelayed(new a(), 20000L);
    }

    private void ve(boolean z11) {
        f fVar = null;
        if (z11) {
            this.f21259g = new Timer();
            o oVar = new o(this, fVar);
            this.f21260i = oVar;
            Timer timer = this.f21259g;
            int i11 = this.f21261k;
            timer.schedule(oVar, i11, i11);
            return;
        }
        Timer timer2 = this.f21259g;
        if (timer2 != null) {
            timer2.cancel();
            this.f21259g.purge();
            this.f21259g = null;
        }
        TimerTask timerTask = this.f21260i;
        if (timerTask != null) {
            timerTask.cancel();
            this.f21260i = null;
        }
    }

    private void xe() {
        List<ClientInfo> connectedClients = this.f21517a.l().getConnectedClients();
        if (connectedClients == null) {
            this.f21518b.findViewById(u7.i.client_layout).setVisibility(0);
            ((TextView) this.f21518b.findViewById(u7.i.clients_num)).setText(String.valueOf(String.valueOf(0)));
            return;
        }
        this.f21518b.findViewById(u7.i.client_layout).setVisibility(0);
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < connectedClients.size(); i13++) {
            ClientInfo clientInfo = connectedClients.get(i13);
            if (clientInfo.getNetworkType() == NetworkType.NETWORK_2G) {
                i11++;
            } else if (clientInfo.getNetworkType() == NetworkType.NETWORK_5G) {
                i12++;
            }
        }
        ((TextView) this.f21518b.findViewById(u7.i.clients_num)).setText(String.valueOf(i11 + i12));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(u7.j.fragment_re_device, viewGroup, false);
        je();
        return this.f21518b;
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("DashboardFragment", "on event");
        StatusType statusType = pVar.f2165c;
        String str = pVar.f2166d;
        int i11 = e.f21269a[pVar.f2164b.ordinal()];
        if (i11 == 1) {
            Od(statusType, str);
            return;
        }
        if (i11 == 2) {
            Gd(statusType, str);
            return;
        }
        if (i11 == 3) {
            Ld(statusType, str);
        } else if (i11 == 4) {
            Wd(statusType, str);
        } else {
            if (i11 != 5) {
                return;
            }
            Wd(statusType, str);
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        De();
        Fe();
        Ke();
        xe();
        Dd();
        this.f21517a.q().z();
        ve(true);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f21517a.q().getAccessControlInfo();
        ve0.c.b().n(this);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ve(false);
        ve0.c.b().s(this);
    }

    public void onEventMainThread(q qVar) {
        if (e.f21270b[qVar.f2167a.ordinal()] != 1) {
            return;
        }
        Fe();
    }
}
