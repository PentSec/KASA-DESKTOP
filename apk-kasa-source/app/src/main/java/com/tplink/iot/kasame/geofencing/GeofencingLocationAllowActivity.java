package com.tplink.iot.kasame.geofencing;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ActivityCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.iot.Utils.TPLongThreeMaterialDialog;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivityGeofecingAllowLocationBinding;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofencingLocationAllowActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 02\u00020\u00012\u00020\u00022\u00020\u0003:\u0001!B\u0007¢\u0006\u0004\b.\u0010/J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J(\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0012\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J/\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u000b2\u000e\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0004H\u0014J\b\u0010\u001e\u001a\u00020\u0004H\u0016J\b\u0010\u001f\u001a\u00020\u0004H\u0016R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00061"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/GeofencingLocationAllowActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lvm/g;", "Lpf0/j;", "initView", "ih", "mh", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, HitTask.PushType.MESSAGE, "", "positiveButtonResId", "actionListener", "lh", "kh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "v", "onClick", "requestCode", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onResume", "Z5", "Pc", "Lcom/tplink/iot/databinding/ActivityGeofecingAllowLocationBinding;", "a", "Lcom/tplink/iot/databinding/ActivityGeofecingAllowLocationBinding;", "mBinding", "", "b", "Z", "enableButtonClicked", "c", "I", "lastEnableAction", "d", "Lvm/g;", "locationServicesInterface", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GeofencingLocationAllowActivity extends BaseActivity implements View.OnClickListener, vm.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityGeofecingAllowLocationBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean enableButtonClicked;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f46008e = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int lastEnableAction = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final vm.g locationServicesInterface = new b();

    /* JADX INFO: renamed from: com.tplink.iot.kasame.geofencing.GeofencingLocationAllowActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GeofencingLocationAllowActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/GeofencingLocationAllowActivity$a;", "", "Landroid/app/Activity;", "activity", "Lpf0/j;", "a", "", "REQUEST_ACTIVITY_CODE", "I", "REQUEST_BACKGROUND_PERMISSION_CODE", "REQUEST_LOCATION_SERVICES", "", "TAG_ACTION_DIALOG_FRAGMENT", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity) {
            kotlin.jvm.internal.j.h(activity, "activity");
            activity.startActivityForResult(new Intent(activity, (Class<?>) GeofencingLocationAllowActivity.class), 18);
        }

        private Companion() {
        }
    }

    private final void ih() {
        this.lastEnableAction = 17;
        final vm.h hVarB = x7.i.u().i().b();
        if (com.tplink.hellotp.util.t.f(this)) {
            hVarB.n(this, this.locationServicesInterface, 17);
            return;
        }
        String string = getString(R.string.alert_location_service_disabled_title);
        kotlin.jvm.internal.j.g(string, "getString(R.string.alert…n_service_disabled_title)");
        String string2 = getString(R.string.alert_use_location_permission_title);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.alert…ocation_permission_title)");
        lh(string, string2, R.string.nav_settings, new View.OnClickListener() { // from class: com.tplink.iot.kasame.geofencing.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GeofencingLocationAllowActivity.jh(hVarB, this, view);
            }
        });
    }

    private final void initView() {
        ActivityGeofecingAllowLocationBinding activityGeofecingAllowLocationBinding = this.mBinding;
        if (activityGeofecingAllowLocationBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofecingAllowLocationBinding = null;
        }
        activityGeofecingAllowLocationBinding.f26917b.setOnClickListener(this);
        ActivityGeofecingAllowLocationBinding activityGeofecingAllowLocationBinding2 = this.mBinding;
        if (activityGeofecingAllowLocationBinding2 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofecingAllowLocationBinding2 = null;
        }
        activityGeofecingAllowLocationBinding2.f26918c.setImageAsset("svg/softap/geofencing_location.svg");
        ActivityGeofecingAllowLocationBinding activityGeofecingAllowLocationBinding3 = this.mBinding;
        if (activityGeofecingAllowLocationBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofecingAllowLocationBinding3 = null;
        }
        activityGeofecingAllowLocationBinding3.f26918c.setVisibility(0);
        ActivityGeofecingAllowLocationBinding activityGeofecingAllowLocationBinding4 = this.mBinding;
        if (activityGeofecingAllowLocationBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofecingAllowLocationBinding4 = null;
        }
        activityGeofecingAllowLocationBinding4.f26916a.setOnClickListener(this);
        ActivityGeofecingAllowLocationBinding activityGeofecingAllowLocationBinding5 = this.mBinding;
        if (activityGeofecingAllowLocationBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            activityGeofecingAllowLocationBinding5 = null;
        }
        w0.j(activityGeofecingAllowLocationBinding5.f26919d, getString(R.string.geofencing_always_location_subtitle, getString(R.string.allow_all_the_time)), getString(R.string.allow_all_the_time), getResources().getColor(R.color.common_iot_main_blue), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jh(vm.h hVar, GeofencingLocationAllowActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        hVar.i(this$0);
    }

    private final void kh() {
        this.enableButtonClicked = true;
        this.lastEnableAction = 16;
        startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + getPackageName())));
    }

    private final void lh(String str, String str2, int i11, View.OnClickListener onClickListener) {
        ActionDialogFragment actionDialogFragment = new ActionDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
        actionDialogFragment.setArguments(bundle);
        actionDialogFragment.setCancelable(false);
        actionDialogFragment.Pc(i11);
        actionDialogFragment.Lc(onClickListener);
        actionDialogFragment.show(getSupportFragmentManager(), "TAG_ACTION_DIALOG_FRAGMENT");
    }

    private final void mh() {
        TPLongThreeMaterialDialog.Builder builder = new TPLongThreeMaterialDialog.Builder(this);
        TPLongThreeMaterialDialog tPLongThreeMaterialDialogCreate = builder.create();
        kotlin.jvm.internal.j.g(tPLongThreeMaterialDialogCreate, "dialogBuilder.create()");
        builder.setMessage(R.string.geofencing_precise_location_required_message).l(R.string.nav_settings, R.color.common_iot_main_blue, new TPLongThreeMaterialDialog.e() { // from class: com.tplink.iot.kasame.geofencing.f
            @Override // com.tplink.iot.Utils.TPLongThreeMaterialDialog.e
            public final void onClick(View view) {
                GeofencingLocationAllowActivity.nh(this.f46094a, view);
            }
        }).o(R.string.how_to_turn_on, R.color.common_iot_main_blue, new TPLongThreeMaterialDialog.e() { // from class: com.tplink.iot.kasame.geofencing.g
            @Override // com.tplink.iot.Utils.TPLongThreeMaterialDialog.e
            public final void onClick(View view) {
                GeofencingLocationAllowActivity.oh(this.f46095a, view);
            }
        }).j(R.string.common_cancel, new TPLongThreeMaterialDialog.e() { // from class: com.tplink.iot.kasame.geofencing.h
            @Override // com.tplink.iot.Utils.TPLongThreeMaterialDialog.e
            public final void onClick(View view) {
                GeofencingLocationAllowActivity.ph(view);
            }
        }).d(8, 0).setCancelable(false).c(false).create();
        tPLongThreeMaterialDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nh(GeofencingLocationAllowActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.kh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void oh(GeofencingLocationAllowActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WssAmazonInstrWebActivity.jh(this$0, "https://www.tp-link.com/support/faq/3576/");
    }

    @Override // vm.g
    public void Z5() {
        setResult(-1);
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.image_nav_back) {
            finish();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.button_allow) {
            this.enableButtonClicked = true;
            if (com.tplink.iot.view.smart.actionsetup.conditionterminal.f.e(this)) {
                ih();
                return;
            }
            this.lastEnableAction = 16;
            if (Build.VERSION.SDK_INT < 29) {
                ActivityCompat.requestPermissions(this, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 16);
                return;
            }
            if (!com.tplink.iot.view.smart.actionsetup.conditionterminal.f.f(this) || !z70.b.d()) {
                kh();
            } else if (ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.ACCESS_FINE_LOCATION")) {
                ActivityCompat.requestPermissions(this, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"}, 16);
            } else {
                mh();
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_geofecing_allow_location);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…geofecing_allow_location)");
        this.mBinding = (ActivityGeofecingAllowLocationBinding) contentView;
        initView();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.h(permissions, "permissions");
        kotlin.jvm.internal.j.h(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 16) {
            if (com.tplink.iot.view.smart.actionsetup.conditionterminal.f.e(this)) {
                ih();
            }
        } else {
            if (requestCode != 17) {
                return;
            }
            setResult(-1);
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (com.tplink.iot.view.smart.actionsetup.conditionterminal.f.b(this)) {
            setResult(-1);
            finish();
            return;
        }
        if (this.enableButtonClicked) {
            this.enableButtonClicked = false;
            if (this.lastEnableAction == 16) {
                if (com.tplink.iot.view.smart.actionsetup.conditionterminal.f.e(this)) {
                    ih();
                } else if (com.tplink.iot.view.smart.actionsetup.conditionterminal.f.f(this) && ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.ACCESS_FINE_LOCATION")) {
                    ActivityCompat.requestPermissions(this, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"}, 16);
                }
            }
        }
    }

    /* JADX INFO: compiled from: GeofencingLocationAllowActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/kasame/geofencing/GeofencingLocationAllowActivity$b", "Lvm/g;", "Lpf0/j;", "Z5", "Pc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements vm.g {
        b() {
        }

        @Override // vm.g
        public void Z5() {
            GeofencingLocationAllowActivity.this.setResult(-1);
            GeofencingLocationAllowActivity.this.finish();
        }

        @Override // vm.g
        public void Pc() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(View view) {
    }

    @Override // vm.g
    public void Pc() {
    }
}
