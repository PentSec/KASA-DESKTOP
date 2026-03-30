package c6;

import com.mchange.v2.c3p0.AbstractComboPooledDataSource;
import com.mchange.v2.c3p0.f;
import com.mchange.v2.c3p0.h;
import i6.g;
import java.beans.Introspector;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import javax.management.DynamicMBean;
import javax.management.IntrospectionException;
import javax.management.MBeanAttributeInfo;
import javax.management.MBeanConstructorInfo;
import javax.management.MBeanInfo;
import javax.management.MBeanNotificationInfo;
import javax.management.MBeanOperationInfo;
import javax.management.MBeanParameterInfo;
import javax.management.MBeanServer;
import javax.management.ObjectName;
import javax.sql.ConnectionPoolDataSource;
import javax.sql.DataSource;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: DynamicPooledDataSourceManagerMBean.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements DynamicMBean {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final g f1686k = i6.d.e(c.class);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final Set f1687l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final Set f1688m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final Set f1689n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final Set f1690o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final MBeanOperationInfo[] f1691p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    MBeanInfo f1692a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    f f1693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f1694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    MBeanServer f1695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ConnectionPoolDataSource f1696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    DataSource f1697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Map f1698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Map f1699h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Map f1700i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    PropertyChangeListener f1701j;

    /* JADX INFO: compiled from: DynamicPooledDataSourceManagerMBean.java */
    class a implements PropertyChangeListener {
        a() {
        }

        @Override // java.beans.PropertyChangeListener
        public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
            String propertyName = propertyChangeEvent.getPropertyName();
            propertyChangeEvent.getNewValue();
            if ("nestedDataSource".equals(propertyName) || "connectionPoolDataSource".equals(propertyName) || "dataSourceName".equals(propertyName)) {
                c.this.e();
            }
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("connectionPoolDataSource");
        hashSet.add("nestedDataSource");
        hashSet.add(Name.REFER);
        hashSet.add("connection");
        hashSet.add("password");
        hashSet.add("pooledConnection");
        hashSet.add("properties");
        hashSet.add("logWriter");
        hashSet.add("lastAcquisitionFailureDefaultUser");
        hashSet.add("lastCheckoutFailureDefaultUser");
        hashSet.add("lastCheckinFailureDefaultUser");
        hashSet.add("lastIdleTestFailureDefaultUser");
        hashSet.add("lastConnectionTestFailureDefaultUser");
        f1687l = Collections.unmodifiableSet(hashSet);
        Class[] clsArr = {String.class, String.class};
        HashSet hashSet2 = new HashSet();
        try {
            hashSet2.add(f.class.getMethod("close", Boolean.TYPE));
            hashSet2.add(f.class.getMethod("getConnection", clsArr));
            hashSet2.add(f.class.getMethod("getLastAcquisitionFailure", clsArr));
            hashSet2.add(f.class.getMethod("getLastCheckinFailure", clsArr));
            hashSet2.add(f.class.getMethod("getLastCheckoutFailure", clsArr));
            hashSet2.add(f.class.getMethod("getLastIdleTestFailure", clsArr));
            hashSet2.add(f.class.getMethod("getLastConnectionTestFailure", clsArr));
        } catch (Exception e11) {
            f1686k.i(i6.c.f77867l, "Tried to hide an operation from being exposed by mbean, but failed to find the operation!", e11);
        }
        f1688m = Collections.unmodifiableSet(hashSet2);
        HashSet hashSet3 = new HashSet();
        hashSet3.add("identityToken");
        f1690o = Collections.unmodifiableSet(hashSet3);
        f1689n = Collections.unmodifiableSet(new HashSet());
        f1691p = c();
    }

    public c(f fVar, String str, MBeanServer mBeanServer) throws Exception {
        a aVar = new a();
        this.f1701j = aVar;
        this.f1693b = fVar;
        this.f1694c = str;
        this.f1695d = mBeanServer;
        if (fVar instanceof AbstractComboPooledDataSource) {
            ((AbstractComboPooledDataSource) fVar).addPropertyChangeListener(aVar);
        } else if (fVar instanceof com.mchange.v2.c3p0.impl.c) {
            ((com.mchange.v2.c3p0.impl.c) fVar).addPropertyChangeListener(aVar);
        } else {
            f1686k.a(this + "managing an unexpected PooledDataSource. Only top-level attributes will be available. PooledDataSource: " + fVar);
        }
        Exception excE = e();
        if (excE != null) {
            throw excE;
        }
    }

    private static Map b(Object obj) {
        if (obj == null) {
            return Collections.EMPTY_MAP;
        }
        try {
            HashMap map = new HashMap();
            for (PropertyDescriptor propertyDescriptor : Introspector.getBeanInfo(obj.getClass(), Object.class).getPropertyDescriptors()) {
                String name = propertyDescriptor.getName();
                if (!f1687l.contains(name)) {
                    String strD = d(name);
                    Method readMethod = propertyDescriptor.getReadMethod();
                    Method writeMethod = propertyDescriptor.getWriteMethod();
                    if (f1690o.contains(name)) {
                        writeMethod = null;
                    }
                    try {
                        map.put(name, new MBeanAttributeInfo(name, strD, readMethod, writeMethod));
                    } catch (IntrospectionException e11) {
                        g gVar = f1686k;
                        i6.c cVar = i6.c.f77867l;
                        if (gVar.f(cVar)) {
                            gVar.i(cVar, "IntrospectionException while setting up MBean attribute '" + name + "'", e11);
                        }
                    }
                }
            }
            return Collections.synchronizedMap(map);
        } catch (java.beans.IntrospectionException e12) {
            g gVar2 = f1686k;
            i6.c cVar2 = i6.c.f77867l;
            if (gVar2.f(cVar2)) {
                gVar2.i(cVar2, "IntrospectionException while setting up MBean attributes for " + obj, e12);
            }
            return Collections.EMPTY_MAP;
        }
    }

    private static MBeanOperationInfo[] c() {
        MBeanParameterInfo[] mBeanParameterInfoArr = {new MBeanParameterInfo("user", "java.lang.String", "The database username of a pool-owner."), new MBeanParameterInfo("password", "java.lang.String", "The database password of a pool-owner.")};
        MBeanParameterInfo[] mBeanParameterInfoArr2 = new MBeanParameterInfo[0];
        Method[] methods = f.class.getMethods();
        TreeSet treeSet = new TreeSet(k6.a.f80617b);
        for (Method method : methods) {
            if (!f1688m.contains(method)) {
                String name = method.getName();
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (f1689n.contains(name) || ((!name.startsWith("set") || parameterTypes.length != 1) && ((!name.startsWith("get") && !name.startsWith("is")) || parameterTypes.length != 0))) {
                    Class<?> returnType = method.getReturnType();
                    int i11 = returnType == Void.TYPE ? 1 : 0;
                    MBeanParameterInfo[] mBeanParameterInfoArr3 = (parameterTypes.length == 2 && parameterTypes[0] == String.class && parameterTypes[1] == String.class) ? mBeanParameterInfoArr : parameterTypes.length == 0 ? mBeanParameterInfoArr2 : null;
                    treeSet.add(mBeanParameterInfoArr3 != null ? new MBeanOperationInfo(name, (String) null, mBeanParameterInfoArr3, returnType.getName(), i11) : new MBeanOperationInfo(method.toString(), method));
                }
            }
        }
        return (MBeanOperationInfo[]) treeSet.toArray(new MBeanOperationInfo[treeSet.size()]);
    }

    private static String d(String str) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized Exception e() {
        try {
            f fVar = this.f1693b;
            if (!(fVar instanceof AbstractComboPooledDataSource) && (fVar instanceof com.mchange.v2.c3p0.impl.c)) {
                ConnectionPoolDataSource connectionPoolDataSource = this.f1696e;
                if (connectionPoolDataSource instanceof h) {
                    ((h) connectionPoolDataSource).removePropertyChangeListener(this.f1701j);
                }
                this.f1696e = null;
                this.f1697f = null;
                ConnectionPoolDataSource connectionPoolDataSource2 = ((com.mchange.v2.c3p0.impl.c) this.f1693b).getConnectionPoolDataSource();
                this.f1696e = connectionPoolDataSource2;
                if (connectionPoolDataSource2 instanceof h) {
                    this.f1697f = ((h) connectionPoolDataSource2).a();
                    ((h) this.f1696e).addPropertyChangeListener(this.f1701j);
                }
            }
            this.f1698g = b(this.f1693b);
            this.f1699h = b(this.f1696e);
            this.f1700i = b(this.f1697f);
            HashSet<String> hashSet = new HashSet();
            hashSet.addAll(this.f1698g.keySet());
            hashSet.addAll(this.f1699h.keySet());
            hashSet.addAll(this.f1700i.keySet());
            HashSet hashSet2 = new HashSet();
            for (String str : hashSet) {
                Object obj = this.f1698g.get(str);
                if (obj == null) {
                    obj = this.f1699h.get(str);
                }
                if (obj == null) {
                    obj = this.f1700i.get(str);
                }
                hashSet2.add(obj);
            }
            this.f1692a = new MBeanInfo(getClass().getName(), "An MBean to monitor and manage a PooledDataSource", (MBeanAttributeInfo[]) hashSet2.toArray(new MBeanAttributeInfo[hashSet2.size()]), new MBeanConstructorInfo[]{new MBeanConstructorInfo("Constructor from PooledDataSource", getClass().getConstructor(f.class, String.class, MBeanServer.class))}, f1691p, (MBeanNotificationInfo[]) null);
            try {
                ObjectName objectName = ObjectName.getInstance(this.f1694c);
                if (this.f1695d.isRegistered(objectName)) {
                    this.f1695d.unregisterMBean(objectName);
                    g gVar = f1686k;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        gVar.h(cVar, "MBean: " + objectName.toString() + " unregistered, in order to be reregistered after update.");
                    }
                }
                String strE = c6.a.e(this.f1693b);
                this.f1694c = strE;
                ObjectName objectName2 = ObjectName.getInstance(strE);
                this.f1695d.registerMBean(this, objectName2);
                g gVar2 = f1686k;
                i6.c cVar2 = i6.c.f77861f;
                if (gVar2.f(cVar2)) {
                    gVar2.h(cVar2, "MBean: " + objectName2.toString() + " registered.");
                }
            } catch (Exception e11) {
                g gVar3 = f1686k;
                i6.c cVar3 = i6.c.f77867l;
                if (gVar3.f(cVar3)) {
                    gVar3.i(cVar3, "An Exception occurred while registering/reregistering mbean " + this.f1694c + ". MBean may not be registered, or may not work properly.", e11);
                }
                return e11;
            }
        } catch (NoSuchMethodException e12) {
            g gVar4 = f1686k;
            i6.c cVar4 = i6.c.f77866k;
            if (gVar4.f(cVar4)) {
                gVar4.i(cVar4, "Huh? We can't find our own constructor?? The one we're in?", e12);
            }
            return e12;
        }
        return null;
    }
}
