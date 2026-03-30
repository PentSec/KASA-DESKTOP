package lh;

import com.tplinkra.devicegroups.model.DeviceGroup;
import java.util.Comparator;

/* JADX INFO: compiled from: GroupListComparator.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements Comparator<DeviceGroup> {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(DeviceGroup deviceGroup, DeviceGroup deviceGroup2) {
        return org.apache.commons.lang.e.b(deviceGroup.getAlias(), "").compareToIgnoreCase(org.apache.commons.lang.e.b(deviceGroup2.getAlias(), ""));
    }
}
