package sx;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtpnetwork.enumerate.EnumSubGCommonAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubDeviceSetupResources.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0003J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0005H'J\b\u0010\u0007\u001a\u00020\u0002H&J\b\u0010\b\u001a\u00020\u0005H'J\b\u0010\t\u001a\u00020\u0002H&J\b\u0010\n\u001a\u00020\u0005H'J\b\u0010\u000b\u001a\u00020\u0005H'J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H'J\b\u0010\u000e\u001a\u00020\u0002H&J\b\u0010\u000f\u001a\u00020\u0005H'J\b\u0010\u0010\u001a\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\u0002H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&J\b\u0010\u0015\u001a\u00020\u0005H'J\b\u0010\u0016\u001a\u00020\u0005H'J\b\u0010\u0017\u001a\u00020\u0005H&J\b\u0010\u0018\u001a\u00020\u0005H&J\b\u0010\u0019\u001a\u00020\u0002H&J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH&J\b\u0010\u001d\u001a\u00020\u001cH&¨\u0006\u001e"}, d2 = {"Lsx/g;", "", "", "a", "b", "", "r", "j", "c", "i", "h", "s", "u", "o", "n", "q", "p", "l", "d", "", "e", "v", "f", "k", "m", "g", "", "t", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "getDeviceType", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface g {

    /* JADX INFO: compiled from: SubDeviceSetupResources.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0002H\u0016J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016¨\u0006\u001d"}, d2 = {"Lsx/g$a;", "Lsx/g;", "", "a", "b", "", "r", "j", "c", "i", "h", "s", "o", "n", "q", "d", "", "e", "v", "f", "k", "m", "g", "", "t", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "getDeviceType", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f89470a = new a();

        private a() {
        }

        @Override // sx.g
        public String a() {
            return w(R.string.subg_qs_remove_cover_the_cover, new Object[0]);
        }

        @Override // sx.g
        public String b() {
            return w(R.string.subg_qs_remove_cover_hint_t100, new Object[0]);
        }

        @Override // sx.g
        public int c() {
            return R.drawable.power_up_t100;
        }

        @Override // sx.g
        public int d() {
            return R.drawable.ic_remove_battery_insulation_tab_t100;
        }

        @Override // sx.g
        public int[] e() {
            return null;
        }

        @Override // sx.g
        public int f() {
            return 2131232677;
        }

        @Override // sx.g
        public String g() {
            return w(R.string.iot_motion_sensor, new Object[0]);
        }

        @Override // sx.g
        public EnumDeviceType getDeviceType() {
            return EnumDeviceType.TAPO_SENSOR;
        }

        @Override // sx.g
        public int h() {
            return R.drawable.reset_sensor_t100_led;
        }

        @Override // sx.g
        public String i() {
            return w(R.string.subg_qs_check_status_led, new Object[0]);
        }

        @Override // sx.g
        public String j() {
            return w(R.string.subg_qs_power_up_device_hint_t100, new Object[0]);
        }

        @Override // sx.g
        public int k() {
            return R.drawable.complete_update_fail_t100;
        }

        @Override // sx.g
        public String l() {
            return b.a(this);
        }

        @Override // sx.g
        public int m() {
            return R.drawable.complete_update_transfer_fail_t100;
        }

        @Override // sx.g
        public String n() {
            return w(R.string.subg_qs_no_found_reset_hint_V2, 5);
        }

        @Override // sx.g
        public int o() {
            return R.drawable.reset_sensor_t100_led;
        }

        @Override // sx.g
        public String p() {
            return b.b(this);
        }

        @Override // sx.g
        public int q() {
            return 2131235675;
        }

        @Override // sx.g
        public int r() {
            return R.drawable.remove_cover_t100;
        }

        @Override // sx.g
        public int s() {
            return 0;
        }

        @Override // sx.g
        public List<String> t() {
            return EnumSubGCommonAvatarType.INSTANCE.e();
        }

        @Override // sx.g
        public int u() {
            return b.d(this);
        }

        @Override // sx.g
        public int v() {
            return 2131232649;
        }

        public String w(@StringRes int i11, Object... objArr) {
            return b.e(this, i11, objArr);
        }
    }

    /* JADX INFO: compiled from: SubDeviceSetupResources.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class b {
        public static String a(g gVar) {
            return "";
        }

        public static String b(g gVar) {
            return "";
        }

        public static int c(g gVar) {
            return R.drawable.ic_remove_battery_insulation_tab_t100;
        }

        public static int d(g gVar) {
            return 0;
        }

        public static String e(g gVar, @StringRes int i11, Object... formatArgs) {
            kotlin.jvm.internal.j.h(formatArgs, "formatArgs");
            String string = AppContext.f64084c.getString(i11, Arrays.copyOf(formatArgs, formatArgs.length));
            kotlin.jvm.internal.j.g(string, "instance.getString(textId, *formatArgs)");
            return string;
        }
    }

    String a();

    String b();

    @DrawableRes
    int c();

    int d();

    int[] e();

    @DrawableRes
    int f();

    String g();

    EnumDeviceType getDeviceType();

    @DrawableRes
    int h();

    String i();

    String j();

    int k();

    String l();

    int m();

    String n();

    @DrawableRes
    int o();

    String p();

    @DrawableRes
    int q();

    @DrawableRes
    int r();

    @DrawableRes
    int s();

    List<String> t();

    int u();

    @DrawableRes
    int v();
}
