package com.tplink.hellotp.util;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplinkra.iot.authentication.model.Location;
import com.tplinkra.smartactions.android.LocalSmartActionsValidator;
import java.util.Calendar;
import kotlin.Metadata;

/* JADX INFO: compiled from: SunsetSunriseUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/hellotp/util/z;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.hellotp.util.z$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SunsetSunriseUtils.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\u0007J\u001c\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0002J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\nJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/util/z$a;", "", "Lcom/tplinkra/iot/authentication/model/Location;", FirebaseAnalytics.Param.LOCATION, "", "", "d", "(Lcom/tplinkra/iot/authentication/model/Location;)[Ljava/lang/Integer;", "h", "userLocation", "Ljava/util/Calendar;", "date", "b", "a", "f", "e", "calendar", "i", "offset", "c", "g", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Calendar a(Location userLocation) {
            Calendar calendar = Calendar.getInstance();
            kotlin.jvm.internal.j.g(calendar, "getInstance()");
            return b(userLocation, calendar);
        }

        public final Calendar b(Location userLocation, Calendar date) {
            kotlin.jvm.internal.j.h(date, "date");
            if (userLocation == null || !vm.i.c(userLocation) || !vm.i.d(userLocation)) {
                return null;
            }
            Double latitude = userLocation.getLatitude();
            kotlin.jvm.internal.j.g(latitude, "userLocation.latitude");
            double dDoubleValue = latitude.doubleValue();
            Double longitude = userLocation.getLongitude();
            kotlin.jvm.internal.j.g(longitude, "userLocation.longitude");
            return new k5.a(new m5.a(dDoubleValue, longitude.doubleValue()), userLocation.getTimezoneId()).a(date);
        }

        public final int c(int offset) {
            x7.i iVarU = x7.i.u();
            kotlin.jvm.internal.j.g(iVarU, "instance()");
            vm.f fVarA = iVarU.i().a();
            kotlin.jvm.internal.j.g(fVarA, "tpApplication.locationDe…jector.locationRepository");
            return i(a(fVarA.g())) + offset;
        }

        public final Integer[] d(Location location) {
            if (location == null || !vm.i.c(location) || !vm.i.d(location)) {
                return null;
            }
            Double latitude = location.getLatitude();
            kotlin.jvm.internal.j.g(latitude, "location.latitude");
            double dDoubleValue = latitude.doubleValue();
            Double longitude = location.getLongitude();
            kotlin.jvm.internal.j.g(longitude, "location.longitude");
            return LocalSmartActionsValidator.e(location, new k5.a(new m5.a(dDoubleValue, longitude.doubleValue()), location.getTimezoneId()));
        }

        public final Calendar e(Location userLocation) {
            Calendar calendar = Calendar.getInstance();
            kotlin.jvm.internal.j.g(calendar, "getInstance()");
            return f(userLocation, calendar);
        }

        public final Calendar f(Location userLocation, Calendar date) {
            kotlin.jvm.internal.j.h(date, "date");
            if (userLocation == null || !vm.i.c(userLocation) || !vm.i.d(userLocation)) {
                return null;
            }
            Double latitude = userLocation.getLatitude();
            kotlin.jvm.internal.j.g(latitude, "userLocation.latitude");
            double dDoubleValue = latitude.doubleValue();
            Double longitude = userLocation.getLongitude();
            kotlin.jvm.internal.j.g(longitude, "userLocation.longitude");
            return new k5.a(new m5.a(dDoubleValue, longitude.doubleValue()), userLocation.getTimezoneId()).b(date);
        }

        public final int g(int offset) {
            x7.i iVarU = x7.i.u();
            kotlin.jvm.internal.j.g(iVarU, "instance()");
            vm.f fVarA = iVarU.i().a();
            kotlin.jvm.internal.j.g(fVarA, "tpApplication.locationDe…jector.locationRepository");
            return i(e(fVarA.g())) + offset;
        }

        public final Integer[] h(Location location) {
            if (location == null || !vm.i.c(location) || !vm.i.d(location)) {
                return null;
            }
            Double latitude = location.getLatitude();
            kotlin.jvm.internal.j.g(latitude, "location.latitude");
            double dDoubleValue = latitude.doubleValue();
            Double longitude = location.getLongitude();
            kotlin.jvm.internal.j.g(longitude, "location.longitude");
            return LocalSmartActionsValidator.f(location, new k5.a(new m5.a(dDoubleValue, longitude.doubleValue()), location.getTimezoneId()));
        }

        public final int i(Calendar calendar) {
            if (calendar == null) {
                return 0;
            }
            return (calendar.get(11) * 60) + calendar.get(12);
        }

        private Companion() {
        }
    }
}
