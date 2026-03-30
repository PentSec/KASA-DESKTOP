package sx;

import androidx.annotation.StringRes;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.enumerate.EnumKasaTRVAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumSubGCommonAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.List;
import kotlin.Metadata;
import sx.g;

/* JADX INFO: compiled from: TRVSetupResources.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\bB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0002H\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016¨\u0006\u001c"}, d2 = {"Lsx/j;", "Lsx/g;", "", "a", "b", "", "r", "j", "c", "i", "h", "s", "o", "n", "q", "", "e", "v", "f", "k", "m", "g", "", "t", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "getDeviceType", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class j implements g {

    /* JADX INFO: compiled from: TRVSetupResources.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lsx/j$a;", "Lsx/j;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f89476a = new a();

        private a() {
        }
    }

    /* JADX INFO: compiled from: TRVSetupResources.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\u000e"}, d2 = {"Lsx/j$b;", "Lsx/j;", "", "q", "", "", "t", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "getDeviceType", "n", "p", "l", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f89477a = new b();

        private b() {
        }

        @Override // sx.j, sx.g
        public EnumDeviceType getDeviceType() {
            return EnumDeviceType.TAPO_REMODEL_KASA_ENERGY;
        }

        @Override // sx.j, sx.g
        public String l() {
            return "svg/onboarding/background/kc_background_artwork.svg";
        }

        @Override // sx.j, sx.g
        public String n() {
            return w(R.string.trv_onboarding_pair_failed_reset_hint, new Object[0]);
        }

        @Override // sx.j, sx.g
        public String p() {
            return "svg/onboarding/devicegraphics/ke100_device_artwork.svg";
        }

        @Override // sx.j, sx.g
        public int q() {
            return R.drawable.ic_kasa_ke100;
        }

        @Override // sx.j, sx.g
        public List<String> t() {
            return EnumKasaTRVAvatarType.INSTANCE.c();
        }
    }

    /* JADX INFO: compiled from: TRVSetupResources.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016¨\u0006\u0011"}, d2 = {"Lsx/j$c;", "Lsx/j;", "", "h", "", "n", "o", "p", "l", "q", "", "t", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "getDeviceType", "g", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f89478a = new c();

        private c() {
        }

        @Override // sx.j, sx.g
        public String g() {
            return w(R.string.smart_room_thermostat, new Object[0]);
        }

        @Override // sx.j, sx.g
        public EnumDeviceType getDeviceType() {
            return EnumDeviceType.TAPO_REMODEL_KASA_ENERGY;
        }

        @Override // sx.j, sx.g
        public int h() {
            return R.drawable.kasa_enable_pairing_mode_ke110_connection;
        }

        @Override // sx.j, sx.g
        public String l() {
            return "svg/onboarding/background/kc_background_artwork.svg";
        }

        @Override // sx.j, sx.g
        public String n() {
            return w(R.string.t315_reset, 5);
        }

        @Override // sx.j, sx.g
        public int o() {
            return R.drawable.ic_kasa_ke110_reset;
        }

        @Override // sx.j, sx.g
        public String p() {
            return "svg/onboarding/devicegraphics/ke110_device_artwork.svg";
        }

        @Override // sx.j, sx.g
        public int q() {
            return R.drawable.ic_kasa_ke110;
        }

        @Override // sx.j, sx.g
        public List<String> t() {
            return EnumKasaTRVAvatarType.INSTANCE.c();
        }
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
        return R.drawable.check_status_trv_e100;
    }

    @Override // sx.g
    public int d() {
        return g.b.c(this);
    }

    @Override // sx.g
    public int[] e() {
        return null;
    }

    @Override // sx.g
    public int f() {
        return R.drawable.complete_update_e100;
    }

    @Override // sx.g
    public String g() {
        return w(R.string.smart_thermostat, new Object[0]);
    }

    @Override // sx.g
    public EnumDeviceType getDeviceType() {
        return EnumDeviceType.TAPO_ENERGY;
    }

    @Override // sx.g
    public int h() {
        return R.drawable.check_status_trv_e100;
    }

    @Override // sx.g
    public String i() {
        return w(R.string.subg_qs_check_status_led, new Object[0]);
    }

    @Override // sx.g
    public String j() {
        return w(R.string.subg_qs_power_up_device_hint_switch, new Object[0]);
    }

    @Override // sx.g
    public int k() {
        return 2131232664;
    }

    @Override // sx.g
    public String l() {
        return g.b.a(this);
    }

    @Override // sx.g
    public int m() {
        return 2131232664;
    }

    @Override // sx.g
    public String n() {
        return w(R.string.subg_qs_press_reset_button_hint, 5);
    }

    @Override // sx.g
    public int o() {
        return R.drawable.check_status_trv_e100;
    }

    @Override // sx.g
    public String p() {
        return g.b.b(this);
    }

    @Override // sx.g
    public int q() {
        return R.drawable.trv_e100_animate;
    }

    @Override // sx.g
    public int r() {
        return 0;
    }

    @Override // sx.g
    public int s() {
        return R.drawable.check_status_trv_e100;
    }

    @Override // sx.g
    public List<String> t() {
        return EnumSubGCommonAvatarType.INSTANCE.f();
    }

    @Override // sx.g
    public int u() {
        return g.b.d(this);
    }

    @Override // sx.g
    public int v() {
        return R.drawable.complete_e100;
    }

    public String w(@StringRes int i11, Object... objArr) {
        return g.b.e(this, i11, objArr);
    }
}
