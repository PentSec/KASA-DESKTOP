package g8;

import android.content.Context;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tplink.hellotp.features.accountmanagement.electiveconsent.ElectiveConsentType;
import com.tplinkra.legalese.model.ConsentEntry;
import com.tplinkra.legalese.model.UserConsent;
import kotlin.Metadata;
import rh.b;

/* JADX INFO: compiled from: CrashReporter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\n"}, d2 = {"Lg8/a;", "", "Landroid/content/Context;", "context", "Lpf0/j;", "b", "", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f76462a = new a();

    private a() {
    }

    private final boolean a(Context context) {
        ConsentEntry consentEntryC;
        UserConsent userConsentC = b.f(context).c();
        if (userConsentC == null || (consentEntryC = f9.a.c(userConsentC, ElectiveConsentType.BUG_REPORTS)) == null) {
            return false;
        }
        return f9.a.d(consentEntryC);
    }

    public static final void b(Context context) {
        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(context != null ? Boolean.valueOf(f76462a.a(context)) : null);
        String strX = zd0.a.s(context).X();
        if (strX != null) {
            FirebaseCrashlytics.getInstance().setUserId(strX);
        }
    }
}
