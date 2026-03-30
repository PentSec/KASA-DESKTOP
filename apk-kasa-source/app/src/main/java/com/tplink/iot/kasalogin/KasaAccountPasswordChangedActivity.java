package com.tplink.iot.kasalogin;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import xk.b;

/* JADX INFO: compiled from: KasaAccountPasswordChangedActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"Lcom/tplink/iot/kasalogin/KasaAccountPasswordChangedActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "onBackPressed", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaAccountPasswordChangedActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<Integer, View> f45787a = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gh(KasaAccountPasswordChangedActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hh(KasaAccountPasswordChangedActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(-1);
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.fragment_common_page_with_svg_template);
        new xk.a(((ViewGroup) findViewById(android.R.id.content)).getRootView()).d(new b.C0802b().f0(getString(R.string.account_password_changed_title)).c0(getString(R.string.account_password_changed_tip)).W("svg/account/account_password_changed.svg").G(2131232495).R(new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaAccountPasswordChangedActivity.gh(this.f45911a, view);
            }
        }).V(getString(R.string.common_done)).T(new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaAccountPasswordChangedActivity.hh(this.f45913a, view);
            }
        }).E());
    }
}
