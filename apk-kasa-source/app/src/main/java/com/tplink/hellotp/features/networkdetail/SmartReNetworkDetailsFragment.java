package com.tplink.hellotp.features.networkdetail;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import com.tplink.hellotp.features.setup.smartre.SmartREReconfigActivity;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import u7.i;
import u7.j;
import u7.p;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class SmartReNetworkDetailsFragment extends AbstractMvpFragment<mi.b, mi.a> implements mi.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f18582q = "SmartReNetworkDetailsFragment";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f18583r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f18584s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f18585v;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AlertStyleDialogFragment f18586i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AlertStyleDialogFragment f18587k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f18588o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceContext f18589p;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartReNetworkDetailsFragment.this.Wd(WirelessBand.BAND_2G);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartReNetworkDetailsFragment.this.Wd(WirelessBand.BAND_2G);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartReNetworkDetailsFragment.this.Wd(WirelessBand.BAND_5G);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartReNetworkDetailsFragment.this.Wd(WirelessBand.BAND_5G);
        }
    }

    class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RangeExtenderDeviceState f18594a;

        e(RangeExtenderDeviceState rangeExtenderDeviceState) {
            this.f18594a = rangeExtenderDeviceState;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TextUtils.isEmpty(this.f18594a.getPassphrase2g())) {
                return;
            }
            ((TextView) ((TPFragment) SmartReNetworkDetailsFragment.this).f21518b.findViewById(i.network_password_2g)).setText(SmartReNetworkDetailsFragment.this.getString(p.network_details_network_password) + ": " + this.f18594a.getPassphrase2g());
        }
    }

    class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RangeExtenderDeviceState f18596a;

        f(RangeExtenderDeviceState rangeExtenderDeviceState) {
            this.f18596a = rangeExtenderDeviceState;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TextUtils.isEmpty(this.f18596a.getPassphrase5g())) {
                return;
            }
            ((TextView) ((TPFragment) SmartReNetworkDetailsFragment.this).f21518b.findViewById(i.network_password_5g)).setText(SmartReNetworkDetailsFragment.this.getString(p.network_details_network_password) + ": " + this.f18596a.getPassphrase5g());
        }
    }

    class g implements DialogInterface.OnClickListener {
        g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    class h implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WirelessBand f18599a;

        h(WirelessBand wirelessBand) {
            this.f18599a = wirelessBand;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            SmartReNetworkDetailsFragment.this.le(this.f18599a);
            dialogInterface.dismiss();
        }
    }

    static {
        String simpleName = SmartReNetworkDetailsFragment.class.getSimpleName();
        f18583r = simpleName + "_RECONFIGURE_BAND_DIALOG";
        f18584s = simpleName + "_CONNECT_TO_HOME_DIALOG";
        f18585v = simpleName + "_EXTRA_DEVICE_ID";
    }

    private void Od() {
        if (getArguments() != null) {
            this.f18588o = getArguments().getString(f18585v);
            this.f18589p = this.f21517a.c().z(this.f18588o);
        }
    }

    public static SmartReNetworkDetailsFragment Sd(DeviceContext deviceContext) {
        SmartReNetworkDetailsFragment smartReNetworkDetailsFragment = new SmartReNetworkDetailsFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f18585v, deviceContext.getDeviceId());
        smartReNetworkDetailsFragment.setArguments(bundle);
        return smartReNetworkDetailsFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd(WirelessBand wirelessBand) {
        if (!this.f18589p.isLocal().booleanValue()) {
            fe();
        } else if (ce()) {
            je(wirelessBand);
        } else {
            le(wirelessBand);
        }
    }

    private boolean ce() {
        String strW = l.x().w(getContext());
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) td0.b.k(this.f18589p, RangeExtenderDeviceState.class, "IOT.RANGEEXTENDER.SMARTPLUG");
        if (rangeExtenderDeviceState != null) {
            return strW.equals(rangeExtenderDeviceState.getSsid2g()) || strW.equals(rangeExtenderDeviceState.getDownlinkSsid2g()) || strW.equals(rangeExtenderDeviceState.getSsid5g()) || strW.equals(rangeExtenderDeviceState.getDownlinkSsid5g());
        }
        return false;
    }

    private boolean de(TextView textView) {
        String strTrim = textView.getText().toString().trim();
        return TextUtils.isEmpty(strTrim) || !strTrim.equals(getString(p.network_details_show_password));
    }

    private void fe() {
        if (this.f18586i == null) {
            AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getActivity());
            String string = getResources().getString(p.alert_connect_to_home_network);
            builderTc.setPositiveButton(p.button_ok_uppercase, new g());
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(null, string, builderTc);
            this.f18586i = alertStyleDialogFragmentGd;
            alertStyleDialogFragmentGd.setCancelable(false);
        }
        if (this.f18586i.isVisible() || !this.f21519c) {
            return;
        }
        try {
            this.f18586i.sd(getActivity(), f18584s);
        } catch (IllegalStateException e11) {
            r.b(f18582q, Log.getStackTraceString(e11));
        }
    }

    private void je(WirelessBand wirelessBand) {
        AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getActivity());
        String string = getResources().getString(p.alert_may_lose_connection);
        builderTc.setNegativeButton(p.button_cancel, (DialogInterface.OnClickListener) null);
        builderTc.setPositiveButton(p.network_details_reconfigure_edit, new h(wirelessBand));
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(null, string, builderTc);
        this.f18587k = alertStyleDialogFragmentGd;
        if (alertStyleDialogFragmentGd.isVisible() || !this.f21519c) {
            return;
        }
        try {
            this.f18587k.sd(getActivity(), f18583r);
        } catch (IllegalStateException e11) {
            r.b(f18582q, Log.getStackTraceString(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void le(WirelessBand wirelessBand) {
        startActivity(SmartREReconfigActivity.xh(getActivity(), this.f18589p.getDeviceId(), DeviceType.EXTENDER_SMART_PLUG, wirelessBand));
    }

    private void me(RangeExtenderDeviceState rangeExtenderDeviceState) {
        if (rangeExtenderDeviceState == null) {
            return;
        }
        ImageView imageView = (ImageView) this.f21518b.findViewById(i.badge_network_2g);
        ImageView imageView2 = (ImageView) this.f21518b.findViewById(i.badge_signal_2g);
        ImageView imageView3 = (ImageView) this.f21518b.findViewById(i.badge_speed_2g);
        ImageView imageView4 = (ImageView) this.f21518b.findViewById(i.action_icon_2g);
        TextView textView = (TextView) this.f21518b.findViewById(i.network_name_text_2g);
        View view = this.f21518b;
        int i11 = i.network_password_2g;
        TextView textView2 = (TextView) view.findViewById(i11);
        TextView textView3 = (TextView) this.f21518b.findViewById(i.signal_label_2g);
        TextView textView4 = (TextView) this.f21518b.findViewById(i.signal_text_2g);
        TextView textView5 = (TextView) this.f21518b.findViewById(i.speed_label_2g);
        TextView textView6 = (TextView) this.f21518b.findViewById(i.speed_text_2g);
        if (!Utils.O(rangeExtenderDeviceState.getEnabledUplink2G(), false) || TextUtils.isEmpty(rangeExtenderDeviceState.getSsid2g())) {
            textView.setText(p.network_details_not_extended);
            imageView.setImageResource(u7.h.badge_inactive_2g);
            imageView4.setImageResource(u7.h.icon_add_lt_blue);
            imageView4.setOnClickListener(new b());
            this.f21518b.findViewById(i.network_name_label_2g).setVisibility(4);
            this.f21518b.findViewById(i11).setVisibility(4);
            this.f21518b.findViewById(i.signal_layout_2g).setVisibility(8);
            this.f21518b.findViewById(i.speed_layout_2g).setVisibility(8);
        } else {
            this.f21518b.findViewById(i.network_name_label_2g).setVisibility(0);
            this.f21518b.findViewById(i11).setVisibility(0);
            this.f21518b.findViewById(i.signal_layout_2g).setVisibility(0);
            this.f21518b.findViewById(i.speed_layout_2g).setVisibility(0);
            imageView.setImageResource(u7.h.badge_active_2g);
            imageView4.setImageResource(u7.h.icon_edit);
            imageView4.setOnClickListener(new a());
            textView.setText(rangeExtenderDeviceState.getSsid2g());
            if (!de(textView2)) {
                textView2.setText(p.network_details_show_password);
            }
            if (rangeExtenderDeviceState.getConnectedUplink2G().booleanValue()) {
                imageView2.setImageResource(u7.h.wifi_badge_active);
                imageView3.setImageResource(u7.h.uplink_badge_active);
                Resources resources = getResources();
                int i12 = u7.f.black;
                textView3.setTextColor(resources.getColor(i12));
                textView4.setTextColor(getResources().getColor(i12));
                textView5.setTextColor(getResources().getColor(i12));
                textView6.setTextColor(getResources().getColor(i12));
                textView4.setText(String.valueOf(l.x().y(rangeExtenderDeviceState.getRssi2G().intValue(), 101)) + "%");
            } else {
                imageView2.setImageResource(u7.h.wifi_badge_inactive);
                imageView3.setImageResource(u7.h.uplink_badge_inactive);
                Resources resources2 = getResources();
                int i13 = u7.f.warm_grey;
                textView3.setTextColor(resources2.getColor(i13));
                textView4.setTextColor(getResources().getColor(i13));
                textView5.setTextColor(getResources().getColor(i13));
                textView6.setTextColor(getResources().getColor(i13));
                int i14 = p.network_details_disconnected;
                textView4.setText(i14);
                textView6.setText(i14);
            }
        }
        ImageView imageView5 = (ImageView) this.f21518b.findViewById(i.badge_network_5g);
        ImageView imageView6 = (ImageView) this.f21518b.findViewById(i.badge_signal_5g);
        ImageView imageView7 = (ImageView) this.f21518b.findViewById(i.badge_speed_5g);
        ImageView imageView8 = (ImageView) this.f21518b.findViewById(i.action_icon_5g);
        TextView textView7 = (TextView) this.f21518b.findViewById(i.network_name_text_5g);
        View view2 = this.f21518b;
        int i15 = i.network_password_5g;
        TextView textView8 = (TextView) view2.findViewById(i15);
        TextView textView9 = (TextView) this.f21518b.findViewById(i.signal_label_5g);
        TextView textView10 = (TextView) this.f21518b.findViewById(i.signal_text_5g);
        TextView textView11 = (TextView) this.f21518b.findViewById(i.speed_label_5g);
        TextView textView12 = (TextView) this.f21518b.findViewById(i.speed_text_5g);
        if (!Utils.O(rangeExtenderDeviceState.getEnabledUplink5G(), false) || TextUtils.isEmpty(rangeExtenderDeviceState.getSsid5g())) {
            textView7.setText(p.network_details_not_extended);
            imageView5.setImageResource(u7.h.badge_inactive_5g);
            imageView8.setImageResource(u7.h.icon_add_lt_blue);
            imageView8.setOnClickListener(new d());
            this.f21518b.findViewById(i.network_name_label_5g).setVisibility(4);
            this.f21518b.findViewById(i15).setVisibility(4);
            this.f21518b.findViewById(i.signal_layout_5g).setVisibility(8);
            this.f21518b.findViewById(i.speed_layout_5g).setVisibility(8);
            return;
        }
        this.f21518b.findViewById(i.network_name_label_5g).setVisibility(0);
        this.f21518b.findViewById(i15).setVisibility(0);
        this.f21518b.findViewById(i.signal_layout_5g).setVisibility(0);
        this.f21518b.findViewById(i.speed_layout_5g).setVisibility(0);
        imageView5.setImageResource(u7.h.badge_active_5g);
        imageView8.setImageResource(u7.h.icon_edit);
        imageView8.setOnClickListener(new c());
        textView7.setText(rangeExtenderDeviceState.getSsid5g());
        if (!de(textView8)) {
            textView8.setText(p.network_details_show_password);
        }
        if (!rangeExtenderDeviceState.getConnectedUplink5G().booleanValue()) {
            imageView6.setImageResource(u7.h.wifi_badge_inactive);
            imageView7.setImageResource(u7.h.uplink_badge_inactive);
            Resources resources3 = getResources();
            int i16 = u7.f.warm_grey;
            textView9.setTextColor(resources3.getColor(i16));
            textView10.setTextColor(getResources().getColor(i16));
            textView11.setTextColor(getResources().getColor(i16));
            textView12.setTextColor(getResources().getColor(i16));
            int i17 = p.network_details_disconnected;
            textView10.setText(i17);
            textView12.setText(i17);
            return;
        }
        imageView6.setImageResource(u7.h.wifi_badge_active);
        imageView7.setImageResource(u7.h.uplink_badge_active);
        Resources resources4 = getResources();
        int i18 = u7.f.black;
        textView9.setTextColor(resources4.getColor(i18));
        textView10.setTextColor(getResources().getColor(i18));
        textView11.setTextColor(getResources().getColor(i18));
        textView12.setTextColor(getResources().getColor(i18));
        textView10.setText(String.valueOf(l.x().y(rangeExtenderDeviceState.getRssi5G().intValue(), 101)) + "%");
    }

    private void ne(RangeExtenderDeviceState rangeExtenderDeviceState) {
        if (rangeExtenderDeviceState == null) {
            return;
        }
        View view = this.f21518b;
        int i11 = i.network_password_2g;
        TextView textView = (TextView) view.findViewById(i11);
        int i12 = p.network_details_show_password;
        textView.setText(i12);
        this.f21518b.findViewById(i11).setOnClickListener(new e(rangeExtenderDeviceState));
        View view2 = this.f21518b;
        int i13 = i.network_password_5g;
        ((TextView) view2.findViewById(i13)).setText(i12);
        this.f21518b.findViewById(i13).setOnClickListener(new f(rangeExtenderDeviceState));
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public mi.a i1() {
        return new mi.c(this.f18589p, zd0.a.t(this.f21517a), this.f21517a.c());
    }

    @Override // mi.b
    public void Qe(RangeExtenderDeviceState rangeExtenderDeviceState) {
        me(rangeExtenderDeviceState);
        ne(rangeExtenderDeviceState);
    }

    @Override // mi.b
    public void b(String str) {
        if (this.f21519c) {
            Toast.makeText(getActivity(), str, 0).show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_re_network_details, viewGroup, false);
        Od();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        DeviceContext deviceContext = this.f18589p;
        if (deviceContext == null) {
            return;
        }
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) td0.b.k(deviceContext, RangeExtenderDeviceState.class, deviceContext.getDeviceType());
        getPresenter().P6();
        me(rangeExtenderDeviceState);
        ne(rangeExtenderDeviceState);
    }

    @Override // mi.b
    public void se(int i11, int i12) {
        ((TextView) this.f21518b.findViewById(i.speed_text_2g)).setText(String.valueOf(i11 / 1000) + " Mbps");
        ((TextView) this.f21518b.findViewById(i.speed_text_5g)).setText(String.valueOf(i12 / 1000) + " Mbps");
    }
}
