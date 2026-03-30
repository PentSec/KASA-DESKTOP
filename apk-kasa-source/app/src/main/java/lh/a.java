package lh;

import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.LocalDBGroup;
import com.tplinkra.devicegroups.model.DeviceGroup;
import com.tplinkra.devicegroups.model.GroupItem;
import com.tplinkra.devicegroups.model.GroupItemType;
import com.tplinkra.devicegroups.model.GroupType;
import com.tplinkra.factory.device.UnknownDeviceException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: GroupDBHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SDKLogger f81855a = SDKLogger.v(a.class);

    public static DeviceGroup a(LocalDBGroup localDBGroup) {
        DeviceGroup deviceGroup = new DeviceGroup();
        deviceGroup.setId(localDBGroup.getId());
        deviceGroup.setAccountId(localDBGroup.getAccountId());
        deviceGroup.setAlias(localDBGroup.getAlias());
        if (!Utils.h0(localDBGroup.getType())) {
            deviceGroup.setType(GroupType.valueOf(localDBGroup.getType()));
        }
        if (!Utils.h0(localDBGroup.getItems())) {
            deviceGroup.setItems(d(localDBGroup.getItems()));
        }
        deviceGroup.setCreatedOn(localDBGroup.getCreatedOn());
        deviceGroup.setUpdatedOn(localDBGroup.getUpdatedOn());
        return deviceGroup;
    }

    public static GroupItem b(j jVar) {
        try {
            j jVarF = jVar.f();
            GroupItem groupItem = new GroupItem();
            groupItem.setId(Utils.W(jVarF, "id"));
            String strW = Utils.W(jVarF, "type");
            if (!Utils.h0(strW)) {
                groupItem.setType(GroupItemType.valueOf(strW));
            }
            return groupItem;
        } catch (Exception e11) {
            f81855a.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static List<GroupItem> c(com.google.gson.e eVar) throws UnknownDeviceException {
        ArrayList arrayList = new ArrayList();
        if (eVar == null) {
            return arrayList;
        }
        Iterator<h> it = eVar.iterator();
        while (it.hasNext()) {
            GroupItem groupItemB = b(it.next().f());
            if (groupItemB != null) {
                arrayList.add(groupItemB);
            }
        }
        return arrayList;
    }

    public static List<GroupItem> d(String str) throws UnknownDeviceException {
        return Utils.h0(str) ? new ArrayList() : c(Utils.r0(str));
    }
}
