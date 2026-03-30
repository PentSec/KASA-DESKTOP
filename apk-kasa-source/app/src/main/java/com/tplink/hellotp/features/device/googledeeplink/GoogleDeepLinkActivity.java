package com.tplink.hellotp.features.device.googledeeplink;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;
import zd.a;
import zd.b;
import zd.c;

/* JADX INFO: compiled from: GoogleDeepLinkActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\u000e\u001a\u00020\u0004H\u0014J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/features/device/googledeeplink/GoogleDeepLinkActivity;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpActivity;", "Lzd/b;", "Lzd/a;", "Lpf0/j;", "uh", "Landroidx/fragment/app/Fragment;", "fragment", "", "tag", "L2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onRestart", "th", "", "linked", "Wg", "<init>", "()V", "o", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GoogleDeepLinkActivity extends AbstractMvpActivity<b, a> implements b {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f15350k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.googledeeplink.GoogleDeepLinkActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GoogleDeepLinkActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/features/device/googledeeplink/GoogleDeepLinkActivity$a;", "", "Landroid/app/Activity;", "activity", "", "linked", "Lpf0/j;", "a", "", "KASA_LINKED_GOOGLE", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final void a(Activity activity, boolean z11) {
            j.h(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) GoogleDeepLinkActivity.class);
            intent.putExtra("KASA_LINKED_GOOGLE", z11);
            activity.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final void L2(Fragment fragment, String str) {
        getSupportFragmentManager().beginTransaction().replace(i.content, fragment, str).commitAllowingStateLoss();
    }

    private final void uh() {
        Bundle extras = getIntent().getExtras();
        if (extras != null ? extras.getBoolean("KASA_LINKED_GOOGLE") : false) {
            L2(new GoogleDeepLinkedFragment(), "GoogleDeepLinkedFragment");
        } else {
            L2(new GoogleDeepLinkingFragment(), "GoogleDeepLinkFragment");
        }
    }

    @Override // zd.b
    public void Wg(boolean z11) {
        if (z11) {
            L2(new GoogleDeepLinkedFragment(), "GoogleDeepLinkedFragment");
        } else {
            L2(new GoogleDeepLinkingFragment(), "GoogleDeepLinkFragment");
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(u7.j.activity_base_layout);
        uh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, android.app.Activity
    protected void onRestart() {
        super.onRestart();
        ((a) this.f22603g).u3();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    /* JADX INFO: renamed from: th, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a i1() {
        return new c();
    }
}
