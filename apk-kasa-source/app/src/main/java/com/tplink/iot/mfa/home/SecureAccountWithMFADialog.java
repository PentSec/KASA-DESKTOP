package com.tplink.iot.mfa.home;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.databinding.LayoutSecureAccountWithMfaBinding;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.VerifyPasswordActivity;
import com.tplink.iot.mfa.home.SecureAccountWithMFADialog;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import gt.a;
import java.util.LinkedHashMap;
import java.util.Map;
import jt.c;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SecureAccountWithMFADialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/mfa/home/SecureAccountWithMFADialog;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/LayoutSecureAccountWithMfaBinding;", "", "getLayoutId", "Lgt/a;", "mfaCallback", "Lpf0/j;", "ud", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "g", "Lgt/a;", "Landroid/view/View$OnClickListener;", "i", "Landroid/view/View$OnClickListener;", "btnTurnOnOffMfaClickListener", "k", "maybeLaterClickListener", "o", "leaveClickListener", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SecureAccountWithMFADialog extends BaseBottomSheetFragment<LayoutSecureAccountWithMfaBinding> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a mfaCallback;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f46446p = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener btnTurnOnOffMfaClickListener = new View.OnClickListener() { // from class: gt.b
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SecureAccountWithMFADialog.pd(this.f76761a, view);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener maybeLaterClickListener = new View.OnClickListener() { // from class: gt.c
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SecureAccountWithMFADialog.sd(this.f76762a, view);
        }
    };

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener leaveClickListener = new View.OnClickListener() { // from class: gt.d
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SecureAccountWithMFADialog.qd(this.f76763a, view);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(SecureAccountWithMFADialog this$0, View view) {
        j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ft.a.r();
            VerifyPasswordActivity.INSTANCE.a(activity, true, true);
        }
        this$0.dismiss();
        a aVar = this$0.mfaCallback;
        if (aVar != null) {
            aVar.onClose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(final SecureAccountWithMFADialog this$0, View view) {
        j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(activity);
            TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
            j.g(tPMaterialDialogV2Create, "dialogBuilder.create()");
            builder.t(this$0.getString(R.string.exit_recheck_title)).j(this$0.getString(R.string.home_turn_on_mfa_dialog_title)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.quicksetup_plug_exit, R.color.common_iot_purple, new TPMaterialDialogV2.d() { // from class: gt.f
                @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                public final void onClick(View view2) {
                    SecureAccountWithMFADialog.rd(this.f76765a, view2);
                }
            }).g(8, 0).setCancelable(false).c(false).create();
            tPMaterialDialogV2Create.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(SecureAccountWithMFADialog this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
        Fragment targetFragment = this$0.getTargetFragment();
        if (targetFragment != null) {
            FragmentActivity activity = this$0.getActivity();
            targetFragment.onActivityResult(278, -1, activity != null ? activity.getIntent() : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(final SecureAccountWithMFADialog this$0, View view) {
        j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(activity);
            TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
            j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
            builder.q(this$0.getString(R.string.home_turn_on_mfa_dialog_title)).l(R.string.common_ok, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: gt.e
                @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
                public final void onClick(View view2) {
                    SecureAccountWithMFADialog.td(this.f76764a, view2);
                }
            }).d(8, 0).setCancelable(false).c(false).create();
            tPLongMaterialDialogV2Create.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(SecureAccountWithMFADialog this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
        a aVar = this$0.mfaCallback;
        if (aVar != null) {
            aVar.onClose();
        }
        Fragment targetFragment = this$0.getTargetFragment();
        if (targetFragment != null) {
            FragmentActivity activity = this$0.getActivity();
            targetFragment.onActivityResult(278, -1, activity != null ? activity.getIntent() : null);
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f46446p.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.layout_secure_account_with_mfa;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().d(Boolean.valueOf(m.i()));
        getMBinding().f38047c.setImageResource(m.i() ? R.mipmap.protect_account_security_kasa : R.mipmap.protect_account_security);
        TextView textView = getMBinding().f38051g;
        c.Companion companion = c.INSTANCE;
        textView.setText(getString(R.string.turn_on_mfa_guide_title, getString(companion.c())));
        getMBinding().f38049e.setText(getString(R.string.turn_on_mfa_subtitle_1, getString(companion.c())));
        getMBinding().f38050f.setText(getString(R.string.turn_on_mfa_subtitle_2, getString(companion.c())));
        getMBinding().f38048d.setOnClickListener(this.leaveClickListener);
        getMBinding().f38046b.setOnClickListener(this.btnTurnOnOffMfaClickListener);
        getMBinding().f38045a.setOnClickListener(this.maybeLaterClickListener);
        ft.a.m();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void ud(a mfaCallback) {
        j.h(mfaCallback, "mfaCallback");
        this.mfaCallback = mfaCallback;
    }
}
