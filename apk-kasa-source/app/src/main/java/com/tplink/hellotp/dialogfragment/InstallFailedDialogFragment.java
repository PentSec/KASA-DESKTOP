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
import com.tplink.hellotp.util.r;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class InstallFailedDialogFragment extends TPDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f11012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f11013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    um.b f11014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    b f11015f;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11016a;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.InstallFailedDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0197a implements View.OnClickListener {
            ViewOnClickListenerC0197a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a aVar = a.this;
                if (InstallFailedDialogFragment.this.f11015f == null) {
                    aVar.d();
                } else {
                    aVar.dismiss();
                    InstallFailedDialogFragment.this.f11015f.H2();
                }
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.c();
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11016a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            r.e("InstallFailedDialogFragment", "failed to install re. go back to device list.");
            dismiss();
            InstallFailedDialogFragment installFailedDialogFragment = InstallFailedDialogFragment.this;
            b bVar = installFailedDialogFragment.f11015f;
            if (bVar != null) {
                bVar.H2();
            } else {
                installFailedDialogFragment.getActivity().finish();
                w00.a.i(InstallFailedDialogFragment.this.getActivity());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() {
            r.e("InstallFailedDialogFragment", "failed to install re. go to join network.");
            dismiss();
            InstallFailedDialogFragment.this.f11014e.Y();
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_install_failed);
            if (!TextUtils.isEmpty(InstallFailedDialogFragment.this.f11010a)) {
                ((TextView) findViewById(i.install_failed_title)).setText(InstallFailedDialogFragment.this.f11010a);
            }
            if (!TextUtils.isEmpty(InstallFailedDialogFragment.this.f11011b)) {
                ((TextView) findViewById(i.install_failed_desc1)).setText(InstallFailedDialogFragment.this.f11011b);
            }
            if (!TextUtils.isEmpty(InstallFailedDialogFragment.this.f11012c)) {
                ((TextView) findViewById(i.install_failed_desc2)).setText(InstallFailedDialogFragment.this.f11012c);
            }
            Button button = (Button) findViewById(i.done_button);
            if (!TextUtils.isEmpty(InstallFailedDialogFragment.this.f11013d)) {
                button.setText(InstallFailedDialogFragment.this.f11013d);
            }
            button.setOnClickListener(new ViewOnClickListenerC0197a());
            findViewById(i.dialog_exit_image_view).setOnClickListener(new b());
        }
    }

    public interface b {
        void H2();
    }

    public static InstallFailedDialogFragment Wc(um.b bVar, String str, String str2, String str3, String str4) {
        Bundle bundle = new Bundle();
        bundle.putString("InstallFailedDialogFragment.ARGS_TITLE", str);
        bundle.putString("InstallFailedDialogFragment.ARGS_MESSAGE1", str2);
        bundle.putString("InstallFailedDialogFragment.ARGS_MESSAGE2", str3);
        bundle.putString("InstallFailedDialogFragment.ARGS_BUTTON_TEXT", str4);
        InstallFailedDialogFragment installFailedDialogFragment = new InstallFailedDialogFragment();
        installFailedDialogFragment.setArguments(bundle);
        installFailedDialogFragment.Zc(bVar);
        return installFailedDialogFragment;
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    /* JADX INFO: renamed from: Yc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f11010a = arguments.getString("InstallFailedDialogFragment.ARGS_TITLE");
            this.f11011b = arguments.getString("InstallFailedDialogFragment.ARGS_MESSAGE1");
            this.f11012c = arguments.getString("InstallFailedDialogFragment.ARGS_MESSAGE2");
            this.f11013d = arguments.getString("InstallFailedDialogFragment.ARGS_BUTTON_TEXT");
        }
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    public void Zc(um.b bVar) {
        this.f11014e = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11014e = (um.b) activity;
        if (activity instanceof b) {
            this.f11015f = (b) activity;
        }
    }
}
