package lh;

import androidx.annotation.Nullable;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.db.android.DatabaseManager;
import com.tplinkra.db.android.dao.LocalDBGroupDAO;
import com.tplinkra.db.android.model.LocalDBGroup;
import com.tplinkra.devicegroups.DeviceGroups;
import com.tplinkra.devicegroups.impl.DeleteDeviceFromDeviceGroupsRequest;
import com.tplinkra.devicegroups.model.DeviceGroup;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: GroupRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f81856f = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f81857a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f81858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f81859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LocalDBGroupDAO f81860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AppManager f81861e;

    /* JADX INFO: compiled from: GroupRepository.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f81862d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, String str) {
            super(bVar);
            this.f81862d = str;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            try {
                d.this.f81860d.deviceRemoved(d.this.f().get(0).getAccountId(), this.f81862d);
            } catch (Exception e11) {
                r.c(d.f81856f, e11.getMessage(), e11);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(d.f81856f, "deviceRemoved failed");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
        }
    }

    public d(DatabaseManager databaseManager, zd0.a aVar, DeviceGroups deviceGroups, AppManager appManager) {
        this.f81858b = aVar;
        this.f81859c = (g) deviceGroups;
        this.f81860d = databaseManager.getLocalDBGroupDAO();
        this.f81861e = appManager;
    }

    public void c(String str) {
        DeleteDeviceFromDeviceGroupsRequest deleteDeviceFromDeviceGroupsRequest = new DeleteDeviceFromDeviceGroupsRequest();
        deleteDeviceFromDeviceGroupsRequest.setDeviceId(str);
        this.f81859c.invoke(IOTRequest.builder().withUserContext(td0.c.o(this.f81858b)).withRequest(deleteDeviceFromDeviceGroupsRequest).build(), new a(new b.C0358b().j(td0.c.o(this.f81858b)).i(Boolean.FALSE).f(), str));
    }

    public List<DeviceContext> d(String str) {
        DeviceGroup deviceGroupE = e(str);
        return deviceGroupE == null ? new ArrayList() : b.c(this.f81861e.getSavedDevices(), deviceGroupE.getItems());
    }

    @Nullable
    public DeviceGroup e(String str) {
        LocalDBGroup group = this.f81860d.getGroup(str);
        if (group == null) {
            return null;
        }
        return lh.a.a(group);
    }

    public List<DeviceGroup> f() {
        List<LocalDBGroup> list = this.f81860d.list();
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            Iterator<LocalDBGroup> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(lh.a.a(it.next()));
            }
        }
        return arrayList;
    }

    public void g() {
        this.f81860d.removeAll();
    }
}
