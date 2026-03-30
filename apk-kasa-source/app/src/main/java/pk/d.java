package pk;

import android.text.TextUtils;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplinkra.iot.devices.DeviceContext;
import df0.g;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: RoomSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<c> implements pk.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FamilyManagerRepository f86667b;

    /* JADX INFO: compiled from: RoomSettingPresenter.java */
    class a implements g<Throwable> {
        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            if (d.this.B8() != null) {
                d.this.B8().O1();
            }
        }
    }

    /* JADX INFO: compiled from: RoomSettingPresenter.java */
    class b implements df0.a {
        b() {
        }

        @Override // df0.a
        public void run() throws Exception {
            if (d.this.B8() != null) {
                d.this.B8().p0();
            }
        }
    }

    public d(FamilyManagerRepository familyManagerRepository) {
        this.f86667b = familyManagerRepository;
    }

    @Override // pk.b
    public void N(String str, String str2, String str3) {
        String id2 = this.f86667b.d0() != null ? this.f86667b.d0().getId() : null;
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
        this.f86667b.o1(id2, str2, arrayList).u(bf0.a.a()).l(new b()).m(new a()).C();
    }
}
