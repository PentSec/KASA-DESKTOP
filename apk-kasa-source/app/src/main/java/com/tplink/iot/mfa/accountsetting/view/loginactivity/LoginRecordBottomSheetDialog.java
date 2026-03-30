package com.tplink.iot.mfa.accountsetting.view.loginactivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import com.tplink.iot.databinding.BottomDialogLoginRecordBinding;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TurnOnOffMfaGuideBottomDialog;
import com.tplink.iot.view.account.AccountPasswordVerifyActivity;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libcloud.repository.TCAccountRepository;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import jt.c;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LoginRecordBottomSheetDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002)*B\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010#\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010%\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001e¨\u0006+"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/loginactivity/LoginRecordBottomSheetDialog;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/BottomDialogLoginRecordBinding;", "Lcom/tplink/cloud/bean/mfa/result/TerminalInfo;", "sd", "", "getLayoutId", "Lpf0/j;", "initView", "Landroidx/fragment/app/FragmentManager;", "g", "Landroidx/fragment/app/FragmentManager;", "supportedFragmentManager", "i", "Lcom/tplink/cloud/bean/mfa/result/TerminalInfo;", "terminalInfo", "Lcom/tplink/iot/mfa/accountsetting/view/loginactivity/LoginRecordBottomSheetDialog$b;", "k", "Lcom/tplink/iot/mfa/accountsetting/view/loginactivity/LoginRecordBottomSheetDialog$b;", "untrustListener", "Ljava/text/SimpleDateFormat;", "o", "Ljava/text/SimpleDateFormat;", "loginMonthFormat", "p", "loginHmaFormat", "q", "loginHmFormat", "Landroid/view/View$OnClickListener;", "r", "Landroid/view/View$OnClickListener;", "closeClickListener", "s", "turnOnMFAClickListener", "v", "changePasswordClickListener", "w", "untrustDeviceClickListener", "<init>", "()V", "y", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LoginRecordBottomSheetDialog extends BaseBottomSheetFragment<BottomDialogLoginRecordBinding> {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private FragmentManager supportedFragmentManager;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TerminalInfo terminalInfo;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private b untrustListener;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f46314x = new LinkedHashMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat loginMonthFormat = new SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault());

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat loginHmaFormat = new SimpleDateFormat("hh:mm a");

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final SimpleDateFormat loginHmFormat = new SimpleDateFormat("HH:mm");

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener closeClickListener = new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.loginactivity.f
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LoginRecordBottomSheetDialog.rd(this.f46324a, view);
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener turnOnMFAClickListener = new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.loginactivity.g
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LoginRecordBottomSheetDialog.td(this.f46325a, view);
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener changePasswordClickListener = new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.loginactivity.h
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LoginRecordBottomSheetDialog.qd(this.f46326a, view);
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener untrustDeviceClickListener = new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.loginactivity.i
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LoginRecordBottomSheetDialog.ud(this.f46327a, view);
        }
    };

    /* JADX INFO: renamed from: com.tplink.iot.mfa.accountsetting.view.loginactivity.LoginRecordBottomSheetDialog$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LoginRecordBottomSheetDialog.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/loginactivity/LoginRecordBottomSheetDialog$a;", "", "Lcom/tplink/cloud/bean/mfa/result/TerminalInfo;", "loginTerminalInfo", "Lcom/tplink/iot/mfa/accountsetting/view/loginactivity/LoginRecordBottomSheetDialog$b;", "untrustDeviceClickListener", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(TerminalInfo loginTerminalInfo, b untrustDeviceClickListener, FragmentManager fragmentManager) {
            j.h(loginTerminalInfo, "loginTerminalInfo");
            j.h(untrustDeviceClickListener, "untrustDeviceClickListener");
            j.h(fragmentManager, "fragmentManager");
            Bundle bundle = new Bundle();
            bundle.putString("CURRENT_SELECT_TERMINAL_INFO", xc0.b.g(loginTerminalInfo));
            LoginRecordBottomSheetDialog loginRecordBottomSheetDialog = new LoginRecordBottomSheetDialog();
            loginRecordBottomSheetDialog.supportedFragmentManager = fragmentManager;
            loginRecordBottomSheetDialog.setArguments(bundle);
            loginRecordBottomSheetDialog.untrustListener = untrustDeviceClickListener;
            loginRecordBottomSheetDialog.showSingle(fragmentManager);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LoginRecordBottomSheetDialog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/loginactivity/LoginRecordBottomSheetDialog$b;", "", "Lcom/tplink/cloud/bean/mfa/result/TerminalInfo;", "terminalInfo", "Lpf0/j;", "Ke", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void Ke(TerminalInfo terminalInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(LoginRecordBottomSheetDialog this$0, View view) {
        j.h(this$0, "this$0");
        Intent intent = new Intent(this$0.getActivity(), (Class<?>) AccountPasswordVerifyActivity.class);
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.startActivity(intent);
        }
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(LoginRecordBottomSheetDialog this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
    }

    private final TerminalInfo sd() {
        Bundle arguments = getArguments();
        boolean z11 = false;
        if (arguments != null && arguments.containsKey("CURRENT_SELECT_TERMINAL_INFO")) {
            z11 = true;
        }
        if (!z11) {
            return new TerminalInfo();
        }
        Bundle arguments2 = getArguments();
        Object objB = xc0.b.b(arguments2 != null ? arguments2.getString("CURRENT_SELECT_TERMINAL_INFO") : null, TerminalInfo.class);
        j.g(objB, "fromJson(arguments?.getS…TerminalInfo::class.java)");
        return (TerminalInfo) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(LoginRecordBottomSheetDialog this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
        TurnOnOffMfaGuideBottomDialog.Companion companion = TurnOnOffMfaGuideBottomDialog.INSTANCE;
        FragmentManager fragmentManager = this$0.supportedFragmentManager;
        if (fragmentManager == null) {
            j.y("supportedFragmentManager");
            fragmentManager = null;
        }
        companion.a(true, fragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(LoginRecordBottomSheetDialog this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
        b bVar = this$0.untrustListener;
        if (bVar != null) {
            TerminalInfo terminalInfo = this$0.terminalInfo;
            if (terminalInfo == null) {
                j.y("terminalInfo");
                terminalInfo = null;
            }
            bVar.Ke(terminalInfo);
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f46314x.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.bottom_dialog_login_record;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        String str;
        TCAccountRepository tCAccountRepository = (TCAccountRepository) s7.b.a(u10.a.g(), TCAccountRepository.class);
        this.terminalInfo = sd();
        BottomDialogLoginRecordBinding mBinding = getMBinding();
        r10.b<Boolean> value = tCAccountRepository.m0().getValue();
        TerminalInfo terminalInfo = null;
        mBinding.h(value != null ? value.c() : null);
        BottomDialogLoginRecordBinding mBinding2 = getMBinding();
        TerminalInfo terminalInfo2 = this.terminalInfo;
        if (terminalInfo2 == null) {
            j.y("terminalInfo");
            terminalInfo2 = null;
        }
        mBinding2.f(Boolean.valueOf(terminalInfo2.isTerminalBound()));
        Context context = getContext();
        if (context != null) {
            TextView textView = getMBinding().f30743e;
            Object[] objArr = new Object[4];
            c.Companion companion = jt.c.INSTANCE;
            TerminalInfo terminalInfo3 = this.terminalInfo;
            if (terminalInfo3 == null) {
                j.y("terminalInfo");
                terminalInfo3 = null;
            }
            objArr[0] = companion.e(context, terminalInfo3.getTerminalName());
            objArr[1] = getString(companion.c());
            SimpleDateFormat simpleDateFormat = this.loginMonthFormat;
            TerminalInfo terminalInfo4 = this.terminalInfo;
            if (terminalInfo4 == null) {
                j.y("terminalInfo");
                terminalInfo4 = null;
            }
            objArr[2] = simpleDateFormat.format(terminalInfo4.getLastLoginTimestamp());
            if (y.u(getContext())) {
                SimpleDateFormat simpleDateFormat2 = this.loginHmFormat;
                TerminalInfo terminalInfo5 = this.terminalInfo;
                if (terminalInfo5 == null) {
                    j.y("terminalInfo");
                    terminalInfo5 = null;
                }
                str = simpleDateFormat2.format(terminalInfo5.getLastLoginTimestamp());
            } else {
                SimpleDateFormat simpleDateFormat3 = this.loginHmaFormat;
                TerminalInfo terminalInfo6 = this.terminalInfo;
                if (terminalInfo6 == null) {
                    j.y("terminalInfo");
                    terminalInfo6 = null;
                }
                str = simpleDateFormat3.format(terminalInfo6.getLastLoginTimestamp());
            }
            objArr[3] = str;
            textView.setText(getString(R.string.login_record_bottom_dialog_title, objArr));
            getMBinding().f30740b.setTextColor(ContextCompat.getColor(context, m.i() ? R.color.common_iot_main_blue : R.color.color_3742FA));
        }
        getMBinding().f30741c.setImageResource(m.i() ? R.mipmap.icon_devices_kasa : R.mipmap.icon_devices);
        r10.b<Boolean> value2 = tCAccountRepository.m0().getValue();
        if (value2 != null ? j.c(value2.c(), Boolean.TRUE) : false) {
            TerminalInfo terminalInfo7 = this.terminalInfo;
            if (terminalInfo7 == null) {
                j.y("terminalInfo");
            } else {
                terminalInfo = terminalInfo7;
            }
            if (terminalInfo.isTerminalBound()) {
                getMBinding().f30742d.setText(getString(R.string.trusted_login_record_with_mfa_enable_bottom_dialog_subtitle, getString(jt.c.INSTANCE.c())));
            } else {
                getMBinding().f30742d.setText(getString(R.string.login_record_with_mfa_enable_bottom_dialog_subtitle, getString(jt.c.INSTANCE.c())));
            }
        } else {
            getMBinding().f30742d.setText(getString(R.string.login_record_with_mfa_disable_bottom_dialog_subtitle));
        }
        getMBinding().e(this.closeClickListener);
        getMBinding().i(this.turnOnMFAClickListener);
        getMBinding().d(this.changePasswordClickListener);
        getMBinding().j(this.untrustDeviceClickListener);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
