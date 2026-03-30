package com.tplink.hellotp.features.clientlist.smartrouter.dialog;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.features.clientlist.smartrouter.itemview.SRClientItemViewModel;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.common.NetworkType;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRClientInfoDialog extends DialogFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f12392c = "SRClientInfoDialog";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f12393d = SRClientInfoDialog.class.getSimpleName() + " .ARGS_CLIENT_INFO";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SRClientItemViewModel f12394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f12395b;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12396a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            f12396a = iArr;
            try {
                iArr[NetworkType.ETHERNET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12396a[NetworkType.WIFI2G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12396a[NetworkType.WIFI5G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class b extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f12397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f12398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f12399c;

        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getX() >= b.this.f12398b.getLeft() && motionEvent.getX() <= b.this.f12398b.getRight() && motionEvent.getY() <= b.this.f12398b.getBottom() && motionEvent.getY() >= b.this.f12398b.getTop()) {
                    return false;
                }
                b.this.dismiss();
                return false;
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.features.clientlist.smartrouter.dialog.SRClientInfoDialog$b$b, reason: collision with other inner class name */
        class ViewOnClickListenerC0245b implements View.OnClickListener {
            ViewOnClickListenerC0245b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b.this.dismiss();
            }
        }

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SRClientInfoDialog.this.f12395b != null) {
                    b.this.dismiss();
                    SRClientInfoDialog.this.f12395b.a(SRClientInfoDialog.this.f12394a);
                }
            }
        }

        public b(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f12397a = context;
        }

        private String a(int i11) {
            return SRClientInfoDialog.this.getResources().getString(i11) + ":  ";
        }

        private void b() {
            ((TextView) findViewById(i.client_name_text)).setText(a(p.smart_router_client_details_name));
            ((TextView) findViewById(i.client_network_text)).setText(a(p.smart_router_client_details_connected_network));
            ((TextView) findViewById(i.resume_time_text)).setText(a(p.smart_router_client_details_resume_in));
            ((TextView) findViewById(i.client_mac_text)).setText(a(p.smart_router_client_details_mac_address));
            ((TextView) findViewById(i.client_ip_addr)).setText(a(p.smart_router_client_details_ip_address));
            ((TextView) findViewById(i.client_nickname_text)).setText(a(p.smart_router_client_details_client_nickname));
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_sr_client_info);
            this.f12398b = (RelativeLayout) findViewById(i.contentDialog);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(i.dialog_rootView);
            this.f12399c = relativeLayout;
            relativeLayout.setOnTouchListener(new a());
            b();
            ((TextView) findViewById(i.client_name)).setText(SRClientInfoDialog.this.f12394a.c());
            int i11 = a.f12396a[SRClientInfoDialog.this.f12394a.e().ordinal()];
            if (i11 == 1) {
                ((TextView) findViewById(i.connected_network)).setText(SRClientInfoDialog.this.getString(p.re_client_list_ethernet_title));
            } else if (i11 == 2) {
                ((TextView) findViewById(i.connected_network)).setText(SRClientInfoDialog.this.getString(p.text_two_g_label));
            } else if (i11 == 3) {
                ((TextView) findViewById(i.connected_network)).setText(SRClientInfoDialog.this.getString(p.text_five_g_label));
            }
            if (SRClientInfoDialog.this.f12394a.i()) {
                ((TextView) findViewById(i.resume_time)).setText(TpTime.b(String.valueOf(SRClientInfoDialog.this.f12394a.h()), this.f12397a));
            } else {
                findViewById(i.resume_time).setVisibility(8);
                findViewById(i.resume_time_text).setVisibility(8);
            }
            ((TextView) findViewById(i.client_mac)).setText(SRClientInfoDialog.this.f12394a.b());
            ((TextView) findViewById(i.ip_address)).setText(SRClientInfoDialog.this.f12394a.d());
            ((TextView) findViewById(i.client_nickname)).setText(!TextUtils.isEmpty(SRClientInfoDialog.this.f12394a.f()) ? SRClientInfoDialog.this.f12394a.f() : SRClientInfoDialog.this.f12394a.c());
            ((Button) findViewById(i.done_button)).setOnClickListener(new ViewOnClickListenerC0245b());
            ((Button) findViewById(i.edit_button)).setOnClickListener(new c());
        }
    }

    public interface c {
        void a(SRClientItemViewModel sRClientItemViewModel);
    }

    public static SRClientInfoDialog Pc(SRClientItemViewModel sRClientItemViewModel, c cVar) {
        SRClientInfoDialog sRClientInfoDialog = new SRClientInfoDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable(f12393d, sRClientItemViewModel);
        sRClientInfoDialog.setArguments(bundle);
        sRClientInfoDialog.Tc(cVar);
        return sRClientInfoDialog;
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Rc, reason: merged with bridge method [inline-methods] */
    public b onCreateDialog(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f12394a = (SRClientItemViewModel) arguments.getParcelable(f12393d);
        }
        b bVar = new b(getActivity());
        bVar.show();
        return bVar;
    }

    public void Tc(c cVar) {
        this.f12395b = cVar;
    }
}
