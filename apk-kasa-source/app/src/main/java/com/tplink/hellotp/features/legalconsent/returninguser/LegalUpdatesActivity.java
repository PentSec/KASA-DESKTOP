package com.tplink.hellotp.features.legalconsent.returninguser;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.accountmanagement.accountsetting.AccountSettingCountry;
import com.tplink.hellotp.features.accountmanagement.accountsetting.AccountSettingFragment;
import com.tplink.hellotp.util.r;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class LegalUpdatesActivity extends TPActivity implements sh.a, AccountSettingFragment.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f17926f = "LegalUpdatesActivity";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f17927g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f17928i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f17929k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f17930o;

    static {
        String simpleName = LegalUpdatesActivity.class.getSimpleName();
        f17927g = simpleName + ".EXTRA_ADD_VIEW_DEVICE_TYPE";
        f17928i = simpleName + ".EXTRA_TOU_UPDATED";
        f17929k = simpleName + ".EXTRA_PP_UPDATED";
        f17930o = simpleName + ".EXTRA_SELECT_COUNTRY";
    }

    private String oh() {
        return getIntent().getStringExtra(f17927g);
    }

    private boolean ph() {
        Intent intent = getIntent();
        String str = f17930o;
        if (intent.hasExtra(str)) {
            return getIntent().getBooleanExtra(str, false);
        }
        return false;
    }

    private String qh() {
        return e9.c.d(this).b();
    }

    private void rh() {
        if (ph() && TextUtils.isEmpty(qh())) {
            L2(SelectCountryIntroFragment.Ed(), SelectCountryIntroFragment.f17931p);
        } else {
            L2(TermsOfUseUpdatedFragment.xe(oh()), TermsOfUseUpdatedFragment.f17937z);
        }
    }

    private boolean sh() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof pn.d)) {
            return false;
        }
        return ((pn.d) lifecycleOwnerFindFragmentById).onBackPressed();
    }

    private void th() {
        if (this.f10593e) {
            w00.a.i(this);
        }
    }

    public static void uh(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) LegalUpdatesActivity.class);
        intent.putExtra(f17930o, true);
        activity.startActivity(intent);
    }

    @Override // sh.a
    public void Kb() {
        L2(AccountSettingFragment.ce(false), AccountSettingFragment.f11437w);
    }

    public void L2(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().add(i.content, fragment, str).addToBackStack(str).commit();
            }
        } catch (IllegalStateException e11) {
            r.b(f17926f, r.d(e11));
        }
    }

    @Override // com.tplink.hellotp.features.accountmanagement.accountsetting.AccountSettingFragment.c
    public void U7() {
        if (rh.b.f(this).d() == null) {
            u5();
        } else {
            L2(TermsOfUseUpdatedFragment.xe(oh()), TermsOfUseUpdatedFragment.f17937z);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (sh()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        String str = TermsOfUseUpdatedFragment.f17937z;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
        if (fragmentFindFragmentByTag == null || !(fragmentFindFragmentByTag instanceof TermsOfUseUpdatedFragment)) {
            rh();
        } else {
            L2(fragmentFindFragmentByTag, str);
        }
    }

    @Override // com.tplink.hellotp.features.accountmanagement.accountsetting.AccountSettingFragment.c
    public void u5() {
        Toast.makeText(this, getString(p.error_performing_request), 0).show();
        th();
    }

    @Override // com.tplink.hellotp.features.accountmanagement.accountsetting.AccountSettingFragment.c
    public void tf(AccountSettingCountry accountSettingCountry) {
    }
}
