package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.util.r;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class InstallationFailedDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f11022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f11023d;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11024a;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.InstallationFailedDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0198a implements View.OnClickListener {
            ViewOnClickListenerC0198a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("InstallationFailedDialogFragment", "failed to find the smart Plug. Go to the quick setup again");
                a.this.dismiss();
                if (InstallationFailedDialogFragment.this.f11022c != null) {
                    InstallationFailedDialogFragment.this.f11022c.Xf();
                }
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (InstallationFailedDialogFragment.this.f11023d != null) {
                    InstallationFailedDialogFragment.this.f11023d.d();
                }
                a.this.dismiss();
                InstallationFailedDialogFragment.this.getActivity().finish();
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11024a = context;
        }

        private void a() {
            TextView textView = (TextView) findViewById(i.installation_failed_first_desc);
            TextView textView2 = (TextView) findViewById(i.installation_failed_sec_desc);
            textView.setText(InstallationFailedDialogFragment.this.f11020a);
            textView2.setText(InstallationFailedDialogFragment.this.f11021b);
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_installation_failed);
            Button button = (Button) findViewById(i.start_over_button);
            View viewFindViewById = findViewById(i.dialog_exit_image_view);
            a();
            button.setOnClickListener(new ViewOnClickListenerC0198a());
            viewFindViewById.setOnClickListener(new b());
        }
    }

    public interface b {
        void Xf();
    }

    public interface c {
        void d();
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    /* JADX INFO: renamed from: Tc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        if (getArguments() != null) {
            if (getArguments().containsKey("InstallationFailedDialogFragment.ARG_TEXT_TOP")) {
                this.f11020a = getArguments().getString("InstallationFailedDialogFragment.ARG_TEXT_TOP");
            }
            if (getArguments().containsKey("InstallationFailedDialogFragment.ARG_TEXT_BOTTOM")) {
                this.f11021b = getArguments().getString("InstallationFailedDialogFragment.ARG_TEXT_BOTTOM");
            }
        }
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    public void Uc(c cVar) {
        this.f11023d = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof b) {
            this.f11022c = (b) activity;
        }
    }
}
