package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.features.setup.SoftAPSetupActivity;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.smarthome.model.SmartDevice;
import gm.g;
import u7.h;
import u7.j;
import u7.p;
import x7.i;
import zd0.c;

/* JADX INFO: loaded from: classes3.dex */
public class MoveYourSmartPlugDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f11033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Button f11034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    View f11035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    SmartDevice f11036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    DeviceType f11037e;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f11039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f11040c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ImageView f11041d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Button f11042e;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.MoveYourSmartPlugDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0200a implements View.OnClickListener {
            ViewOnClickListenerC0200a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent(MoveYourSmartPlugDialogFragment.this.getActivity(), (Class<?>) SoftAPSetupActivity.class);
                intent.putExtra("SoftAPSetupActivity.EXTRA_START_CONFIG", true);
                intent.putExtra("SoftAPSetupActivity.EXTRA_DEVICE_TYPE", MoveYourSmartPlugDialogFragment.this.f11037e.name());
                MoveYourSmartPlugDialogFragment.this.startActivity(intent);
                a.this.dismiss();
                MoveYourSmartPlugDialogFragment.this.getActivity().finish();
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.c();
                a.this.dismiss();
                MoveYourSmartPlugDialogFragment.this.getActivity().finish();
            }
        }

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11038a = context;
        }

        private void b() {
            MoveYourSmartPlugDialogFragment moveYourSmartPlugDialogFragment = MoveYourSmartPlugDialogFragment.this;
            String displayString = moveYourSmartPlugDialogFragment.f11037e.getDisplayString(moveYourSmartPlugDialogFragment.getActivity());
            this.f11039b.setText(String.format(MoveYourSmartPlugDialogFragment.this.getString(p.move_your_router_title), displayString));
            this.f11040c.setText(String.format(MoveYourSmartPlugDialogFragment.this.getString(p.move_your_router_highlight), displayString));
            DeviceType deviceType = MoveYourSmartPlugDialogFragment.this.f11037e;
            if (deviceType == DeviceType.SMART_BULB) {
                this.f11041d.setImageResource(h.graphic_bulb);
            } else if (deviceType == DeviceType.SMART_PLUG_MINI) {
                this.f11041d.setImageResource(h.graphic_sp_mini);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            AnalyticsUtil.b(MoveYourSmartPlugDialogFragment.this.f11036d.getDeviceContext(), false);
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_move_your_router);
            this.f11039b = (TextView) findViewById(u7.i.dialog_title_move_close);
            this.f11040c = (TextView) findViewById(u7.i.dialog_title_move_close_highlight);
            this.f11041d = (ImageView) findViewById(u7.i.dialog_title_move_close_dut_icon);
            b();
            MoveYourSmartPlugDialogFragment.this.f11034b = (Button) findViewById(u7.i.move_your_router_restart_button);
            this.f11042e = (Button) findViewById(u7.i.move_your_router_exit_button);
            MoveYourSmartPlugDialogFragment.this.f11035c = findViewById(u7.i.dialog_exit_image_view);
            MoveYourSmartPlugDialogFragment.this.f11034b.setOnClickListener(new ViewOnClickListenerC0200a());
            this.f11042e.setOnClickListener(new b());
            MoveYourSmartPlugDialogFragment.this.f11035c.setOnClickListener(new c());
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Jc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11033a = i.u();
        this.f11036d = c.i().b();
        if (activity instanceof g) {
            this.f11037e = ((g) activity).getDeviceType();
        }
    }
}
