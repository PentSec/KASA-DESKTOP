package com.tplink.iot.kasalogin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.model.AccountManager;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import xk.b;

/* JADX INFO: compiled from: KasaSettingLocationActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b8\u00109J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J(\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\"\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014R\u0014\u0010\u0019\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001e\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\"\u00103\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010,\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u0006:"}, d2 = {"Lcom/tplink/iot/kasalogin/KasaSettingLocationActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initView", "mh", "oh", "qh", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, HitTask.PushType.MESSAGE, "", "positiveButtonResId", "Landroid/view/View$OnClickListener;", "actionListener", "ph", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "a", "Ljava/lang/String;", "BACKGROUND_SVG", "b", "TAG_ACTION_DIALOG_FRAGMENT", "c", "I", "REQUEST_LOCATION_SERVICES", "Lvm/h;", "d", "Lvm/h;", "locationServicesProvider", "Lcom/tplink/hellotp/dialogfragment/ActionDialogFragment;", "e", "Lcom/tplink/hellotp/dialogfragment/ActionDialogFragment;", "getMActionDialog", "()Lcom/tplink/hellotp/dialogfragment/ActionDialogFragment;", "setMActionDialog", "(Lcom/tplink/hellotp/dialogfragment/ActionDialogFragment;)V", "mActionDialog", "f", "Landroid/view/View$OnClickListener;", "allowClickListener", "g", "getDialogPositiveListener", "()Landroid/view/View$OnClickListener;", "setDialogPositiveListener", "(Landroid/view/View$OnClickListener;)V", "DialogPositiveListener", "Lvm/g;", "i", "Lvm/g;", "locationServicesInterface", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSettingLocationActivity extends BaseActivity {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private vm.h locationServicesProvider;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ActionDialogFragment mActionDialog;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f45862k = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String BACKGROUND_SVG = "svg/common/kasa_updates.svg";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String TAG_ACTION_DIALOG_FRAGMENT = "TAG_ACTION_DIALOG_FRAGMENT";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int REQUEST_LOCATION_SERVICES = 256;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener allowClickListener = new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.n0
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            KasaSettingLocationActivity.lh(this.f45919a, view);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private View.OnClickListener DialogPositiveListener = new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.o0
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            KasaSettingLocationActivity.hh(this.f45921a, view);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final vm.g locationServicesInterface = new b();

    /* JADX INFO: compiled from: KasaSettingLocationActivity.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasalogin/KasaSettingLocationActivity$a", "Lan/c;", "Lan/b;", StreamControlType.RESPONSE, "Lpf0/j;", "b", "Lan/e;", StreamControlType.REQUEST, "Lan/g;", "appPermissionToken", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends an.c {
        a() {
        }

        @Override // an.c
        public void b(an.b response) {
            kotlin.jvm.internal.j.h(response, "response");
            super.b(response);
            vm.h hVar = KasaSettingLocationActivity.this.locationServicesProvider;
            if (hVar == null) {
                kotlin.jvm.internal.j.y("locationServicesProvider");
                hVar = null;
            }
            if (hVar.l()) {
                KasaSettingLocationActivity.this.oh();
            } else {
                KasaSettingLocationActivity.this.qh();
            }
        }

        @Override // an.c
        public void c(an.e request, an.g appPermissionToken) {
            kotlin.jvm.internal.j.h(request, "request");
            kotlin.jvm.internal.j.h(appPermissionToken, "appPermissionToken");
            super.c(request, appPermissionToken);
            appPermissionToken.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hh(KasaSettingLocationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        vm.h hVar = this$0.locationServicesProvider;
        if (hVar == null) {
            kotlin.jvm.internal.j.y("locationServicesProvider");
            hVar = null;
        }
        hVar.i(this$0);
        ActionDialogFragment actionDialogFragment = this$0.mActionDialog;
        if (actionDialogFragment != null) {
            actionDialogFragment.dismiss();
        }
    }

    private final void initView() {
        new xk.a(findViewById(R.id.content)).d(new b.C0802b().f0(getString(R.string.cloud_set_location_title)).c0(getString(R.string.cloud_set_location_message)).W(this.BACKGROUND_SVG).V(getString(R.string.cloud_set_location_allow)).L(getString(R.string.cloud_set_location_not_now)).T(this.allowClickListener).J(new View.OnClickListener() { // from class: com.tplink.iot.kasalogin.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaSettingLocationActivity.nh(this.f45917a, view);
            }
        }).E());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lh(KasaSettingLocationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        uo.p.q(ac0.a.h(this$0.getIntent().getStringExtra("SignUpEmail")));
        vm.h hVar = this$0.locationServicesProvider;
        vm.h hVar2 = null;
        if (hVar == null) {
            kotlin.jvm.internal.j.y("locationServicesProvider");
            hVar = null;
        }
        if (!hVar.k()) {
            an.f.c("android.permission.ACCESS_FINE_LOCATION").h(this$0).g(false).j(this$0.getResources().getString(R.string.alert_location_required_for_sunrise_sunset_message)).k(this$0.getResources().getString(R.string.alert_location_allow_permission_title)).i(this$0.new a()).f();
            return;
        }
        vm.h hVar3 = this$0.locationServicesProvider;
        if (hVar3 == null) {
            kotlin.jvm.internal.j.y("locationServicesProvider");
        } else {
            hVar2 = hVar3;
        }
        if (hVar2.l()) {
            this$0.oh();
        } else {
            this$0.qh();
        }
    }

    private final void mh() {
        uo.p.f(getIntent().getStringExtra("SignUpEmail"));
        Intent intent = new Intent(this, (Class<?>) KasaLoginActivity.class);
        intent.putExtra("SignUpEmail", getIntent().getStringExtra("SignUpEmail"));
        intent.putExtra("SignUpPassword", "");
        startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(KasaSettingLocationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oh() {
        AccountManager.getInstance().a();
        mh();
    }

    private final void ph(String str, String str2, int i11, View.OnClickListener onClickListener) {
        this.mActionDialog = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
        ActionDialogFragment actionDialogFragment = this.mActionDialog;
        if (actionDialogFragment != null) {
            actionDialogFragment.setArguments(bundle);
        }
        ActionDialogFragment actionDialogFragment2 = this.mActionDialog;
        if (actionDialogFragment2 != null) {
            actionDialogFragment2.setCancelable(false);
        }
        ActionDialogFragment actionDialogFragment3 = this.mActionDialog;
        if (actionDialogFragment3 != null) {
            actionDialogFragment3.Pc(i11);
        }
        ActionDialogFragment actionDialogFragment4 = this.mActionDialog;
        if (actionDialogFragment4 != null) {
            actionDialogFragment4.Lc(onClickListener);
        }
        ActionDialogFragment actionDialogFragment5 = this.mActionDialog;
        if (actionDialogFragment5 != null) {
            actionDialogFragment5.show(getSupportFragmentManager(), this.TAG_ACTION_DIALOG_FRAGMENT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qh() {
        if (com.tplink.hellotp.util.t.f(this)) {
            vm.h hVarB = x7.i.u().i().b();
            kotlin.jvm.internal.j.g(hVarB, "instance().getLocationDe…ocationServicesProvider()");
            hVarB.n(this, this.locationServicesInterface, this.REQUEST_LOCATION_SERVICES);
        } else {
            Toast.makeText(this, R.string.location_permission_turn_on_gps, 0).show();
            String string = getString(R.string.alert_location_service_disabled_title);
            kotlin.jvm.internal.j.g(string, "getString(R.string.alert…n_service_disabled_title)");
            String string2 = getString(R.string.alert_use_location_permission_title);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.alert…ocation_permission_title)");
            ph(string, string2, R.string.nav_settings, this.DialogPositiveListener);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == this.REQUEST_LOCATION_SERVICES && i12 == -1) {
            oh();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.fragment_common_page_with_svg_template);
        vm.h hVarB = x7.i.u().i().b();
        kotlin.jvm.internal.j.g(hVarB, "instance().locationDepen….locationServicesProvider");
        this.locationServicesProvider = hVarB;
        initView();
    }

    /* JADX INFO: compiled from: KasaSettingLocationActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/kasalogin/KasaSettingLocationActivity$b", "Lvm/g;", "Lpf0/j;", "Z5", "Pc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements vm.g {
        b() {
        }

        @Override // vm.g
        public void Z5() {
            KasaSettingLocationActivity.this.oh();
        }

        @Override // vm.g
        public void Pc() {
        }
    }
}
