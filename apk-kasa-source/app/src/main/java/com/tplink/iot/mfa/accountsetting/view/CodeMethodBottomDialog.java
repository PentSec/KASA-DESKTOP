package com.tplink.iot.mfa.accountsetting.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.databinding.BottomDialogReceiveCodeMethodBinding;
import com.tplink.iot.mfa.login.view.CodeMethod;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import jt.c;
import kotlin.Metadata;

/* JADX INFO: compiled from: CodeMethodBottomDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/CodeMethodBottomDialog;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/BottomDialogReceiveCodeMethodBinding;", "", "gd", "", "getLayoutId", "Lpf0/j;", "initView", "onResume", "Lcom/tplink/iot/mfa/login/view/CodeMethod;", "g", "Lcom/tplink/iot/mfa/login/view/CodeMethod;", "codeMethod", "Landroid/view/View$OnClickListener;", "i", "Landroid/view/View$OnClickListener;", "dismissClickListener", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CodeMethodBottomDialog extends BaseBottomSheetFragment<BottomDialogReceiveCodeMethodBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private CodeMethod codeMethod;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f46188k = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener dismissClickListener = new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CodeMethodBottomDialog.cd(this.f46226a, view);
        }
    };

    /* JADX INFO: renamed from: com.tplink.iot.mfa.accountsetting.view.CodeMethodBottomDialog$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CodeMethodBottomDialog.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/CodeMethodBottomDialog$a;", "", "Lcom/tplink/iot/mfa/login/view/CodeMethod;", "codeMethod", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(CodeMethod codeMethod, FragmentManager fragmentManager) {
            kotlin.jvm.internal.j.h(codeMethod, "codeMethod");
            kotlin.jvm.internal.j.h(fragmentManager, "fragmentManager");
            CodeMethodBottomDialog codeMethodBottomDialog = new CodeMethodBottomDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("CODE_METHOD", codeMethod);
            codeMethodBottomDialog.setArguments(bundle);
            codeMethodBottomDialog.showSingle(fragmentManager);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cd(CodeMethodBottomDialog this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        CodeMethod codeMethod = this$0.codeMethod;
        CodeMethod codeMethod2 = null;
        if (codeMethod == null) {
            kotlin.jvm.internal.j.y("codeMethod");
            codeMethod = null;
        }
        if (codeMethod != CodeMethod.EMAIL) {
            CodeMethod codeMethod3 = this$0.codeMethod;
            if (codeMethod3 == null) {
                kotlin.jvm.internal.j.y("codeMethod");
            } else {
                codeMethod2 = codeMethod3;
            }
            if (codeMethod2 != CodeMethod.PUSH || !this$0.gd()) {
                FragmentActivity activity = this$0.getActivity();
                if (activity != null) {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + activity.getPackageName()));
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.setFlags(268435456);
                    this$0.startActivity(intent);
                    return;
                }
                return;
            }
        }
        this$0.dismiss();
    }

    private final boolean gd() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return NotificationManagerCompat.from(activity).areNotificationsEnabled();
        }
        return true;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f46188k.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.bottom_dialog_receive_code_method;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        Bundle arguments = getArguments();
        CodeMethod codeMethod = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("CODE_METHOD") : null;
        kotlin.jvm.internal.j.f(serializable, "null cannot be cast to non-null type com.tplink.iot.mfa.login.view.CodeMethod");
        this.codeMethod = (CodeMethod) serializable;
        getMBinding().f30757c.setImageResource(com.tplink.libbaseui.base.core.m.i() ? R.mipmap.ic_warn_kasa : R.mipmap.info);
        CodeMethod codeMethod2 = this.codeMethod;
        if (codeMethod2 == null) {
            kotlin.jvm.internal.j.y("codeMethod");
        } else {
            codeMethod = codeMethod2;
        }
        if (codeMethod == CodeMethod.PUSH) {
            TextView textView = getMBinding().f30761g;
            c.Companion companion = jt.c.INSTANCE;
            textView.setText(getString(R.string.default_method_push_code, getString(companion.c())));
            getMBinding().f30760f.setText(getString(R.string.push_code_dialog_subtitle, getString(companion.c()), getString(companion.c()), getString(companion.c())));
            getMBinding().f30759e.setImageResource(com.tplink.libbaseui.base.core.m.i() ? R.mipmap.receive_code_kasa : R.mipmap.receive_code_tapo);
        } else {
            getMBinding().f30761g.setText(getString(R.string.alternative_method_email_code));
            getMBinding().f30760f.setText(getString(R.string.email_code_dialog_subtitle, getString(jt.c.INSTANCE.c())));
            getMBinding().f30759e.setImageResource(com.tplink.libbaseui.base.core.m.i() ? R.mipmap.receive_code_email_kasa : R.mipmap.receive_code_email);
        }
        getMBinding().d(this.dismissClickListener);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        CodeMethod codeMethod = this.codeMethod;
        if (codeMethod == null) {
            kotlin.jvm.internal.j.y("codeMethod");
            codeMethod = null;
        }
        if (codeMethod == CodeMethod.EMAIL) {
            getMBinding().f30755a.setText(getString(R.string.share_device_share_device_got_it));
        } else if (gd()) {
            getMBinding().f30755a.setText(getString(R.string.share_device_share_device_got_it));
        } else {
            getMBinding().f30755a.setText(getString(R.string.allow_notification));
        }
    }
}
