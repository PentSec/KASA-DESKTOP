package xr;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.t;
import com.tplink.iot.kasaapprating.presentation.AppRatingDialogFragment;
import com.tplink.iot.kasaapprating.tracking.Event;
import com.tplink.iot.kasaapprating.tracking.TransientEvent;

/* JADX INFO: compiled from: AppRating.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f92894c = "a";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f92895d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f92896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f92897b;

    private a(@NonNull Application application) {
        Context applicationContext = application.getApplicationContext();
        this.f92896a = applicationContext;
        this.f92897b = new c(applicationContext);
    }

    public static a a() {
        a aVar;
        synchronized (a.class) {
            aVar = f92895d;
            if (aVar == null) {
                throw new IllegalStateException("You must call initialize before calling getSharedInstance.");
            }
        }
        return aVar;
    }

    public static a b(@NonNull Application application) {
        synchronized (a.class) {
            if (f92895d == null) {
                f92895d = new a(application);
            }
        }
        return f92895d;
    }

    private boolean c() {
        Long l11 = (Long) b.d(this.f92896a, Event.PROMPT_SHOWN_DATE_EVENT.getTrackingKey());
        return (l11 != null && l11.longValue() > 0) || r10.d.H0().c("rate_us_has_show", false);
    }

    private boolean d() {
        return t.e(this.f92896a) && !c() && this.f92897b.d();
    }

    public void e(Activity activity) {
        if (d()) {
            AppRatingDialogFragment.Wc().gd((FragmentActivity) activity);
        }
    }

    public <T> void f(Event event, T t11) {
        b.e(this.f92896a, event.getTrackingKey(), t11);
    }

    public <T> void g(Event event, T t11) {
        String trackingKey = event.getTrackingKey();
        if (b.d(this.f92896a, event.getTrackingKey()) == null) {
            b.e(this.f92896a, trackingKey, t11);
        }
    }

    public <T> void h(TransientEvent transientEvent, T t11) {
        if (transientEvent == TransientEvent.DEVICE_DETAIL_OR_SIDE_MENU_PAGE_VISIT_EVENT) {
            try {
                this.f92897b.c(org.apache.commons.lang.b.d((Boolean) Boolean.class.cast(t11)));
            } catch (ClassCastException e11) {
                r.g(f92894c, Log.getStackTraceString(e11));
            }
        }
    }
}
