package m8;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.tplinkra.android.db.AndroidDatabaseManager;
import com.tplinkra.db.android.DBUtils;
import com.tplinkra.db.android.dao.DeviceDAO;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Iterator;
import java.util.List;
import x7.i;

/* JADX INFO: compiled from: DeviceDAOAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f82560c = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceDAO f82561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AndroidDatabaseManager f82562b;

    public c(i iVar, AndroidDatabaseManager androidDatabaseManager) {
        this.f82562b = androidDatabaseManager;
        this.f82561a = androidDatabaseManager.getDeviceDAO();
    }

    private DeviceDAO b() {
        if (this.f82561a == null) {
            this.f82561a = this.f82562b.getDeviceDAO();
        }
        return this.f82561a;
    }

    public Device a(String str) {
        return b().getDeviceByDeviceId(str);
    }

    public List<Device> c() {
        return b().getAllDevices();
    }

    public void d(Device device) {
        b().remove(device);
    }

    @Nullable
    public Device e(DeviceContext deviceContext) {
        if (deviceContext == null || TextUtils.isEmpty(deviceContext.getDeviceId())) {
            return null;
        }
        return DBUtils.resolve(this.f82562b, deviceContext);
    }

    @Nullable
    public DeviceContext f(Device device) {
        if (device == null) {
            return null;
        }
        return DBUtils.resolve(this.f82562b, device);
    }

    @Nullable
    public DeviceContext g(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        return DBUtils.resolveExistingEndpoint(this.f82562b, deviceContext);
    }

    void h(List<DeviceContext> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Log.i(f82560c, "discovered device count " + list.size());
        Iterator<DeviceContext> it = list.iterator();
        while (it.hasNext()) {
            Device deviceE = e(it.next());
            if (deviceE != null) {
                b().create(deviceE);
            }
        }
    }
}
