package com.tplink.hellotp.version;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplinkra.camera.impl.RetrieveActivityRequest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.Stack;

/* JADX INFO: loaded from: classes3.dex */
public class ComparableVersion implements Comparable<ComparableVersion> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f23022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ListItem f23023c;

    private static class ListItem extends ArrayList<c> implements c {
        private ListItem() {
        }

        @Override // com.tplink.hellotp.version.ComparableVersion.c
        public int compareTo(c cVar) {
            int iCompareTo;
            if (cVar == null) {
                if (size() == 0) {
                    return 0;
                }
                return get(0).compareTo(null);
            }
            int type = cVar.getType();
            if (type == 0) {
                return -1;
            }
            if (type == 1) {
                return 1;
            }
            if (type != 2) {
                throw new RuntimeException("invalid item: " + cVar.getClass());
            }
            Iterator<c> it = iterator();
            Iterator<c> it2 = ((ListItem) cVar).iterator();
            do {
                if (!it.hasNext() && !it2.hasNext()) {
                    return 0;
                }
                c next = it.hasNext() ? it.next() : null;
                c next2 = it2.hasNext() ? it2.next() : null;
                iCompareTo = next == null ? next2 == null ? 0 : next2.compareTo(next) * (-1) : next.compareTo(next2);
            } while (iCompareTo == 0);
            return iCompareTo;
        }

        @Override // com.tplink.hellotp.version.ComparableVersion.c
        public int getType() {
            return 2;
        }

        @Override // com.tplink.hellotp.version.ComparableVersion.c
        public boolean isNull() {
            return size() == 0;
        }

        void normalize() {
            for (int size = size() - 1; size >= 0; size--) {
                c cVar = get(size);
                if (cVar.isNull()) {
                    remove(size);
                } else if (!(cVar instanceof ListItem)) {
                    return;
                }
            }
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            for (c cVar : this) {
                if (sb2.length() > 0) {
                    sb2.append(cVar instanceof ListItem ? '-' : '.');
                }
                sb2.append(cVar);
            }
            return sb2.toString();
        }
    }

    private interface c {
        int compareTo(c cVar);

        int getType();

        boolean isNull();
    }

    private static class d implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f23027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final List<String> f23028c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Properties f23029d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f23030e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f23031a;

        static {
            String[] strArr = {AppEnvironment.ALPHA, AppEnvironment.BETA, "milestone", "rc", RetrieveActivityRequest.DATA_TYPE_SNAPSHOT, "", "sp"};
            f23027b = strArr;
            List<String> listAsList = Arrays.asList(strArr);
            f23028c = listAsList;
            Properties properties = new Properties();
            f23029d = properties;
            properties.put("ga", "");
            properties.put("final", "");
            properties.put("cr", "rc");
            f23030e = String.valueOf(listAsList.indexOf(""));
        }

        public d(String str, boolean z11) {
            if (z11 && str.length() == 1) {
                char cCharAt = str.charAt(0);
                if (cCharAt == 'a') {
                    str = AppEnvironment.ALPHA;
                } else if (cCharAt == 'b') {
                    str = AppEnvironment.BETA;
                } else if (cCharAt == 'm') {
                    str = "milestone";
                }
            }
            this.f23031a = f23029d.getProperty(str, str);
        }

        public static String a(String str) {
            List<String> list = f23028c;
            int iIndexOf = list.indexOf(str);
            if (iIndexOf != -1) {
                return String.valueOf(iIndexOf);
            }
            return list.size() + "-" + str;
        }

        @Override // com.tplink.hellotp.version.ComparableVersion.c
        public int compareTo(c cVar) {
            if (cVar == null) {
                return a(this.f23031a).compareTo(f23030e);
            }
            int type = cVar.getType();
            if (type == 0) {
                return -1;
            }
            if (type == 1) {
                return a(this.f23031a).compareTo(a(((d) cVar).f23031a));
            }
            if (type == 2) {
                return -1;
            }
            throw new RuntimeException("invalid item: " + cVar.getClass());
        }

        @Override // com.tplink.hellotp.version.ComparableVersion.c
        public int getType() {
            return 1;
        }

        @Override // com.tplink.hellotp.version.ComparableVersion.c
        public boolean isNull() {
            return a(this.f23031a).compareTo(f23030e) == 0;
        }

        public String toString() {
            return this.f23031a;
        }
    }

    public ComparableVersion(String str) {
        c(str);
    }

    private static c b(boolean z11, String str) {
        return z11 ? new b(str) : new d(str, false);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ComparableVersion comparableVersion) {
        return this.f23023c.compareTo(comparableVersion.f23023c);
    }

    public final void c(String str) {
        this.f23021a = str;
        this.f23023c = new ListItem();
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        ListItem listItem = this.f23023c;
        Stack stack = new Stack();
        stack.push(listItem);
        int i11 = 0;
        boolean z11 = false;
        for (int i12 = 0; i12 < lowerCase.length(); i12++) {
            char cCharAt = lowerCase.charAt(i12);
            if (cCharAt == '.') {
                if (i12 == i11) {
                    listItem.add(b.f23025c);
                } else {
                    listItem.add(b(z11, lowerCase.substring(i11, i12)));
                }
                i11 = i12 + 1;
            } else if (cCharAt == '-') {
                if (i12 == i11) {
                    listItem.add(b.f23025c);
                } else {
                    listItem.add(b(z11, lowerCase.substring(i11, i12)));
                }
                i11 = i12 + 1;
                ListItem listItem2 = new ListItem();
                listItem.add(listItem2);
                stack.push(listItem2);
                listItem = listItem2;
            } else if (Character.isDigit(cCharAt)) {
                if (!z11 && i12 > i11) {
                    listItem.add(new d(lowerCase.substring(i11, i12), true));
                    ListItem listItem3 = new ListItem();
                    listItem.add(listItem3);
                    stack.push(listItem3);
                    listItem = listItem3;
                    i11 = i12;
                }
                z11 = true;
            } else {
                if (z11 && i12 > i11) {
                    listItem.add(b(true, lowerCase.substring(i11, i12)));
                    ListItem listItem4 = new ListItem();
                    listItem.add(listItem4);
                    stack.push(listItem4);
                    listItem = listItem4;
                    i11 = i12;
                }
                z11 = false;
            }
        }
        if (lowerCase.length() > i11) {
            listItem.add(b(z11, lowerCase.substring(i11)));
        }
        while (!stack.isEmpty()) {
            ((ListItem) stack.pop()).normalize();
        }
        this.f23022b = this.f23023c.toString();
    }

    public boolean equals(Object obj) {
        return (obj instanceof ComparableVersion) && this.f23022b.equals(((ComparableVersion) obj).f23022b);
    }

    public int hashCode() {
        return this.f23022b.hashCode();
    }

    public String toString() {
        return this.f23021a;
    }

    private static class b implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final BigInteger f23024b = new BigInteger("0");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f23025c = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BigInteger f23026a;

        private b() {
            this.f23026a = f23024b;
        }

        @Override // com.tplink.hellotp.version.ComparableVersion.c
        public int compareTo(c cVar) {
            if (cVar == null) {
                return !f23024b.equals(this.f23026a) ? 1 : 0;
            }
            int type = cVar.getType();
            if (type == 0) {
                return this.f23026a.compareTo(((b) cVar).f23026a);
            }
            if (type == 1 || type == 2) {
                return 1;
            }
            throw new RuntimeException("invalid item: " + cVar.getClass());
        }

        @Override // com.tplink.hellotp.version.ComparableVersion.c
        public int getType() {
            return 0;
        }

        @Override // com.tplink.hellotp.version.ComparableVersion.c
        public boolean isNull() {
            return f23024b.equals(this.f23026a);
        }

        public String toString() {
            return this.f23026a.toString();
        }

        public b(String str) {
            this.f23026a = new BigInteger(str);
        }
    }
}
