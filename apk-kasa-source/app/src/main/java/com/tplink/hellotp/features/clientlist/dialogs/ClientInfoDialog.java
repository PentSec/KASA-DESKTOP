package com.tplink.hellotp.features.clientlist.dialogs;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.features.clientlist.view.ClientViewModel;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.common.NetworkType;
import ka.e;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ClientInfoDialog extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f12333a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ClientViewModel f12334b;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12335a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            f12335a = iArr;
            try {
                iArr[NetworkType.ETHERNET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12335a[NetworkType.WIFI2G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12335a[NetworkType.WIFI5G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class b extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f12336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f12337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f12338c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private View.OnClickListener f12339d;

        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getX() >= b.this.f12337b.getLeft() && motionEvent.getX() <= b.this.f12337b.getRight() && motionEvent.getY() <= b.this.f12337b.getBottom() && motionEvent.getY() >= b.this.f12337b.getTop()) {
                    return false;
                }
                b.this.dismiss();
                return false;
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.features.clientlist.dialogs.ClientInfoDialog$b$b, reason: collision with other inner class name */
        class ViewOnClickListenerC0242b implements View.OnClickListener {
            ViewOnClickListenerC0242b() {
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
                if (!ClientInfoDialog.this.f12334b.isAclEnabled() || !ClientInfoDialog.this.f12334b.isInBlackListMode()) {
                    b bVar = b.this;
                    Toast.makeText(bVar.f12336a, ClientInfoDialog.this.getString(p.re_client_list_cannot_block_in_white_list_mode), 1).show();
                    return;
                }
                b bVar2 = b.this;
                if (bVar2.b(ClientInfoDialog.this.f12334b.getMacAddress())) {
                    b.this.dismiss();
                    b bVar3 = b.this;
                    Toast.makeText(bVar3.f12336a, ClientInfoDialog.this.getString(p.smart_router_client_cant_block_yourself), 1).show();
                } else if (ClientInfoDialog.this.f12334b.isInWhiteList()) {
                    b.this.dismiss();
                    b bVar4 = b.this;
                    Toast.makeText(bVar4.f12336a, ClientInfoDialog.this.getString(p.re_client_list_device_in_white_list), 1).show();
                } else {
                    b.this.dismiss();
                    if (ClientInfoDialog.this.f12333a != null) {
                        ClientInfoDialog.this.f12333a.a();
                    }
                }
            }
        }

        public b(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f12339d = new c();
            this.f12336a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b(String str) {
            String strA = e.a();
            return !TextUtils.isEmpty(strA) && td0.c.s(strA).equalsIgnoreCase(td0.c.s(str));
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_re_block_client);
            this.f12337b = (RelativeLayout) findViewById(i.contentDialog);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(i.dialog_rootView);
            this.f12338c = relativeLayout;
            relativeLayout.setOnTouchListener(new a());
            ((TextView) findViewById(i.client_name)).setText(ClientInfoDialog.this.f12334b.getHostname());
            int i11 = a.f12335a[ClientInfoDialog.this.f12334b.getNetworkType().ordinal()];
            if (i11 == 1) {
                ((TextView) findViewById(i.connected_network)).setText(ClientInfoDialog.this.getString(p.re_client_list_ethernet_title));
            } else if (i11 == 2) {
                ((TextView) findViewById(i.connected_network)).setText(ClientInfoDialog.this.getString(p.text_two_g_label));
            } else if (i11 == 3) {
                ((TextView) findViewById(i.connected_network)).setText(ClientInfoDialog.this.getString(p.text_five_g_label));
            }
            ((TextView) findViewById(i.client_up_time)).setText(TpTime.b(String.valueOf(ClientInfoDialog.this.f12334b.getConnTime()), this.f12336a));
            ((TextView) findViewById(i.client_connection_speed)).setText((ClientInfoDialog.this.f12334b.getLinkSpeed().intValue() / 1000) + " Mbps");
            ((TextView) findViewById(i.client_mac)).setText(ClientInfoDialog.this.f12334b.getMacAddress());
            ((TextView) findViewById(i.ip_address)).setText(ClientInfoDialog.this.f12334b.getIpAddress());
            findViewById(i.dialog_exit_image_view).setOnClickListener(new ViewOnClickListenerC0242b());
            ((Button) findViewById(i.block_button)).setOnClickListener(this.f12339d);
        }
    }

    public interface c {
        void a();
    }

    public static ClientInfoDialog Pc(ClientViewModel clientViewModel) {
        ClientInfoDialog clientInfoDialog = new ClientInfoDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("ClientInfoDialog.ARGS_CLIENT_INFO", clientViewModel);
        clientInfoDialog.setArguments(bundle);
        return clientInfoDialog;
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Rc, reason: merged with bridge method [inline-methods] */
    public b onCreateDialog(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f12334b = (ClientViewModel) arguments.getSerializable("ClientInfoDialog.ARGS_CLIENT_INFO");
        }
        b bVar = new b(getActivity());
        bVar.show();
        return bVar;
    }

    public void Tc(c cVar) {
        this.f12333a = cVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }
}
