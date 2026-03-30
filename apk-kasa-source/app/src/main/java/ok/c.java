package ok;

import android.text.TextUtils;
import com.tplink.iot.cloud.exception.IoTCloudException;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplinkra.iot.devices.DeviceContext;
import df0.g;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: CustomLocationPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<ok.b> implements ok.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FamilyManagerRepository f84202b;

    /* JADX INFO: compiled from: CustomLocationPresenter.java */
    class a implements g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if ((th2 instanceof IoTCloudException) && ((IoTCloudException) th2).getCode() == 15009) {
                if (c.this.B8() != null) {
                    c.this.B8().ua(15009, null);
                }
            } else if (c.this.B8() != null) {
                c.this.B8().ua(1, null);
            }
        }
    }

    /* JADX INFO: compiled from: CustomLocationPresenter.java */
    class b implements g<RoomBean> {
        b() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(RoomBean roomBean) throws Exception {
            if (c.this.B8() != null) {
                c.this.B8().ua(0, roomBean);
            }
        }
    }

    /* JADX INFO: renamed from: ok.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CustomLocationPresenter.java */
    class C0640c implements g<Throwable> {
        C0640c() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (c.this.B8() != null) {
                c.this.B8().O1();
            }
        }
    }

    /* JADX INFO: compiled from: CustomLocationPresenter.java */
    class d implements df0.a {
        d() {
        }

        @Override // df0.a
        public void run() throws Exception {
            if (c.this.B8() != null) {
                c.this.B8().p0();
            }
        }
    }

    public c(FamilyManagerRepository familyManagerRepository) {
        this.f84202b = familyManagerRepository;
    }

    @Override // ok.a
    public void N(String str, String str2, String str3) {
        String id2 = this.f84202b.d0() != null ? this.f84202b.d0().getId() : null;
        if (TextUtils.isEmpty(id2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str)) {
            if (B8() != null) {
                B8().O1();
                return;
            }
            return;
        }
        DeviceContext deviceContextD = t7.a.d(str);
        ArrayList arrayList = new ArrayList();
        if (td0.b.y(deviceContextD)) {
            Iterator<DeviceContext> it = t7.a.c(deviceContextD).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getDeviceId());
            }
        } else {
            arrayList.add(str);
        }
        this.f84202b.o1(id2, str2, arrayList).u(bf0.a.a()).l(new d()).m(new C0640c()).C();
    }

    @Override // ok.a
    public void k7(String str) {
        String id2 = this.f84202b.d0() != null ? this.f84202b.d0().getId() : null;
        if ((TextUtils.isEmpty(id2) || TextUtils.isEmpty(str)) && B8() != null) {
            B8().ua(1, null);
        }
        this.f84202b.z1(id2, null, str, true).G(new b()).E(new a()).L0();
    }
}
