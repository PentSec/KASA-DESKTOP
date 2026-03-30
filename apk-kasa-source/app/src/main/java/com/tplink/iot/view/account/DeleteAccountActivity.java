package com.tplink.iot.view.account;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.JavascriptInterface;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.gson.j;
import com.tplink.iot.kasalogin.KasaLoginActivity;
import com.tplink.iot.view.about.AboutWebActivity;
import com.tplink.libbaseui.base.core.h;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import g80.l;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import xc0.b;
import z70.t;

/* JADX INFO: compiled from: DeleteAccountActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/account/deletion")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u0012\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/view/account/DeleteAccountActivity;", "Lcom/tplink/iot/view/about/AboutWebActivity;", "Lpf0/j;", "kh", "", "sh", "rh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "i", "Ljava/lang/String;", "TAG", "", "k", "Z", "deleteComplete", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeleteAccountActivity extends AboutWebActivity {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean deleteComplete;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f49351o = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String TAG = "DeleteAccountActivity";

    /* JADX INFO: compiled from: DeleteAccountActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0004\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u0007\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/view/account/DeleteAccountActivity$a;", "", "", "reqParam", "getAppEnvironmentInfo", "Lpf0/j;", "deleteAccountExit", "deleteAccountComplete", "<init>", "(Lcom/tplink/iot/view/account/DeleteAccountActivity;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class a {
        public a() {
        }

        @JavascriptInterface
        public final void deleteAccountComplete(String str) {
            qb0.a.d(DeleteAccountActivity.this.TAG + ": deleteAccountComplete", str);
            DeleteAccountActivity.this.deleteComplete = true;
        }

        @JavascriptInterface
        public final void deleteAccountExit(String str) {
            qb0.a.d(DeleteAccountActivity.this.TAG + ": deleteAccountExit", str);
            DeleteAccountActivity.this.rh();
        }

        @JavascriptInterface
        public final String getAppEnvironmentInfo(String reqParam) {
            qb0.a.d(DeleteAccountActivity.this.TAG + ": param", reqParam);
            String strSh = DeleteAccountActivity.this.sh();
            qb0.a.d(DeleteAccountActivity.this.TAG + ": result", strSh);
            return strSh;
        }
    }

    private final void kh() {
        this.f49264a.addJavascriptInterface(new a(), "deleteAccountInterface");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rh() {
        if (this.deleteComplete) {
            Intent intent = new Intent(this, (Class<?>) KasaLoginActivity.class);
            intent.addFlags(32768);
            startActivity(intent);
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String sh() {
        j jVar = new j();
        jVar.o("appType", b.j(h.f64139a));
        jVar.o("terminalUUID", b.j(h.f64140b));
        jVar.o("ospf", b.j(h.f64141c));
        jVar.o("appVersion", b.j(h.f64142d));
        jVar.o("netType", b.j(t.b(this)));
        jVar.o(AuthenticationConstants.FACET_LOCALE, b.j(Locale.getDefault()));
        jVar.o("accountBrand", b.j("TPLINK"));
        jVar.o("cloudUserName", b.j(z70.a.a()));
        return l.h(jVar);
    }

    @Override // com.tplink.iot.view.about.AboutWebActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kh();
    }
}
