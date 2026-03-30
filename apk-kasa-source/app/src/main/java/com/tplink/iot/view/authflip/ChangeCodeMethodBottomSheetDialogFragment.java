package com.tplink.iot.view.authflip;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.BottomDialogChangeCodeMethodBinding;
import com.tplink.iot.mfa.login.view.CodeMethod;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.iot.viewmodel.authflip.AppFlipAuthViewModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChangeCodeMethodBottomSheetDialogFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0016\u0010\u000e\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/view/authflip/ChangeCodeMethodBottomSheetDialogFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/BottomDialogChangeCodeMethodBinding;", "Lcom/tplink/iot/Utils/w0$i;", "", "getLayoutId", "Lpf0/j;", "d", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/widget/FrameLayout;", "behavior", "customBehavior", "Lcom/tplink/iot/viewmodel/authflip/AppFlipAuthViewModel;", "g", "Lcom/tplink/iot/viewmodel/authflip/AppFlipAuthViewModel;", "mViewModel", "Landroid/view/View$OnClickListener;", "i", "Landroid/view/View$OnClickListener;", "closeClickListener", "k", "sendClickListener", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ChangeCodeMethodBottomSheetDialogFragment extends BaseBottomSheetFragment<BottomDialogChangeCodeMethodBinding> implements w0.i {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private AppFlipAuthViewModel mViewModel;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f49365o = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener closeClickListener = new View.OnClickListener() { // from class: com.tplink.iot.view.authflip.d
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChangeCodeMethodBottomSheetDialogFragment.gd(this.f49408a, view);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener sendClickListener = new View.OnClickListener() { // from class: com.tplink.iot.view.authflip.e
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChangeCodeMethodBottomSheetDialogFragment.jd(this.f49409a, view);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(ChangeCodeMethodBottomSheetDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(ChangeCodeMethodBottomSheetDialogFragment this$0, View view) {
        MutableLiveData<CodeMethod> mutableLiveDataP;
        MutableLiveData<CodeMethod> mutableLiveDataP2;
        MutableLiveData<CodeMethod> mutableLiveDataP3;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        AppFlipAuthViewModel appFlipAuthViewModel = this$0.mViewModel;
        CodeMethod value = (appFlipAuthViewModel == null || (mutableLiveDataP3 = appFlipAuthViewModel.P()) == null) ? null : mutableLiveDataP3.getValue();
        CodeMethod codeMethod = CodeMethod.PUSH;
        if (value == codeMethod) {
            AppFlipAuthViewModel appFlipAuthViewModel2 = this$0.mViewModel;
            if (appFlipAuthViewModel2 != null && (mutableLiveDataP2 = appFlipAuthViewModel2.P()) != null) {
                mutableLiveDataP2.postValue(CodeMethod.EMAIL);
            }
        } else {
            AppFlipAuthViewModel appFlipAuthViewModel3 = this$0.mViewModel;
            if (appFlipAuthViewModel3 != null && (mutableLiveDataP = appFlipAuthViewModel3.P()) != null) {
                mutableLiveDataP.postValue(codeMethod);
            }
        }
        this$0.dismiss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f49365o.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void customBehavior(BottomSheetBehavior<FrameLayout> behavior) {
        kotlin.jvm.internal.j.h(behavior, "behavior");
        super.customBehavior(behavior);
        behavior.setState(3);
    }

    @Override // com.tplink.iot.Utils.w0.i
    public void d() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            WssAmazonInstrWebActivity.jh(activity, "https://www.tp-link.com/support/contact-technical-support/");
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.bottom_dialog_change_code_method;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(false).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        String strY;
        MutableLiveData<CodeMethod> mutableLiveDataP;
        getMBinding().f30729d.setImageResource(com.tplink.libbaseui.base.core.m.i() ? R.mipmap.ic_warn_kasa : R.mipmap.info);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.mViewModel = (AppFlipAuthViewModel) ViewModelProviders.of(activity).get(AppFlipAuthViewModel.class);
        }
        getMBinding().d(this.closeClickListener);
        getMBinding().e(this.sendClickListener);
        AppFlipAuthViewModel appFlipAuthViewModel = this.mViewModel;
        if (((appFlipAuthViewModel == null || (mutableLiveDataP = appFlipAuthViewModel.P()) == null) ? null : mutableLiveDataP.getValue()) == CodeMethod.PUSH) {
            TextView textView = getMBinding().f30727b;
            AppFlipAuthViewModel appFlipAuthViewModel2 = this.mViewModel;
            if (appFlipAuthViewModel2 == null || (strY = appFlipAuthViewModel2.U()) == null) {
                AppFlipAuthViewModel appFlipAuthViewModel3 = this.mViewModel;
                strY = appFlipAuthViewModel3 != null ? appFlipAuthViewModel3.Y() : null;
            }
            textView.setText(strY);
            getMBinding().f30726a.setText(getString(R.string.alternative_method_email_code));
            getMBinding().f30730e.setText(getString(R.string.email_verification_subtitle));
        } else {
            getMBinding().f30727b.setText(getString(R.string.default_method_push_code, getString(jt.c.INSTANCE.c())));
            getMBinding().f30726a.setText(getString(R.string.receive_code_via_push_subtitle));
            getMBinding().f30730e.setText(getString(R.string.push_verification_subtitle, getString(R.string.app_name)));
        }
        View view = getView();
        TextView textView2 = view != null ? (TextView) view.findViewById(R.id.tv_support_guide) : null;
        String string = getString(R.string.technical_support_upper);
        kotlin.jvm.internal.j.g(string, "getString(R.string.technical_support_upper)");
        w0.h(getContext(), textView2, R.string.change_method_bottom_guide, string, this);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
