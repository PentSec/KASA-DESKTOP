package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.util.r;
import u7.j;
import um.b;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class UnableToConneSPDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f11204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b f11205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f11206c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f11207d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f11208e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f11209f = null;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11210a;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.UnableToConneSPDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0222a implements View.OnClickListener {
            ViewOnClickListenerC0222a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("UnableToConneSPDialogFragment", "failed to find the smart Plug. Try to search again");
                a.this.dismiss();
                um.b bVar = UnableToConneSPDialogFragment.this.f11205b;
                if (bVar != null) {
                    bVar.Dd();
                }
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("UnableToConneSPDialogFragment", "manually connect to device AP");
                a.this.dismiss();
                um.b bVar = UnableToConneSPDialogFragment.this.f11205b;
                if (bVar != null) {
                    bVar.wf();
                }
            }
        }

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("UnableToConneSPDialogFragment", "failed to find the smart Plug. Go to install guide");
                a.this.dismiss();
                um.b bVar = UnableToConneSPDialogFragment.this.f11205b;
                if (bVar != null) {
                    bVar.Y();
                }
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11210a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_unable_connect);
            Button button = (Button) findViewById(u7.i.button_try_again);
            Button button2 = (Button) findViewById(u7.i.button_manually_connect);
            View viewFindViewById = findViewById(u7.i.dialog_exit_image_view);
            if (!TextUtils.isEmpty(UnableToConneSPDialogFragment.this.f11206c)) {
                ((TextView) findViewById(u7.i.first_tip_title)).setText(UnableToConneSPDialogFragment.this.f11206c);
            }
            if (!TextUtils.isEmpty(UnableToConneSPDialogFragment.this.f11207d)) {
                ((TextView) findViewById(u7.i.first_tip_desc)).setText(UnableToConneSPDialogFragment.this.f11207d);
            }
            if (!TextUtils.isEmpty(UnableToConneSPDialogFragment.this.f11208e)) {
                ((TextView) findViewById(u7.i.second_tip_title)).setText(UnableToConneSPDialogFragment.this.f11208e);
            }
            if (!TextUtils.isEmpty(UnableToConneSPDialogFragment.this.f11209f)) {
                ((TextView) findViewById(u7.i.second_tip_desc)).setText(UnableToConneSPDialogFragment.this.f11209f);
            }
            button.setOnClickListener(new ViewOnClickListenerC0222a());
            button2.setOnClickListener(new b());
            viewFindViewById.setOnClickListener(new c());
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    /* JADX INFO: renamed from: Jc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    public void Lc(String str) {
        this.f11207d = str;
    }

    public void Pc(String str) {
        this.f11206c = str;
    }

    public void Rc(String str) {
        this.f11209f = str;
    }

    public void Tc(String str) {
        this.f11208e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11204a = i.u();
        if (!(activity instanceof b)) {
            throw new IllegalArgumentException("Must implement IDeviceSetupListener");
        }
        this.f11205b = (b) activity;
    }
}
