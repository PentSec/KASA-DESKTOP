package sx;

import androidx.annotation.StringRes;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpnetwork.enumerate.EnumSubGCommonAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;
import kotlin.Metadata;
import sx.g;

/* JADX INFO: compiled from: WaterLeakSensorSetupResources.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\b\u0010\u001a\u001a\u00020\u0002H\u0016J\b\u0010\u001b\u001a\u00020\u0002H\u0016¨\u0006\u001e"}, d2 = {"Lsx/l;", "Lsx/g;", "", "a", "b", "", "r", "j", "c", "i", "h", "s", "o", "n", "q", "", "e", "v", "f", "k", "m", "", "t", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "getDeviceType", "d", "l", "p", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class l implements g {

    /* JADX INFO: compiled from: WaterLeakSensorSetupResources.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lsx/l$a;", "Lsx/l;", "", "g", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f89481a = new a();

        private a() {
        }

        @Override // sx.g
        public String g() {
            return w(R.string.iot_water_leak_sensor, new Object[0]);
        }
    }

    @Override // sx.g
    public String a() {
        return "";
    }

    @Override // sx.g
    public String b() {
        return "";
    }

    @Override // sx.g
    public int c() {
        return 0;
    }

    @Override // sx.g
    public int d() {
        return m.i() ? R.drawable.ic_remove_battery_insulation_tab_t300_kasaui : R.drawable.ic_remove_battery_insulation_tab_t300;
    }

    @Override // sx.g
    public int[] e() {
        return new int[]{R.mipmap.t300_animate_connect};
    }

    @Override // sx.g
    public int f() {
        return m.i() ? R.drawable.complete_update_t300_kasaui : R.mipmap.complete_update_t300;
    }

    @Override // sx.g
    public EnumDeviceType getDeviceType() {
        return EnumDeviceType.TAPO_SENSOR;
    }

    @Override // sx.g
    public int h() {
        return m.i() ? R.drawable.enable_pairing_mode_t300_kasaui : R.drawable.enable_pairing_mode_t300;
    }

    @Override // sx.g
    public String i() {
        return w(R.string.subg_qs_reset_t300, 5);
    }

    @Override // sx.g
    public String j() {
        return "";
    }

    @Override // sx.g
    public int k() {
        return m.i() ? R.drawable.fail_update_t300_kasaui : R.mipmap.fail_update_t300;
    }

    @Override // sx.g
    public String l() {
        return "svg/devicedetail/ic_t300_connect_background.svg";
    }

    @Override // sx.g
    public int m() {
        return m.i() ? R.drawable.fail_update_t300_kasaui : R.mipmap.fail_update_t300;
    }

    @Override // sx.g
    public String n() {
        return w(R.string.subg_qs_reset_t300, 5);
    }

    @Override // sx.g
    public int o() {
        return m.i() ? R.drawable.reset_t300_kasaui : R.mipmap.reset_t300;
    }

    @Override // sx.g
    public String p() {
        return "svg/devicedetail/ic_t300.svg";
    }

    @Override // sx.g
    public int q() {
        return R.mipmap.t300_animate_disconnect;
    }

    @Override // sx.g
    public int r() {
        return 0;
    }

    @Override // sx.g
    public int s() {
        return 0;
    }

    @Override // sx.g
    public List<String> t() {
        return EnumSubGCommonAvatarType.INSTANCE.i();
    }

    @Override // sx.g
    public int u() {
        return g.b.d(this);
    }

    @Override // sx.g
    public int v() {
        return m.i() ? R.drawable.complete_t300_kasaui : R.mipmap.complete_t300;
    }

    public String w(@StringRes int i11, Object... objArr) {
        return g.b.e(this, i11, objArr);
    }
}
