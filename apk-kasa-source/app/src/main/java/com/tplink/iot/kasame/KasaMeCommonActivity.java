package com.tplink.iot.kasame;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.dialogfragment.DoubleChoiceDialogFragment;
import com.tplink.hellotp.features.about.KasaCareServiceAgreementFragment;
import com.tplink.hellotp.features.about.PrivacyFragment;
import com.tplink.hellotp.features.about.TermsFragment;
import com.tplink.hellotp.features.appsettings.AppSettingLocationFragment;
import com.tplink.hellotp.features.appsettings.LocationTimeMenuFragment;
import com.tplink.hellotp.features.appsettings.SetTimeZoneFragment;
import com.tplink.hellotp.features.appsettings.SettingsFragment;
import com.tplink.hellotp.features.appsettings.emailpreference.EmailPreferenceFragment;
import com.tplink.hellotp.features.cloudlocalesetting.editlocalesetting.EditLocaleSettingFragment;
import com.tplink.hellotp.fragment.AboutFragment;
import com.tplink.hellotp.model.AppSettingsManager;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.t;
import com.tplink.iot.kasame.privacy.PrivacyPreferenceFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.k;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.authentication.model.Location;
import uo.p;
import vm.g;
import vm.h;
import x7.i;

/* JADX INFO: loaded from: classes4.dex */
public class KasaMeCommonActivity extends BaseActivity implements w7.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f45947f = pn.a.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActionDialogFragment f45948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f45949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f45950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f45951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f45952e = new d();

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: com.tplink.iot.kasame.KasaMeCommonActivity$a$a, reason: collision with other inner class name */
        class C0380a extends an.c {
            C0380a() {
            }

            @Override // an.c
            public void b(an.b bVar) {
                super.b(bVar);
                KasaMeCommonActivity.this.th();
            }
        }

        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (i.u().i().b().k()) {
                KasaMeCommonActivity.this.th();
            } else {
                an.f.c("android.permission.ACCESS_FINE_LOCATION").h(KasaMeCommonActivity.this).j(KasaMeCommonActivity.this.getResources().getString(R.string.about_device_time_message2)).k(KasaMeCommonActivity.this.getResources().getString(R.string.alert_location_allow_permission_title)).i(new C0380a()).f();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KasaMeCommonActivity.this.nh();
        }
    }

    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f45956a;

        c(h hVar) {
            this.f45956a = hVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f45956a.i(KasaMeCommonActivity.this);
            KasaMeCommonActivity.this.f45948a.dismiss();
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ln.b.g(KasaMeCommonActivity.this, "HomeActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
            Toast.makeText(KasaMeCommonActivity.this.getApplicationContext(), KasaMeCommonActivity.this.getText(R.string.view_text_macro_msg_request_timeout).toString(), 0).show();
        }
    }

    class f extends vm.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AppSettingsManager f45960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Runnable f45961c;

        class a extends AndroidResponseHandler {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Location f45963c;

            a(Location location) {
                this.f45963c = location;
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                try {
                    p.c();
                    f.this.f45960b.j(i.u().c().getSavedDevices(), this.f45963c, null);
                    KasaMeCommonActivity.this.uh();
                } catch (UnknownDeviceException e11) {
                    e11.printStackTrace();
                    Toast.makeText(KasaMeCommonActivity.this.getApplicationContext(), "There are some unknown devices", 0).show();
                }
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                r.b("KasaMeCommonActivity", Log.getStackTraceString(iOTResponse.getException()));
                Toast.makeText(KasaMeCommonActivity.this.getApplicationContext(), iOTResponse.getMsg(), 0).show();
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
                r.b("KasaMeCommonActivity", "onFailed create or update location lat long");
                Toast.makeText(KasaMeCommonActivity.this.getApplicationContext(), iOTResponse.getMsg(), 0).show();
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void h(IOTResponse iOTResponse) {
                ln.b.g(KasaMeCommonActivity.this, "HomeActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
                KasaMeCommonActivity.this.f45951d.removeCallbacks(f.this.f45961c);
            }
        }

        f(AppSettingsManager appSettingsManager, Runnable runnable) {
            this.f45960b = appSettingsManager;
            this.f45961c = runnable;
        }

        @Override // vm.e, android.location.LocationListener
        public void onLocationChanged(android.location.Location location) {
            Location location2 = new Location();
            location2.setLatitude(Double.valueOf(location.getLatitude()));
            location2.setLongitude(Double.valueOf(location.getLongitude()));
            i.u().i().a().e(location2, new a(location2));
        }
    }

    private void jh() {
        Fragment fragmentMh;
        if (TextUtils.a(this.f45949b) || (fragmentMh = mh()) == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.container, fragmentMh);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kh() {
        ln.b.f(this, "HomeActivity.TAG_PROGRESS_DIALOG_FRAGMENT", getString(R.string.alert_use_location_permission_getting));
        getSupportFragmentManager().executePendingTransactions();
        e eVar = new e();
        i.u().i().b().s().a(new f(i.u().d(), eVar)).b();
        this.f45951d.postDelayed(eVar, 90000L);
    }

    private void lh() {
        if (getIntent() == null) {
            return;
        }
        this.f45949b = getIntent().getStringExtra("EXTRA_KEY_TYPE");
        this.f45950c = getIntent().getStringExtra("EXTRA_KEY_LOCALE_ID");
    }

    private Fragment mh() {
        String str = this.f45949b;
        str.hashCode();
        switch (str) {
            case "FRAGMENT_ABOUT":
                return Fragment.instantiate(this, AboutFragment.class.getName());
            case "FRAGMENT_SETTING":
                return new SettingsFragment();
            case "FRAGMENT_TERMS_OF_USE":
                return new TermsFragment();
            case "FRAGMENT_LOCATION_TIME":
                return new LocationTimeMenuFragment();
            case "FRAGMENT_PRIVACY_POLICY":
                return new PrivacyFragment();
            case "FRAGMENT_SET_TIMEZONE":
                return new SetTimeZoneFragment();
            case "FRAGMENT_EMAIL_PRE":
                return new EmailPreferenceFragment();
            case "FRAGMENT_SETTING_LOCATION":
                return new AppSettingLocationFragment();
            case "FRAGMENT_EDIT_LOCALE":
                return EditLocaleSettingFragment.Ld(this.f45950c);
            case "FRAGMENT_PRIVACY":
                return new PrivacyPreferenceFragment();
            case "FRAGMENT_KASACARE_AGREEMENT":
                return new KasaCareServiceAgreementFragment();
            default:
                return null;
        }
    }

    private boolean oh() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.container);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof pn.d)) {
            return false;
        }
        return ((pn.d) lifecycleOwnerFindFragmentById).onBackPressed();
    }

    private void ph(String str, String str2, int i11, View.OnClickListener onClickListener) {
        r.a("KasaMeCommonActivity", "showActionDialog() - title: " + str);
        this.f45948a = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
        this.f45948a.setArguments(bundle);
        this.f45948a.setCancelable(false);
        this.f45948a.Pc(i11);
        this.f45948a.Lc(onClickListener);
        this.f45948a.show(getSupportFragmentManager(), "HomeActivity.TAG_ACTION_DIALOG_FRAGMENT");
    }

    private void qh() {
        DoubleChoiceDialogFragment doubleChoiceDialogFragment = (DoubleChoiceDialogFragment) getSupportFragmentManager().findFragmentByTag("HomeActivity.TAG_SYNC_DIALOG_FRAGMENT");
        if (doubleChoiceDialogFragment == null) {
            doubleChoiceDialogFragment = new DoubleChoiceDialogFragment();
        }
        if (!doubleChoiceDialogFragment.isAdded()) {
            doubleChoiceDialogFragment.show(getSupportFragmentManager(), "HomeActivity.TAG_SYNC_DIALOG_FRAGMENT");
            getSupportFragmentManager().executePendingTransactions();
        }
        doubleChoiceDialogFragment.yd(getString(R.string.location_sync_title));
        doubleChoiceDialogFragment.rd(getString(R.string.location_sync_message));
        doubleChoiceDialogFragment.kd(u7.h.icon_location_access_graphic_dialogue);
        doubleChoiceDialogFragment.sd(getString(R.string.location_enter_location_manually));
        doubleChoiceDialogFragment.qd(getString(R.string.location_sync_button));
        doubleChoiceDialogFragment.Ad();
        doubleChoiceDialogFragment.pd(new a());
        doubleChoiceDialogFragment.td(new b());
    }

    public static void rh(Activity activity, String str) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) KasaMeCommonActivity.class);
        intent.putExtra("EXTRA_KEY_TYPE", str);
        activity.startActivity(intent);
    }

    public static void sh(Activity activity, String str, String str2) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) KasaMeCommonActivity.class);
        intent.putExtra("EXTRA_KEY_TYPE", str);
        intent.putExtra("EXTRA_KEY_LOCALE_ID", str2);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th() {
        h hVarB = i.u().i().b();
        c cVar = new c(hVarB);
        if (hVarB.l()) {
            kh();
        } else if (t.f(this)) {
            hVarB.n(this, this.f45952e, f45947f);
        } else {
            ph(getString(R.string.alert_location_service_disabled_title), getString(R.string.alert_use_location_permission_title), R.string.nav_settings, cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uh() {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.container);
        if (fragmentFindFragmentById == null || !(fragmentFindFragmentById instanceof LocationTimeMenuFragment)) {
            return;
        }
        ((LocationTimeMenuFragment) fragmentFindFragmentById).getPresenter().i4();
    }

    @Override // w7.a
    public void Pf() {
        rh(this, "FRAGMENT_LOCATION_TIME");
    }

    @Override // w7.a
    public void Wf() {
        rh(this, "FRAGMENT_SET_TIMEZONE");
    }

    @Override // w7.a
    public void j9() {
        rh(this, "FRAGMENT_TERMS_OF_USE");
    }

    @Override // w7.a
    public void jc() {
        rh(this, "FRAGMENT_PRIVACY_POLICY");
    }

    @Override // w7.a
    public void lg() {
        rh(this, "FRAGMENT_KASACARE_AGREEMENT");
    }

    public void nh() {
        rh(this, "FRAGMENT_SETTING_LOCATION");
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (oh()) {
            return;
        }
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (k.a() == 0) {
            return;
        }
        setContentView(R.layout.device_type_list_activity);
        StatusBarUtils.n(this, ContextCompat.getColor(this, R.color.common_colorPrimaryDark));
        lh();
        jh();
        this.f45951d = new Handler();
    }

    @Override // w7.a
    public void t4() {
        qh();
    }

    @Override // w7.a
    public void ta() {
        rh(this, "FRAGMENT_PRIVACY");
    }

    @Override // w7.a
    public void vc() {
        rh(this, "FRAGMENT_EMAIL_PRE");
    }

    @Override // w7.a
    public void y4(String str) {
        sh(this, "FRAGMENT_EDIT_LOCALE", str);
    }

    class d implements g {
        d() {
        }

        @Override // vm.g
        public void Z5() {
            KasaMeCommonActivity.this.kh();
        }

        @Override // vm.g
        public void Pc() {
        }
    }
}
