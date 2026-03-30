package sx;

import androidx.annotation.StringRes;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpnetwork.enumerate.EnumSubGCommonAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;
import kotlin.Metadata;
import sx.g;

/* JADX INFO: compiled from: TempHumiditySensorSetupResources.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0002H\u0016J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016¨\u0006\u001d"}, d2 = {"Lsx/k;", "Lsx/g;", "", "a", "b", "", "r", "j", "u", "c", "i", "h", "s", "o", "n", "q", "", "e", "v", "f", "k", "m", "g", "", "t", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "getDeviceType", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class k implements g {

    /* JADX INFO: compiled from: TempHumiditySensorSetupResources.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lsx/k$a;", "Lsx/k;", "", "x", "y", "", "d", "l", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f89479a = new a();

        private a() {
        }

        @Override // sx.k, sx.g
        public int d() {
            return m.i() ? R.drawable.ic_remove_battery_insulation_tab_t310_kasa : R.drawable.ic_remove_battery_insulation_tab_t310;
        }

        @Override // sx.g
        public String l() {
            return "svg/devicedetail/icon_t310_background_ob.svg";
        }

        public final String x() {
            return w(R.string.t310_offline_troubleshooting_reset_hint_1, new Object[0]);
        }

        public final String y() {
            return w(R.string.subg_qs_reset_t100, 5);
        }
    }

    /* JADX INFO: compiled from: TempHumiditySensorSetupResources.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0002H\u0016¨\u0006\u0014"}, d2 = {"Lsx/k$b;", "Lsx/k;", "", "j", "", "c", "h", "o", "v", "f", "k", "m", "q", "", "e", "", "t", "l", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f89480a = new b();

        private b() {
        }

        @Override // sx.k, sx.g
        public int c() {
            return m.i() ? R.drawable.t315_remove_cover_kasaui_ob : R.mipmap.t315_remove_cover;
        }

        @Override // sx.k, sx.g
        public int[] e() {
            return new int[]{R.mipmap.t315_animate_connect};
        }

        @Override // sx.k, sx.g
        public int f() {
            return m.i() ? R.drawable.complete_update_t315_kasa : R.mipmap.complete_update_t315;
        }

        @Override // sx.k, sx.g
        public int h() {
            return m.i() ? R.drawable.enable_pairing_mode_t315_connection_kasa : R.drawable.enable_pairing_mode_t315_connection;
        }

        @Override // sx.k, sx.g
        public String j() {
            return w(R.string.subg_qs_install_battery_hint_t315, new Object[0]);
        }

        @Override // sx.k, sx.g
        public int k() {
            return m.i() ? R.drawable.failed_update_t315_kasa : R.mipmap.failed_update_t315;
        }

        @Override // sx.g
        public String l() {
            return "svg/devicedetail/icon_t315_background_ob.svg";
        }

        @Override // sx.k, sx.g
        public int m() {
            return m.i() ? R.drawable.complete_update_transfer_fail_t315_kasa : R.mipmap.failed_update_t315;
        }

        @Override // sx.k, sx.g
        public int o() {
            return m.i() ? R.drawable.ic_t315_reset_kasa : R.mipmap.t315_reset;
        }

        @Override // sx.k, sx.g
        public int q() {
            return R.mipmap.t315_animate_disconnect;
        }

        @Override // sx.k, sx.g
        public List<String> t() {
            return EnumSubGCommonAvatarType.INSTANCE.h();
        }

        @Override // sx.k, sx.g
        public int v() {
            return m.i() ? R.drawable.complete_t315_kasa : R.mipmap.complete_t315;
        }
    }

    @Override // sx.g
    public String a() {
        return w(R.string.subg_qs_remove_cover_the_cover, new Object[0]);
    }

    @Override // sx.g
    public String b() {
        return w(R.string.t310_offline_troubleshooting_reset_hint_1, new Object[0]);
    }

    @Override // sx.g
    public int c() {
        return 0;
    }

    @Override // sx.g
    public int d() {
        return g.b.c(this);
    }

    @Override // sx.g
    public int[] e() {
        return new int[]{R.mipmap.t310_connect};
    }

    @Override // sx.g
    public int f() {
        return m.i() ? R.drawable.complete_update_t310_kasa : R.mipmap.complete_update_t310;
    }

    @Override // sx.g
    public String g() {
        return w(R.string.iot_temperature_humidity_sensor, new Object[0]);
    }

    @Override // sx.g
    public EnumDeviceType getDeviceType() {
        return EnumDeviceType.TAPO_SENSOR;
    }

    @Override // sx.g
    public int h() {
        return 0;
    }

    @Override // sx.g
    public String i() {
        return w(R.string.subg_qs_reset_t100, 5);
    }

    @Override // sx.g
    public String j() {
        return "";
    }

    @Override // sx.g
    public int k() {
        return m.i() ? R.drawable.failed_update_t310_kasa : R.mipmap.failed_update_t310;
    }

    @Override // sx.g
    public int m() {
        return m.i() ? R.drawable.complete_update_transfer_fail_t310_kasa : R.mipmap.failed_update_t310;
    }

    @Override // sx.g
    public String n() {
        return w(R.string.subg_qs_reset_t100, 5);
    }

    @Override // sx.g
    public int o() {
        return m.i() ? R.drawable.t310_reset_kasaui_ob : R.mipmap.reset_sensor_t310;
    }

    @Override // sx.g
    public String p() {
        return g.b.b(this);
    }

    @Override // sx.g
    public int q() {
        return R.mipmap.t310_animate;
    }

    @Override // sx.g
    public int r() {
        return m.i() ? R.drawable.t310_remove_cover_kasaui_ob : R.mipmap.remove_cover_obd_t310;
    }

    @Override // sx.g
    public int s() {
        return m.i() ? R.drawable.check_status_sensor_t310_kasa : R.drawable.check_status_sensor_t310;
    }

    @Override // sx.g
    public List<String> t() {
        return EnumSubGCommonAvatarType.INSTANCE.g();
    }

    @Override // sx.g
    public int u() {
        return m.i() ? R.drawable.t310_replace_baterry_kasaui : R.drawable.insert_battery_t310;
    }

    @Override // sx.g
    public int v() {
        return m.i() ? R.drawable.complete_t310_kasa : R.mipmap.complete_t310;
    }

    public String w(@StringRes int i11, Object... objArr) {
        return g.b.e(this, i11, objArr);
    }
}
