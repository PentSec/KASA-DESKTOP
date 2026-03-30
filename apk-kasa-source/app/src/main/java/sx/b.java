package sx;

import androidx.annotation.StringRes;
import com.tplink.iot.view.ipcamera.setting.i3;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import sx.g;

/* JADX INFO: compiled from: CameraSetupResources.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\bB\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0002H\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016¨\u0006\u001c"}, d2 = {"Lsx/b;", "Lsx/g;", "", "a", "b", "", "r", "j", "c", "i", "h", "s", "o", "n", "q", "", "e", "v", "f", "k", "m", "g", "", "t", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "getDeviceType", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class b implements g {

    /* JADX INFO: compiled from: CameraSetupResources.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\u0002H\u0016¨\u0006\u000e"}, d2 = {"Lsx/b$a;", "Lsx/b;", "", "c", "h", "s", "o", "q", "v", "f", "k", "m", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f89461a = new a();

        private a() {
        }

        @Override // sx.b, sx.g
        public int c() {
            return R.drawable.camera_c400_animate;
        }

        @Override // sx.b, sx.g
        public int f() {
            return R.drawable.complete_update_c400;
        }

        @Override // sx.b, sx.g
        public int h() {
            return R.drawable.camera_c400_animate;
        }

        @Override // sx.b, sx.g
        public int k() {
            return R.drawable.complete_update_fail_c400;
        }

        @Override // sx.b, sx.g
        public int m() {
            return R.drawable.complete_update_transfer_fail_c400;
        }

        @Override // sx.b, sx.g
        public int o() {
            return R.drawable.reset_camera_c400;
        }

        @Override // sx.b, sx.g
        public int q() {
            return R.drawable.camera_c400_animate;
        }

        @Override // sx.b, sx.g
        public int s() {
            return R.drawable.check_status_camera_c400;
        }

        @Override // sx.b, sx.g
        public int v() {
            return R.drawable.complete_c400;
        }
    }

    /* JADX INFO: renamed from: sx.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraSetupResources.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lsx/b$b;", "Lsx/b;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0732b extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0732b f89462a = new C0732b();

        private C0732b() {
        }
    }

    /* JADX INFO: compiled from: CameraSetupResources.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\b\u0010\u000b\u001a\u00020\u0002H\u0016J\b\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016¨\u0006\u0013"}, d2 = {"Lsx/b$c;", "Lsx/b;", "", "c", "h", "s", "o", "", "n", "q", "v", "f", "k", "m", "g", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "getDeviceType", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f89463a = new c();

        private c() {
        }

        @Override // sx.b, sx.g
        public int c() {
            return R.drawable.camera_d230_animate;
        }

        @Override // sx.b, sx.g
        public int f() {
            return R.drawable.complete_update_d230;
        }

        @Override // sx.b, sx.g
        public String g() {
            return w(R.string.smart_doorbell, new Object[0]);
        }

        @Override // sx.b, sx.g
        public EnumDeviceType getDeviceType() {
            return EnumDeviceType.TAPO_DOORBELL;
        }

        @Override // sx.b, sx.g
        public int h() {
            return R.drawable.camera_d230_animate;
        }

        @Override // sx.b, sx.g
        public int k() {
            return R.drawable.complete_update_fail_d230;
        }

        @Override // sx.b, sx.g
        public int m() {
            return R.drawable.complete_update_transfer_fail_d230;
        }

        @Override // sx.b, sx.g
        public String n() {
            return w(R.string.onboarding_sub_camera_doorbell_reset_hint, new Object[0]);
        }

        @Override // sx.b, sx.g
        public int o() {
            return R.drawable.reset_camera_d230;
        }

        @Override // sx.b, sx.g
        public int q() {
            return R.drawable.camera_d230_animate;
        }

        @Override // sx.b, sx.g
        public int s() {
            return R.drawable.check_status_camera_d230;
        }

        @Override // sx.b, sx.g
        public int v() {
            return R.drawable.complete_d230;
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
        return R.drawable.camera_c420_animate;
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
        return R.drawable.complete_update_c420;
    }

    @Override // sx.g
    public String g() {
        return w(R.string.smart_camera, new Object[0]);
    }

    @Override // sx.g
    public EnumDeviceType getDeviceType() {
        return EnumDeviceType.TAPO_CAMERA;
    }

    @Override // sx.g
    public int h() {
        return R.drawable.camera_c420_animate;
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
        return R.drawable.complete_update_fail_c420;
    }

    @Override // sx.g
    public String l() {
        return g.b.a(this);
    }

    @Override // sx.g
    public int m() {
        return R.drawable.complete_update_transfer_fail_c420;
    }

    @Override // sx.g
    public String n() {
        return w(R.string.onboarding_sub_camera_reset_hint, new Object[0]);
    }

    @Override // sx.g
    public int o() {
        return R.drawable.reset_camera_c420;
    }

    @Override // sx.g
    public String p() {
        return g.b.b(this);
    }

    @Override // sx.g
    public int q() {
        return R.drawable.camera_c420_animate;
    }

    @Override // sx.g
    public int r() {
        return R.drawable.power_up_c420_step_1;
    }

    @Override // sx.g
    public int s() {
        return R.drawable.check_status_camera_c420;
    }

    @Override // sx.g
    public List<String> t() {
        int[] mLocationName = i3.f54413a;
        kotlin.jvm.internal.j.g(mLocationName, "mLocationName");
        ArrayList arrayList = new ArrayList(mLocationName.length);
        int length = mLocationName.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = mLocationName[i11];
            arrayList.add(i3.b(AppContext.f64084c, i12));
            i11++;
            i12++;
        }
        return arrayList;
    }

    @Override // sx.g
    public int u() {
        return g.b.d(this);
    }

    @Override // sx.g
    public int v() {
        return R.drawable.complete_c420;
    }

    public String w(@StringRes int i11, Object... objArr) {
        return g.b.e(this, i11, objArr);
    }
}
