package com.tplink.hellotp.features.device.schedule.list;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: DeviceScheduleActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0015B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003H\u0016R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/DeviceScheduleActivity;", "Lcom/tplink/hellotp/activity/TPActivity;", "Lon/a;", "", "qh", "Lpf0/j;", "ph", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroidx/fragment/app/Fragment;", "fragment", "tag", "L2", "Landroid/os/Handler;", "f", "Landroid/os/Handler;", "handler", "<init>", "()V", "i", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceScheduleActivity extends TPActivity implements on.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f15677k;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f15679g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.schedule.list.DeviceScheduleActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeviceScheduleActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/DeviceScheduleActivity$a;", "", "Landroid/app/Activity;", "activity", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "a", "", "EXTRA_KEY_DEVICE_ID", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, DeviceContext deviceContext) {
            j.h(activity, "activity");
            j.h(deviceContext, "deviceContext");
            Intent intent = new Intent(activity, (Class<?>) DeviceScheduleActivity.class);
            intent.putExtra("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    static {
        String simpleName = DeviceScheduleActivity.class.getSimpleName();
        j.g(simpleName, "DeviceScheduleActivity::class.java.simpleName");
        f15677k = simpleName;
    }

    private final void ph() {
        DeviceScheduleListFragment deviceScheduleListFragmentA = DeviceScheduleListFragment.INSTANCE.a(qh());
        getSupportFragmentManager().beginTransaction().add(i.content, deviceScheduleListFragmentA, deviceScheduleListFragmentA.getTag()).commit();
    }

    private final String qh() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("EXTRA_KEY_DEVICE_ID")) == null) ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(DeviceScheduleActivity this$0, Fragment fragment, String tag) {
        j.h(this$0, "this$0");
        j.h(fragment, "$fragment");
        j.h(tag, "$tag");
        try {
            FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
            j.g(supportFragmentManager, "supportFragmentManager");
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().replace(i.content, fragment, tag).addToBackStack(null).commit();
            }
        } catch (IllegalStateException e11) {
            r.b(f15677k, r.d(e11));
        }
    }

    @Override // on.a
    public void L2(final Fragment fragment, final String tag) {
        j.h(fragment, "fragment");
        j.h(tag, "tag");
        Runnable runnable = new Runnable() { // from class: com.tplink.hellotp.features.device.schedule.list.a
            @Override // java.lang.Runnable
            public final void run() {
                DeviceScheduleActivity.rh(this.f15714a, fragment, tag);
            }
        };
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_base_layout);
        this.handler = new Handler();
        if (bundle == null) {
            ph();
        }
    }
}
