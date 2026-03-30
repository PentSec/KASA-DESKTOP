package com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.confirmviewpoint.ConfirmActivityZoneViewpointFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.reviewactivityzone.ReviewActivityZoneFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.selectviewpoint.SelectCameraViewpointFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.ui.AbandonMandatoryActivityZoneFlowBottomSheet;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.ui.MandatoryActivityZoneSetupErrorBottomSheet;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import x7.i;

/* JADX INFO: compiled from: MandatoryActivityZoneSetupActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0002:\u0001!B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\""}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/MandatoryActivityZoneSetupActivity;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpActivity;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/e;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/d;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/b;", "Lpf0/j;", "vh", "wh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "uh", "", "hasViewpointsSetup", "Be", "show", "e", "Landroidx/fragment/app/Fragment;", "fragment", "", "tag", "L2", "onBackPressed", "n4", "L7", "D2", "Lcom/tplinkra/iot/devices/DeviceContext;", "k", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "()V", "p", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MandatoryActivityZoneSetupActivity extends AbstractMvpActivity<e, d> implements b, e {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f15998o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MandatoryActivityZoneSetupActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/MandatoryActivityZoneSetupActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "a", "", "EXTRA_DEVICE_ID", "Ljava/lang/String;", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, DeviceContext deviceContext) {
            j.h(activity, "activity");
            j.h(deviceContext, "deviceContext");
            Intent intent = new Intent(activity, (Class<?>) MandatoryActivityZoneSetupActivity.class);
            intent.putExtra("MandatoryZoneActivity_EXTRA_DEVICE_ID", deviceContext.getDeviceId());
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void vh() {
        i iVar;
        AppManager appManagerC;
        Bundle extras;
        Intent intent = getIntent();
        String string = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString("MandatoryZoneActivity_EXTRA_DEVICE_ID");
        if (TextUtils.isEmpty(string) || (iVar = this.f10589a) == null || (appManagerC = iVar.c()) == null) {
            return;
        }
        DeviceContext deviceContextZ = appManagerC.z(string);
        j.g(deviceContextZ, "it.getDeviceContext(deviceId)");
        this.deviceContext = deviceContextZ;
    }

    private final void wh() {
        DeviceContext deviceContext = this.deviceContext;
        DeviceContext deviceContext2 = null;
        if (deviceContext == null) {
            j.y("deviceContext");
            deviceContext = null;
        }
        if (!td0.b.m(deviceContext, "traits.devices.PatrolMode")) {
            e(true);
            ((FrameLayout) _$_findCachedViewById(u7.i.content)).postDelayed(new Runnable() { // from class: com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.c
                @Override // java.lang.Runnable
                public final void run() {
                    MandatoryActivityZoneSetupActivity.xh(this.f16002a);
                }
            }, 1000L);
            return;
        }
        d presenter = getPresenter();
        DeviceContext deviceContext3 = this.deviceContext;
        if (deviceContext3 == null) {
            j.y("deviceContext");
        } else {
            deviceContext2 = deviceContext3;
        }
        presenter.R3(deviceContext2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(MandatoryActivityZoneSetupActivity this$0) {
        j.h(this$0, "this$0");
        this$0.e(false);
        ReviewActivityZoneFragment.Companion companion = ReviewActivityZoneFragment.INSTANCE;
        DeviceContext deviceContext = this$0.deviceContext;
        if (deviceContext == null) {
            j.y("deviceContext");
            deviceContext = null;
        }
        ReviewActivityZoneFragment reviewActivityZoneFragmentE = ReviewActivityZoneFragment.Companion.e(companion, deviceContext, null, 2, null);
        String strC = companion.c();
        j.g(strC, "ReviewActivityZoneFragment.TAG");
        this$0.L2(reviewActivityZoneFragmentE, strC);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e
    public void Be(boolean z11) {
        DeviceContext deviceContext = null;
        if (z11) {
            SelectCameraViewpointFragment.Companion aVar = SelectCameraViewpointFragment.INSTANCE;
            DeviceContext deviceContext2 = this.deviceContext;
            if (deviceContext2 == null) {
                j.y("deviceContext");
            } else {
                deviceContext = deviceContext2;
            }
            SelectCameraViewpointFragment selectCameraViewpointFragmentB = aVar.b(deviceContext);
            String strA = aVar.a();
            j.g(strA, "SelectCameraViewpointFragment.TAG");
            L2(selectCameraViewpointFragmentB, strA);
            return;
        }
        ConfirmActivityZoneViewpointFragment.Companion aVar2 = ConfirmActivityZoneViewpointFragment.INSTANCE;
        DeviceContext deviceContext3 = this.deviceContext;
        if (deviceContext3 == null) {
            j.y("deviceContext");
        } else {
            deviceContext = deviceContext3;
        }
        ConfirmActivityZoneViewpointFragment confirmActivityZoneViewpointFragmentC = aVar2.c(deviceContext);
        String strB = aVar2.b();
        j.g(strB, "ConfirmActivityZoneViewpointFragment.TAG");
        L2(confirmActivityZoneViewpointFragmentC, strB);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b
    public void D2() {
        f fVar = (f) this.f10589a.h().get(f.class);
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext == null) {
            j.y("deviceContext");
            deviceContext = null;
        }
        if (fVar != null) {
            String deviceId = deviceContext.getDeviceId();
            j.g(deviceId, "it.deviceId");
            fVar.d(deviceId, false);
        }
        MandatoryActivityZoneSetupErrorBottomSheet.Companion companion = MandatoryActivityZoneSetupErrorBottomSheet.INSTANCE;
        try {
            companion.b().show(getSupportFragmentManager(), companion.a());
        } catch (IllegalStateException unused) {
            r.b("MandatoryZoneActivity", "failed to show dialog");
        }
    }

    @Override // on.a
    public void L2(Fragment fragment, String tag) {
        j.h(fragment, "fragment");
        j.h(tag, "tag");
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            j.g(supportFragmentManager, "supportFragmentManager");
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().replace(u7.i.content, fragment, tag).addToBackStack(tag).commit();
            }
        } catch (IllegalStateException e11) {
            r.b("MandatoryZoneActivity", r.d(e11));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b
    public void L7() {
        finish();
    }

    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f15998o;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.e
    public void e(boolean z11) {
        if (this.f10593e) {
            if (z11) {
                ln.b.d(this, ln.b.f82009a, true);
            } else {
                ln.b.g(this, ln.b.f82009a);
            }
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b
    public void n4() {
        AbandonMandatoryActivityZoneFlowBottomSheet.Companion aVar = AbandonMandatoryActivityZoneFlowBottomSheet.INSTANCE;
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext == null) {
            j.y("deviceContext");
            deviceContext = null;
        }
        aVar.c(deviceContext).show(getSupportFragmentManager(), aVar.b());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_base_layout);
        vh();
        wh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    /* JADX INFO: renamed from: uh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public d i1() {
        com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetsInteractor = (com.tplink.hellotp.domain.device.camera.preset.a) this.f10589a.h().get(com.tplink.hellotp.domain.device.camera.preset.a.class);
        j.g(getCameraPresetsInteractor, "getCameraPresetsInteractor");
        return new MandatoryActivityZoneSetupPresenter(getCameraPresetsInteractor);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
