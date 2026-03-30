package com.tplink.hellotp.features.setup.smartiotrouter;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import u7.i;
import u7.j;
import um.b;

/* JADX INFO: loaded from: classes3.dex */
public class SRCannotFindRouterDialog extends DialogFragment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f20955b = "SRCannotFindRouterDialog";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b f20956a;

    public class a extends Dialog {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f20957a;

        /* JADX INFO: renamed from: com.tplink.hellotp.features.setup.smartiotrouter.SRCannotFindRouterDialog$a$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0343a implements View.OnClickListener {
            ViewOnClickListenerC0343a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a aVar = a.this;
                if (SRCannotFindRouterDialog.this.f20956a != null) {
                    aVar.dismiss();
                    SRCannotFindRouterDialog.this.f20956a.Y();
                }
            }
        }

        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a aVar = a.this;
                if (SRCannotFindRouterDialog.this.f20956a != null) {
                    aVar.dismiss();
                    SRCannotFindRouterDialog.this.f20956a.d();
                }
            }
        }

        public a(Context context) {
            super(context, R.style.Theme.Translucent);
            this.f20957a = context;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            requestWindowFeature(1);
            super.onCreate(bundle);
            setContentView(j.dialog_could_not_find_router);
            findViewById(i.try_again_button).setOnClickListener(new ViewOnClickListenerC0343a());
            findViewById(i.dialog_exit_image_view).setOnClickListener(new b());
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
        if (!(activity instanceof b)) {
            throw new IllegalArgumentException("Must implement IDeviceSetupListener");
        }
        this.f20956a = (b) activity;
    }
}
