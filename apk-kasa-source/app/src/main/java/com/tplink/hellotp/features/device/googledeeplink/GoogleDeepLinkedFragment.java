package com.tplink.hellotp.features.device.googledeeplink;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.features.device.googledeeplink.GoogleDeepLinkedFragment;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.u;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.p;
import u7.q;
import zd.d;
import zd.e;
import zd.i;

/* JADX INFO: compiled from: GoogleDeepLinkedFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J&\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/features/device/googledeeplink/GoogleDeepLinkedFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lzd/e;", "Lzd/d;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "Lpf0/j;", "onViewCreated", "Gd", "Hf", "C7", "qb", "<init>", "()V", "k", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GoogleDeepLinkedFragment extends AbstractMvpFragment<e, d> implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f15352i = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(FragmentActivity it, DialogInterface dialogInterface, int i11) {
        j.h(it, "$it");
        dialogInterface.dismiss();
        it.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(final GoogleDeepLinkedFragment this$0, View view) {
        j.h(this$0, "this$0");
        final ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", this$0.getString(p.unlink_third_party_tips));
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.Pc(p.action_unlink);
        actionDialogFragment.Jc(p.common_cancel);
        actionDialogFragment.Lc(new View.OnClickListener() { // from class: zd.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GoogleDeepLinkedFragment.Sd(actionDialogFragment, this$0, view2);
            }
        });
        try {
            actionDialogFragment.show(this$0.getChildFragmentManager(), "GoogleDeepLinkedFragment.TAG_CONFIRM_UNLINK_DIALOG");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sd(ActionDialogFragment dialog, GoogleDeepLinkedFragment this$0, View view) {
        j.h(dialog, "$dialog");
        j.h(this$0, "this$0");
        dialog.dismiss();
        FragmentActivity activity = this$0.getActivity();
        FragmentActivity activity2 = this$0.getActivity();
        u.b(activity, activity2 != null ? activity2.getSupportFragmentManager() : null, this$0.getString(p.toast_waiting), "GoogleDeepLinkedFragment.TAG_DIALOG");
        ((d) this$0.f22611g).y2();
    }

    @Override // zd.e
    public void C7() {
        FragmentActivity activity = getActivity();
        u.a(activity != null ? activity.getSupportFragmentManager() : null, "GoogleDeepLinkedFragment.TAG_DIALOG");
        Snackbar.make(this.f21518b, getString(p.msg_failed_auto), 0).show();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public d i1() {
        return new i();
    }

    @Override // zd.e
    public void Hf() {
        FragmentActivity activity = getActivity();
        u.a(activity != null ? activity.getSupportFragmentManager() : null, "GoogleDeepLinkedFragment.TAG_DIALOG");
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f15352i.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        View viewInflate = inflater.inflate(u7.j.fragment_google_deep_linked, container, false);
        this.f21518b = viewInflate;
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        ((TextView) view.findViewById(u7.i.unlink_button)).setOnClickListener(new View.OnClickListener() { // from class: zd.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GoogleDeepLinkedFragment.Od(this.f93773a, view2);
            }
        });
    }

    @Override // zd.e
    public void qb() {
        Context context;
        final FragmentActivity activity = getActivity();
        if (activity == null || activity.getSupportFragmentManager().findFragmentByTag("GoogleDeepLinkedFragment.TAG_GOTO_ALEXA_TO_UNLINK_DIALOG") != null || (context = getContext()) == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context, q.AppDialogAlert);
        builder.setPositiveButton(p.button_got_it, new DialogInterface.OnClickListener() { // from class: zd.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                GoogleDeepLinkedFragment.Ld(activity, dialogInterface, i11);
            }
        });
        String string = getString(p.goto_alexa_to_unlink_msg);
        j.g(string, "getString(R.string.goto_alexa_to_unlink_msg)");
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", string, builder);
        alertStyleDialogFragmentGd.setCancelable(false);
        if (!this.f21519c || alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        alertStyleDialogFragmentGd.sd(getActivity(), "GoogleDeepLinkedFragment.TAG_GOTO_ALEXA_TO_UNLINK_DIALOG");
        activity.getSupportFragmentManager().executePendingTransactions();
    }
}
