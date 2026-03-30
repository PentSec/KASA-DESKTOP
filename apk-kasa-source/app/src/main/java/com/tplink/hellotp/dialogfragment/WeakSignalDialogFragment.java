package com.tplink.hellotp.dialogfragment;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.setup.SoftAPSetupActivity;
import com.tplink.hellotp.util.r;
import u7.j;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class WeakSignalDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected i f11215a;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11216a;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.WeakSignalDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0223a implements View.OnClickListener {
            ViewOnClickListenerC0223a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("WeakSignalDialogFragment", "Go to the quick setup again");
                a.this.dismiss();
                Intent intent = new Intent(WeakSignalDialogFragment.this.getActivity(), (Class<?>) SoftAPSetupActivity.class);
                WeakSignalDialogFragment.this.getActivity().finish();
                WeakSignalDialogFragment.this.startActivity(intent);
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
            }
        }

        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                r.e("WeakSignalDialogFragment", " Go to the quick setup again");
                a.this.dismiss();
                ((TPActivity) WeakSignalDialogFragment.this.getActivity()).hh();
                WeakSignalDialogFragment.this.getActivity().finish();
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11216a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_weak_signal);
            Button button = (Button) findViewById(u7.i.start_over_button);
            View viewFindViewById = findViewById(u7.i.dialog_exit_image_view);
            View viewFindViewById2 = findViewById(u7.i.exit_setup);
            button.setOnClickListener(new ViewOnClickListenerC0223a());
            viewFindViewById.setOnClickListener(new b());
            viewFindViewById2.setOnClickListener(new c());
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

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f11215a = i.u();
    }
}
