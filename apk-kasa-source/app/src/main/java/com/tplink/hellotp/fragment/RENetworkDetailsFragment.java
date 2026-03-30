package com.tplink.hellotp.fragment;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.activity.REReconfigActivity;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.TaskEnum;
import com.tplink.hellotp.util.r;
import u7.p;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class RENetworkDetailsFragment extends TPFragment {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21421a;

        static {
            int[] iArr = new int[TaskEnum.values().length];
            f21421a = iArr;
            try {
                iArr[TaskEnum.GET_NETWORK_DETAILS_INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RENetworkDetailsFragment.this.Cd(WirelessBand.BAND_2G);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RENetworkDetailsFragment.this.Cd(WirelessBand.BAND_5G);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!RENetworkDetailsFragment.this.f21517a.l().W()) {
                RENetworkDetailsFragment rENetworkDetailsFragment = RENetworkDetailsFragment.this;
                rENetworkDetailsFragment.pd(rENetworkDetailsFragment.getString(p.setup_config_in_progress_title), RENetworkDetailsFragment.this.getString(p.setup_config_in_progress), "RENetworkDetailsFragment.TAG_INFO_DIALOG");
            } else if (RENetworkDetailsFragment.this.Gd()) {
                RENetworkDetailsFragment.this.Cd(WirelessBand.BAND_2G);
            } else {
                RENetworkDetailsFragment.this.Wd(WirelessBand.BAND_2G);
            }
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RENetworkDetailsFragment.this.f21517a.l().W()) {
                RENetworkDetailsFragment.this.Cd(WirelessBand.BAND_2G);
            } else {
                RENetworkDetailsFragment rENetworkDetailsFragment = RENetworkDetailsFragment.this;
                rENetworkDetailsFragment.pd(rENetworkDetailsFragment.getString(p.setup_config_in_progress_title), RENetworkDetailsFragment.this.getString(p.setup_config_in_progress), "RENetworkDetailsFragment.TAG_INFO_DIALOG");
            }
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!RENetworkDetailsFragment.this.f21517a.l().W()) {
                RENetworkDetailsFragment rENetworkDetailsFragment = RENetworkDetailsFragment.this;
                rENetworkDetailsFragment.pd(rENetworkDetailsFragment.getString(p.setup_config_in_progress_title), RENetworkDetailsFragment.this.getString(p.setup_config_in_progress), "RENetworkDetailsFragment.TAG_INFO_DIALOG");
            } else if (RENetworkDetailsFragment.this.Ed()) {
                RENetworkDetailsFragment.this.Cd(WirelessBand.BAND_5G);
            } else {
                RENetworkDetailsFragment.this.Wd(WirelessBand.BAND_5G);
            }
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RENetworkDetailsFragment.this.Cd(WirelessBand.BAND_5G);
        }
    }

    class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WirelessBand f21428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActionDialogFragment f21429b;

        h(WirelessBand wirelessBand, ActionDialogFragment actionDialogFragment) {
            this.f21428a = wirelessBand;
            this.f21429b = actionDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RENetworkDetailsFragment.this.Cd(this.f21428a);
            this.f21429b.dismiss();
        }
    }

    class i implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ org.json.b f21431a;

        i(org.json.b bVar) {
            this.f21431a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((TextView) RENetworkDetailsFragment.this.f21518b.findViewById(u7.i.network_password_2g)).setText(RENetworkDetailsFragment.this.getString(p.network_details_network_password) + ": " + this.f21431a.optString("KEY_UPLINK_2G_PASSPHRASE", ""));
        }
    }

    class j implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ org.json.b f21433a;

        j(org.json.b bVar) {
            this.f21433a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((TextView) RENetworkDetailsFragment.this.f21518b.findViewById(u7.i.network_password_5g)).setText(RENetworkDetailsFragment.this.getString(p.network_details_network_password) + ": " + this.f21433a.optString("KEY_UPLINK_5G_PASSPHRASE", ""));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cd(WirelessBand wirelessBand) {
        org.json.b bVar = this.f21517a.l().f21717r;
        if (!this.f21517a.l().W()) {
            pd(getString(p.setup_config_in_progress_title), getString(p.setup_config_in_progress), "RENetworkDetailsFragment.TAG_INFO_DIALOG");
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) REReconfigActivity.class);
        intent.putExtra("REReconfigActivity.ARGS_WIRELESS_BAND", wirelessBand.toString());
        String strOptString = bVar.optString("KEY_DOWNLINK_2G_BSSID", "");
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = bVar.optString("KEY_DOWNLINK_5G_BSSID", "");
        }
        intent.putExtra("REReconfigActivity.ARGS_MAC_ADDRESS", strOptString);
        startActivity(intent);
    }

    private void Dd() {
        org.json.b bVar = this.f21517a.l().f21717r;
        View view = this.f21518b;
        int i11 = u7.i.network_password_2g;
        TextView textView = (TextView) view.findViewById(i11);
        int i12 = p.network_details_show_password;
        textView.setText(i12);
        this.f21518b.findViewById(i11).setOnClickListener(new i(bVar));
        View view2 = this.f21518b;
        int i13 = u7.i.network_password_5g;
        ((TextView) view2.findViewById(i13)).setText(i12);
        this.f21518b.findViewById(i13).setOnClickListener(new j(bVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ed() {
        org.json.b bVar = this.f21517a.l().f21717r;
        return bVar.optString("KEY_UPLINK_2G_ENABLED", "false").equals("true") && !TextUtils.isEmpty(bVar.optString("KEY_UPLINK_2G_SSID", ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Gd() {
        org.json.b bVar = this.f21517a.l().f21717r;
        return bVar.optString("KEY_UPLINK_5G_ENABLED", "false").equals("true") && !TextUtils.isEmpty(bVar.optString("KEY_UPLINK_5G_SSID", ""));
    }

    private boolean Ld(TextView textView) {
        String strTrim = textView.getText().toString().trim();
        return TextUtils.isEmpty(strTrim) || !strTrim.equals(getString(p.network_details_show_password));
    }

    private void Od(StatusType statusType, String str) {
        if (statusType == StatusType.SUCCESS) {
            ce();
            return;
        }
        r.b("RENetworkDetailsFragment", "Get network details info failed, status: " + statusType + ", message: " + str);
    }

    private void Sd() {
        this.f21518b.findViewById(u7.i.action_icon_2g).setOnClickListener(new b());
        this.f21518b.findViewById(u7.i.action_icon_5g).setOnClickListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd(WirelessBand wirelessBand) {
        r.e("RENetworkDetailsFragment", "show reconfigure band dialog");
        ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", getString(p.network_details_reconfigure));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", getString(p.alert_may_lose_connection));
        actionDialogFragment.Pc(p.network_details_reconfigure_edit);
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Lc(new h(wirelessBand, actionDialogFragment));
        actionDialogFragment.show(getChildFragmentManager(), "RENetworkDetailsFragment.TAG_RECONFIGURE_BAND_DIALOG");
    }

    private void ce() {
        String str;
        String str2;
        String str3;
        org.json.b bVar = this.f21517a.l().f21717r;
        if (bVar != null && bVar.has("KEY_UPLINK_2G_SSID") && bVar.has("KEY_UPLINK_5G_SSID")) {
            ImageView imageView = (ImageView) this.f21518b.findViewById(u7.i.badge_network_2g);
            ImageView imageView2 = (ImageView) this.f21518b.findViewById(u7.i.badge_signal_2g);
            ImageView imageView3 = (ImageView) this.f21518b.findViewById(u7.i.badge_speed_2g);
            ImageView imageView4 = (ImageView) this.f21518b.findViewById(u7.i.action_icon_2g);
            TextView textView = (TextView) this.f21518b.findViewById(u7.i.network_name_text_2g);
            View view = this.f21518b;
            int i11 = u7.i.network_password_2g;
            TextView textView2 = (TextView) view.findViewById(i11);
            TextView textView3 = (TextView) this.f21518b.findViewById(u7.i.signal_label_2g);
            TextView textView4 = (TextView) this.f21518b.findViewById(u7.i.signal_text_2g);
            TextView textView5 = (TextView) this.f21518b.findViewById(u7.i.speed_label_2g);
            TextView textView6 = (TextView) this.f21518b.findViewById(u7.i.speed_text_2g);
            if (!bVar.optString("KEY_UPLINK_2G_ENABLED", "false").equals("true") || TextUtils.isEmpty(bVar.optString("KEY_UPLINK_2G_SSID", ""))) {
                str = " Mbps";
                str2 = "%";
                str3 = "0";
                textView.setText(p.network_details_not_extended);
                imageView.setImageResource(u7.h.badge_inactive_2g);
                imageView4.setImageResource(u7.h.icon_add_lt_blue);
                imageView4.setOnClickListener(new e());
                this.f21518b.findViewById(u7.i.network_name_label_2g).setVisibility(4);
                this.f21518b.findViewById(i11).setVisibility(4);
                this.f21518b.findViewById(u7.i.signal_layout_2g).setVisibility(8);
                this.f21518b.findViewById(u7.i.speed_layout_2g).setVisibility(8);
            } else {
                this.f21518b.findViewById(u7.i.network_name_label_2g).setVisibility(0);
                this.f21518b.findViewById(i11).setVisibility(0);
                this.f21518b.findViewById(u7.i.signal_layout_2g).setVisibility(0);
                this.f21518b.findViewById(u7.i.speed_layout_2g).setVisibility(0);
                imageView.setImageResource(u7.h.badge_active_2g);
                imageView4.setImageResource(u7.h.icon_edit);
                imageView4.setOnClickListener(new d());
                textView.setText(bVar.optString("KEY_UPLINK_2G_SSID", ""));
                if (!Ld(textView2)) {
                    textView2.setText(p.network_details_show_password);
                }
                if (bVar.optString("KEY_UPLINK_2G_IS_CONNECTED", "false").equals("true")) {
                    imageView2.setImageResource(u7.h.wifi_badge_active);
                    imageView3.setImageResource(u7.h.uplink_badge_active);
                    Resources resources = getResources();
                    int i12 = u7.f.black;
                    textView3.setTextColor(resources.getColor(i12));
                    textView4.setTextColor(getResources().getColor(i12));
                    textView5.setTextColor(getResources().getColor(i12));
                    textView6.setTextColor(getResources().getColor(i12));
                    str3 = "0";
                    int i13 = Integer.parseInt(bVar.optString("KEY_UPLINK_2G_CONN_SPEED", str3)) / 1000;
                    int iY = l.x().y(Integer.parseInt(bVar.optString("KEY_UPLINK_2G_RSSI", str3)), 101);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(String.valueOf(iY));
                    str2 = "%";
                    sb2.append(str2);
                    textView4.setText(sb2.toString());
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(String.valueOf(i13));
                    str = " Mbps";
                    sb3.append(str);
                    textView6.setText(sb3.toString());
                } else {
                    str = " Mbps";
                    str2 = "%";
                    str3 = "0";
                    imageView2.setImageResource(u7.h.wifi_badge_inactive);
                    imageView3.setImageResource(u7.h.uplink_badge_inactive);
                    Resources resources2 = getResources();
                    int i14 = u7.f.warm_grey;
                    textView3.setTextColor(resources2.getColor(i14));
                    textView4.setTextColor(getResources().getColor(i14));
                    textView5.setTextColor(getResources().getColor(i14));
                    textView6.setTextColor(getResources().getColor(i14));
                    int i15 = p.network_details_disconnected;
                    textView4.setText(i15);
                    textView6.setText(i15);
                }
            }
            ImageView imageView5 = (ImageView) this.f21518b.findViewById(u7.i.badge_network_5g);
            ImageView imageView6 = (ImageView) this.f21518b.findViewById(u7.i.badge_signal_5g);
            ImageView imageView7 = (ImageView) this.f21518b.findViewById(u7.i.badge_speed_5g);
            ImageView imageView8 = (ImageView) this.f21518b.findViewById(u7.i.action_icon_5g);
            TextView textView7 = (TextView) this.f21518b.findViewById(u7.i.network_name_text_5g);
            View view2 = this.f21518b;
            int i16 = u7.i.network_password_5g;
            TextView textView8 = (TextView) view2.findViewById(i16);
            String str4 = str;
            TextView textView9 = (TextView) this.f21518b.findViewById(u7.i.signal_label_5g);
            String str5 = str2;
            TextView textView10 = (TextView) this.f21518b.findViewById(u7.i.signal_text_5g);
            String str6 = str3;
            TextView textView11 = (TextView) this.f21518b.findViewById(u7.i.speed_label_5g);
            TextView textView12 = (TextView) this.f21518b.findViewById(u7.i.speed_text_5g);
            if (!bVar.optString("KEY_UPLINK_5G_ENABLED", "false").equals("true") || TextUtils.isEmpty(bVar.optString("KEY_UPLINK_5G_SSID", ""))) {
                textView7.setText(p.network_details_not_extended);
                imageView5.setImageResource(u7.h.badge_inactive_5g);
                imageView8.setImageResource(u7.h.icon_add_lt_blue);
                imageView8.setOnClickListener(new g());
                this.f21518b.findViewById(u7.i.network_name_label_5g).setVisibility(4);
                this.f21518b.findViewById(i16).setVisibility(4);
                this.f21518b.findViewById(u7.i.signal_layout_5g).setVisibility(8);
                this.f21518b.findViewById(u7.i.speed_layout_5g).setVisibility(8);
                return;
            }
            this.f21518b.findViewById(u7.i.network_name_label_5g).setVisibility(0);
            this.f21518b.findViewById(i16).setVisibility(0);
            this.f21518b.findViewById(u7.i.signal_layout_5g).setVisibility(0);
            this.f21518b.findViewById(u7.i.speed_layout_5g).setVisibility(0);
            imageView5.setImageResource(u7.h.badge_active_5g);
            imageView8.setImageResource(u7.h.icon_edit);
            imageView8.setOnClickListener(new f());
            textView7.setText(bVar.optString("KEY_UPLINK_5G_SSID", ""));
            if (!Ld(textView8)) {
                textView8.setText(p.network_details_show_password);
            }
            if (!bVar.optString("KEY_UPLINK_5G_IS_CONNECTED", "false").equals("true")) {
                imageView6.setImageResource(u7.h.wifi_badge_inactive);
                imageView7.setImageResource(u7.h.uplink_badge_inactive);
                Resources resources3 = getResources();
                int i17 = u7.f.warm_grey;
                textView9.setTextColor(resources3.getColor(i17));
                textView10.setTextColor(getResources().getColor(i17));
                textView11.setTextColor(getResources().getColor(i17));
                textView12.setTextColor(getResources().getColor(i17));
                int i18 = p.network_details_disconnected;
                textView10.setText(i18);
                textView12.setText(i18);
                return;
            }
            imageView6.setImageResource(u7.h.wifi_badge_active);
            imageView7.setImageResource(u7.h.uplink_badge_active);
            Resources resources4 = getResources();
            int i19 = u7.f.black;
            textView9.setTextColor(resources4.getColor(i19));
            textView10.setTextColor(getResources().getColor(i19));
            textView11.setTextColor(getResources().getColor(i19));
            textView12.setTextColor(getResources().getColor(i19));
            int i21 = Integer.parseInt(bVar.optString("KEY_UPLINK_5G_CONN_SPEED", str6)) / 1000;
            textView10.setText(String.valueOf(l.x().y(Integer.parseInt(bVar.optString("KEY_UPLINK_5G_RSSI", str6)), 101)) + str5);
            textView12.setText(String.valueOf(i21) + str4);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(u7.j.fragment_re_network_details, viewGroup, false);
        Sd();
        ce();
        return this.f21518b;
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("RENetworkDetailsFragment", "on event: " + pVar.f2164b);
        StatusType statusType = pVar.f2165c;
        String str = pVar.f2166d;
        if (a.f21421a[pVar.f2163a.ordinal()] != 1) {
            return;
        }
        Od(statusType, str);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Dd();
        this.f21517a.q().y();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ve0.c.b().n(this);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ve0.c.b().s(this);
    }
}
