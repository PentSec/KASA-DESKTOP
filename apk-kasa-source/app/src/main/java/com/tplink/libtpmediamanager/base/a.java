package com.tplink.libtpmediamanager.base;

import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: HolderMediaContext.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f69925b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f69926a = new e();

    /* JADX INFO: compiled from: HolderMediaContext.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<TPMediaDeviceContext, a> f69927a;

        void a(TPMediaDeviceContext ioTDeviceContext) {
            a aVarRemove;
            if (ioTDeviceContext == null || (aVarRemove = this.f69927a.remove(ioTDeviceContext)) == null) {
                return;
            }
            aVarRemove.e();
        }

        a b(TPMediaDeviceContext parentContext) {
            a aVar = this.f69927a.get(parentContext);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f69927a.put(parentContext, aVar2);
            return aVar2;
        }

        private b() {
            this.f69927a = new HashMap();
        }
    }

    public static void c(TPMediaDeviceContext ioTDeviceContext) {
        f69925b.a(ioTDeviceContext);
    }

    public static a d(TPMediaDeviceContext ioTDeviceContext) {
        return f69925b.b(ioTDeviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f69926a.a();
    }

    @Override // com.tplink.libtpmediamanager.base.f
    @NonNull
    public e a() {
        return this.f69926a;
    }
}
