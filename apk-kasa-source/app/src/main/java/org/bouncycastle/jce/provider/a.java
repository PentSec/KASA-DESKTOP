package org.bouncycastle.jce.provider;

import java.security.Permission;
import java.security.spec.ECParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.jcajce.provider.config.ProviderConfigurationPermission;

/* JADX INFO: loaded from: classes8.dex */
class a implements aj0.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Permission f85304g = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "threadLocalEcImplicitlyCa");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Permission f85305h = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "ecImplicitlyCa");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Permission f85306i = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "threadLocalDhDefaultParams");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Permission f85307j = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "DhDefaultParams");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Permission f85308k = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "acceptableEcCurves");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Permission f85309l = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, "additionalEcParameters");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile gj0.d f85312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Object f85313d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ThreadLocal f85310a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThreadLocal f85311b = new ThreadLocal();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Set f85314e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Map f85315f = new HashMap();

    a() {
    }

    @Override // aj0.b
    public gj0.d a() {
        gj0.d dVar = (gj0.d) this.f85310a.get();
        return dVar != null ? dVar : this.f85312c;
    }

    @Override // aj0.b
    public Set b() {
        return Collections.unmodifiableSet(this.f85314e);
    }

    @Override // aj0.b
    public Map c() {
        return Collections.unmodifiableMap(this.f85315f);
    }

    void d(String str, Object obj) {
        ThreadLocal threadLocal;
        SecurityManager securityManager = System.getSecurityManager();
        if (str.equals("threadLocalEcImplicitlyCa")) {
            if (securityManager != null) {
                securityManager.checkPermission(f85304g);
            }
            gj0.d dVarG = ((obj instanceof gj0.d) || obj == null) ? (gj0.d) obj : zi0.b.g((ECParameterSpec) obj, false);
            if (dVarG != null) {
                this.f85310a.set(dVarG);
                return;
            }
            threadLocal = this.f85310a;
        } else {
            if (str.equals("ecImplicitlyCa")) {
                if (securityManager != null) {
                    securityManager.checkPermission(f85305h);
                }
                if ((obj instanceof gj0.d) || obj == null) {
                    this.f85312c = (gj0.d) obj;
                    return;
                } else {
                    this.f85312c = zi0.b.g((ECParameterSpec) obj, false);
                    return;
                }
            }
            if (!str.equals("threadLocalDhDefaultParams")) {
                if (str.equals("DhDefaultParams")) {
                    if (securityManager != null) {
                        securityManager.checkPermission(f85307j);
                    }
                    if (!(obj instanceof DHParameterSpec) && !(obj instanceof DHParameterSpec[]) && obj != null) {
                        throw new IllegalArgumentException("not a valid DHParameterSpec or DHParameterSpec[]");
                    }
                    this.f85313d = obj;
                    return;
                }
                if (str.equals("acceptableEcCurves")) {
                    if (securityManager != null) {
                        securityManager.checkPermission(f85308k);
                    }
                    this.f85314e = (Set) obj;
                    return;
                } else {
                    if (str.equals("additionalEcParameters")) {
                        if (securityManager != null) {
                            securityManager.checkPermission(f85309l);
                        }
                        this.f85315f = (Map) obj;
                        return;
                    }
                    return;
                }
            }
            if (securityManager != null) {
                securityManager.checkPermission(f85306i);
            }
            if (!(obj instanceof DHParameterSpec) && !(obj instanceof DHParameterSpec[]) && obj != null) {
                throw new IllegalArgumentException("not a valid DHParameterSpec");
            }
            threadLocal = this.f85311b;
            if (obj != null) {
                threadLocal.set(obj);
                return;
            }
        }
        threadLocal.remove();
    }
}
