package com.tplink.hellotp.features.appsettings.location;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.dialogfragment.ProgressDialogFragment;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpDialogFragment;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.t;
import com.tplinkra.iot.IOTResponse;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SyncLocationDialogFragment extends AbstractMvpDialogFragment<com.tplink.hellotp.features.appsettings.location.b, com.tplink.hellotp.features.appsettings.location.a> implements com.tplink.hellotp.features.appsettings.location.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f12205o = "SyncLocationDialogFragment";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f12206p = pn.a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Dialog f12207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AlertDialog f12208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AlertDialog f12209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ProgressDialogFragment f12210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private n f12211g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DialogInterface.OnShowListener f12212i = new e();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private vm.g f12213k = new c();

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            SyncLocationDialogFragment.this.Zc();
        }
    }

    class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            SyncLocationDialogFragment.this.Zc();
        }
    }

    class d implements DialogInterface.OnCancelListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            SyncLocationDialogFragment.this.Zc();
        }
    }

    class e implements DialogInterface.OnShowListener {
        e() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            if (x7.i.u().i().b().k()) {
                SyncLocationDialogFragment.this.pd();
            } else {
                SyncLocationDialogFragment.this.ge();
            }
        }
    }

    class f implements DialogInterface.OnClickListener {
        f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            SyncLocationDialogFragment.this.getPresenter().W6();
        }
    }

    class g implements DialogInterface.OnClickListener {
        g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            SyncLocationDialogFragment.this.Zc();
        }
    }

    class h implements DialogInterface.OnCancelListener {
        h() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            SyncLocationDialogFragment.this.Zc();
        }
    }

    class i extends an.c {
        i() {
        }

        @Override // an.c
        public void a(an.a aVar) {
            super.a(aVar);
            SyncLocationDialogFragment.this.Zc();
        }

        @Override // an.c
        public void b(an.b bVar) {
            super.b(bVar);
            SyncLocationDialogFragment.this.getPresenter().W6();
        }

        @Override // an.c
        public void c(an.e eVar, an.g gVar) {
            super.c(eVar, gVar);
            String string = SyncLocationDialogFragment.this.getArguments().getString("ARGS_MESSAGE");
            SyncLocationDialogFragment syncLocationDialogFragment = SyncLocationDialogFragment.this;
            syncLocationDialogFragment.kd(syncLocationDialogFragment.getActivity(), "SyncLocationDialogFragment.TAG_RATIONALE_DIALOG", string, gVar);
        }
    }

    class j implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ an.g f12223a;

        j(an.g gVar) {
            this.f12223a = gVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f12223a.a();
            SyncLocationDialogFragment.this.Zc();
        }
    }

    class k implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ an.g f12225a;

        k(an.g gVar) {
            this.f12225a = gVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f12225a.b();
            SyncLocationDialogFragment.this.Zc();
        }
    }

    class l implements DialogInterface.OnCancelListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ an.g f12227a;

        l(an.g gVar) {
            this.f12227a = gVar;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.f12227a.a();
        }
    }

    class m implements DialogInterface.OnClickListener {
        m() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            SyncLocationDialogFragment.this.getPresenter().i0(SyncLocationDialogFragment.this.getActivity());
            SyncLocationDialogFragment.this.Zc();
        }
    }

    public interface n {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zc() {
        dismiss();
    }

    public static SyncLocationDialogFragment cd(String str, String str2) {
        SyncLocationDialogFragment syncLocationDialogFragment = new SyncLocationDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("ARGS_TITLE", str);
        bundle.putString("ARGS_MESSAGE", str2);
        syncLocationDialogFragment.setArguments(bundle);
        return syncLocationDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kd(Activity activity, String str, String str2, an.g gVar) {
        AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(activity);
        builderLc.setNegativeButton(p.button_dont_allow, new j(gVar));
        builderLc.setPositiveButton(p.button_allow, new k(gVar));
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(activity.getResources().getString(p.alert_location_allow_permission_title), str2, builderLc);
        alertStyleDialogFragmentGd.rd(new l(gVar));
        alertStyleDialogFragmentGd.sd((FragmentActivity) activity, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pd() {
        if (this.f12208d == null) {
            AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(getContext());
            builderLc.setPositiveButton(p.location_sync_button, new f());
            builderLc.setNegativeButton(getString(p.button_cancel).toUpperCase(), new g());
            builderLc.setOnCancelListener(new h());
            String string = getArguments().getString("ARGS_TITLE");
            String string2 = getArguments().getString("ARGS_MESSAGE");
            if (!TextUtils.isEmpty(string)) {
                builderLc.setTitle(string);
            }
            if (!TextUtils.isEmpty(string2)) {
                builderLc.setMessage(string2);
            }
            AlertDialog alertDialogCreate = builderLc.create();
            this.f12208d = alertDialogCreate;
            alertDialogCreate.setCanceledOnTouchOutside(false);
        }
        if (this.f12208d.isShowing()) {
            return;
        }
        this.f12208d.show();
    }

    @Override // com.tplink.hellotp.features.appsettings.location.b
    public void N2() {
        if (t.f(getActivity())) {
            x7.i.u().i().b().n(getActivity(), this.f12213k, f12206p);
            return;
        }
        if (this.f12209e == null) {
            AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(getContext());
            String string = getString(p.alert_location_service_disabled_title);
            String string2 = getString(p.alert_use_location_permission_title);
            builderLc.setTitle(string);
            builderLc.setMessage(string2);
            builderLc.setPositiveButton(p.nav_settings, new m());
            builderLc.setNegativeButton(getString(p.button_cancel).toUpperCase(), new a());
            builderLc.setOnCancelListener(new b());
            AlertDialog alertDialogCreate = builderLc.create();
            this.f12209e = alertDialogCreate;
            alertDialogCreate.setCanceledOnTouchOutside(false);
        }
        if (this.f12209e.isShowing()) {
            return;
        }
        this.f12209e.show();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpDialogFragment, q4.e
    /* JADX INFO: renamed from: Yc, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.appsettings.location.a i1() {
        x7.i iVarU = x7.i.u();
        return new com.tplink.hellotp.features.appsettings.location.c(iVarU.i().b(), iVarU.d(), iVarU.c(), iVarU.i().a());
    }

    @Override // com.tplink.hellotp.features.appsettings.location.b
    public void b8(boolean z11) {
        if (this.f12210f == null) {
            Bundle bundle = new Bundle();
            bundle.putString("ProgressDialogFragment.args_message", getString(p.alert_use_location_permission_getting));
            ProgressDialogFragment progressDialogFragmentJc = ProgressDialogFragment.Jc(bundle);
            this.f12210f = progressDialogFragmentJc;
            progressDialogFragmentJc.Lc(new d());
            this.f12210f.setCancelable(true);
        }
        try {
            if (z11) {
                this.f12210f.show(getChildFragmentManager(), "SyncLocationDialogFragment.TAG_PROGRESS_DIALOG");
            } else {
                this.f12210f.dismiss();
                Zc();
            }
        } catch (IllegalStateException e11) {
            r.g(f12205o, Log.getStackTraceString(e11));
        }
    }

    public void gd(n nVar) {
        this.f12211g = nVar;
    }

    @Override // com.tplink.hellotp.features.appsettings.location.b
    public void ge() {
        an.f.c("android.permission.ACCESS_FINE_LOCATION").h(getActivity()).g(false).j(getArguments().getString("ARGS_MESSAGE")).k(getResources().getString(p.alert_location_allow_permission_title)).i(new i()).f();
    }

    @Override // com.tplink.hellotp.features.appsettings.location.b
    public void gg() {
        n nVar = this.f12211g;
        if (nVar != null) {
            nVar.a();
        }
    }

    @Override // com.tplink.hellotp.features.appsettings.location.b
    public void h(IOTResponse iOTResponse) {
        String msg = iOTResponse.getMsg();
        if (TextUtils.isEmpty(msg)) {
            msg = getString(p.error_server_connection_failed);
        }
        Toast.makeText(getContext(), msg, 0).show();
    }

    public void jd(FragmentActivity fragmentActivity, String str) {
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        try {
            if (isAdded() || isVisible()) {
                return;
            }
            show(supportFragmentManager, str);
        } catch (IllegalStateException e11) {
            r.g(f12205o, Log.getStackTraceString(e11));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == f12206p && i12 == -1) {
            ((com.tplink.hellotp.features.appsettings.location.a) this.f22609b).W6();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        this.f12207c = dialogOnCreateDialog;
        dialogOnCreateDialog.setOnShowListener(this.f12212i);
        return this.f12207c;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(u7.j.dialog_transparent_layout, viewGroup);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        return viewInflate;
    }

    class c implements vm.g {
        c() {
        }

        @Override // vm.g
        public void Z5() {
            ((com.tplink.hellotp.features.appsettings.location.a) ((AbstractMvpDialogFragment) SyncLocationDialogFragment.this).f22609b).W6();
        }

        @Override // vm.g
        public void Pc() {
        }
    }
}
