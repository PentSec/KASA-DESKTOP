package k6;

import java.util.Comparator;
import javax.management.MBeanOperationInfo;
import javax.management.MBeanParameterInfo;

/* JADX INFO: compiled from: ManagementUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator f80616a = new C0577a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator f80617b = new b();

    /* JADX INFO: renamed from: k6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ManagementUtils.java */
    static class C0577a implements Comparator {
        C0577a() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            MBeanParameterInfo mBeanParameterInfo = (MBeanParameterInfo) obj;
            MBeanParameterInfo mBeanParameterInfo2 = (MBeanParameterInfo) obj2;
            int iCompareTo = mBeanParameterInfo.getType().compareTo(mBeanParameterInfo2.getType());
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = mBeanParameterInfo.getName().compareTo(mBeanParameterInfo2.getName());
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
            String description = mBeanParameterInfo.getDescription();
            String description2 = mBeanParameterInfo2.getDescription();
            if (description == null && description2 == null) {
                return 0;
            }
            if (description == null) {
                return -1;
            }
            if (description2 == null) {
                return 1;
            }
            return description.compareTo(description2);
        }
    }

    /* JADX INFO: compiled from: ManagementUtils.java */
    static class b implements Comparator {
        b() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            int i11;
            MBeanOperationInfo mBeanOperationInfo = (MBeanOperationInfo) obj;
            MBeanOperationInfo mBeanOperationInfo2 = (MBeanOperationInfo) obj2;
            String name = mBeanOperationInfo.getName();
            String name2 = mBeanOperationInfo2.getName();
            int iCompare = String.CASE_INSENSITIVE_ORDER.compare(name, name2);
            if (iCompare != 0) {
                return iCompare;
            }
            if (!name.equals(name2)) {
                return name.compareTo(name2);
            }
            MBeanParameterInfo[] signature = mBeanOperationInfo.getSignature();
            MBeanParameterInfo[] signature2 = mBeanOperationInfo2.getSignature();
            if (signature.length < signature2.length) {
                i11 = -1;
            } else {
                if (signature.length <= signature2.length) {
                    int length = signature.length;
                    for (int i12 = 0; i12 < length; i12++) {
                        iCompare = a.f80616a.compare(signature[i12], signature2[i12]);
                        if (iCompare != 0) {
                            return iCompare;
                        }
                    }
                    return iCompare;
                }
                i11 = 1;
            }
            return i11;
        }
    }
}
