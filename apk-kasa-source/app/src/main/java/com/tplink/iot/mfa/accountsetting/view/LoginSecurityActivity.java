package com.tplink.iot.mfa.accountsetting.view;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import com.tplink.iot.databinding.LayoutLoginSecurityBinding;
import com.tplink.iot.mfa.accountsetting.view.CodeMethodBottomDialog;
import com.tplink.iot.mfa.accountsetting.view.changemfaemail.VerifyPasswordToChangeEmailActivity;
import com.tplink.iot.mfa.accountsetting.view.loginactivity.LoginRecordActivity;
import com.tplink.iot.mfa.accountsetting.view.trusteddevices.TrustedDevicesActivity;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TurnOnOffMfaGuideBottomDialog;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.VerifyPasswordActivity;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.VerifyTurnOnOffMfaVerificationCodeActivity;
import com.tplink.iot.mfa.login.view.CodeMethod;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jt.c;
import kotlin.Metadata;

/* JADX INFO: compiled from: LoginSecurityActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 &2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0018B\u0007¢\u0006\u0004\b$\u0010%J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0014J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 ¨\u0006'"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/LoginSecurityActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Lpf0/j;", "vh", "ph", "initView", "Lcom/tplink/iot/mfa/login/view/CodeMethod;", "codeMethod", "uh", "onStart", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "Landroid/widget/CompoundButton;", "buttonView", "", "isChecked", "onCheckedChanged", "Lcom/tplink/iot/databinding/LayoutLoginSecurityBinding;", "a", "Lcom/tplink/iot/databinding/LayoutLoginSecurityBinding;", "mBinding", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "b", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "mViewModel", "c", "Z", "firstTime", "d", "mIsFromHomeTurnMfa", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LoginSecurityActivity extends BaseActivity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private LayoutLoginSecurityBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MFASettingsViewModel mViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mIsFromHomeTurnMfa;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f46194e = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean firstTime = true;

    /* JADX INFO: renamed from: com.tplink.iot.mfa.accountsetting.view.LoginSecurityActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LoginSecurityActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/LoginSecurityActivity$a;", "", "Landroid/app/Activity;", "activity", "", "isFromHomeTurnMfa", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, boolean z11) {
            kotlin.jvm.internal.j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) LoginSecurityActivity.class);
            intent.putExtra("IS_FROM_HOME_TURN_MFA", z11);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.toolbar);
        kotlin.jvm.internal.j.f(viewFindViewById, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        setSupportActionBar((Toolbar) viewFindViewById);
        setToolbarTitle(R.string.text_login_security);
        LayoutLoginSecurityBinding layoutLoginSecurityBinding = this.mBinding;
        LayoutLoginSecurityBinding layoutLoginSecurityBinding2 = null;
        if (layoutLoginSecurityBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            layoutLoginSecurityBinding = null;
        }
        TextView textView = layoutLoginSecurityBinding.f37559a;
        MFASettingsViewModel mFASettingsViewModel = this.mViewModel;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        textView.setText(mFASettingsViewModel.J0());
        LayoutLoginSecurityBinding layoutLoginSecurityBinding3 = this.mBinding;
        if (layoutLoginSecurityBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            layoutLoginSecurityBinding3 = null;
        }
        TextView textView2 = layoutLoginSecurityBinding3.f37569p;
        c.Companion companion = jt.c.INSTANCE;
        textView2.setText(getString(R.string.default_method_push_code, getString(companion.c())));
        LayoutLoginSecurityBinding layoutLoginSecurityBinding4 = this.mBinding;
        if (layoutLoginSecurityBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            layoutLoginSecurityBinding4 = null;
        }
        layoutLoginSecurityBinding4.f37570q.setText(getString(R.string.default_method_push_code_description, getString(companion.c())));
        LayoutLoginSecurityBinding layoutLoginSecurityBinding5 = this.mBinding;
        if (layoutLoginSecurityBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            layoutLoginSecurityBinding5 = null;
        }
        layoutLoginSecurityBinding5.f37560b.setText(getString(R.string.alternative_method_email_code_description, getString(companion.c())));
        LayoutLoginSecurityBinding layoutLoginSecurityBinding6 = this.mBinding;
        if (layoutLoginSecurityBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            layoutLoginSecurityBinding6 = null;
        }
        layoutLoginSecurityBinding6.f37569p.setOnClickListener(this);
        LayoutLoginSecurityBinding layoutLoginSecurityBinding7 = this.mBinding;
        if (layoutLoginSecurityBinding7 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            layoutLoginSecurityBinding7 = null;
        }
        layoutLoginSecurityBinding7.f37571r.setOnClickListener(this);
        LayoutLoginSecurityBinding layoutLoginSecurityBinding8 = this.mBinding;
        if (layoutLoginSecurityBinding8 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            layoutLoginSecurityBinding8 = null;
        }
        layoutLoginSecurityBinding8.f37565g.setOnClickListener(this);
        LayoutLoginSecurityBinding layoutLoginSecurityBinding9 = this.mBinding;
        if (layoutLoginSecurityBinding9 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            layoutLoginSecurityBinding9 = null;
        }
        layoutLoginSecurityBinding9.f37561c.setOnClickListener(this);
        LayoutLoginSecurityBinding layoutLoginSecurityBinding10 = this.mBinding;
        if (layoutLoginSecurityBinding10 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            layoutLoginSecurityBinding2 = layoutLoginSecurityBinding10;
        }
        layoutLoginSecurityBinding2.f37566i.setOnClickListener(this);
    }

    private final void ph() {
        MFASettingsViewModel mFASettingsViewModel = (MFASettingsViewModel) new ViewModelProvider(this).get(MFASettingsViewModel.class);
        this.mViewModel = mFASettingsViewModel;
        MFASettingsViewModel mFASettingsViewModel2 = null;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        LiveData<Boolean> liveDataU0 = mFASettingsViewModel.U0();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.LoginSecurityActivity$initViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean enabled) {
                com.tplink.libbaseui.base.utils.f0.j();
                if (this.this$0.firstTime) {
                    kotlin.jvm.internal.j.g(enabled, "enabled");
                    ft.a.f(enabled.booleanValue());
                    this.this$0.firstTime = false;
                }
                LayoutLoginSecurityBinding layoutLoginSecurityBinding = null;
                if (!this.this$0.mIsFromHomeTurnMfa || enabled.booleanValue()) {
                    LayoutLoginSecurityBinding layoutLoginSecurityBinding2 = this.this$0.mBinding;
                    if (layoutLoginSecurityBinding2 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        layoutLoginSecurityBinding2 = null;
                    }
                    layoutLoginSecurityBinding2.f37562d.setVisibility(0);
                    LayoutLoginSecurityBinding layoutLoginSecurityBinding3 = this.this$0.mBinding;
                    if (layoutLoginSecurityBinding3 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        layoutLoginSecurityBinding3 = null;
                    }
                    layoutLoginSecurityBinding3.f37563e.setVisibility(8);
                } else {
                    VerifyPasswordActivity.Companion companion = VerifyPasswordActivity.INSTANCE;
                    LoginSecurityActivity loginSecurityActivity = this.this$0;
                    companion.a(loginSecurityActivity, true, loginSecurityActivity.mIsFromHomeTurnMfa);
                }
                this.this$0.mIsFromHomeTurnMfa = false;
                LayoutLoginSecurityBinding layoutLoginSecurityBinding4 = this.this$0.mBinding;
                if (layoutLoginSecurityBinding4 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    layoutLoginSecurityBinding4 = null;
                }
                layoutLoginSecurityBinding4.f37573v.setOnCheckedChangeListener(null);
                LayoutLoginSecurityBinding layoutLoginSecurityBinding5 = this.this$0.mBinding;
                if (layoutLoginSecurityBinding5 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    layoutLoginSecurityBinding5 = null;
                }
                SwitchCompat switchCompat = layoutLoginSecurityBinding5.f37573v;
                kotlin.jvm.internal.j.g(enabled, "enabled");
                switchCompat.setChecked(enabled.booleanValue());
                LayoutLoginSecurityBinding layoutLoginSecurityBinding6 = this.this$0.mBinding;
                if (layoutLoginSecurityBinding6 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    layoutLoginSecurityBinding6 = null;
                }
                layoutLoginSecurityBinding6.f37573v.setOnCheckedChangeListener(this.this$0);
                if (enabled.booleanValue()) {
                    LayoutLoginSecurityBinding layoutLoginSecurityBinding7 = this.this$0.mBinding;
                    if (layoutLoginSecurityBinding7 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        layoutLoginSecurityBinding7 = null;
                    }
                    layoutLoginSecurityBinding7.f37564f.setVisibility(0);
                    LayoutLoginSecurityBinding layoutLoginSecurityBinding8 = this.this$0.mBinding;
                    if (layoutLoginSecurityBinding8 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                    } else {
                        layoutLoginSecurityBinding = layoutLoginSecurityBinding8;
                    }
                    layoutLoginSecurityBinding.f37565g.setVisibility(0);
                    return;
                }
                LayoutLoginSecurityBinding layoutLoginSecurityBinding9 = this.this$0.mBinding;
                if (layoutLoginSecurityBinding9 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    layoutLoginSecurityBinding9 = null;
                }
                layoutLoginSecurityBinding9.f37564f.setVisibility(8);
                LayoutLoginSecurityBinding layoutLoginSecurityBinding10 = this.this$0.mBinding;
                if (layoutLoginSecurityBinding10 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    layoutLoginSecurityBinding = layoutLoginSecurityBinding10;
                }
                layoutLoginSecurityBinding.f37565g.setVisibility(8);
            }
        };
        liveDataU0.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoginSecurityActivity.qh(lVar, obj);
            }
        });
        MFASettingsViewModel mFASettingsViewModel3 = this.mViewModel;
        if (mFASettingsViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel3 = null;
        }
        LiveData<String> liveDataT0 = mFASettingsViewModel3.T0();
        final yf0.l<String, pf0.j> lVar2 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.LoginSecurityActivity$initViewModel$2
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
                LayoutLoginSecurityBinding layoutLoginSecurityBinding = this.this$0.mBinding;
                if (layoutLoginSecurityBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    layoutLoginSecurityBinding = null;
                }
                layoutLoginSecurityBinding.f37559a.setText(str);
            }
        };
        liveDataT0.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoginSecurityActivity.rh(lVar2, obj);
            }
        });
        MFASettingsViewModel mFASettingsViewModel4 = this.mViewModel;
        if (mFASettingsViewModel4 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel4 = null;
        }
        LiveData<List<TerminalInfo>> liveDataJ1 = mFASettingsViewModel4.j1();
        final yf0.l<List<TerminalInfo>, pf0.j> lVar3 = new yf0.l<List<TerminalInfo>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.LoginSecurityActivity$initViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<TerminalInfo> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<TerminalInfo> list) {
                LayoutLoginSecurityBinding layoutLoginSecurityBinding = this.this$0.mBinding;
                if (layoutLoginSecurityBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    layoutLoginSecurityBinding = null;
                }
                layoutLoginSecurityBinding.f37572s.setText(String.valueOf(list.size()));
            }
        };
        liveDataJ1.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoginSecurityActivity.sh(lVar3, obj);
            }
        });
        MFASettingsViewModel mFASettingsViewModel5 = this.mViewModel;
        if (mFASettingsViewModel5 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            mFASettingsViewModel2 = mFASettingsViewModel5;
        }
        LiveData<zy.n<Boolean>> liveDataG0 = mFASettingsViewModel2.G0();
        final yf0.l<zy.n<Boolean>, pf0.j> lVar4 = new yf0.l<zy.n<Boolean>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.LoginSecurityActivity$initViewModel$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<Boolean> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(zy.n<Boolean> nVar) {
                LayoutLoginSecurityBinding layoutLoginSecurityBinding = null;
                MFASettingsViewModel mFASettingsViewModel6 = null;
                LayoutLoginSecurityBinding layoutLoginSecurityBinding2 = null;
                if (nVar.b() != 0) {
                    this.this$0.vh();
                    com.tplink.libbaseui.base.utils.f0.A(this.this$0, R.string.common_operation_failed);
                    LayoutLoginSecurityBinding layoutLoginSecurityBinding3 = this.this$0.mBinding;
                    if (layoutLoginSecurityBinding3 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        layoutLoginSecurityBinding3 = null;
                    }
                    layoutLoginSecurityBinding3.f37567k.setVisibility(8);
                    LayoutLoginSecurityBinding layoutLoginSecurityBinding4 = this.this$0.mBinding;
                    if (layoutLoginSecurityBinding4 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                    } else {
                        layoutLoginSecurityBinding = layoutLoginSecurityBinding4;
                    }
                    layoutLoginSecurityBinding.f37568o.setVisibility(8);
                    return;
                }
                if (!kotlin.jvm.internal.j.c(nVar.a(), Boolean.TRUE)) {
                    this.this$0.vh();
                    com.tplink.libbaseui.base.utils.f0.j();
                    LayoutLoginSecurityBinding layoutLoginSecurityBinding5 = this.this$0.mBinding;
                    if (layoutLoginSecurityBinding5 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        layoutLoginSecurityBinding5 = null;
                    }
                    layoutLoginSecurityBinding5.f37567k.setVisibility(8);
                    LayoutLoginSecurityBinding layoutLoginSecurityBinding6 = this.this$0.mBinding;
                    if (layoutLoginSecurityBinding6 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                    } else {
                        layoutLoginSecurityBinding2 = layoutLoginSecurityBinding6;
                    }
                    layoutLoginSecurityBinding2.f37568o.setVisibility(0);
                    return;
                }
                LayoutLoginSecurityBinding layoutLoginSecurityBinding7 = this.this$0.mBinding;
                if (layoutLoginSecurityBinding7 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    layoutLoginSecurityBinding7 = null;
                }
                layoutLoginSecurityBinding7.f37567k.setVisibility(0);
                LayoutLoginSecurityBinding layoutLoginSecurityBinding8 = this.this$0.mBinding;
                if (layoutLoginSecurityBinding8 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    layoutLoginSecurityBinding8 = null;
                }
                layoutLoginSecurityBinding8.f37568o.setVisibility(8);
                MFASettingsViewModel mFASettingsViewModel7 = this.this$0.mViewModel;
                if (mFASettingsViewModel7 == null) {
                    kotlin.jvm.internal.j.y("mViewModel");
                    mFASettingsViewModel7 = null;
                }
                mFASettingsViewModel7.S0();
                MFASettingsViewModel mFASettingsViewModel8 = this.this$0.mViewModel;
                if (mFASettingsViewModel8 == null) {
                    kotlin.jvm.internal.j.y("mViewModel");
                } else {
                    mFASettingsViewModel6 = mFASettingsViewModel8;
                }
                mFASettingsViewModel6.k1();
            }
        };
        liveDataG0.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LoginSecurityActivity.th(lVar4, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void uh(CodeMethod codeMethod) {
        CodeMethodBottomDialog.Companion aVar = CodeMethodBottomDialog.INSTANCE;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        aVar.a(codeMethod, supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vh() {
        this.mIsFromHomeTurnMfa = false;
        LayoutLoginSecurityBinding layoutLoginSecurityBinding = this.mBinding;
        LayoutLoginSecurityBinding layoutLoginSecurityBinding2 = null;
        if (layoutLoginSecurityBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            layoutLoginSecurityBinding = null;
        }
        layoutLoginSecurityBinding.f37562d.setVisibility(0);
        LayoutLoginSecurityBinding layoutLoginSecurityBinding3 = this.mBinding;
        if (layoutLoginSecurityBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            layoutLoginSecurityBinding2 = layoutLoginSecurityBinding3;
        }
        layoutLoginSecurityBinding2.f37563e.setVisibility(8);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
        LayoutLoginSecurityBinding layoutLoginSecurityBinding = this.mBinding;
        LayoutLoginSecurityBinding layoutLoginSecurityBinding2 = null;
        if (layoutLoginSecurityBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            layoutLoginSecurityBinding = null;
        }
        layoutLoginSecurityBinding.f37573v.setOnCheckedChangeListener(null);
        LayoutLoginSecurityBinding layoutLoginSecurityBinding3 = this.mBinding;
        if (layoutLoginSecurityBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            layoutLoginSecurityBinding3 = null;
        }
        layoutLoginSecurityBinding3.f37573v.setChecked(!z11);
        LayoutLoginSecurityBinding layoutLoginSecurityBinding4 = this.mBinding;
        if (layoutLoginSecurityBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            layoutLoginSecurityBinding2 = layoutLoginSecurityBinding4;
        }
        layoutLoginSecurityBinding2.f37573v.setOnCheckedChangeListener(this);
        if (z11) {
            ft.a.o();
            VerifyPasswordActivity.INSTANCE.a(this, z11, this.mIsFromHomeTurnMfa);
        } else {
            TurnOnOffMfaGuideBottomDialog.Companion aVar = TurnOnOffMfaGuideBottomDialog.INSTANCE;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            aVar.a(false, supportFragmentManager);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.receive_code_via_app) {
            uh(CodeMethod.PUSH);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.receive_code_via_email) {
            uh(CodeMethod.EMAIL);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.layout_trusted_devices) {
            gotoActivity(TrustedDevicesActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.login_record) {
            gotoActivity(LoginRecordActivity.class);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.two_step_verification_switch) {
            gotoActivity(VerifyTurnOnOffMfaVerificationCodeActivity.class);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.change_email) {
            gotoActivity(VerifyPasswordToChangeEmailActivity.class);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.layout_login_security);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ut.layout_login_security)");
        this.mBinding = (LayoutLoginSecurityBinding) contentView;
        Intent intent = getIntent();
        if (intent == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.mIsFromHomeTurnMfa = intent.getBooleanExtra("IS_FROM_HOME_TURN_MFA", false);
        ph();
        initView();
        com.tplink.libbaseui.base.utils.f0.w(this);
        MFASettingsViewModel mFASettingsViewModel = this.mViewModel;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        mFASettingsViewModel.V0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        if (this.mIsFromHomeTurnMfa) {
            return;
        }
        MFASettingsViewModel mFASettingsViewModel = this.mViewModel;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        if (mFASettingsViewModel.U0().getValue() != null) {
            vh();
        }
    }
}
