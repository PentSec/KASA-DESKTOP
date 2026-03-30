package com.tplink.hellotp.features.onboarding.wifisetup.joinnetwork;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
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
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import u7.j;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class JoinOpenNetworkDialogFragment extends AbstractMvpDialogFragment<al.b, al.a> implements al.b, yk.d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f19843p = "JoinOpenNetworkDialogFragment";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f19844q = JoinOpenNetworkDialogFragment.class.getSimpleName() + ".EXTRA_ACCESS_POINT";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private yk.c f19845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AccessPoint f19846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceContext f19847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Dialog f19848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AlertDialog f19849g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ProgressDialogFragment f19850i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c f19851k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DialogInterface.OnShowListener f19852o = new a();

    class a implements DialogInterface.OnShowListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            JoinOpenNetworkDialogFragment joinOpenNetworkDialogFragment = JoinOpenNetworkDialogFragment.this;
            joinOpenNetworkDialogFragment.pd(joinOpenNetworkDialogFragment.f19846d);
        }
    }

    class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AccessPoint f19854a;

        b(AccessPoint accessPoint) {
            this.f19854a = accessPoint;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            JoinOpenNetworkDialogFragment.this.f19851k.d(JoinOpenNetworkDialogFragment.this.f19847e);
            JoinOpenNetworkDialogFragment.this.getPresenter().e2(JoinOpenNetworkDialogFragment.this.f19847e, this.f19854a);
            JoinOpenNetworkDialogFragment.this.b8(true);
        }
    }

    class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            JoinOpenNetworkDialogFragment.this.cd();
        }
    }

    class d implements DialogInterface.OnCancelListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            JoinOpenNetworkDialogFragment.this.cd();
        }
    }

    class e implements DialogInterface.OnCancelListener {
        e() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            JoinOpenNetworkDialogFragment.this.cd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cd() {
        dismiss();
    }

    private void gd() {
        if (getArguments() == null || !getArguments().containsKey(f19844q)) {
            return;
        }
        this.f19846d = (AccessPoint) getArguments().getSerializable(f19844q);
    }

    public static JoinOpenNetworkDialogFragment jd(Bundle bundle) {
        JoinOpenNetworkDialogFragment joinOpenNetworkDialogFragment = new JoinOpenNetworkDialogFragment();
        joinOpenNetworkDialogFragment.setArguments(bundle);
        return joinOpenNetworkDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pd(AccessPoint accessPoint) {
        if (this.f19849g == null) {
            AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(getContext());
            builderLc.setMessage(p.quicksetup_ap_password_key_none);
            builderLc.setPositiveButton(p.quicksetup_ap_password_key_none_continue, new b(accessPoint));
            builderLc.setNegativeButton(getString(p.button_cancel), new c());
            builderLc.setOnCancelListener(new d());
            AlertDialog alertDialogCreate = builderLc.create();
            this.f19849g = alertDialogCreate;
            alertDialogCreate.setCanceledOnTouchOutside(false);
        }
        if (this.f19849g.isShowing()) {
            return;
        }
        this.f19849g.show();
    }

    @Override // al.b
    public void Sb(boolean z11) {
        b8(false);
        cd();
        if (z11) {
            this.f19845c.h4(this.f19846d);
        } else {
            Toast.makeText(getContext(), getString(p.request_failed_dialog_message), 1).show();
        }
    }

    @Override // yk.d
    public void Xb(yk.c cVar) {
        this.f19845c = cVar;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpDialogFragment, q4.e
    /* JADX INFO: renamed from: Zc, reason: merged with bridge method [inline-methods] */
    public al.a i1() {
        UserContext userContextO = td0.c.o(zd0.a.r());
        if (td0.b.J(this.f19847e)) {
            ((UserContextImpl) userContextO).setEmail("kasa@tp-link.net");
        }
        return new al.c(userContextO);
    }

    public void b8(boolean z11) {
        if (this.f19850i == null) {
            Bundle bundle = new Bundle();
            bundle.putString("ProgressDialogFragment.args_message", getString(p.cloud_connect_connecting));
            ProgressDialogFragment progressDialogFragmentJc = ProgressDialogFragment.Jc(bundle);
            this.f19850i = progressDialogFragmentJc;
            progressDialogFragmentJc.Lc(new e());
            this.f19850i.setCancelable(true);
        }
        try {
            if (z11) {
                this.f19850i.show(getChildFragmentManager(), "JoinOpenNetworkDialogFragment.TAG_PROGRESS_DIALOG");
            } else {
                this.f19850i.dismiss();
                cd();
            }
        } catch (IllegalStateException e11) {
            r.g(f19843p, Log.getStackTraceString(e11));
        }
    }

    @Override // yk.d
    public String f() {
        return f19843p;
    }

    public void kd(FragmentActivity fragmentActivity, String str) {
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        try {
            if (isAdded() || isVisible()) {
                return;
            }
            show(supportFragmentManager, str);
        } catch (IllegalStateException e11) {
            r.g(f19843p, Log.getStackTraceString(e11));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpDialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof yk.c) {
            yk.c cVar = (yk.c) activity;
            this.f19845c = cVar;
            this.f19847e = cVar.getDeviceContext();
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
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
        this.f19848f = dialogOnCreateDialog;
        dialogOnCreateDialog.setOnShowListener(this.f19852o);
        return this.f19848f;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.dialog_transparent_layout, viewGroup);
        gd();
        this.f19851k = new com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c(zd0.a.t(i.u()));
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        return viewInflate;
    }
}
