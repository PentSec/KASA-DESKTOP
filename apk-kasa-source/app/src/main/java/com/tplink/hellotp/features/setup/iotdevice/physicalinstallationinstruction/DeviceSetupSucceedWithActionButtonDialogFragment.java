package com.tplink.hellotp.features.setup.iotdevice.physicalinstallationinstruction;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import com.tplinkra.common.utils.Utils;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceSetupSucceedWithActionButtonDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f20860q = DeviceSetupSucceedWithActionButtonDialogFragment.class.getSimpleName() + ".EXTRA_VIEW_MODEL";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f20861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f20862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f20863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f20864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f20865e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f20866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f20867g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Button f20868i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Button f20869k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f20870o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f20871p;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceSetupSucceedWithActionButtonDialogFragment.this.f20871p != null) {
                DeviceSetupSucceedWithActionButtonDialogFragment.this.dismiss();
                DeviceSetupSucceedWithActionButtonDialogFragment.this.f20871p.a();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceSetupSucceedWithActionButtonDialogFragment.this.f20871p != null) {
                DeviceSetupSucceedWithActionButtonDialogFragment.this.dismiss();
                DeviceSetupSucceedWithActionButtonDialogFragment.this.f20871p.d();
            }
        }
    }

    public class c extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f20874a;

        public c(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f20874a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_config_succeed_with_action_button);
            setCancelable(false);
            DeviceSetupSucceedWithActionButtonDialogFragment.this.Yc();
            DeviceSetupSucceedWithActionButtonDialogFragment.this.f20866f = (TextView) findViewById(i.title_text);
            DeviceSetupSucceedWithActionButtonDialogFragment.this.f20867g = (TextView) findViewById(i.desc_view);
            DeviceSetupSucceedWithActionButtonDialogFragment.this.f20870o = (ImageView) findViewById(i.image_view);
            DeviceSetupSucceedWithActionButtonDialogFragment.this.f20868i = (Button) findViewById(i.action_button);
            DeviceSetupSucceedWithActionButtonDialogFragment.this.f20869k = (Button) findViewById(i.exit_button);
            DeviceSetupSucceedWithActionButtonDialogFragment.this.gd();
        }
    }

    public interface d {
        void a();

        void d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Yc() {
        fm.a aVar;
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = f20860q;
            if (!arguments.containsKey(str) || (aVar = (fm.a) Utils.C(arguments.getString(str), fm.a.class)) == null) {
                return;
            }
            this.f20861a = aVar.e();
            this.f20862b = aVar.b();
            this.f20863c = aVar.a();
            this.f20864d = aVar.c();
            this.f20865e = aVar.d();
        }
    }

    public static DeviceSetupSucceedWithActionButtonDialogFragment Zc(fm.a aVar, d dVar) {
        DeviceSetupSucceedWithActionButtonDialogFragment deviceSetupSucceedWithActionButtonDialogFragment = new DeviceSetupSucceedWithActionButtonDialogFragment();
        String strA0 = Utils.A0(aVar);
        Bundle bundle = new Bundle();
        bundle.putString(f20860q, strA0);
        deviceSetupSucceedWithActionButtonDialogFragment.setArguments(bundle);
        deviceSetupSucceedWithActionButtonDialogFragment.cd(dVar);
        return deviceSetupSucceedWithActionButtonDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gd() {
        if (!TextUtils.isEmpty(this.f20861a)) {
            this.f20866f.setText(this.f20861a);
        }
        if (!TextUtils.isEmpty(this.f20862b)) {
            this.f20867g.setText(this.f20862b);
        }
        if (!TextUtils.isEmpty(this.f20863c)) {
            this.f20868i.setText(this.f20863c);
        }
        if (!TextUtils.isEmpty(this.f20864d)) {
            this.f20869k.setText(this.f20864d);
        }
        int i11 = this.f20865e;
        if (i11 != 0) {
            this.f20870o.setImageResource(i11);
        }
        this.f20868i.setOnClickListener(new a());
        this.f20869k.setOnClickListener(new b());
    }

    public void cd(d dVar) {
        this.f20871p = dVar;
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        c cVar = new c(getActivity());
        cVar.show();
        return cVar;
    }
}
