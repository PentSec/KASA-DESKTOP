package com.tplink.iot.view.smart.actionsetup.conditionterminal;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.iot.cloud.bean.smart.common.Place;
import com.tplink.iot.view.smart.actionsetup.conditionterminal.MapLocationPermissionFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChooseLocationActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001/B\u0007¢\u0006\u0004\b;\u0010<J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J*\u0010\r\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002J(\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0018\u001a\u00020\u0003H\u0014J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0016J \u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0012\u0010\"\u001a\u00020\u00032\b\u0010!\u001a\u0004\u0018\u00010 H\u0016J\b\u0010#\u001a\u00020\u0003H\u0016J\"\u0010(\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010&H\u0014J/\u0010-\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00102\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0)2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.R\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006>"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/ChooseLocationActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/d;", "Lpf0/j;", "nh", "oh", "lh", "Landroid/app/Activity;", "activity", "", "tag", "rationaleTitle", "rationaleMessage", "sh", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, HitTask.PushType.MESSAGE, "", "positiveButtonResId", "Landroid/view/View$OnClickListener;", "actionListener", "ph", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "cd", "rh", "qh", "containerViewId", "Landroidx/fragment/app/Fragment;", "fragment", "kh", "Lcom/tplink/iot/cloud/bean/smart/common/Place;", "place", "Bc", "onBackPressed", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "a", "Lcom/tplink/iot/cloud/bean/smart/common/Place;", "", "b", "Z", "hasUserOperatePermission", "c", "hasUserOperateLocationService", "Lvm/g;", "d", "Lvm/g;", "locationServicesInterface", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ChooseLocationActivity extends BaseActivity implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f57276g = "ChooseLocationActivity";

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Place place;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean hasUserOperatePermission;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean hasUserOperateLocationService;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f57281e = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final vm.g locationServicesInterface = new b();

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.conditionterminal.ChooseLocationActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChooseLocationActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/ChooseLocationActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplink/iot/cloud/bean/smart/common/Place;", "place", "", "requestCode", "Lpf0/j;", "a", "", "EXTRA_KEY_USER_PLACE", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, Place place, int i11) {
            kotlin.jvm.internal.j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) ChooseLocationActivity.class);
            if (place != null) {
                intent.putExtra("EXTRA_KEY_USER_PLACE", place);
            }
            activity.startActivityForResult(intent, i11);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ChooseLocationActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/view/smart/actionsetup/conditionterminal/ChooseLocationActivity$b", "Lvm/g;", "Lpf0/j;", "Z5", "Pc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements vm.g {
        b() {
        }

        @Override // vm.g
        public void Pc() {
            ChooseLocationActivity.this.hasUserOperateLocationService = true;
        }

        @Override // vm.g
        public void Z5() {
            ChooseLocationActivity.this.qh();
            ChooseLocationActivity.this.hasUserOperateLocationService = true;
        }
    }

    /* JADX INFO: compiled from: ChooseLocationActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/smart/actionsetup/conditionterminal/ChooseLocationActivity$c", "Lcom/tplink/iot/view/quicksetup/base/ble/a;", "", "permissionCode", "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.iot.view.quicksetup.base.ble.a {
        c() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.ble.a
        public void a(int i11) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(ChooseLocationActivity.this, "android.permission.ACCESS_COARSE_LOCATION") && ActivityCompat.shouldShowRequestPermissionRationale(ChooseLocationActivity.this, "android.permission.ACCESS_FINE_LOCATION")) {
                return;
            }
            ChooseLocationActivity chooseLocationActivity = ChooseLocationActivity.this;
            String string = chooseLocationActivity.getString(R.string.location_permission_required);
            kotlin.jvm.internal.j.g(string, "getString(com.tplink.hel…tion_permission_required)");
            String string2 = ChooseLocationActivity.this.getString(R.string.geofencing_location_reject_dialog_message);
            kotlin.jvm.internal.j.g(string2, "getString(com.tplink.hel…on_reject_dialog_message)");
            chooseLocationActivity.sh(chooseLocationActivity, "", string, string2);
        }

        @Override // com.tplink.iot.view.quicksetup.base.ble.a
        public void b(int i11) {
            ChooseLocationActivity.this.lh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lh() {
        final vm.h hVarB = x7.i.u().i().b();
        if (com.tplink.hellotp.util.t.f(this)) {
            hVarB.n(this, this.locationServicesInterface, 17);
            return;
        }
        this.hasUserOperateLocationService = true;
        String string = getString(R.string.alert_location_service_disabled_title);
        kotlin.jvm.internal.j.g(string, "getString(R.string.alert…n_service_disabled_title)");
        String string2 = getString(R.string.alert_use_location_permission_title);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.alert…ocation_permission_title)");
        ph(string, string2, R.string.nav_settings, new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChooseLocationActivity.mh(hVarB, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(vm.h hVar, ChooseLocationActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        hVar.i(this$0);
    }

    private final void nh() {
        if (getIntent().hasExtra("EXTRA_KEY_USER_PLACE")) {
            this.place = (Place) getIntent().getSerializableExtra("EXTRA_KEY_USER_PLACE");
        }
    }

    private final void oh() {
        if (f.g(this) && f.h(this)) {
            qh();
        } else {
            rh();
        }
    }

    private final void ph(String str, String str2, int i11, View.OnClickListener onClickListener) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void sh(final Activity activity, String str, String str2, String str3) {
        AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(activity);
        builderLc.setNegativeButton(R.string.button_cancel_uppercase, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                ChooseLocationActivity.th(this.f57327a, dialogInterface, i11);
            }
        });
        builderLc.setPositiveButton(R.string.button_go_to_settings_uppercase, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                ChooseLocationActivity.uh(activity, this, dialogInterface, i11);
            }
        });
        AlertStyleDialogFragment.gd(str2, str3, builderLc).sd((FragmentActivity) activity, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(ChooseLocationActivity this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        dialogInterface.dismiss();
        this$0.qh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(Activity activity, ChooseLocationActivity this$0, DialogInterface dialogInterface, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        an.f.b(activity);
        dialogInterface.dismiss();
        this$0.hasUserOperatePermission = true;
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditionterminal.d
    public void Bc(Place place) {
        getIntent().putExtra("EXTRA_KEY_USER_PLACE", place);
        setResult(-1, getIntent());
        finish();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditionterminal.d
    public void cd() {
        com.tplink.iot.view.quicksetup.base.ble.b.d(this);
    }

    public final void kh(int i11, Fragment fragment, String str) {
        kotlin.jvm.internal.j.h(fragment, "fragment");
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.j.g(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        kotlin.jvm.internal.j.g(fragments, "supportFragmentManager.fragments");
        if (fragments.size() != 0) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.push_in_from_right, R.anim.push_out_to_left, R.anim.push_in_from_left, R.anim.push_out_to_right);
        }
        if (fragment.isAdded()) {
            fragmentTransactionBeginTransaction.show(fragment);
        } else {
            fragmentTransactionBeginTransaction.replace(i11, fragment, str);
        }
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.content);
        if (fragmentFindFragmentById == null) {
            return;
        }
        fragmentFindFragmentById.onActivityResult(i11, i12, intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(0);
        finish();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_base_layout);
        nh();
        oh();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.h(permissions, "permissions");
        kotlin.jvm.internal.j.h(grantResults, "grantResults");
        com.tplink.iot.view.quicksetup.base.ble.b.a(requestCode, permissions, grantResults, new c());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (getSupportFragmentManager().findFragmentById(R.id.content) instanceof MapLocationPermissionFragment) {
            if (f.g(this) && this.hasUserOperatePermission && !this.hasUserOperateLocationService) {
                lh();
            } else if (this.hasUserOperatePermission || this.hasUserOperateLocationService) {
                qh();
            }
        }
    }

    public void qh() {
        kh(R.id.content, LocationMapFragment.INSTANCE.a(this.place), "LocationMapFragment");
    }

    public void rh() {
        MapLocationPermissionFragment.Companion companion = MapLocationPermissionFragment.INSTANCE;
        kh(R.id.content, companion.b(), companion.a());
    }
}
