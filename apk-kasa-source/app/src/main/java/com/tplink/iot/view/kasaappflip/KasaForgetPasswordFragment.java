package com.tplink.iot.view.kasaappflip;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.common.i;
import com.tplink.hellotp.features.accountmanagement.ui.UserEmailInputView;
import com.tplink.iot.Utils.e;
import com.tplink.iot.databinding.ActivityKasaForgotPasswordBinding;
import com.tplink.iot.view.authflip.BaseAppFlipFragment;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.view.kasaappflip.KasaForgetPasswordFragment;
import com.tplink.iot.viewmodel.authflip.AppFlipAuthViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import p20.a;

/* JADX INFO: compiled from: KasaForgetPasswordFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b*\u0001$\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001/B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\b\u0010\r\u001a\u00020\u0003H\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0007H\u0016J&\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u001b\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016H\u0016R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u00060"}, d2 = {"Lcom/tplink/iot/view/kasaappflip/KasaForgetPasswordFragment;", "Lcom/tplink/iot/view/authflip/BaseAppFlipFragment;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "Yc", "initView", "rd", "", "code", "pd", "(Ljava/lang/Integer;)V", "eventCode", "kd", "jd", "gd", "getLayoutId", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "v", "onClick", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserEmailInputView;", "d", "Lcom/tplink/hellotp/features/accountmanagement/ui/UserEmailInputView;", "layoutRegisterEmail", "Lcom/tplink/iot/databinding/ActivityKasaForgotPasswordBinding;", "e", "Lcom/tplink/iot/databinding/ActivityKasaForgotPasswordBinding;", "mBinding", "com/tplink/iot/view/kasaappflip/KasaForgetPasswordFragment$b", "f", "Lcom/tplink/iot/view/kasaappflip/KasaForgetPasswordFragment$b;", "emailTextChangeListener", "Landroid/widget/TextView$OnEditorActionListener;", "g", "Landroid/widget/TextView$OnEditorActionListener;", "emailEditorActionListener", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaForgetPasswordFragment extends BaseAppFlipFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private UserEmailInputView layoutRegisterEmail;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ActivityKasaForgotPasswordBinding mBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f55297i = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final b emailTextChangeListener = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final TextView.OnEditorActionListener emailEditorActionListener = new TextView.OnEditorActionListener() { // from class: xw.e
        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            return KasaForgetPasswordFragment.Wc(this.f92940a, textView, i11, keyEvent);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Wc(KasaForgetPasswordFragment this$0, TextView textView, int i11, KeyEvent keyEvent) {
        j.h(this$0, "this$0");
        if (i11 != 6) {
            return false;
        }
        this$0.rd();
        return true;
    }

    private final void Yc() {
        this.f49361c.W().observe(this, new Observer() { // from class: xw.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaForgetPasswordFragment.Zc(this.f92938a, (p20.a) obj);
            }
        });
        this.f49361c.M().observe(this, new Observer() { // from class: xw.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaForgetPasswordFragment.cd(this.f92939a, (p20.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zc(KasaForgetPasswordFragment this$0, a aVar) {
        Integer num;
        j.h(this$0, "this$0");
        if (aVar == null || (num = (Integer) aVar.a()) == null) {
            return;
        }
        this$0.pd(Integer.valueOf(num.intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cd(KasaForgetPasswordFragment this$0, a aVar) {
        j.h(this$0, "this$0");
        j.e(aVar);
        Integer num = (Integer) aVar.a();
        if (num == null) {
            return;
        }
        this$0.kd(Integer.valueOf(num.intValue()));
    }

    private final void gd() {
        TSnackbar.B(this, R.string.cloud_account_login_not_reg, -1).O();
    }

    private final void initView() {
        View viewFindViewById = this.f49359a.findViewById(R.id.layout_register_email);
        j.g(viewFindViewById, "rootView.findViewById(R.id.layout_register_email)");
        UserEmailInputView userEmailInputView = (UserEmailInputView) viewFindViewById;
        this.layoutRegisterEmail = userEmailInputView;
        UserEmailInputView userEmailInputView2 = null;
        if (userEmailInputView == null) {
            j.y("layoutRegisterEmail");
            userEmailInputView = null;
        }
        userEmailInputView.a(this.emailTextChangeListener);
        UserEmailInputView userEmailInputView3 = this.layoutRegisterEmail;
        if (userEmailInputView3 == null) {
            j.y("layoutRegisterEmail");
            userEmailInputView3 = null;
        }
        userEmailInputView3.b(this.emailEditorActionListener);
        ActivityKasaForgotPasswordBinding activityKasaForgotPasswordBinding = this.mBinding;
        if (activityKasaForgotPasswordBinding == null) {
            j.y("mBinding");
            activityKasaForgotPasswordBinding = null;
        }
        activityKasaForgotPasswordBinding.f27271b.setOnClickListener(this);
        UserEmailInputView userEmailInputView4 = this.layoutRegisterEmail;
        if (userEmailInputView4 == null) {
            j.y("layoutRegisterEmail");
            userEmailInputView4 = null;
        }
        userEmailInputView4.setEtEmail(this.f49361c.Y());
        UserEmailInputView userEmailInputView5 = this.layoutRegisterEmail;
        if (userEmailInputView5 == null) {
            j.y("layoutRegisterEmail");
        } else {
            userEmailInputView2 = userEmailInputView5;
        }
        userEmailInputView2.e();
        wb0.a.i(getActivity());
    }

    private final void jd() {
        TSnackbar.B(this, R.string.email_not_activated, -1).O();
    }

    private final void kd(Integer eventCode) {
        if (eventCode == null) {
            f0.y(getActivity(), getString(R.string.common_waiting));
            return;
        }
        if (eventCode.intValue() == 16) {
            AppFlipAuthViewModel appFlipAuthViewModel = this.f49361c;
            UserEmailInputView userEmailInputView = this.layoutRegisterEmail;
            if (userEmailInputView == null) {
                j.y("layoutRegisterEmail");
                userEmailInputView = null;
            }
            String etEmail = userEmailInputView.getEtEmail();
            j.g(etEmail, "layoutRegisterEmail.etEmail");
            appFlipAuthViewModel.p0(StringsKt__StringsKt.F0(etEmail).toString());
            return;
        }
        f0.j();
        int iIntValue = eventCode.intValue();
        if (iIntValue == -20200) {
            f0.C(getActivity(), getString(R.string.account_login_incorrect_email_or_psw_tip_v2));
            return;
        }
        if (iIntValue == 18) {
            gd();
        } else if (iIntValue != 19) {
            f0.C(getActivity(), getString(R.string.account_check_email_common_failed_tip));
        } else {
            jd();
        }
    }

    private final void pd(Integer code) {
        if (code == null) {
            f0.y(getActivity(), getString(R.string.common_waiting));
            return;
        }
        f0.j();
        int iIntValue = code.intValue();
        if (iIntValue == -21002) {
            e.k(getActivity());
            return;
        }
        if (iIntValue == -20600) {
            gd();
            return;
        }
        if (iIntValue == -20200) {
            f0.C(getActivity(), getString(R.string.account_login_incorrect_email_or_psw_tip_v2));
        } else if (iIntValue != 0) {
            f0.C(getActivity(), getString(R.string.common_operation_failed));
        } else {
            f0.P(getActivity(), new f0.g() { // from class: xw.f
                @Override // com.tplink.libbaseui.base.utils.f0.g
                public final void onDismiss() {
                    KasaForgetPasswordFragment.qd(this.f92941a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(KasaForgetPasswordFragment this$0) {
        j.h(this$0, "this$0");
        if (this$0.f49360b != null) {
            AppFlipAuthViewModel appFlipAuthViewModel = this$0.f49361c;
            UserEmailInputView userEmailInputView = this$0.layoutRegisterEmail;
            if (userEmailInputView == null) {
                j.y("layoutRegisterEmail");
                userEmailInputView = null;
            }
            appFlipAuthViewModel.w0(userEmailInputView.getEtEmail());
            this$0.f49360b.Od("KasaLoginFragment", null);
        }
    }

    private final void rd() {
        UserEmailInputView userEmailInputView = this.layoutRegisterEmail;
        ActivityKasaForgotPasswordBinding activityKasaForgotPasswordBinding = null;
        UserEmailInputView userEmailInputView2 = null;
        if (userEmailInputView == null) {
            j.y("layoutRegisterEmail");
            userEmailInputView = null;
        }
        if (!userEmailInputView.d()) {
            ActivityKasaForgotPasswordBinding activityKasaForgotPasswordBinding2 = this.mBinding;
            if (activityKasaForgotPasswordBinding2 == null) {
                j.y("mBinding");
            } else {
                activityKasaForgotPasswordBinding = activityKasaForgotPasswordBinding2;
            }
            activityKasaForgotPasswordBinding.f27271b.setEnabled(false);
            return;
        }
        wb0.a.g(getActivity());
        f0.w(getActivity());
        AppFlipAuthViewModel appFlipAuthViewModel = this.f49361c;
        UserEmailInputView userEmailInputView3 = this.layoutRegisterEmail;
        if (userEmailInputView3 == null) {
            j.y("layoutRegisterEmail");
        } else {
            userEmailInputView2 = userEmailInputView3;
        }
        appFlipAuthViewModel.G(userEmailInputView2.getEtEmail());
    }

    public void _$_clearFindViewByIdCache() {
        this.f55297i.clear();
    }

    @Override // com.tplink.iot.view.authflip.BaseAppFlipFragment
    public int getLayoutId() {
        return R.layout.activity_kasa_forgot_password;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.reset_button) {
            rd();
        }
    }

    @Override // com.tplink.iot.view.authflip.BaseAppFlipFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(inflater, getLayoutId(), container, false);
        j.g(viewDataBindingInflate, "inflate(inflater, getLayoutId(), container, false)");
        this.mBinding = (ActivityKasaForgotPasswordBinding) viewDataBindingInflate;
        FragmentActivity activity = getActivity();
        j.e(activity);
        this.f49361c = (AppFlipAuthViewModel) new ViewModelProvider(activity).get(AppFlipAuthViewModel.class);
        ActivityKasaForgotPasswordBinding activityKasaForgotPasswordBinding = this.mBinding;
        ActivityKasaForgotPasswordBinding activityKasaForgotPasswordBinding2 = null;
        if (activityKasaForgotPasswordBinding == null) {
            j.y("mBinding");
            activityKasaForgotPasswordBinding = null;
        }
        this.f49359a = activityKasaForgotPasswordBinding.getRoot();
        ActivityKasaForgotPasswordBinding activityKasaForgotPasswordBinding3 = this.mBinding;
        if (activityKasaForgotPasswordBinding3 == null) {
            j.y("mBinding");
        } else {
            activityKasaForgotPasswordBinding2 = activityKasaForgotPasswordBinding3;
        }
        return activityKasaForgotPasswordBinding2.getRoot();
    }

    @Override // com.tplink.iot.view.authflip.BaseAppFlipFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        Yc();
    }

    /* JADX INFO: compiled from: KasaForgetPasswordFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/view/kasaappflip/KasaForgetPasswordFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            UserEmailInputView userEmailInputView = KasaForgetPasswordFragment.this.layoutRegisterEmail;
            ActivityKasaForgotPasswordBinding activityKasaForgotPasswordBinding = null;
            if (userEmailInputView == null) {
                j.y("layoutRegisterEmail");
                userEmailInputView = null;
            }
            userEmailInputView.c();
            ActivityKasaForgotPasswordBinding activityKasaForgotPasswordBinding2 = KasaForgetPasswordFragment.this.mBinding;
            if (activityKasaForgotPasswordBinding2 == null) {
                j.y("mBinding");
            } else {
                activityKasaForgotPasswordBinding = activityKasaForgotPasswordBinding2;
            }
            activityKasaForgotPasswordBinding.f27271b.setEnabled(i.h(StringsKt__StringsKt.F0(String.valueOf(charSequence)).toString()));
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
