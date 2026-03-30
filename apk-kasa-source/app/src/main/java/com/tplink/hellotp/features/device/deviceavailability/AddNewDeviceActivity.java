package com.tplink.hellotp.features.device.deviceavailability;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.deviceavailability.category.AddDeviceCategoriesFragment;
import com.tplink.hellotp.features.device.deviceavailability.category.AddDeviceCategory;
import com.tplink.hellotp.features.device.deviceavailability.device.AddDeviceFragment;
import com.tplink.hellotp.fragment.InstallInfoFragment;
import com.tplink.hellotp.util.r;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import nd.a;
import u7.i;

/* JADX INFO: compiled from: AddNewDeviceActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Route(path = "/kasaDeviceOB/kasaDeviceOnboarding")
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00182\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0019B\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/AddNewDeviceActivity;", "Lcom/tplink/hellotp/activity/TPActivity;", "Lon/a;", "Lcom/tplink/hellotp/fragment/InstallInfoFragment$b;", "Lpf0/j;", "qh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroidx/fragment/app/Fragment;", "fragment", "", "tag", "L2", "j", "Lcom/tplink/hellotp/features/onboarding/a;", NotificationCompat.CATEGORY_EVENT, "onEventMainThread", "Landroid/os/Handler;", "f", "Landroid/os/Handler;", "handler", "<init>", "()V", "i", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AddNewDeviceActivity extends TPActivity implements on.a, InstallInfoFragment.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f14711k;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f14713g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.deviceavailability.AddNewDeviceActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AddNewDeviceActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/AddNewDeviceActivity$a;", "", "Landroid/app/Activity;", "activity", "Lpf0/j;", "b", "Lcom/tplink/hellotp/features/device/deviceavailability/category/AddDeviceCategory;", "category", "c", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return AddNewDeviceActivity.f14711k;
        }

        public final void b(Activity activity) {
            j.h(activity, "activity");
            activity.startActivity(new Intent(activity, (Class<?>) AddNewDeviceActivity.class));
        }

        public final void c(Activity activity, AddDeviceCategory category) {
            j.h(activity, "activity");
            j.h(category, "category");
            Intent intent = new Intent(activity, (Class<?>) AddNewDeviceActivity.class);
            intent.putExtra("AddDeviceFragment.EXTRA_KEY_ADD_DEVICE_CATEGORY", category);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    static {
        String simpleName = AddNewDeviceActivity.class.getSimpleName();
        j.g(simpleName, "AddNewDeviceActivity::class.java.simpleName");
        f14711k = simpleName;
    }

    private final void qh() {
        Fragment fragmentB;
        String strA;
        Serializable serializableExtra = getIntent().getSerializableExtra("AddDeviceFragment.EXTRA_KEY_ADD_DEVICE_CATEGORY");
        String type = getIntent().getStringExtra("EXTRA_KEY_ADD_DEVICE_TYPE");
        if (serializableExtra == null) {
            boolean z11 = false;
            if (type != null) {
                j.g(type, "type");
                if (type.length() > 0) {
                    z11 = true;
                }
            }
            if (z11) {
                a.Companion companion = nd.a.INSTANCE;
                j.g(type, "type");
                AddDeviceViewType addDeviceViewTypeA = companion.a(type);
                Bundle bundle = new Bundle();
                bundle.putSerializable("EXTRA_KEY_ADD_DEVICE_TYPE", addDeviceViewTypeA);
                AddDeviceFragment.Companion companion2 = AddDeviceFragment.INSTANCE;
                fragmentB = companion2.b(bundle);
                strA = companion2.a();
            } else {
                fragmentB = new AddDeviceCategoriesFragment();
                strA = AddDeviceCategoriesFragment.INSTANCE.a();
            }
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("AddDeviceFragment.EXTRA_KEY_ADD_DEVICE_CATEGORY", serializableExtra);
            AddDeviceFragment.Companion companion3 = AddDeviceFragment.INSTANCE;
            fragmentB = companion3.b(bundle2);
            strA = companion3.a();
        }
        getSupportFragmentManager().beginTransaction().add(i.content, fragmentB, strA).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(AddNewDeviceActivity this$0, Fragment fragment, String tag) {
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
            r.b(f14711k, r.d(e11));
        }
    }

    @Override // on.a
    public void L2(final Fragment fragment, final String tag) {
        j.h(fragment, "fragment");
        j.h(tag, "tag");
        Runnable runnable = new Runnable() { // from class: com.tplink.hellotp.features.device.deviceavailability.c
            @Override // java.lang.Runnable
            public final void run() {
                AddNewDeviceActivity.rh(this.f14739a, fragment, tag);
            }
        };
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    @Override // com.tplink.hellotp.fragment.InstallInfoFragment.b
    public void j() {
        finish();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_base_layout);
        this.handler = new Handler();
        if (bundle == null) {
            qh();
        }
    }

    public final void onEventMainThread(com.tplink.hellotp.features.onboarding.a event) {
        j.h(event, "event");
        finish();
    }
}
