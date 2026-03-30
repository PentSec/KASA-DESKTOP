package com.tplink.iot.mfa.accountsetting.view.turnonoff;

import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfo;
import com.tplink.iot.databinding.ActivityTurnOnMfaVerificationCodeBinding;
import com.tplink.iot.mfa.accountsetting.view.LoginSecurityActivity;
import com.tplink.iot.mfa.login.view.VerifyCodeView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: VerifyTurnOnOffMfaVerificationCodeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052&\u0010\u0004\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001 \u0003*\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lzy/n;", "", "Lcom/tplink/cloud/bean/mfa/result/CandidateTerminalInfo;", "kotlin.jvm.PlatformType", "tmpDataResult", "Lpf0/j;", "invoke", "(Lzy/n;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class VerifyTurnOnOffMfaVerificationCodeActivity$initViewModel$2 extends Lambda implements yf0.l<zy.n<List<? extends CandidateTerminalInfo>>, pf0.j> {
    final /* synthetic */ VerifyTurnOnOffMfaVerificationCodeActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VerifyTurnOnOffMfaVerificationCodeActivity$initViewModel$2(VerifyTurnOnOffMfaVerificationCodeActivity verifyTurnOnOffMfaVerificationCodeActivity) {
        super(1);
        this.this$0 = verifyTurnOnOffMfaVerificationCodeActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(zy.n nVar, VerifyTurnOnOffMfaVerificationCodeActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        List<? extends CandidateTerminalInfo> candidateTerminalInfoList = (List) nVar.a();
        kotlin.jvm.internal.j.g(candidateTerminalInfoList, "candidateTerminalInfoList");
        if (!candidateTerminalInfoList.isEmpty()) {
            ManageTrustDevicesActivity.INSTANCE.a(this$0, candidateTerminalInfoList);
        } else {
            this$0.gotoActivity(LoginSecurityActivity.class);
        }
        this$0.finish();
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<List<? extends CandidateTerminalInfo>> nVar) {
        invoke2((zy.n<List<CandidateTerminalInfo>>) nVar);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final zy.n<List<CandidateTerminalInfo>> nVar) {
        ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding = this.this$0.mBinding;
        VerifyCodeView verifyCodeView = null;
        if (activityTurnOnMfaVerificationCodeBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTurnOnMfaVerificationCodeBinding = null;
        }
        activityTurnOnMfaVerificationCodeBinding.f30413b.f();
        int iB = nVar.b();
        if (iB == 0) {
            ft.a.u();
            VerifyTurnOnOffMfaVerificationCodeActivity verifyTurnOnOffMfaVerificationCodeActivity = this.this$0;
            String string = verifyTurnOnOffMfaVerificationCodeActivity.getString(R.string.common_success);
            final VerifyTurnOnOffMfaVerificationCodeActivity verifyTurnOnOffMfaVerificationCodeActivity2 = this.this$0;
            f0.Q(verifyTurnOnOffMfaVerificationCodeActivity, string, new f0.g() { // from class: com.tplink.iot.mfa.accountsetting.view.turnonoff.x
                @Override // com.tplink.libbaseui.base.utils.f0.g
                public final void onDismiss() {
                    VerifyTurnOnOffMfaVerificationCodeActivity$initViewModel$2.b(nVar, verifyTurnOnOffMfaVerificationCodeActivity2);
                }
            });
            return;
        }
        ft.a.v(String.valueOf(iB));
        if (iB == -20676) {
            ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding2 = this.this$0.mBinding;
            if (activityTurnOnMfaVerificationCodeBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityTurnOnMfaVerificationCodeBinding2 = null;
            }
            activityTurnOnMfaVerificationCodeBinding2.f30413b.setEnabled(false);
            VerifyCodeView verifyCodeView2 = this.this$0.inputCodeView;
            if (verifyCodeView2 == null) {
                kotlin.jvm.internal.j.y("inputCodeView");
            } else {
                verifyCodeView = verifyCodeView2;
            }
            String string2 = this.this$0.getString(R.string.error_too_many_attampt_with_one_code);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.error…ny_attampt_with_one_code)");
            verifyCodeView.N(string2);
            return;
        }
        if (iB != -20607) {
            f0.A(this.this$0, R.string.operation_failed_try_again);
            return;
        }
        ActivityTurnOnMfaVerificationCodeBinding activityTurnOnMfaVerificationCodeBinding3 = this.this$0.mBinding;
        if (activityTurnOnMfaVerificationCodeBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityTurnOnMfaVerificationCodeBinding3 = null;
        }
        activityTurnOnMfaVerificationCodeBinding3.f30413b.setEnabled(false);
        VerifyCodeView verifyCodeView3 = this.this$0.inputCodeView;
        if (verifyCodeView3 == null) {
            kotlin.jvm.internal.j.y("inputCodeView");
        } else {
            verifyCodeView = verifyCodeView3;
        }
        String string3 = this.this$0.getString(R.string.error_incorrect_code);
        kotlin.jvm.internal.j.g(string3, "getString(R.string.error_incorrect_code)");
        verifyCodeView.N(string3);
    }
}
