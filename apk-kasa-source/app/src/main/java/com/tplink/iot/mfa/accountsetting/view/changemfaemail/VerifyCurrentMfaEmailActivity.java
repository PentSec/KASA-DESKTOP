package com.tplink.iot.mfa.accountsetting.view.changemfaemail;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.mfa.result.CheckOldMFAEmailResult;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivityVerifyCurrentMfaEmailBinding;
import com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel;
import com.tplink.iot.mfa.accountsetting.view.changemfaemail.EnterNewMfaEmailActivity;
import com.tplink.iot.mfa.login.view.VerifyCodeView;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import zy.n;

/* JADX INFO: compiled from: VerifyCurrentMfaEmailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007*\u0001#\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0004H\u0014R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/changemfaemail/VerifyCurrentMfaEmailActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/mfa/login/view/c;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "nh", "initView", "rh", "sh", "", "code", "uh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Aa", "S4", "Landroid/view/View;", "v", "onClick", "onPause", "Lcom/tplink/iot/databinding/ActivityVerifyCurrentMfaEmailBinding;", "a", "Lcom/tplink/iot/databinding/ActivityVerifyCurrentMfaEmailBinding;", "mBinding", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView;", "b", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView;", "inputCodeView", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "c", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "mViewModel", "com/tplink/iot/mfa/accountsetting/view/changemfaemail/VerifyCurrentMfaEmailActivity$a", "d", "Lcom/tplink/iot/mfa/accountsetting/view/changemfaemail/VerifyCurrentMfaEmailActivity$a;", "onInputCodeViewClickListener", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VerifyCurrentMfaEmailActivity extends BaseActivity implements com.tplink.iot.mfa.login.view.c, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityVerifyCurrentMfaEmailBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private VerifyCodeView inputCodeView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private MFASettingsViewModel mViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f46242e = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final a onInputCodeViewClickListener = new a();

    /* JADX INFO: compiled from: VerifyCurrentMfaEmailActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/mfa/accountsetting/view/changemfaemail/VerifyCurrentMfaEmailActivity$a", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView$a;", "Lpf0/j;", "T3", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements VerifyCodeView.a {
        a() {
        }

        @Override // com.tplink.iot.mfa.login.view.VerifyCodeView.a
        public void T3() {
            wb0.a.i(VerifyCurrentMfaEmailActivity.this);
        }
    }

    private final void initView() {
        ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding = this.mBinding;
        MFASettingsViewModel mFASettingsViewModel = null;
        if (activityVerifyCurrentMfaEmailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyCurrentMfaEmailBinding = null;
        }
        activityVerifyCurrentMfaEmailBinding.d(Boolean.FALSE);
        ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding2 = this.mBinding;
        if (activityVerifyCurrentMfaEmailBinding2 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyCurrentMfaEmailBinding2 = null;
        }
        activityVerifyCurrentMfaEmailBinding2.f30483g.setNavigationIcon(R.mipmap.close);
        ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding3 = this.mBinding;
        if (activityVerifyCurrentMfaEmailBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyCurrentMfaEmailBinding3 = null;
        }
        activityVerifyCurrentMfaEmailBinding3.f30478b.setOnClickListener(this);
        ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding4 = this.mBinding;
        if (activityVerifyCurrentMfaEmailBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyCurrentMfaEmailBinding4 = null;
        }
        View view = activityVerifyCurrentMfaEmailBinding4.f30482f;
        kotlin.jvm.internal.j.f(view, "null cannot be cast to non-null type com.tplink.iot.mfa.login.view.VerifyCodeView");
        VerifyCodeView verifyCodeView = (VerifyCodeView) view;
        this.inputCodeView = verifyCodeView;
        if (verifyCodeView == null) {
            kotlin.jvm.internal.j.y("inputCodeView");
            verifyCodeView = null;
        }
        verifyCodeView.setOnTextChangeListener(this);
        VerifyCodeView verifyCodeView2 = this.inputCodeView;
        if (verifyCodeView2 == null) {
            kotlin.jvm.internal.j.y("inputCodeView");
            verifyCodeView2 = null;
        }
        verifyCodeView2.P();
        VerifyCodeView verifyCodeView3 = this.inputCodeView;
        if (verifyCodeView3 == null) {
            kotlin.jvm.internal.j.y("inputCodeView");
            verifyCodeView3 = null;
        }
        verifyCodeView3.setOnViewClickedListener(this.onInputCodeViewClickListener);
        wb0.a.i(this);
        ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding5 = this.mBinding;
        if (activityVerifyCurrentMfaEmailBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyCurrentMfaEmailBinding5 = null;
        }
        activityVerifyCurrentMfaEmailBinding5.f30479c.setOnClickListener(this);
        String string = getString(R.string.technical_support_upper);
        kotlin.jvm.internal.j.g(string, "getString(R.string.technical_support_upper)");
        ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding6 = this.mBinding;
        if (activityVerifyCurrentMfaEmailBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyCurrentMfaEmailBinding6 = null;
        }
        w0.h(this, activityVerifyCurrentMfaEmailBinding6.f30480d, R.string.change_method_bottom_guide, string, new w0.i() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.c
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                VerifyCurrentMfaEmailActivity.mh(this.f46261a);
            }
        });
        ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding7 = this.mBinding;
        if (activityVerifyCurrentMfaEmailBinding7 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyCurrentMfaEmailBinding7 = null;
        }
        activityVerifyCurrentMfaEmailBinding7.f30479c.k();
        MFASettingsViewModel mFASettingsViewModel2 = this.mViewModel;
        if (mFASettingsViewModel2 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            mFASettingsViewModel = mFASettingsViewModel2;
        }
        mFASettingsViewModel.c1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(VerifyCurrentMfaEmailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WssAmazonInstrWebActivity.jh(this$0, "https://www.tp-link.com/support/contact-technical-support/");
    }

    private final void nh() {
        MFASettingsViewModel mFASettingsViewModel = (MFASettingsViewModel) ViewModelProviders.of(this).get(MFASettingsViewModel.class);
        this.mViewModel = mFASettingsViewModel;
        MFASettingsViewModel mFASettingsViewModel2 = null;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        LiveData<String> liveDataT0 = mFASettingsViewModel.T0();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.VerifyCurrentMfaEmailActivity$initViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding = this.this$0.mBinding;
                if (activityVerifyCurrentMfaEmailBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityVerifyCurrentMfaEmailBinding = null;
                }
                activityVerifyCurrentMfaEmailBinding.f30484i.setText(this.this$0.getString(R.string.verify_turn_on_mfa_code_subtitle, str));
            }
        };
        liveDataT0.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyCurrentMfaEmailActivity.oh(lVar, obj);
            }
        });
        MFASettingsViewModel mFASettingsViewModel3 = this.mViewModel;
        if (mFASettingsViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel3 = null;
        }
        LiveData<n<CloudResult<Void>>> liveDataB1 = mFASettingsViewModel3.b1();
        final yf0.l<n<CloudResult<Void>>, pf0.j> lVar2 = new yf0.l<n<CloudResult<Void>>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.VerifyCurrentMfaEmailActivity$initViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(n<CloudResult<Void>> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(n<CloudResult<Void>> nVar) {
                f0.j();
                ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding = null;
                if (nVar.b() == 0) {
                    ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding2 = this.this$0.mBinding;
                    if (activityVerifyCurrentMfaEmailBinding2 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                    } else {
                        activityVerifyCurrentMfaEmailBinding = activityVerifyCurrentMfaEmailBinding2;
                    }
                    activityVerifyCurrentMfaEmailBinding.f30479c.l();
                    return;
                }
                if (nVar.a() == null) {
                    f0.A(this.this$0, R.string.common_operation_failed);
                } else {
                    if (nVar.a().getErrorCode() == -20662) {
                        ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding3 = this.this$0.mBinding;
                        if (activityVerifyCurrentMfaEmailBinding3 == null) {
                            kotlin.jvm.internal.j.y("mBinding");
                        } else {
                            activityVerifyCurrentMfaEmailBinding = activityVerifyCurrentMfaEmailBinding3;
                        }
                        activityVerifyCurrentMfaEmailBinding.f30479c.i();
                        this.this$0.sh();
                        return;
                    }
                    f0.A(this.this$0, R.string.operation_failed_try_again);
                }
                ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding4 = this.this$0.mBinding;
                if (activityVerifyCurrentMfaEmailBinding4 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityVerifyCurrentMfaEmailBinding = activityVerifyCurrentMfaEmailBinding4;
                }
                activityVerifyCurrentMfaEmailBinding.f30479c.i();
            }
        };
        liveDataB1.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyCurrentMfaEmailActivity.ph(lVar2, obj);
            }
        });
        MFASettingsViewModel mFASettingsViewModel4 = this.mViewModel;
        if (mFASettingsViewModel4 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            mFASettingsViewModel2 = mFASettingsViewModel4;
        }
        LiveData<n<CheckOldMFAEmailResult>> liveDataI0 = mFASettingsViewModel2.I0();
        final yf0.l<n<CheckOldMFAEmailResult>, pf0.j> lVar3 = new yf0.l<n<CheckOldMFAEmailResult>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.VerifyCurrentMfaEmailActivity$initViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(n<CheckOldMFAEmailResult> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(n<CheckOldMFAEmailResult> nVar) {
                ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding = this.this$0.mBinding;
                VerifyCodeView verifyCodeView = null;
                if (activityVerifyCurrentMfaEmailBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityVerifyCurrentMfaEmailBinding = null;
                }
                activityVerifyCurrentMfaEmailBinding.f30478b.f();
                int iB = nVar.b();
                if (iB == 0) {
                    CheckOldMFAEmailResult checkOldMFAEmailResultA = nVar.a();
                    EnterNewMfaEmailActivity.Companion companion = EnterNewMfaEmailActivity.INSTANCE;
                    VerifyCurrentMfaEmailActivity verifyCurrentMfaEmailActivity = this.this$0;
                    String mfaEmailChangeID = checkOldMFAEmailResultA.getMfaEmailChangeID();
                    kotlin.jvm.internal.j.g(mfaEmailChangeID, "checkOldMFAEmailResult.mfaEmailChangeID");
                    companion.a(verifyCurrentMfaEmailActivity, mfaEmailChangeID);
                    this.this$0.finish();
                    return;
                }
                if (iB == -20676) {
                    ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding2 = this.this$0.mBinding;
                    if (activityVerifyCurrentMfaEmailBinding2 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        activityVerifyCurrentMfaEmailBinding2 = null;
                    }
                    activityVerifyCurrentMfaEmailBinding2.f30478b.setEnabled(false);
                    VerifyCodeView verifyCodeView2 = this.this$0.inputCodeView;
                    if (verifyCodeView2 == null) {
                        kotlin.jvm.internal.j.y("inputCodeView");
                    } else {
                        verifyCodeView = verifyCodeView2;
                    }
                    String string = this.this$0.getString(R.string.error_too_many_attampt_with_one_code);
                    kotlin.jvm.internal.j.g(string, "getString(R.string.error…ny_attampt_with_one_code)");
                    verifyCodeView.N(string);
                    return;
                }
                if (iB != -20607) {
                    f0.A(this.this$0, R.string.operation_failed_try_again);
                    return;
                }
                ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding3 = this.this$0.mBinding;
                if (activityVerifyCurrentMfaEmailBinding3 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityVerifyCurrentMfaEmailBinding3 = null;
                }
                activityVerifyCurrentMfaEmailBinding3.f30478b.setEnabled(false);
                VerifyCodeView verifyCodeView3 = this.this$0.inputCodeView;
                if (verifyCodeView3 == null) {
                    kotlin.jvm.internal.j.y("inputCodeView");
                } else {
                    verifyCodeView = verifyCodeView3;
                }
                String string2 = this.this$0.getString(R.string.error_incorrect_code);
                kotlin.jvm.internal.j.g(string2, "getString(R.string.error_incorrect_code)");
                verifyCodeView.N(string2);
            }
        };
        liveDataI0.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyCurrentMfaEmailActivity.qh(lVar3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void rh() {
        ft.a.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sh() {
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(this);
        final TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        kotlin.jvm.internal.j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
        builder.g(getString(R.string.two_many_code_request_in_24_hours)).l(R.string.common_ok, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.g
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                VerifyCurrentMfaEmailActivity.th(tPLongMaterialDialogV2Create, view);
            }
        }).d(8, 0).setCancelable(false).c(false).create();
        tPLongMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(TPLongMaterialDialogV2 mTooMuchCodeDialog, View view) {
        kotlin.jvm.internal.j.h(mTooMuchCodeDialog, "$mTooMuchCodeDialog");
        mTooMuchCodeDialog.dismiss();
    }

    private final void uh(String str) {
        wb0.a.g(this);
        MFASettingsViewModel mFASettingsViewModel = this.mViewModel;
        VerifyCodeView verifyCodeView = null;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        VerifyCodeView verifyCodeView2 = this.inputCodeView;
        if (verifyCodeView2 == null) {
            kotlin.jvm.internal.j.y("inputCodeView");
        } else {
            verifyCodeView = verifyCodeView2;
        }
        mFASettingsViewModel.w0(verifyCodeView.getCode());
    }

    @Override // com.tplink.iot.mfa.login.view.c
    public void Aa(boolean z11) {
        ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding = this.mBinding;
        if (activityVerifyCurrentMfaEmailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyCurrentMfaEmailBinding = null;
        }
        activityVerifyCurrentMfaEmailBinding.d(Boolean.valueOf(z11));
    }

    @Override // com.tplink.iot.mfa.login.view.c
    public void S4(String code) {
        kotlin.jvm.internal.j.h(code, "code");
        ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding = this.mBinding;
        if (activityVerifyCurrentMfaEmailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyCurrentMfaEmailBinding = null;
        }
        if (activityVerifyCurrentMfaEmailBinding.f30478b.isEnabled()) {
            uh(code);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        VerifyCodeView verifyCodeView = null;
        MFASettingsViewModel mFASettingsViewModel = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.btn_resend_code) {
            if (numValueOf != null && numValueOf.intValue() == R.id.btn_continue) {
                VerifyCodeView verifyCodeView2 = this.inputCodeView;
                if (verifyCodeView2 == null) {
                    kotlin.jvm.internal.j.y("inputCodeView");
                } else {
                    verifyCodeView = verifyCodeView2;
                }
                uh(verifyCodeView.getCode());
                return;
            }
            return;
        }
        f0.w(this);
        ActivityVerifyCurrentMfaEmailBinding activityVerifyCurrentMfaEmailBinding = this.mBinding;
        if (activityVerifyCurrentMfaEmailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityVerifyCurrentMfaEmailBinding = null;
        }
        activityVerifyCurrentMfaEmailBinding.f30479c.k();
        MFASettingsViewModel mFASettingsViewModel2 = this.mViewModel;
        if (mFASettingsViewModel2 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            mFASettingsViewModel = mFASettingsViewModel2;
        }
        mFASettingsViewModel.c1();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_verify_current_mfa_email);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…verify_current_mfa_email)");
        this.mBinding = (ActivityVerifyCurrentMfaEmailBinding) contentView;
        nh();
        initView();
        rh();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        wb0.a.g(this);
    }
}
