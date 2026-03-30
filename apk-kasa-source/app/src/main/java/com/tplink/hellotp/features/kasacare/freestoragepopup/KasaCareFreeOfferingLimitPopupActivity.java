package com.tplink.hellotp.features.kasacare.freestoragepopup;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.kasacare.freestoragepopup.KasaCareFreeOfferingLimitPopupFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: KasaCareFreeOfferingLimitPopupActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/features/kasacare/freestoragepopup/KasaCareFreeOfferingLimitPopupActivity;", "Lcom/tplink/hellotp/activity/TPActivity;", "Lpf0/j;", "oh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "<init>", "()V", "g", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCareFreeOfferingLimitPopupActivity extends TPActivity {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f17854f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.kasacare.freestoragepopup.KasaCareFreeOfferingLimitPopupActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaCareFreeOfferingLimitPopupActivity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/kasacare/freestoragepopup/KasaCareFreeOfferingLimitPopupActivity$a;", "", "Landroid/app/Activity;", "activity", "Lpf0/j;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Activity activity) {
            j.h(activity, "activity");
            activity.startActivity(new Intent(activity, (Class<?>) KasaCareFreeOfferingLimitPopupActivity.class));
        }

        private Companion() {
        }
    }

    private final void oh() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        KasaCareFreeOfferingLimitPopupFragment.Companion aVar = KasaCareFreeOfferingLimitPopupFragment.INSTANCE;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(aVar.a());
        if (fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = aVar.b();
        }
        if (fragmentFindFragmentByTag.isAdded()) {
            getSupportFragmentManager().beginTransaction().show(fragmentFindFragmentByTag).commit();
        } else {
            getSupportFragmentManager().beginTransaction().add(i.content, fragmentFindFragmentByTag).commit();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_base_layout);
        oh();
    }
}
