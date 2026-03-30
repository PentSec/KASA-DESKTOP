package com.tplink.hellotp.features.feedback;

import android.content.DialogInterface;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.l;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.UserContext;
import u7.j;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class AppFeedbackFragment extends AbstractMvpFragment<com.tplink.hellotp.features.feedback.b, com.tplink.hellotp.features.feedback.a> implements com.tplink.hellotp.features.feedback.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f17726r = "AppFeedbackFragment";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f17727s = AppFeedbackFragment.class.getSimpleName() + ".TAG_PROGRESS_DIALOG";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Toolbar f17728i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f17730o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f17731p = new e();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private EditText f17729k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private l f17732q = new l(this.f17729k, new f());

    class a implements DialogInterface.OnDismissListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            AppFeedbackFragment.this.getActivity().finish();
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AppFeedbackFragment.this.getActivity().finish();
        }
    }

    class c implements DialogInterface.OnCancelListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            AppFeedbackFragment.this.getActivity().finish();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AppFeedbackFragment.this.getActivity().finish();
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String string = AppFeedbackFragment.this.f17729k.getText().toString();
            if (((AbstractMvpFragment) AppFeedbackFragment.this).f22611g != null) {
                ((com.tplink.hellotp.features.feedback.a) ((AbstractMvpFragment) AppFeedbackFragment.this).f22611g).l2(string);
            }
            l00.c.d();
        }
    }

    class f implements l.a {
        f() {
        }

        @Override // com.tplink.hellotp.ui.l.a
        public void a(EditText editText, String str) {
            AppFeedbackFragment.this.Wd(!TextUtils.isEmpty(str));
        }
    }

    public static AppFeedbackFragment Od() {
        Bundle bundle = new Bundle();
        AppFeedbackFragment appFeedbackFragment = new AppFeedbackFragment();
        appFeedbackFragment.setArguments(bundle);
        return appFeedbackFragment;
    }

    private void Sd() {
        this.f17728i.setNavigationOnClickListener(new d());
        this.f17728i.setTitle(p.about_feedback);
        this.f17728i.setNavigationIcon(u7.l.back);
        this.f17728i.setNavigationContentDescription(p.close);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd(boolean z11) {
        this.f17730o.setAlpha(z11 ? 1.0f : 0.5f);
        this.f17730o.setEnabled(z11);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.feedback.c td() {
        PackageInfo packageInfo;
        UserContext userContextO = td0.c.o(zd0.a.s(getContext()));
        PackageManager packageManager = getContext().getPackageManager();
        try {
            packageInfo = packageManager.getPackageInfo(getContext().getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e11) {
            Log.e(f17726r, Log.getStackTraceString(e11));
            packageInfo = null;
        }
        PackageInfo packageInfo2 = packageInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) getContext().getSystemService("connectivity");
        i iVarU = i.u();
        return new com.tplink.hellotp.features.feedback.c(userContextO, packageManager, packageInfo2, iVarU.f().b(), connectivityManager, iVarU.i().a());
    }

    @Override // com.tplink.hellotp.features.feedback.b
    public void g3() {
        String string = getString(p.alert_feedback_sent);
        AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getContext());
        builderTc.setOnDismissListener(new a());
        builderTc.setPositiveButton(p.button_ok_uppercase, new b());
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", string, builderTc);
        alertStyleDialogFragmentGd.rd(new c());
        alertStyleDialogFragmentGd.sd(getActivity(), f17726r);
    }

    @Override // com.tplink.hellotp.features.feedback.b
    public void j4() {
        AlertStyleDialogFragment.gd(getString(p.unable_to_connect_to_server_title), getString(p.error_server_connection_failed), AlertStyleDialogFragment.Tc(getContext())).sd(getActivity(), f17726r);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_app_feedback, viewGroup, false);
        this.f17728i = (Toolbar) viewInflate.findViewById(u7.i.toolbar);
        this.f17730o = viewInflate.findViewById(u7.i.sendFeedbackButton);
        this.f17729k = (EditText) viewInflate.findViewById(u7.i.feedbackEditText);
        this.f17730o.setOnClickListener(this.f17731p);
        Wd(false);
        this.f17729k.addTextChangedListener(this.f17732q);
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Sd();
    }

    @Override // com.tplink.hellotp.features.feedback.b
    public void t6(boolean z11) {
        if (!z11) {
            Rc(f17727s);
        } else {
            qd(getString(p.toast_waiting), f17727s);
            getActivity().getSupportFragmentManager().executePendingTransactions();
        }
    }
}
