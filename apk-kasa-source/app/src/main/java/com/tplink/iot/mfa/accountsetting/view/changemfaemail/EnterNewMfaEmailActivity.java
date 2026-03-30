package com.tplink.iot.mfa.accountsetting.view.changemfaemail;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.iot.databinding.ActivityEnterNewMfaEmailBinding;
import com.tplink.iot.mfa.accountsetting.view.MFASettingsViewModel;
import com.tplink.iot.mfa.accountsetting.view.changemfaemail.VerifyNewEmailVCActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.f0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;
import zy.n;

/* JADX INFO: compiled from: EnterNewMfaEmailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u0012\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\n\u001a\u00020\u0002H\u0014R\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/changemfaemail/EnterNewMfaEmailActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "jh", "initView", "initData", "lh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onPause", "Lcom/tplink/iot/databinding/ActivityEnterNewMfaEmailBinding;", "a", "Lcom/tplink/iot/databinding/ActivityEnterNewMfaEmailBinding;", "mBinding", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "b", "Lcom/tplink/iot/mfa/accountsetting/view/MFASettingsViewModel;", "mViewModel", "", "c", "Ljava/lang/String;", "mfaEmailChangeId", "<init>", "()V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class EnterNewMfaEmailActivity extends BaseActivity {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityEnterNewMfaEmailBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MFASettingsViewModel mViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mfaEmailChangeId;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f46236d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.mfa.accountsetting.view.changemfaemail.EnterNewMfaEmailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EnterNewMfaEmailActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/mfa/accountsetting/view/changemfaemail/EnterNewMfaEmailActivity$a;", "", "Landroid/app/Activity;", "activity", "", "mfaEmailChangeId", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String mfaEmailChangeId) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(mfaEmailChangeId, "mfaEmailChangeId");
            Intent intent = new Intent(activity, (Class<?>) EnterNewMfaEmailActivity.class);
            intent.putExtra("MFA_EMAIL_CHANGE_ID", mfaEmailChangeId);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ih(EnterNewMfaEmailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        wb0.a.g(this$0);
        ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding = this$0.mBinding;
        ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding2 = null;
        String str = null;
        if (activityEnterNewMfaEmailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnterNewMfaEmailBinding = null;
        }
        if (!ac0.b.c(StringsKt__StringsKt.F0(String.valueOf(activityEnterNewMfaEmailBinding.f26753c.getText())).toString())) {
            ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding3 = this$0.mBinding;
            if (activityEnterNewMfaEmailBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityEnterNewMfaEmailBinding3 = null;
            }
            activityEnterNewMfaEmailBinding3.f26751a.f();
            ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding4 = this$0.mBinding;
            if (activityEnterNewMfaEmailBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityEnterNewMfaEmailBinding2 = activityEnterNewMfaEmailBinding4;
            }
            activityEnterNewMfaEmailBinding2.f26754d.setError(this$0.getString(R.string.account_invalid_email_address));
            return;
        }
        MFASettingsViewModel mFASettingsViewModel = this$0.mViewModel;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding5 = this$0.mBinding;
        if (activityEnterNewMfaEmailBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnterNewMfaEmailBinding5 = null;
        }
        String string = StringsKt__StringsKt.F0(String.valueOf(activityEnterNewMfaEmailBinding5.f26753c.getText())).toString();
        String str2 = this$0.mfaEmailChangeId;
        if (str2 == null) {
            kotlin.jvm.internal.j.y("mfaEmailChangeId");
        } else {
            str = str2;
        }
        mFASettingsViewModel.X0(string, str);
    }

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("MFA_EMAIL_CHANGE_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mfaEmailChangeId = stringExtra;
    }

    private final void initView() {
        ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding = this.mBinding;
        ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding2 = null;
        if (activityEnterNewMfaEmailBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnterNewMfaEmailBinding = null;
        }
        activityEnterNewMfaEmailBinding.f26755e.setNavigationIcon(R.mipmap.close);
        ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding3 = this.mBinding;
        if (activityEnterNewMfaEmailBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnterNewMfaEmailBinding3 = null;
        }
        activityEnterNewMfaEmailBinding3.f26753c.requestFocus();
        wb0.a.i(this);
        ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding4 = this.mBinding;
        if (activityEnterNewMfaEmailBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnterNewMfaEmailBinding4 = null;
        }
        activityEnterNewMfaEmailBinding4.f26753c.addTextChangedListener(new b());
        ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding5 = this.mBinding;
        if (activityEnterNewMfaEmailBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityEnterNewMfaEmailBinding5 = null;
        }
        activityEnterNewMfaEmailBinding5.f26751a.setEnabled(false);
        ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding6 = this.mBinding;
        if (activityEnterNewMfaEmailBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            activityEnterNewMfaEmailBinding2 = activityEnterNewMfaEmailBinding6;
        }
        activityEnterNewMfaEmailBinding2.f26751a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnterNewMfaEmailActivity.ih(this.f46259a, view);
            }
        });
    }

    private final void jh() {
        MFASettingsViewModel mFASettingsViewModel = (MFASettingsViewModel) ViewModelProviders.of(this).get(MFASettingsViewModel.class);
        this.mViewModel = mFASettingsViewModel;
        if (mFASettingsViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            mFASettingsViewModel = null;
        }
        LiveData<n<CloudResult<Void>>> liveDataA1 = mFASettingsViewModel.a1();
        final yf0.l<n<CloudResult<Void>>, pf0.j> lVar = new yf0.l<n<CloudResult<Void>>, pf0.j>() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.EnterNewMfaEmailActivity$initViewModel$1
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
                ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding = this.this$0.mBinding;
                ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding2 = null;
                if (activityEnterNewMfaEmailBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    activityEnterNewMfaEmailBinding = null;
                }
                activityEnterNewMfaEmailBinding.f26751a.f();
                if (nVar.b() != 0) {
                    if (nVar.a() != null) {
                        int errorCode = nVar.a().getErrorCode();
                        if (errorCode == -20681) {
                            jt.c.INSTANCE.f(this.this$0);
                            return;
                        } else {
                            if (errorCode == -20662) {
                                jt.c.INSTANCE.h(this.this$0);
                                return;
                            }
                            f0.A(this.this$0, R.string.operation_failed_try_again);
                        }
                    }
                    f0.A(this.this$0, R.string.common_operation_failed);
                    return;
                }
                VerifyNewEmailVCActivity.a aVar = VerifyNewEmailVCActivity.f46244i;
                EnterNewMfaEmailActivity enterNewMfaEmailActivity = this.this$0;
                String str = enterNewMfaEmailActivity.mfaEmailChangeId;
                if (str == null) {
                    kotlin.jvm.internal.j.y("mfaEmailChangeId");
                    str = null;
                }
                ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding3 = this.this$0.mBinding;
                if (activityEnterNewMfaEmailBinding3 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                } else {
                    activityEnterNewMfaEmailBinding2 = activityEnterNewMfaEmailBinding3;
                }
                aVar.a(enterNewMfaEmailActivity, str, StringsKt__StringsKt.F0(String.valueOf(activityEnterNewMfaEmailBinding2.f26753c.getText())).toString());
                this.this$0.finish();
            }
        };
        liveDataA1.observe(this, new Observer() { // from class: com.tplink.iot.mfa.accountsetting.view.changemfaemail.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EnterNewMfaEmailActivity.kh(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void lh() {
        ft.a.g();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_enter_new_mfa_email);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…vity_enter_new_mfa_email)");
        this.mBinding = (ActivityEnterNewMfaEmailBinding) contentView;
        jh();
        initView();
        initData();
        lh();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        wb0.a.g(this);
    }

    /* JADX INFO: compiled from: EnterNewMfaEmailActivity.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/mfa/accountsetting/view/changemfaemail/EnterNewMfaEmailActivity$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding = EnterNewMfaEmailActivity.this.mBinding;
            ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding2 = null;
            if (activityEnterNewMfaEmailBinding == null) {
                kotlin.jvm.internal.j.y("mBinding");
                activityEnterNewMfaEmailBinding = null;
            }
            activityEnterNewMfaEmailBinding.f26754d.setErrorEnabled(false);
            ActivityEnterNewMfaEmailBinding activityEnterNewMfaEmailBinding3 = EnterNewMfaEmailActivity.this.mBinding;
            if (activityEnterNewMfaEmailBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
            } else {
                activityEnterNewMfaEmailBinding2 = activityEnterNewMfaEmailBinding3;
            }
            activityEnterNewMfaEmailBinding2.f26751a.setEnabled(ac0.b.c(StringsKt__StringsKt.F0(String.valueOf(editable)).toString()));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
