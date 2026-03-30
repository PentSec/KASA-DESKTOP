package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.model.WirelessBand;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SetupSuccessfulDualBandDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WirelessBand f11172a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11173b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f11174c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f11175d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11176e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f11177f;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11178a;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.SetupSuccessfulDualBandDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0218a implements View.OnClickListener {
            ViewOnClickListenerC0218a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SetupSuccessfulDualBandDialogFragment.this.f11177f.qf(SetupSuccessfulDualBandDialogFragment.this.f11172a, SetupSuccessfulDualBandDialogFragment.this.f11173b);
                a.this.dismiss();
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SetupSuccessfulDualBandDialogFragment.this.f11177f.o3();
                a.this.dismiss();
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11178a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_config_succeed_dual_band);
            if (!TextUtils.isEmpty(SetupSuccessfulDualBandDialogFragment.this.f11174c)) {
                ((TextView) findViewById(i.config_status)).setText(SetupSuccessfulDualBandDialogFragment.this.f11174c);
            }
            if (!TextUtils.isEmpty(SetupSuccessfulDualBandDialogFragment.this.f11175d)) {
                ((TextView) findViewById(i.config_status_2)).setText(SetupSuccessfulDualBandDialogFragment.this.f11175d);
            }
            if (SetupSuccessfulDualBandDialogFragment.this.f11176e != -1) {
                ((ImageView) findViewById(i.device_image)).setImageResource(SetupSuccessfulDualBandDialogFragment.this.f11176e);
            }
            Button button = (Button) findViewById(i.extend_button);
            button.setOnClickListener(new ViewOnClickListenerC0218a());
            Button button2 = (Button) findViewById(i.dont_extend_button);
            button2.setOnClickListener(new b());
            if (SetupSuccessfulDualBandDialogFragment.this.f11172a == WirelessBand.BAND_2G) {
                button.setText(p.setup_success_extend_2g);
                button2.setText(p.setup_success_finish_without_2g);
            } else {
                button.setText(p.setup_success_extend_5g);
                button2.setText(p.setup_success_finish_without_5g);
            }
        }
    }

    public interface b {
        void o3();

        void qf(WirelessBand wirelessBand, String str);
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Vc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    public void Wc(int i11) {
        this.f11176e = i11;
    }

    public void Yc(String str) {
        this.f11173b = str;
    }

    public void Zc(String str) {
        this.f11174c = str;
    }

    public void cd(String str) {
        this.f11175d = str;
    }

    public void gd(WirelessBand wirelessBand) {
        this.f11172a = wirelessBand;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11177f = (b) activity;
    }
}
