package com.tplink.hellotp.features.clientlist.smartrouter.itemview;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.features.clientlist.AbstractClientItemView;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.devices.common.NetworkType;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRClientItemView extends AbstractClientItemView<SRClientItemViewModel> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f12407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f12408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f12409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f12410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f12411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Resources f12412f;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12413a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            f12413a = iArr;
            try {
                iArr[NetworkType.WIFI2G.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12413a[NetworkType.WIFI5G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12413a[NetworkType.ETHERNET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SRClientItemView(Context context) {
        super(context);
        d(context);
    }

    private int c(NetworkType networkType, boolean z11) {
        int i11 = a.f12413a[networkType.ordinal()];
        if (i11 == 1) {
            return !z11 ? h.icon_sr_2_g_badge_sm_active : h.icon_sr_2_g_badge_sm_pause;
        }
        if (i11 == 2) {
            return !z11 ? h.icon_sr_5_g_badge_sm_active : h.icon_sr_5_g_badge_sm_pause;
        }
        if (i11 != 3) {
            return 0;
        }
        return !z11 ? h.icon_sr_e_badge_sm_active : h.icon_sr_e_badge_sm_pause;
    }

    private void d(Context context) {
        this.f12412f = context.getResources();
    }

    @Override // com.tplink.hellotp.features.clientlist.AbstractClientItemView
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(SRClientItemViewModel sRClientItemViewModel) {
        this.f12407a.setText(TextUtils.a(sRClientItemViewModel.f()) ? sRClientItemViewModel.c() : sRClientItemViewModel.f());
        this.f12411e.setVisibility(0);
        if (sRClientItemViewModel.h() > 0) {
            this.f12410d.setVisibility(0);
            this.f12409c.setText(this.f12412f.getString(p.smart_router_client_details_resume_in) + SSLClient.WHITE_SPACE + TpTime.b(String.valueOf(sRClientItemViewModel.h()), getContext()));
        } else {
            this.f12410d.setVisibility(4);
        }
        if (sRClientItemViewModel.e() != null) {
            this.f12408b.setImageResource(c(sRClientItemViewModel.e(), sRClientItemViewModel.i()));
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f12407a = (TextView) findViewById(i.client_name);
        this.f12408b = (ImageView) findViewById(i.client_network_type);
        this.f12410d = findViewById(i.pause_network_panel);
        this.f12409c = (TextView) findViewById(i.pause_text_view);
        this.f12411e = findViewById(i.divider);
    }

    public SRClientItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d(context);
    }

    public SRClientItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        d(context);
    }
}
