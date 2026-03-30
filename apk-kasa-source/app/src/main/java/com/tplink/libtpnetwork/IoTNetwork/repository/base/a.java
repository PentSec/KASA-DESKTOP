package com.tplink.libtpnetwork.IoTNetwork.repository.base;

import androidx.annotation.NonNull;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: HolderIoTDeviceContext.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f70608b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f70609a = new e();

    /* JADX INFO: compiled from: HolderIoTDeviceContext.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<TPBaseDeviceContext, a> f70610a;

        void a(TPBaseDeviceContext tPBaseDeviceContext) {
            a aVarRemove;
            if (tPBaseDeviceContext == null || (aVarRemove = this.f70610a.remove(tPBaseDeviceContext)) == null) {
                return;
            }
            aVarRemove.e();
        }

        a b(TPBaseDeviceContext tPBaseDeviceContext) {
            a aVar = this.f70610a.get(tPBaseDeviceContext);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f70610a.put(tPBaseDeviceContext, aVar2);
            return aVar2;
        }

        private b() {
            this.f70610a = new HashMap();
        }
    }

    public static void c(TPBaseDeviceContext tPBaseDeviceContext) {
        f70608b.a(tPBaseDeviceContext);
    }

    public static a d(TPBaseDeviceContext tPBaseDeviceContext) {
        return f70608b.b(tPBaseDeviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f70609a.a();
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.base.f
    @NonNull
    public e a() {
        return this.f70609a;
    }
}
