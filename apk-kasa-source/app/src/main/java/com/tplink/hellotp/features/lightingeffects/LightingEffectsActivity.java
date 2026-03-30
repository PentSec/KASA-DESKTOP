package com.tplink.hellotp.features.lightingeffects;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.lightingeffects.overview.LightingEffectsOverviewFragment;
import com.tplink.libtpcommonstream.stream.control.notification.StreamFinish;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import on.a;
import on.c;
import x7.i;

/* JADX INFO: compiled from: LightingEffectsActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001(B\u0007¢\u0006\u0004\b%\u0010&J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0005H\u0016J\"\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/LightingEffectsActivity;", "Lcom/tplink/hellotp/activity/TPActivity;", "Lon/a;", "Lpf0/j;", "rh", "", "deviceId", "Landroidx/fragment/app/Fragment;", "oh", "Lcom/tplinkra/iot/devices/DeviceContext;", "qh", "", "ph", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onBackPressed", StreamFinish.StreamFinishReason.FINISH, "fragment", "tag", "L2", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "f", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "g", "Z", "canEdit", "Lon/c;", "i", "Lon/c;", "activityDelegate", "<init>", "()V", "o", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectsActivity extends TPActivity implements a {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f17962p;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private c activityDelegate;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f17966k = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean canEdit = true;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.LightingEffectsActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LightingEffectsActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/LightingEffectsActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "b", "", "canEdit", "Landroid/content/Intent;", "a", "", "EXTRA_KEY_CAN_EDIT", "Ljava/lang/String;", "EXTRA_KEY_DEVICE_ID", "TAG_FRAGMENT", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final Intent a(Activity activity, DeviceContext deviceContext, boolean canEdit) {
            j.h(activity, "activity");
            j.h(deviceContext, "deviceContext");
            Intent intent = new Intent(activity, (Class<?>) LightingEffectsActivity.class);
            intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
            intent.putExtra("EXTRA_KEY_CAN_EDIT", canEdit);
            return intent;
        }

        public final void b(Activity activity, DeviceContext deviceContext) {
            j.h(activity, "activity");
            j.h(deviceContext, "deviceContext");
            Intent intent = new Intent(activity, (Class<?>) LightingEffectsActivity.class);
            intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    static {
        String simpleName = LightingEffectsActivity.class.getSimpleName();
        j.g(simpleName, "LightingEffectsActivity::class.java.simpleName");
        f17962p = simpleName;
    }

    private final Fragment oh(String deviceId) {
        return LightingEffectsOverviewFragment.INSTANCE.a(deviceId, this.canEdit);
    }

    private final boolean ph() {
        Intent intent = getIntent();
        if (intent != null) {
            return intent.getBooleanExtra("EXTRA_KEY_CAN_EDIT", true);
        }
        return true;
    }

    private final DeviceContext qh() {
        if (getIntent() == null) {
            return null;
        }
        i iVarU = i.u();
        String stringExtra = getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return iVarU.c().z(stringExtra);
    }

    private final void rh() {
        c cVar = this.activityDelegate;
        if (cVar == null) {
            j.y("activityDelegate");
            cVar = null;
        }
        cVar.i();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            String deviceId = deviceContext.getDeviceId();
            j.g(deviceId, "it.deviceId");
            L2(oh(deviceId), "TAG_FRAGMENT");
        }
    }

    @Override // on.a
    public void L2(Fragment fragment, String tag) {
        j.h(fragment, "fragment");
        j.h(tag, "tag");
        c cVar = this.activityDelegate;
        if (cVar == null) {
            j.y("activityDelegate");
            cVar = null;
        }
        cVar.o(fragment, tag);
    }

    @Override // android.app.Activity
    public void finish() {
        setResult(-1);
        c cVar = this.activityDelegate;
        if (cVar == null) {
            j.y("activityDelegate");
            cVar = null;
        }
        if (cVar.f()) {
            return;
        }
        super.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("TAG_FRAGMENT");
        if (fragmentFindFragmentByTag != null) {
            fragmentFindFragmentByTag.onActivityResult(i11, i12, intent);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        c cVar = this.activityDelegate;
        if (cVar == null) {
            j.y("activityDelegate");
            cVar = null;
        }
        cVar.n();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.deviceContext = qh();
        this.canEdit = ph();
        this.activityDelegate = new c(this, rb.f.f87881k4);
        setContentView(u7.j.activity_base_layout);
        rh();
    }
}
