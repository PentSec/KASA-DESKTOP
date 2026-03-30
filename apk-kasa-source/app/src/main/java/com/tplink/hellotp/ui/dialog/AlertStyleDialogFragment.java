package com.tplink.hellotp.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.util.r;
import u7.f;
import u7.p;
import u7.q;

/* JADX INFO: loaded from: classes3.dex */
public class AlertStyleDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f22480d = "AlertStyleDialogFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AlertDialog.Builder f22481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DialogInterface.OnCancelListener f22482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22483c;

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AlertStyleDialogFragment.this.dismiss();
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f22485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f22486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Boolean f22487c;

        public Bundle a() {
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(this.f22485a)) {
                bundle.putString("ARGS_TITLE", this.f22485a);
            }
            if (!TextUtils.isEmpty(this.f22486b)) {
                bundle.putString("ARGS_MESSAGE", this.f22486b);
            }
            Boolean bool = this.f22487c;
            if (bool != null) {
                bundle.putBoolean("ARGS_CANCELABLE_ON_TOUCH", bool.booleanValue());
            }
            return bundle;
        }

        public e b(Boolean bool) {
            this.f22487c = bool;
            return this;
        }

        public e c(String str) {
            this.f22486b = str;
            return this;
        }

        public e d(String str) {
            this.f22485a = str;
            return this;
        }
    }

    @Nullable
    public static AlertStyleDialogFragment Jc(AppCompatActivity appCompatActivity, String str) {
        if (appCompatActivity == null || appCompatActivity.getSupportFragmentManager() == null) {
            return null;
        }
        try {
            return (AlertStyleDialogFragment) appCompatActivity.getSupportFragmentManager().findFragmentByTag(str);
        } catch (ClassCastException e11) {
            r.b(f22480d, r.d(e11));
            return null;
        }
    }

    public static AlertDialog.Builder Lc(Context context) {
        return Pc(context, q.AppDialogAlert);
    }

    public static AlertDialog.Builder Pc(Context context, int i11) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context, i11);
        builder.setNegativeButton(context.getString(p.button_cancel).toUpperCase(), new a());
        return builder;
    }

    public static AlertDialog.Builder Rc(Context context) {
        return new AlertDialog.Builder(context, q.AppDialogAlert);
    }

    public static AlertDialog.Builder Tc(Context context) {
        return Vc(context, new b());
    }

    public static AlertDialog.Builder Uc(Context context, int i11) {
        return Wc(context, new c(), i11);
    }

    public static AlertDialog.Builder Vc(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context, q.AppDialogAlert);
        builder.setPositiveButton(p.button_ok_uppercase, onClickListener);
        return builder;
    }

    public static AlertDialog.Builder Wc(Context context, DialogInterface.OnClickListener onClickListener, int i11) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context, i11);
        builder.setPositiveButton(p.button_ok_uppercase, onClickListener);
        return builder;
    }

    public static Bundle Yc(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("ARGS_TITLE", str);
        bundle.putString("ARGS_MESSAGE", str2);
        return bundle;
    }

    public static AlertStyleDialogFragment Zc(Bundle bundle, AlertDialog.Builder builder) {
        AlertStyleDialogFragment alertStyleDialogFragment = new AlertStyleDialogFragment();
        alertStyleDialogFragment.setArguments(bundle);
        alertStyleDialogFragment.jd(builder);
        return alertStyleDialogFragment;
    }

    public static AlertStyleDialogFragment cd(String str, String str2) {
        AlertStyleDialogFragment alertStyleDialogFragment = new AlertStyleDialogFragment();
        alertStyleDialogFragment.setArguments(Yc(str, str2));
        return alertStyleDialogFragment;
    }

    public static AlertStyleDialogFragment gd(String str, String str2, AlertDialog.Builder builder) {
        AlertStyleDialogFragment alertStyleDialogFragmentCd = cd(str, str2);
        alertStyleDialogFragmentCd.jd(builder);
        return alertStyleDialogFragmentCd;
    }

    private void jd(AlertDialog.Builder builder) {
        this.f22481a = builder;
    }

    public static void kd(AppCompatActivity appCompatActivity, String str, AlertDialog.Builder builder) {
        AlertStyleDialogFragment alertStyleDialogFragmentJc = Jc(appCompatActivity, str);
        if (alertStyleDialogFragmentJc == null) {
            return;
        }
        alertStyleDialogFragmentJc.jd(builder);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        DialogInterface.OnCancelListener onCancelListener = this.f22482b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.f22481a == null) {
            r.g(f22480d, "onCreateDialog - alertDialogBuilder is null");
            AlertDialog.Builder builderLc = Lc(getActivity());
            this.f22481a = builderLc;
            builderLc.setNegativeButton(getString(p.button_cancel).toUpperCase(), new d());
        }
        String string = getArguments().getString("ARGS_TITLE");
        String string2 = getArguments().getString("ARGS_MESSAGE");
        if (!TextUtils.isEmpty(string)) {
            this.f22481a.setTitle(string);
        }
        if (!TextUtils.isEmpty(string2)) {
            this.f22481a.setMessage(string2);
        }
        AlertDialog alertDialogCreate = this.f22481a.create();
        if (getArguments().containsKey("ARGS_CANCELABLE_ON_TOUCH")) {
            alertDialogCreate.setCanceledOnTouchOutside(getArguments().getBoolean("ARGS_CANCELABLE_ON_TOUCH", true));
        }
        setRetainInstance(true);
        return alertDialogCreate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.f22483c) {
            qd();
        }
    }

    public void pd(boolean z11) {
        this.f22483c = z11;
    }

    public void qd() {
        Button button;
        try {
            AlertDialog alertDialog = (AlertDialog) getDialog();
            if (alertDialog == null || (button = alertDialog.getButton(-2)) == null) {
                return;
            }
            button.setTextColor(getResources().getColor(f.grey_dialog_message));
        } catch (Exception unused) {
        }
    }

    public void rd(DialogInterface.OnCancelListener onCancelListener) {
        this.f22482b = onCancelListener;
    }

    public void sd(FragmentActivity fragmentActivity, String str) {
        if (isAdded()) {
            return;
        }
        try {
            show(fragmentActivity.getSupportFragmentManager(), str);
        } catch (IllegalStateException e11) {
            r.g(str, Log.getStackTraceString(e11));
        }
    }
}
