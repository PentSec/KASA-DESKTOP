package sx;

import androidx.annotation.StringRes;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpnetwork.enumerate.EnumSubGCommonAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;
import kotlin.Metadata;
import sx.g;

/* JADX INFO: compiled from: ContactSensorSetupResources.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\u0002H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0002H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u0005H\u0016¨\u0006 "}, d2 = {"Lsx/c;", "Lsx/g;", "", "a", "b", "", "r", "j", "c", "i", "h", "s", "u", "o", "n", "q", "l", "p", "", "e", "v", "f", "k", "m", "g", "", "t", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "getDeviceType", "d", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class c implements g {

    /* JADX INFO: compiled from: ContactSensorSetupResources.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lsx/c$a;", "Lsx/c;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f89464a = new a();

        private a() {
        }
    }

    @Override // sx.g
    public String a() {
        return w(R.string.subg_qs_remove_cover_the_cover, new Object[0]);
    }

    @Override // sx.g
    public String b() {
        return w(R.string.subg_qs_remove_cover_hint_t110, new Object[0]);
    }

    @Override // sx.g
    public int c() {
        return R.drawable.power_up_t110;
    }

    @Override // sx.g
    public int d() {
        return m.i() ? R.drawable.ic_remove_battery_insulation_tab_t110_kasa : R.drawable.ic_remove_battery_insulation_tab_t110;
    }

    @Override // sx.g
    public int[] e() {
        return new int[]{2131235679};
    }

    @Override // sx.g
    public int f() {
        if (m.i()) {
            return R.drawable.kasa_complete_update_t110;
        }
        return 2131232679;
    }

    @Override // sx.g
    public String g() {
        return w(R.string.iot_contact_sensor, new Object[0]);
    }

    @Override // sx.g
    public EnumDeviceType getDeviceType() {
        return EnumDeviceType.TAPO_SENSOR;
    }

    @Override // sx.g
    public int h() {
        return m.i() ? R.drawable.check_status_sensor_t110_kasa_style : R.drawable.reset_sensor_t110_led;
    }

    @Override // sx.g
    public String i() {
        return w(R.string.subg_qs_check_status_led_V3, 5);
    }

    @Override // sx.g
    public String j() {
        return w(R.string.subg_qs_power_up_device_hint_t110_V2, new Object[0]);
    }

    @Override // sx.g
    public int k() {
        if (m.i()) {
            return R.drawable.kasa_complete_update_fail_t110;
        }
        return 2131232671;
    }

    @Override // sx.g
    public String l() {
        return "svg/devicedetail/ic_t110_connect_background.svg";
    }

    @Override // sx.g
    public int m() {
        if (m.i()) {
            return R.drawable.complete_update_transfer_fail_t110_kasa;
        }
        return 2131232692;
    }

    @Override // sx.g
    public String n() {
        return w(R.string.sensor_offline_troubleshooting_reset_hint_t110, 5);
    }

    @Override // sx.g
    public int o() {
        return m.i() ? R.drawable.check_status_sensor_t110_kasa_style : R.drawable.reset_sensor_t110_led;
    }

    @Override // sx.g
    public String p() {
        return "svg/devicedetail/ic_t110.svg";
    }

    @Override // sx.g
    public int q() {
        return 2131235678;
    }

    @Override // sx.g
    public int r() {
        return R.drawable.remove_cover_t110;
    }

    @Override // sx.g
    public int s() {
        return m.i() ? R.drawable.check_status_sensor_t110_kasa_style : R.drawable.check_status_sensor_t110;
    }

    @Override // sx.g
    public List<String> t() {
        return EnumSubGCommonAvatarType.INSTANCE.d();
    }

    @Override // sx.g
    public int u() {
        return m.i() ? R.drawable.remove_battery_t110_kasa : R.drawable.remove_battery_t110;
    }

    @Override // sx.g
    public int v() {
        if (m.i()) {
            return R.drawable.kasa_complete_t110;
        }
        return 2131232651;
    }

    public String w(@StringRes int i11, Object... objArr) {
        return g.b.e(this, i11, objArr);
    }
}
