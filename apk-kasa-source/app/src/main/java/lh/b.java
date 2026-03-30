package lh;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.devicecapability.Constants;
import com.tplinkra.devicegroups.model.DeviceFilter;
import com.tplinkra.devicegroups.model.GroupItem;
import com.tplinkra.devicegroups.model.GroupItemType;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: GroupDeviceFilter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static List<DeviceContextImpl> a(List<DeviceContext> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceContext> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((DeviceContextImpl) it.next());
        }
        return arrayList;
    }

    public static List<DeviceContext> b(List<DeviceContextImpl> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceContextImpl> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static List<DeviceContext> c(List<DeviceContext> list, List<GroupItem> list2) {
        DeviceFilter deviceFilter;
        ArrayList arrayList = null;
        if (list != null && list.size() != 0 && list2 != null && list2.size() != 0) {
            arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            for (GroupItem groupItem : list2) {
                GroupItemType type = groupItem.getType();
                if (type.equals(GroupItemType.device)) {
                    DeviceContext deviceContextD = d(list, groupItem.getId());
                    if (deviceContextD != null) {
                        hashSet.add(deviceContextD);
                    }
                } else if (!type.equals(GroupItemType.group) && type.equals(GroupItemType.logical) && (deviceFilter = groupItem.getDeviceFilter()) != null) {
                    if (!Utils.i0(deviceFilter.getDeviceTypes())) {
                        hashSet.addAll(e(list, "deviceType", deviceFilter.getDeviceTypes()));
                    }
                    if (!Utils.i0(deviceFilter.getDeviceCategories())) {
                        hashSet.addAll(e(list, "deviceCategory", deviceFilter.getDeviceCategories()));
                    }
                    if (!Utils.i0(deviceFilter.getDeviceModels())) {
                        hashSet.addAll(e(list, Device.DEVICE_MODEL, deviceFilter.getDeviceModels()));
                    }
                    if (!Utils.i0(deviceFilter.getDeviceTraits())) {
                        hashSet.addAll(e(list, "deviceTrait", deviceFilter.getDeviceTraits()));
                    }
                }
            }
            arrayList.addAll(hashSet);
        }
        return arrayList;
    }

    public static DeviceContext d(List<DeviceContext> list, String str) {
        if (list == null || list.size() == 0 || Utils.h0(str)) {
            return null;
        }
        for (DeviceContext deviceContext : list) {
            if (deviceContext.getDeviceId().equals(str)) {
                return deviceContext;
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x008c A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<com.tplinkra.iot.devices.DeviceContext> e(java.util.List<com.tplinkra.iot.devices.DeviceContext> r6, java.lang.String r7, java.util.List<java.lang.String> r8) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lh.b.e(java.util.List, java.lang.String, java.util.List):java.util.List");
    }

    public static Set<DeviceContext> f(String str, List<DeviceContext> list) {
        String str2 = Constants.f72552a.get(str);
        if (!Utils.h0(str2)) {
            return g(str2, list);
        }
        throw new InvalidRequestException("Invalid action / Action " + str + " is not mapped to any trait.");
    }

    public static Set<DeviceContext> g(String str, List<DeviceContext> list) {
        List<DeviceContext> listB = b(lb.a.INSTANCE.c(a(list), str));
        HashSet hashSet = new HashSet();
        if (listB != null) {
            hashSet.addAll(listB);
        }
        return hashSet;
    }
}
