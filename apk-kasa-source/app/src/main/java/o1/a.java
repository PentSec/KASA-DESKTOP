package o1;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: Connectivity.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NetworkInfo.State f83775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NetworkInfo.DetailedState f83776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f83778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f83779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f83780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f83781g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f83782h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f83783i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f83784j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f83785k;

    /* JADX INFO: compiled from: Connectivity.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private NetworkInfo.State f83786a = NetworkInfo.State.DISCONNECTED;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private NetworkInfo.DetailedState f83787b = NetworkInfo.DetailedState.IDLE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f83788c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f83789d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f83790e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f83791f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f83792g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f83793h = "NONE";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f83794i = "NONE";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f83795j = "";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f83796k = "";

        public b l(boolean z11) {
            this.f83790e = z11;
            return this;
        }

        public a m() {
            return new a(this);
        }

        public b n(NetworkInfo.DetailedState detailedState) {
            this.f83787b = detailedState;
            return this;
        }

        public b o(String str) {
            this.f83796k = str;
            return this;
        }

        public b p(boolean z11) {
            this.f83791f = z11;
            return this;
        }

        public b q(String str) {
            this.f83795j = str;
            return this;
        }

        public b r(boolean z11) {
            this.f83792g = z11;
            return this;
        }

        public b s(NetworkInfo.State state) {
            this.f83786a = state;
            return this;
        }

        public b t(int i11) {
            this.f83789d = i11;
            return this;
        }

        public b u(String str) {
            this.f83794i = str;
            return this;
        }

        public b v(int i11) {
            this.f83788c = i11;
            return this;
        }

        public b w(String str) {
            this.f83793h = str;
            return this;
        }
    }

    private static b b() {
        return new b();
    }

    public static a c() {
        return b().m();
    }

    public static a d(@NonNull Context context) {
        c.a(context, "context == null");
        return e(context, g(context));
    }

    protected static a e(@NonNull Context context, ConnectivityManager connectivityManager) {
        c.a(context, "context == null");
        if (connectivityManager == null) {
            return c();
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo == null ? c() : f(activeNetworkInfo);
    }

    private static a f(NetworkInfo networkInfo) {
        return new b().s(networkInfo.getState()).n(networkInfo.getDetailedState()).v(networkInfo.getType()).t(networkInfo.getSubtype()).l(networkInfo.isAvailable()).p(networkInfo.isFailover()).r(networkInfo.isRoaming()).w(networkInfo.getTypeName()).u(networkInfo.getSubtypeName()).q(networkInfo.getReason()).o(networkInfo.getExtraInfo()).m();
    }

    private static ConnectivityManager g(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    public boolean a() {
        return this.f83779e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f83777c != aVar.f83777c || this.f83778d != aVar.f83778d || this.f83779e != aVar.f83779e || this.f83780f != aVar.f83780f || this.f83781g != aVar.f83781g || this.f83775a != aVar.f83775a || this.f83776b != aVar.f83776b || !this.f83782h.equals(aVar.f83782h)) {
            return false;
        }
        String str = this.f83783i;
        if (str == null ? aVar.f83783i != null : !str.equals(aVar.f83783i)) {
            return false;
        }
        String str2 = this.f83784j;
        if (str2 == null ? aVar.f83784j != null : !str2.equals(aVar.f83784j)) {
            return false;
        }
        String str3 = this.f83785k;
        String str4 = aVar.f83785k;
        return str3 != null ? str3.equals(str4) : str4 == null;
    }

    public NetworkInfo.State h() {
        return this.f83775a;
    }

    public int hashCode() {
        int iHashCode = this.f83775a.hashCode() * 31;
        NetworkInfo.DetailedState detailedState = this.f83776b;
        int iHashCode2 = (((((((((((((iHashCode + (detailedState != null ? detailedState.hashCode() : 0)) * 31) + this.f83777c) * 31) + this.f83778d) * 31) + (this.f83779e ? 1 : 0)) * 31) + (this.f83780f ? 1 : 0)) * 31) + (this.f83781g ? 1 : 0)) * 31) + this.f83782h.hashCode()) * 31;
        String str = this.f83783i;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f83784j;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f83785k;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public int i() {
        return this.f83777c;
    }

    public String toString() {
        return "Connectivity{state=" + this.f83775a + ", detailedState=" + this.f83776b + ", type=" + this.f83777c + ", subType=" + this.f83778d + ", available=" + this.f83779e + ", failover=" + this.f83780f + ", roaming=" + this.f83781g + ", typeName='" + this.f83782h + "', subTypeName='" + this.f83783i + "', reason='" + this.f83784j + "', extraInfo='" + this.f83785k + "'}";
    }

    private a(b bVar) {
        this.f83775a = bVar.f83786a;
        this.f83776b = bVar.f83787b;
        this.f83777c = bVar.f83788c;
        this.f83778d = bVar.f83789d;
        this.f83779e = bVar.f83790e;
        this.f83780f = bVar.f83791f;
        this.f83781g = bVar.f83792g;
        this.f83782h = bVar.f83793h;
        this.f83783i = bVar.f83794i;
        this.f83784j = bVar.f83795j;
        this.f83785k = bVar.f83796k;
    }

    private a() {
        this(b());
    }
}
