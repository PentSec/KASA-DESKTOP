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
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SetupSuccessfulDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11166a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11167b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f11168c = null;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f11169a;

        /* JADX INFO: renamed from: com.tplink.hellotp.dialogfragment.SetupSuccessfulDialogFragment$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0217a implements View.OnClickListener {
            ViewOnClickListenerC0217a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.this.dismiss();
                if (SetupSuccessfulDialogFragment.this.f11168c == null) {
                    SetupSuccessfulDialogFragment.this.getActivity().finish();
                } else {
                    SetupSuccessfulDialogFragment.this.f11168c.L1();
                }
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f11169a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_config_succeed);
            if (!TextUtils.isEmpty(SetupSuccessfulDialogFragment.this.f11166a)) {
                ((TextView) findViewById(i.sp_config_status)).setText(SetupSuccessfulDialogFragment.this.f11166a);
            }
            if (SetupSuccessfulDialogFragment.this.f11167b != -1) {
                ((ImageView) findViewById(i.device_image)).setImageResource(SetupSuccessfulDialogFragment.this.f11167b);
            }
            ((Button) findViewById(i.config_succeed_done)).setOnClickListener(new ViewOnClickListenerC0217a());
        }
    }

    public interface b {
        void L1();
    }

    @Override // androidx.fragment.app.DialogFragment
    /* JADX INFO: renamed from: Rc, reason: merged with bridge method [inline-methods] */
    public a onCreateDialog(Bundle bundle) {
        a aVar = new a(getActivity());
        aVar.show();
        return aVar;
    }

    public void Tc(int i11) {
        this.f11167b = i11;
    }

    public void Uc(String str) {
        this.f11166a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof b) {
            this.f11168c = (b) activity;
        }
    }
}
