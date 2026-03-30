package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import com.tplink.common.g;
import com.tplink.hellotp.model.AccessCtlInfo;
import com.tplink.hellotp.model.ClientInfo;
import com.tplink.hellotp.model.NetworkType;
import com.tplink.smarthome.model.TpTime;
import java.util.Iterator;
import java.util.List;
import u7.j;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class REClientDetailsDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f11110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f11111b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ClientInfo f11112c;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11113a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            f11113a = iArr;
            try {
                iArr[NetworkType.NETWORK_ETHERNET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11113a[NetworkType.NETWORK_2G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11113a[NetworkType.NETWORK_5G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public class b extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        View f11115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        View f11116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private View.OnClickListener f11117d;

        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getX() >= b.this.f11115b.getLeft() && motionEvent.getX() <= b.this.f11115b.getRight() && motionEvent.getY() <= b.this.f11115b.getBottom() && motionEvent.getY() >= b.this.f11115b.getTop()) {
                    return false;
                }
                b.this.dismiss();
                return false;
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.REClientDetailsDialogFragment$b$b, reason: collision with other inner class name */
        class ViewOnClickListenerC0212b implements View.OnClickListener {
            ViewOnClickListenerC0212b() {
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
                if (!REClientDetailsDialogFragment.this.f11110a.l().U() || !REClientDetailsDialogFragment.this.f11110a.l().V()) {
                    b bVar = b.this;
                    Toast.makeText(bVar.f11114a, REClientDetailsDialogFragment.this.getString(p.re_client_list_cannot_block_in_white_list_mode), 1).show();
                } else if (b.this.b()) {
                    b.this.dismiss();
                    REClientDetailsDialogFragment.this.f11111b.y1();
                } else {
                    b.this.dismiss();
                    if (REClientDetailsDialogFragment.this.f11111b != null) {
                        REClientDetailsDialogFragment.this.f11111b.Eb(REClientDetailsDialogFragment.this.f11112c);
                    }
                }
            }
        }

        public b(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11117d = new c();
            this.f11114a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b() {
            List<AccessCtlInfo> whiteList = REClientDetailsDialogFragment.this.f11110a.l().getWhiteList();
            if (whiteList != null) {
                Iterator<AccessCtlInfo> it = whiteList.iterator();
                while (it.hasNext()) {
                    if (it.next().getMacAddr().equals(REClientDetailsDialogFragment.this.f11112c.getMacAddress())) {
                        return true;
                    }
                }
            }
            return REClientDetailsDialogFragment.this.f11112c.getMacAddress().equalsIgnoreCase(g.a(this.f11114a));
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_re_block_client);
            this.f11115b = (RelativeLayout) findViewById(u7.i.contentDialog);
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(u7.i.dialog_rootView);
            this.f11116c = relativeLayout;
            relativeLayout.setOnTouchListener(new a());
            ((TextView) findViewById(u7.i.client_name)).setText(REClientDetailsDialogFragment.this.f11112c.getHostName());
            int i11 = a.f11113a[REClientDetailsDialogFragment.this.f11112c.getNetworkType().ordinal()];
            if (i11 == 1) {
                ((TextView) findViewById(u7.i.connected_network)).setText(REClientDetailsDialogFragment.this.getString(p.re_client_list_ethernet_title));
            } else if (i11 == 2) {
                ((TextView) findViewById(u7.i.connected_network)).setText(REClientDetailsDialogFragment.this.getString(p.text_two_g_label));
            } else if (i11 == 3) {
                ((TextView) findViewById(u7.i.connected_network)).setText(REClientDetailsDialogFragment.this.getString(p.text_five_g_label));
            }
            ((TextView) findViewById(u7.i.client_up_time)).setText(TpTime.b(REClientDetailsDialogFragment.this.f11112c.getConnTime(), this.f11114a));
            ((TextView) findViewById(u7.i.client_connection_speed)).setText(REClientDetailsDialogFragment.this.f11112c.getLinkSpeed() + " Mbps");
            ((TextView) findViewById(u7.i.client_mac)).setText(REClientDetailsDialogFragment.this.f11112c.getMacAddress());
            ((TextView) findViewById(u7.i.ip_address)).setText(REClientDetailsDialogFragment.this.f11112c.getIpAddress());
            findViewById(u7.i.dialog_exit_image_view).setOnClickListener(new ViewOnClickListenerC0212b());
            ((Button) findViewById(u7.i.block_button)).setOnClickListener(this.f11117d);
        }
    }

    public interface c {
        void Eb(ClientInfo clientInfo);

        void y1();
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Pc, reason: merged with bridge method [inline-methods] */
    public b onCreateDialog(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f11112c = (ClientInfo) arguments.getSerializable("REClientDetailsDialogFragment.ARGS_CLIENT_INFO");
        }
        b bVar = new b(getActivity());
        bVar.show();
        return bVar;
    }

    public void Rc(c cVar) {
        this.f11111b = cVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11110a = i.u();
    }
}
