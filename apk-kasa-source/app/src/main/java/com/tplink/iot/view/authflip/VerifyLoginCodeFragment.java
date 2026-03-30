package com.tplink.iot.view.authflip;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.cloud.bean.account.result.LoginV2Result;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.iot.Utils.TPLongMaterialDialogV2;
import com.tplink.iot.mfa.accountsetting.view.RefreshSendCodeView;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TPRefreshableButtonFullScreenWidth;
import com.tplink.iot.mfa.login.view.CodeMethod;
import com.tplink.iot.mfa.login.view.VerifyCodeView;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.viewmodel.authflip.AppFlipAuthViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.utils.f0;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import rh.a;

/* JADX INFO: compiled from: VerifyLoginCodeFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 82\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00019B\u0007¢\u0006\u0004\b6\u00107J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\u0016\u0010\r\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\b\u0010\u000f\u001a\u00020\u0007H\u0002J\b\u0010\u0010\u001a\u00020\u0007H\u0002J\b\u0010\u0011\u001a\u00020\u0007H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u001a\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001d\u001a\u00020\u0007H\u0016J\u0012\u0010\u001f\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0016R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u0010.R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u0006:"}, d2 = {"Lcom/tplink/iot/view/authflip/VerifyLoginCodeFragment;", "Lcom/tplink/iot/view/authflip/BaseAppFlipFragment;", "Lcom/tplink/iot/mfa/login/view/c;", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView$a;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "view", "Lpf0/j;", "kd", "rd", "Lzy/n;", "Lcom/tplink/cloud/bean/account/result/LoginV2Result;", "tmpDataWrapperResult", "jd", "yd", "gd", "qd", "Cd", "", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Aa", "", "code", "S4", "T3", "v", "onClick", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView;", "d", "Lcom/tplink/iot/mfa/login/view/VerifyCodeView;", "inputCodeView", "Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/TPRefreshableButtonFullScreenWidth;", "e", "Lcom/tplink/iot/mfa/accountsetting/view/turnonoff/TPRefreshableButtonFullScreenWidth;", "btnVerify", "Lcom/tplink/iot/mfa/accountsetting/view/RefreshSendCodeView;", "f", "Lcom/tplink/iot/mfa/accountsetting/view/RefreshSendCodeView;", "btnResend", "Landroid/widget/TextView;", "g", "Landroid/widget/TextView;", "subtitle", "i", "changeCodeTv", "Lrh/a$g;", "k", "Lrh/a$g;", "userConsentDataSyncListener", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VerifyLoginCodeFragment extends BaseAppFlipFragment implements com.tplink.iot.mfa.login.view.c, VerifyCodeView.a, View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private VerifyCodeView inputCodeView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TPRefreshableButtonFullScreenWidth btnVerify;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private RefreshSendCodeView btnResend;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private TextView subtitle;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TextView changeCodeTv;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f49395o = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final a.g userConsentDataSyncListener = new b();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(TPLongMaterialDialogV2 mTooMuchCodeDialog, VerifyLoginCodeFragment this$0, View view) {
        kotlin.jvm.internal.j.h(mTooMuchCodeDialog, "$mTooMuchCodeDialog");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        mTooMuchCodeDialog.dismiss();
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void Cd() {
        new rh.a(td0.c.o(zd0.a.r()), this.userConsentDataSyncListener, e9.c.d(AppContext.f64084c), rh.b.f(AppContext.f64084c)).r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void gd() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            f0.w(activity);
            this.f49361c.Z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jd(zy.n<LoginV2Result> nVar) {
        TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth = this.btnVerify;
        VerifyCodeView verifyCodeView = null;
        if (tPRefreshableButtonFullScreenWidth == null) {
            kotlin.jvm.internal.j.y("btnVerify");
            tPRefreshableButtonFullScreenWidth = null;
        }
        tPRefreshableButtonFullScreenWidth.f();
        if (nVar.b() != 0 || nVar.a() == null) {
            f0.C(getActivity(), getString(R.string.account_login_common_failed_tip));
            return;
        }
        f0.j();
        String errorCode = nVar.a().getErrorCode();
        if (errorCode != null) {
            int iHashCode = errorCode.hashCode();
            if (iHashCode != 48) {
                if (iHashCode != 1335971250) {
                    if (iHashCode != 1335971466) {
                        if (iHashCode == 1335971492 && errorCode.equals("-20681")) {
                            yd();
                            return;
                        }
                    } else if (errorCode.equals("-20676")) {
                        VerifyCodeView verifyCodeView2 = this.inputCodeView;
                        if (verifyCodeView2 == null) {
                            kotlin.jvm.internal.j.y("inputCodeView");
                        } else {
                            verifyCodeView = verifyCodeView2;
                        }
                        String string = getString(R.string.error_too_many_attampt_with_one_code);
                        kotlin.jvm.internal.j.g(string, "getString(R.string.error…ny_attampt_with_one_code)");
                        verifyCodeView.N(string);
                        return;
                    }
                } else if (errorCode.equals("-20607")) {
                    VerifyCodeView verifyCodeView3 = this.inputCodeView;
                    if (verifyCodeView3 == null) {
                        kotlin.jvm.internal.j.y("inputCodeView");
                    } else {
                        verifyCodeView = verifyCodeView3;
                    }
                    String string2 = getString(R.string.error_incorrect_code);
                    kotlin.jvm.internal.j.g(string2, "getString(R.string.error_incorrect_code)");
                    verifyCodeView.N(string2);
                    return;
                }
            } else if (errorCode.equals("0")) {
                kt.c.m();
                if (com.tplink.libbaseui.base.core.m.i()) {
                    qd();
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("bundle_anim_tag", true);
                if (com.tplink.libbaseui.base.core.m.i()) {
                    h2 h2Var = this.f49360b;
                    if (h2Var != null) {
                        h2Var.Od("KasaAuthFragment", bundle);
                    }
                } else {
                    h2 h2Var2 = this.f49360b;
                    if (h2Var2 != null) {
                        h2Var2.Od("AuthFragment", bundle);
                    }
                }
                uo.p.n();
                return;
            }
        }
        f0.C(getActivity(), getString(R.string.account_login_common_failed_tip));
    }

    private final void kd(View view) {
        setHasOptionsMenu(true);
        View viewFindViewById = this.f49359a.findViewById(R.id.toolbar);
        kotlin.jvm.internal.j.g(viewFindViewById, "rootView.findViewById(R.id.toolbar)");
        ((Toolbar) viewFindViewById).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.authflip.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VerifyLoginCodeFragment.pd(this.f49417a, view2);
            }
        });
        View viewFindViewById2 = view.findViewById(R.id.verify_code_subtitle);
        kotlin.jvm.internal.j.g(viewFindViewById2, "view.findViewById(R.id.verify_code_subtitle)");
        this.subtitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.input_code_view);
        kotlin.jvm.internal.j.g(viewFindViewById3, "view.findViewById(R.id.input_code_view)");
        VerifyCodeView verifyCodeView = (VerifyCodeView) viewFindViewById3;
        this.inputCodeView = verifyCodeView;
        RefreshSendCodeView refreshSendCodeView = null;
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
        verifyCodeView3.setOnViewClickedListener(this);
        View viewFindViewById4 = view.findViewById(R.id.btn_resend_code);
        kotlin.jvm.internal.j.g(viewFindViewById4, "view.findViewById(R.id.btn_resend_code)");
        RefreshSendCodeView refreshSendCodeView2 = (RefreshSendCodeView) viewFindViewById4;
        this.btnResend = refreshSendCodeView2;
        if (refreshSendCodeView2 == null) {
            kotlin.jvm.internal.j.y("btnResend");
            refreshSendCodeView2 = null;
        }
        refreshSendCodeView2.setOnClickListener(this);
        View viewFindViewById5 = view.findViewById(R.id.change_code_method_tv);
        kotlin.jvm.internal.j.g(viewFindViewById5, "view.findViewById<TextVi…id.change_code_method_tv)");
        TextView textView = (TextView) viewFindViewById5;
        this.changeCodeTv = textView;
        if (textView == null) {
            kotlin.jvm.internal.j.y("changeCodeTv");
            textView = null;
        }
        textView.setOnClickListener(this);
        if (com.tplink.libbaseui.base.core.m.i()) {
            TextView textView2 = this.changeCodeTv;
            if (textView2 == null) {
                kotlin.jvm.internal.j.y("changeCodeTv");
                textView2 = null;
            }
            textView2.setTextColor(getResources().getColor(R.color.common_iot_main_blue));
        } else {
            TextView textView3 = this.changeCodeTv;
            if (textView3 == null) {
                kotlin.jvm.internal.j.y("changeCodeTv");
                textView3 = null;
            }
            textView3.setTextColor(getResources().getColor(R.color.color_3742FA));
        }
        View viewFindViewById6 = view.findViewById(R.id.btn_verify);
        kotlin.jvm.internal.j.g(viewFindViewById6, "view.findViewById(R.id.btn_verify)");
        TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth = (TPRefreshableButtonFullScreenWidth) viewFindViewById6;
        this.btnVerify = tPRefreshableButtonFullScreenWidth;
        if (tPRefreshableButtonFullScreenWidth == null) {
            kotlin.jvm.internal.j.y("btnVerify");
            tPRefreshableButtonFullScreenWidth = null;
        }
        tPRefreshableButtonFullScreenWidth.setEnabled(false);
        TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth2 = this.btnVerify;
        if (tPRefreshableButtonFullScreenWidth2 == null) {
            kotlin.jvm.internal.j.y("btnVerify");
            tPRefreshableButtonFullScreenWidth2 = null;
        }
        tPRefreshableButtonFullScreenWidth2.setOnClickListener(this);
        if (!this.f49361c.Q()) {
            gd();
            return;
        }
        RefreshSendCodeView refreshSendCodeView3 = this.btnResend;
        if (refreshSendCodeView3 == null) {
            kotlin.jvm.internal.j.y("btnResend");
        } else {
            refreshSendCodeView = refreshSendCodeView3;
        }
        refreshSendCodeView.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(VerifyLoginCodeFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void qd() {
        x7.i.u().f().d();
        Cd();
    }

    private final void rd() {
        LiveData<zy.n<LoginV2Result>> liveDataN = this.f49361c.N();
        final yf0.l<zy.n<LoginV2Result>, pf0.j> lVar = new yf0.l<zy.n<LoginV2Result>, pf0.j>() { // from class: com.tplink.iot.view.authflip.VerifyLoginCodeFragment$setObserver$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<LoginV2Result> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(zy.n<LoginV2Result> tmpDataWrapperResult) {
                VerifyLoginCodeFragment verifyLoginCodeFragment = this.this$0;
                kotlin.jvm.internal.j.g(tmpDataWrapperResult, "tmpDataWrapperResult");
                verifyLoginCodeFragment.jd(tmpDataWrapperResult);
            }
        };
        liveDataN.observe(this, new Observer() { // from class: com.tplink.iot.view.authflip.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyLoginCodeFragment.sd(lVar, obj);
            }
        });
        LiveData<zy.n<CloudResult<Void>>> liveDataB0 = this.f49361c.b0();
        final yf0.l<zy.n<CloudResult<Void>>, pf0.j> lVar2 = new yf0.l<zy.n<CloudResult<Void>>, pf0.j>() { // from class: com.tplink.iot.view.authflip.VerifyLoginCodeFragment$setObserver$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<CloudResult<Void>> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(zy.n<CloudResult<Void>> nVar) {
                f0.j();
                RefreshSendCodeView refreshSendCodeView = null;
                if (nVar.b() == 0) {
                    RefreshSendCodeView refreshSendCodeView2 = this.this$0.btnResend;
                    if (refreshSendCodeView2 == null) {
                        kotlin.jvm.internal.j.y("btnResend");
                    } else {
                        refreshSendCodeView = refreshSendCodeView2;
                    }
                    refreshSendCodeView.l();
                    return;
                }
                if (nVar.a() == null || nVar.a().getErrorCode() != -20662) {
                    RefreshSendCodeView refreshSendCodeView3 = this.this$0.btnResend;
                    if (refreshSendCodeView3 == null) {
                        kotlin.jvm.internal.j.y("btnResend");
                    } else {
                        refreshSendCodeView = refreshSendCodeView3;
                    }
                    refreshSendCodeView.i();
                    f0.A(this.this$0.getActivity(), R.string.operation_failed_try_again);
                    return;
                }
                RefreshSendCodeView refreshSendCodeView4 = this.this$0.btnResend;
                if (refreshSendCodeView4 == null) {
                    kotlin.jvm.internal.j.y("btnResend");
                } else {
                    refreshSendCodeView = refreshSendCodeView4;
                }
                refreshSendCodeView.i();
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    jt.c.INSTANCE.h(activity);
                }
            }
        };
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.view.authflip.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyLoginCodeFragment.td(lVar2, obj);
            }
        });
        MutableLiveData<CodeMethod> mutableLiveDataP = this.f49361c.P();
        final yf0.l<CodeMethod, pf0.j> lVar3 = new yf0.l<CodeMethod, pf0.j>() { // from class: com.tplink.iot.view.authflip.VerifyLoginCodeFragment$setObserver$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CodeMethod codeMethod) {
                invoke2(codeMethod);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CodeMethod codeMethod) {
                String string;
                String string2;
                TextView textView = null;
                if (this.this$0.f49361c.Q()) {
                    RefreshSendCodeView refreshSendCodeView = this.this$0.btnResend;
                    if (refreshSendCodeView == null) {
                        kotlin.jvm.internal.j.y("btnResend");
                        refreshSendCodeView = null;
                    }
                    refreshSendCodeView.l();
                    this.this$0.f49361c.s0(false);
                } else {
                    this.this$0.gd();
                }
                TextView textView2 = this.this$0.subtitle;
                if (textView2 == null) {
                    kotlin.jvm.internal.j.y("subtitle");
                    textView2 = null;
                }
                CodeMethod codeMethod2 = CodeMethod.EMAIL;
                if (codeMethod == codeMethod2) {
                    VerifyLoginCodeFragment verifyLoginCodeFragment = this.this$0;
                    string = verifyLoginCodeFragment.getString(R.string.verify_login_code_subtitle_via_emial, verifyLoginCodeFragment.f49361c.U());
                } else {
                    VerifyLoginCodeFragment verifyLoginCodeFragment2 = this.this$0;
                    string = verifyLoginCodeFragment2.getString(R.string.verify_login_code_subtitle_via_push, verifyLoginCodeFragment2.getString(jt.c.INSTANCE.c()));
                }
                textView2.setText(string);
                TextView textView3 = this.this$0.changeCodeTv;
                if (textView3 == null) {
                    kotlin.jvm.internal.j.y("changeCodeTv");
                } else {
                    textView = textView3;
                }
                if (codeMethod == codeMethod2) {
                    VerifyLoginCodeFragment verifyLoginCodeFragment3 = this.this$0;
                    string2 = verifyLoginCodeFragment3.getString(R.string.default_method_push_code, verifyLoginCodeFragment3.getString(jt.c.INSTANCE.c()));
                } else {
                    string2 = this.this$0.getString(R.string.alternative_method_email_code);
                }
                textView.setText(string2);
            }
        };
        mutableLiveDataP.observe(this, new Observer() { // from class: com.tplink.iot.view.authflip.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                VerifyLoginCodeFragment.ud(lVar3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void yd() {
        TPLongMaterialDialogV2.Builder builder = new TPLongMaterialDialogV2.Builder(getActivity());
        final TPLongMaterialDialogV2 tPLongMaterialDialogV2Create = builder.create();
        kotlin.jvm.internal.j.g(tPLongMaterialDialogV2Create, "dialogBuilder.create()");
        builder.q(getString(R.string.session_timeout)).l(R.string.common_ok, R.color.common_iot_main_blue, new TPLongMaterialDialogV2.c() { // from class: com.tplink.iot.view.authflip.q
            @Override // com.tplink.iot.Utils.TPLongMaterialDialogV2.c
            public final void onClick(View view) {
                VerifyLoginCodeFragment.Ad(tPLongMaterialDialogV2Create, this, view);
            }
        }).d(8, 0).setCancelable(false).c(false).create();
        tPLongMaterialDialogV2Create.show();
    }

    @Override // com.tplink.iot.mfa.login.view.c
    public void Aa(boolean z11) {
        TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth = this.btnVerify;
        if (tPRefreshableButtonFullScreenWidth == null) {
            kotlin.jvm.internal.j.y("btnVerify");
            tPRefreshableButtonFullScreenWidth = null;
        }
        tPRefreshableButtonFullScreenWidth.setEnabled(z11);
    }

    @Override // com.tplink.iot.mfa.login.view.c
    public void S4(String code) {
        kotlin.jvm.internal.j.h(code, "code");
        TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth = this.btnVerify;
        TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth2 = null;
        if (tPRefreshableButtonFullScreenWidth == null) {
            kotlin.jvm.internal.j.y("btnVerify");
            tPRefreshableButtonFullScreenWidth = null;
        }
        if (tPRefreshableButtonFullScreenWidth.isEnabled()) {
            TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth3 = this.btnVerify;
            if (tPRefreshableButtonFullScreenWidth3 == null) {
                kotlin.jvm.internal.j.y("btnVerify");
            } else {
                tPRefreshableButtonFullScreenWidth2 = tPRefreshableButtonFullScreenWidth3;
            }
            tPRefreshableButtonFullScreenWidth2.e();
            this.f49361c.H(code);
        }
    }

    @Override // com.tplink.iot.mfa.login.view.VerifyCodeView.a
    public void T3() {
        wb0.a.i(getActivity());
    }

    public void _$_clearFindViewByIdCache() {
        this.f49395o.clear();
    }

    @Override // com.tplink.iot.view.authflip.BaseAppFlipFragment
    public int getLayoutId() {
        return R.layout.fragment_verify_login_code;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        VerifyCodeView verifyCodeView = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_resend_code) {
            gd();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.change_code_method_tv) {
            ChangeCodeMethodBottomSheetDialogFragment changeCodeMethodBottomSheetDialogFragment = new ChangeCodeMethodBottomSheetDialogFragment();
            FragmentManager parentFragmentManager = getParentFragmentManager();
            kotlin.jvm.internal.j.g(parentFragmentManager, "parentFragmentManager");
            changeCodeMethodBottomSheetDialogFragment.showSingle(parentFragmentManager);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_verify) {
            TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth = this.btnVerify;
            if (tPRefreshableButtonFullScreenWidth == null) {
                kotlin.jvm.internal.j.y("btnVerify");
                tPRefreshableButtonFullScreenWidth = null;
            }
            if (tPRefreshableButtonFullScreenWidth.isEnabled()) {
                TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth2 = this.btnVerify;
                if (tPRefreshableButtonFullScreenWidth2 == null) {
                    kotlin.jvm.internal.j.y("btnVerify");
                    tPRefreshableButtonFullScreenWidth2 = null;
                }
                tPRefreshableButtonFullScreenWidth2.e();
                AppFlipAuthViewModel appFlipAuthViewModel = this.f49361c;
                VerifyCodeView verifyCodeView2 = this.inputCodeView;
                if (verifyCodeView2 == null) {
                    kotlin.jvm.internal.j.y("inputCodeView");
                } else {
                    verifyCodeView = verifyCodeView2;
                }
                appFlipAuthViewModel.H(verifyCodeView.getCode());
            }
        }
    }

    @Override // com.tplink.iot.view.authflip.BaseAppFlipFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        kd(view);
        rd();
    }

    /* JADX INFO: compiled from: VerifyLoginCodeFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/authflip/VerifyLoginCodeFragment$b", "Lrh/a$g;", "Lpf0/j;", "onSuccess", "b", "P", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements a.g {
        b() {
        }

        @Override // rh.a.g
        public void P() {
        }

        @Override // rh.a.g
        public void a() {
        }

        @Override // rh.a.g
        public void b() {
        }

        @Override // rh.a.g
        public void onSuccess() {
        }
    }
}
