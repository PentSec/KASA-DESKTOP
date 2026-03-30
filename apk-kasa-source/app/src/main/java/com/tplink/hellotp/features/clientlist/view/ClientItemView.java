package com.tplink.hellotp.features.clientlist.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.common.NetworkType;
import u7.h;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class ClientItemView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextView f12448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f12449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f12450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ImageView f12451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    View f12452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ClientViewModel f12453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Context f12454g;

    public ClientItemView(Context context) {
        super(context);
        b(context);
    }

    private void b(Context context) {
        this.f12454g = context;
    }

    public void a(ClientViewModel clientViewModel) {
        this.f12453f = clientViewModel;
        this.f12448a.setText(clientViewModel.getHostname());
        this.f12449b.setText(String.valueOf(clientViewModel.getLinkSpeed().intValue() / 1000) + " Mbps");
        this.f12450c.setText(TpTime.b(String.valueOf(clientViewModel.getConnTime()), this.f12454g));
        this.f12451d.setImageResource(clientViewModel.getNetworkType().equals(NetworkType.WIFI2G) ? h.icon_2_g_badge_sm_active : h.icon_5_g_badge_sm_active);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f12448a = (TextView) findViewById(i.device_name);
        this.f12449b = (TextView) findViewById(i.uplink_speed);
        this.f12450c = (TextView) findViewById(i.connect_time);
        this.f12451d = (ImageView) findViewById(i.device_band_badge);
        this.f12452e = findViewById(i.root_view);
    }

    public ClientItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context);
    }

    public ClientItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        b(context);
    }
}
