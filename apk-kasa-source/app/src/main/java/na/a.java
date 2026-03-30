package na;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import com.kennyc.bottomsheet.a;
import com.tplink.hellotp.features.clientlist.smartrouter.itemview.SRClientItemViewModel;
import u7.i;
import u7.k;
import u7.p;
import u7.q;

/* JADX INFO: compiled from: SRClientActionMenu.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements h5.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f83258d = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.kennyc.bottomsheet.a f83259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SRClientItemViewModel f83260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0617a f83261c;

    /* JADX INFO: renamed from: na.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SRClientActionMenu.java */
    public interface InterfaceC0617a {
        void H2(SRClientItemViewModel sRClientItemViewModel);

        void j2(SRClientItemViewModel sRClientItemViewModel);

        void l9(SRClientItemViewModel sRClientItemViewModel, int i11);
    }

    public a(Context context, SRClientItemViewModel sRClientItemViewModel, InterfaceC0617a interfaceC0617a) {
        this.f83260b = sRClientItemViewModel;
        this.f83259a = f(context);
        this.f83261c = interfaceC0617a;
    }

    private com.kennyc.bottomsheet.a d(Context context) {
        return new a.e(context, q.AppBottomSheet).e(k.menu_sr_active_client_list).f(p.smart_router_pause_internet_title).b(this).a();
    }

    private com.kennyc.bottomsheet.a e(Context context) {
        return new a.e(context, q.AppBottomSheet).e(k.menu_sr_paused_client_list).b(this).a();
    }

    private com.kennyc.bottomsheet.a f(Context context) {
        if (this.f83260b.h() > 0) {
            this.f83259a = e(context);
        } else {
            this.f83259a = d(context);
        }
        return this.f83259a;
    }

    private void g(int i11) {
        if (i11 == i.pause_30_mins) {
            this.f83261c.l9(this.f83260b, 30);
            return;
        }
        if (i11 == i.pause_1_hour) {
            this.f83261c.l9(this.f83260b, 60);
            return;
        }
        if (i11 == i.pause_3_hours) {
            this.f83261c.l9(this.f83260b, 180);
            return;
        }
        if (i11 == i.pause_8_hours) {
            this.f83261c.l9(this.f83260b, 480);
        } else if (i11 == i.block_forever) {
            this.f83261c.j2(this.f83260b);
        } else if (i11 == i.resume) {
            this.f83261c.H2(this.f83260b);
        }
    }

    @Override // h5.a
    public void a(@NonNull com.kennyc.bottomsheet.a aVar, MenuItem menuItem) {
        g(menuItem.getItemId());
    }

    public void h() {
        try {
            this.f83259a.show();
        } catch (Exception unused) {
            Log.d(f83258d, "Show SRClientActionMenu failed" + this.f83259a);
        }
    }

    @Override // h5.a
    public void b(@NonNull com.kennyc.bottomsheet.a aVar) {
    }

    @Override // h5.a
    public void c(@NonNull com.kennyc.bottomsheet.a aVar, int i11) {
    }
}
