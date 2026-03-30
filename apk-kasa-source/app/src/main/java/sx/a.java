package sx;

import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libtpnetwork.enumerate.EnumSubGCommonAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;
import kotlin.Metadata;
import sx.g;

/* JADX INFO: compiled from: ButtonSetupResources.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\bB\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0002H\u0016J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u0002H\u0016¨\u0006\u001f"}, d2 = {"Lsx/a;", "Lsx/g;", "", "a", "b", "", "r", "j", "c", "i", "h", "s", "u", "o", "n", "q", "d", "", "e", "v", "f", "k", "m", "g", "", "t", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "getDeviceType", "l", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class a implements g {

    /* JADX INFO: renamed from: sx.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ButtonSetupResources.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\b\u0010\u000b\u001a\u00020\u0002H\u0016¨\u0006\u000e"}, d2 = {"Lsx/a$a;", "Lsx/a;", "", "x", "y", "Lcom/tplink/iot/devicecommon/widget/VariousImageViewLayout;", "imageView", "Landroidx/fragment/app/Fragment;", "fragment", "Lpf0/j;", "z", "p", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0731a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0731a f89458a = new C0731a();

        private C0731a() {
        }

        @Override // sx.g
        public String p() {
            return "svg/devicedetail/ic_s200b.svg";
        }

        public final String x() {
            return w(R.string.subg_qs_reset_s200b_a, 5, 10);
        }

        public final String y() {
            return w(R.string.subg_qs_reset_s200b_b_V2, 3, 10);
        }

        public final void z(VariousImageViewLayout imageView, Fragment fragment) {
            kotlin.jvm.internal.j.h(imageView, "imageView");
            kotlin.jvm.internal.j.h(fragment, "fragment");
            if (m.i()) {
                VariousImageViewLayout.setPAGView$default(imageView, fragment, "subg/s200b_reset_kasaui.pag", (yf0.l) null, 4, (Object) null);
            } else {
                VariousImageViewLayout.setPAGView$default(imageView, fragment, "subg/s200b_reset.pag", (yf0.l) null, 4, (Object) null);
            }
        }
    }

    /* JADX INFO: compiled from: ButtonSetupResources.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"Lsx/a$b;", "Lsx/a;", "", "q", "", "p", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f89459a = new b();

        private b() {
        }

        @Override // sx.g
        public String p() {
            return "svg/devicedetail/ic_s200d_eu.svg";
        }

        @Override // sx.a, sx.g
        public int q() {
            return m.i() ? R.drawable.button_s200d_eu_animate_kasaui : R.drawable.button_s200d_eu_animate;
        }
    }

    /* JADX INFO: compiled from: ButtonSetupResources.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"Lsx/a$c;", "Lsx/a;", "", "q", "", "p", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f89460a = new c();

        private c() {
        }

        @Override // sx.g
        public String p() {
            return "svg/devicedetail/ic_s200d_us.svg";
        }

        @Override // sx.a, sx.g
        public int q() {
            return m.i() ? R.drawable.button_s200d_us_animate_kasaui : R.drawable.button_s200d_us_animate;
        }
    }

    @Override // sx.g
    public String a() {
        return w(R.string.subg_qs_remove_cover_the_lid, new Object[0]);
    }

    @Override // sx.g
    public String b() {
        return w(R.string.subg_qs_remove_cover_hint_s200b, new Object[0]);
    }

    @Override // sx.g
    public int c() {
        return R.drawable.power_up_s200b;
    }

    @Override // sx.g
    public int d() {
        return m.i() ? R.drawable.ic_remove_battery_insulation_tab_s200d_s200b_kasaui : R.drawable.ic_remove_battery_insulation_tab_s200d_s200b;
    }

    @Override // sx.g
    public int[] e() {
        return null;
    }

    @Override // sx.g
    public int f() {
        return m.i() ? R.drawable.complete_update_s200b_kasaui : R.drawable.complete_update_s200b;
    }

    @Override // sx.g
    public String g() {
        return w(R.string.smart_button, new Object[0]);
    }

    @Override // sx.g
    public EnumDeviceType getDeviceType() {
        return EnumDeviceType.TAPO_SENSOR;
    }

    @Override // sx.g
    public int h() {
        return R.drawable.reset_button_s200b_led;
    }

    @Override // sx.g
    public String i() {
        return w(R.string.subg_button_enable_pair_mode_hint_V2, new Object[0]);
    }

    @Override // sx.g
    public String j() {
        return w(R.string.subg_qs_power_up_device_hint_s200b, new Object[0]);
    }

    @Override // sx.g
    public int k() {
        if (m.i()) {
            return R.drawable.complete_update_fail_s200b_kasaui;
        }
        return 2131232665;
    }

    @Override // sx.g
    public String l() {
        return "svg/devicedetail/ic_s200b_s200d_connect_background.svg";
    }

    @Override // sx.g
    public int m() {
        return m.i() ? R.drawable.complete_update_transfer_fail_s200b_kasaui : R.drawable.complete_update_transfer_fail_s200b;
    }

    @Override // sx.g
    public String n() {
        return w(R.string.subg_button_no_found_reset_hint_V2, new Object[0]);
    }

    @Override // sx.g
    public int o() {
        return R.drawable.reset_button_s200b_led;
    }

    @Override // sx.g
    public int q() {
        return 2131232208;
    }

    @Override // sx.g
    public int r() {
        return R.drawable.remove_cover_s200b;
    }

    @Override // sx.g
    public int s() {
        return m.i() ? R.drawable.check_status_button_s200b_kasaui : R.drawable.check_status_button_s200b;
    }

    @Override // sx.g
    public List<String> t() {
        return EnumSubGCommonAvatarType.INSTANCE.b();
    }

    @Override // sx.g
    public int u() {
        return m.i() ? R.drawable.insert_battery_s200b_kasaui : R.drawable.insert_battery_s200b;
    }

    @Override // sx.g
    public int v() {
        return m.i() ? R.drawable.complete_s200b_kasaui : R.drawable.complete_s200b;
    }

    public String w(@StringRes int i11, Object... objArr) {
        return g.b.e(this, i11, objArr);
    }
}
