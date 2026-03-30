package p;

import android.content.Context;
import android.util.LruCache;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.service.AutowiredService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.tplink.cloud.bean.ota.AppPlatform;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AutowiredServiceImpl.java */
/* JADX INFO: loaded from: classes.dex */
@Route(path = "/arouter/service/autowired")
public class a implements AutowiredService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LruCache<String, ISyringe> f86094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f86095b;

    private void f0(Object obj, Class<?> cls) {
        if (cls == null) {
            cls = obj.getClass();
        }
        ISyringe iSyringeG0 = g0(cls);
        if (iSyringeG0 != null) {
            iSyringeG0.inject(obj);
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass == null || superclass.getName().startsWith(AppPlatform.ANDROID)) {
            return;
        }
        f0(obj, superclass);
    }

    private ISyringe g0(Class<?> cls) {
        String name = cls.getName();
        try {
            if (this.f86095b.contains(name)) {
                return null;
            }
            ISyringe iSyringe = this.f86094a.get(name);
            if (iSyringe == null) {
                iSyringe = (ISyringe) Class.forName(cls.getName() + "$$ARouter$$Autowired").getConstructor(new Class[0]).newInstance(new Object[0]);
            }
            this.f86094a.put(name, iSyringe);
            return iSyringe;
        } catch (Exception unused) {
            this.f86095b.add(name);
            return null;
        }
    }

    @Override // com.alibaba.android.arouter.facade.service.AutowiredService
    public void autowire(Object obj) {
        f0(obj, null);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        this.f86094a = new LruCache<>(50);
        this.f86095b = new ArrayList();
    }
}
