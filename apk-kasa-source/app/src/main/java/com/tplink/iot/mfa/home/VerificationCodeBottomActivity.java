package com.tplink.iot.mfa.home;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.databinding.ActivityVerificationCodeBottomSheetBinding;
import com.tplink.iot.mfa.home.VerificationCodeBottomActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import java.util.LinkedHashMap;
import java.util.Map;
import jt.c;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: VerificationCodeBottomActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/mfa/home/VerificationCodeBottomActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Lcom/tplink/iot/databinding/ActivityVerificationCodeBottomSheetBinding;", "a", "Lcom/tplink/iot/databinding/ActivityVerificationCodeBottomSheetBinding;", "mBinding", "<init>", "()V", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VerificationCodeBottomActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityVerificationCodeBottomSheetBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f46449b = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gh(VerificationCodeBottomActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hh(VerificationCodeBottomActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.finish();
    }

    private final void initView() {
        ActivityVerificationCodeBottomSheetBinding activityVerificationCodeBottomSheetBinding = this.mBinding;
        ActivityVerificationCodeBottomSheetBinding activityVerificationCodeBottomSheetBinding2 = null;
        if (activityVerificationCodeBottomSheetBinding == null) {
            j.y("mBinding");
            activityVerificationCodeBottomSheetBinding = null;
        }
        activityVerificationCodeBottomSheetBinding.f30469e.setImageResource(m.i() ? R.mipmap.icon_edit_password_highlight_kasa : R.mipmap.icon_edit_password_highlight);
        ActivityVerificationCodeBottomSheetBinding activityVerificationCodeBottomSheetBinding3 = this.mBinding;
        if (activityVerificationCodeBottomSheetBinding3 == null) {
            j.y("mBinding");
            activityVerificationCodeBottomSheetBinding3 = null;
        }
        TextView textView = activityVerificationCodeBottomSheetBinding3.f30471g;
        c.Companion companion = c.INSTANCE;
        textView.setText(getString(R.string.account_verification_code, getString(companion.c())));
        ActivityVerificationCodeBottomSheetBinding activityVerificationCodeBottomSheetBinding4 = this.mBinding;
        if (activityVerificationCodeBottomSheetBinding4 == null) {
            j.y("mBinding");
            activityVerificationCodeBottomSheetBinding4 = null;
        }
        activityVerificationCodeBottomSheetBinding4.f30470f.setText(getString(R.string.account_current_verification_code, getString(companion.c())));
        String stringExtra = getIntent().getStringExtra("VERIFICATION_CODE");
        if (stringExtra != null) {
            StringBuilder sb2 = new StringBuilder(stringExtra);
            sb2.insert(3, '-');
            ActivityVerificationCodeBottomSheetBinding activityVerificationCodeBottomSheetBinding5 = this.mBinding;
            if (activityVerificationCodeBottomSheetBinding5 == null) {
                j.y("mBinding");
                activityVerificationCodeBottomSheetBinding5 = null;
            }
            activityVerificationCodeBottomSheetBinding5.f30472i.setText(sb2.toString());
        }
        ActivityVerificationCodeBottomSheetBinding activityVerificationCodeBottomSheetBinding6 = this.mBinding;
        if (activityVerificationCodeBottomSheetBinding6 == null) {
            j.y("mBinding");
            activityVerificationCodeBottomSheetBinding6 = null;
        }
        activityVerificationCodeBottomSheetBinding6.f30466b.setOnClickListener(new View.OnClickListener() { // from class: gt.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerificationCodeBottomActivity.gh(this.f76766a, view);
            }
        });
        ActivityVerificationCodeBottomSheetBinding activityVerificationCodeBottomSheetBinding7 = this.mBinding;
        if (activityVerificationCodeBottomSheetBinding7 == null) {
            j.y("mBinding");
        } else {
            activityVerificationCodeBottomSheetBinding2 = activityVerificationCodeBottomSheetBinding7;
        }
        activityVerificationCodeBottomSheetBinding2.f30465a.setOnClickListener(new View.OnClickListener() { // from class: gt.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VerificationCodeBottomActivity.hh(this.f76767a, view);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_verification_code_bottom_sheet);
        j.g(contentView, "setContentView(this, R.l…cation_code_bottom_sheet)");
        this.mBinding = (ActivityVerificationCodeBottomSheetBinding) contentView;
        initView();
    }
}
