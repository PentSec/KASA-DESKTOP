package c6;

import com.mchange.v2.c3p0.f;
import i6.g;
import java.lang.management.ManagementFactory;
import javax.management.MBeanServer;
import javax.management.ObjectName;

/* JADX INFO: compiled from: ActiveManagementCoordinator.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final g f1681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final boolean f1682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f1683e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final MBeanServer f1684a = ManagementFactory.getPlatformMBeanServer();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f1685b = f();

    static {
        g gVarE = i6.d.e(a.class);
        f1681c = gVarE;
        String strE = b6.a.m().e("com.mchange.v2.c3p0.management.ExcludeIdentityToken");
        if (strE == null) {
            f1682d = false;
        } else {
            f1682d = Boolean.parseBoolean(strE.trim().toLowerCase());
        }
        if (f1682d) {
            gVarE.info("com.mchange.v2.c3p0.management.ExcludeIdentityToken set to true; please ensure unique dataSourceName values are set for all PooledDataSources.");
        }
    }

    static String e(f fVar) {
        String dataSourceName = fVar.getDataSourceName();
        if (dataSourceName == null && f1682d) {
            dataSourceName = fVar.getIdentityToken();
        }
        StringBuilder sb2 = new StringBuilder(256);
        sb2.append("com.mchange.v2.c3p0:type=PooledDataSource");
        if (!f1682d) {
            sb2.append(",identityToken=");
            sb2.append(fVar.getIdentityToken());
        }
        if (dataSourceName != null) {
            sb2.append(",name=");
            sb2.append(dataSourceName);
        }
        return sb2.toString();
    }

    private static String f() {
        String strE = b6.a.m().e("com.mchange.v2.c3p0.management.RegistryName");
        if (strE == null) {
            return "com.mchange.v2.c3p0:type=C3P0Registry";
        }
        return "com.mchange.v2.c3p0:type=C3P0Registry,name=" + strE;
    }

    @Override // c6.d
    public void a(f fVar) {
        String string;
        try {
            string = e(fVar);
            try {
                ObjectName objectName = new ObjectName(string);
                if (this.f1684a.isRegistered(objectName)) {
                    this.f1684a.unregisterMBean(objectName);
                    g gVar = f1681c;
                    i6.c cVar = i6.c.f77861f;
                    if (gVar.f(cVar)) {
                        gVar.h(cVar, "MBean: " + string + " unregistered.");
                    }
                } else {
                    g gVar2 = f1681c;
                    if (gVar2.f(i6.c.f77861f)) {
                        gVar2.e("The mbean " + string + " was not found in the registry, so could not be unregistered.");
                    }
                }
            } catch (Exception e11) {
                e = e11;
                g gVar3 = f1681c;
                i6.c cVar2 = i6.c.f77867l;
                if (gVar3.f(cVar2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("An Exception occurred while unregistering mBean. [");
                    if (string == null) {
                        string = fVar.toString();
                    }
                    sb2.append(string);
                    sb2.append("] ");
                    gVar3.i(cVar2, sb2.toString(), e);
                }
            }
        } catch (Exception e12) {
            e = e12;
            string = null;
        }
    }

    @Override // c6.d
    public void b(f fVar) {
        String string;
        try {
            string = e(fVar);
            try {
                if (this.f1684a.isRegistered(new ObjectName(string))) {
                    g gVar = f1681c;
                    if (gVar.f(i6.c.f77867l)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("You are attempting to register an mbean '");
                        sb2.append(string);
                        sb2.append("', but an mbean by that name is already registered. The new mbean will replace the old one in the MBean server. ");
                        sb2.append(f1682d ? "Since you have excluded the guaranteed-unique identity token, you must take care to give each PooledDataSource a unique dataSourceName." : "This should not happen unless you have (pathologically) modified the DataSource's guaranteed-unique identityToken.");
                        gVar.a(sb2.toString());
                    }
                }
                new c(fVar, string, this.f1684a);
            } catch (Exception e11) {
                e = e11;
                g gVar2 = f1681c;
                i6.c cVar = i6.c.f77867l;
                if (gVar2.f(cVar)) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Failed to set up a PooledDataSourceManager mBean. [ ");
                    if (string == null) {
                        string = fVar.toString();
                    }
                    sb3.append(string);
                    sb3.append(" ] c3p0 will still function normally, but management of this DataSource by JMX may not be possible.");
                    gVar2.i(cVar, sb3.toString(), e);
                }
            }
        } catch (Exception e12) {
            e = e12;
            string = null;
        }
    }

    @Override // c6.d
    public void c() {
        try {
            ObjectName objectName = new ObjectName(this.f1685b);
            if (this.f1684a.isRegistered(objectName)) {
                this.f1684a.unregisterMBean(objectName);
                g gVar = f1681c;
                i6.c cVar = i6.c.f77862g;
                if (gVar.f(cVar)) {
                    gVar.h(cVar, "C3P0Registry mbean unregistered.");
                }
            } else {
                g gVar2 = f1681c;
                if (gVar2.f(i6.c.f77861f)) {
                    gVar2.e("The C3P0Registry mbean was not found in the registry, so could not be unregistered.");
                }
            }
        } catch (Exception e11) {
            g gVar3 = f1681c;
            i6.c cVar2 = i6.c.f77867l;
            if (gVar3.f(cVar2)) {
                gVar3.h(cVar2, "An Exception occurred while trying to unregister the C3P0RegistryManager mBean." + e11);
            }
        }
    }

    @Override // c6.d
    public void d() {
        try {
            ObjectName objectName = new ObjectName(this.f1685b);
            b bVar = new b();
            if (this.f1684a.isRegistered(objectName)) {
                g gVar = f1681c;
                if (gVar.f(i6.c.f77867l)) {
                    gVar.a("A C3P0Registry mbean is already registered. This probably means that an application using c3p0 was undeployed, but not all PooledDataSources were closed prior to undeployment. This may lead to resource leaks over time. Please take care to close all PooledDataSources.");
                }
                this.f1684a.unregisterMBean(objectName);
            }
            this.f1684a.registerMBean(bVar, objectName);
        } catch (Exception e11) {
            g gVar2 = f1681c;
            i6.c cVar = i6.c.f77867l;
            if (gVar2.f(cVar)) {
                gVar2.i(cVar, "Failed to set up C3P0RegistryManager mBean. [c3p0 will still function normally, but management via JMX may not be possible.]", e11);
            }
        }
    }
}
