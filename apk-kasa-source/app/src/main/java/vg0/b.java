package vg0;

import androidx.databinding.library.baseAdapters.BR;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minidev.json.f;

/* JADX INFO: compiled from: BeansWriter.java */
/* JADX INFO: loaded from: classes8.dex */
public class b implements e<Object> {
    @Override // vg0.e
    public <E> void a(E e11, Appendable appendable, net.minidev.json.e eVar) throws IOException {
        Method declaredMethod;
        Object objInvoke;
        Class<?> type;
        try {
            eVar.n(appendable);
            boolean z11 = false;
            for (Class<?> superclass = e11.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    int modifiers = field.getModifiers();
                    if ((modifiers & BR.onItemClickListener) <= 0) {
                        if ((modifiers & 1) > 0) {
                            objInvoke = field.get(e11);
                        } else {
                            try {
                                declaredMethod = superclass.getDeclaredMethod(f.a(field.getName()), new Class[0]);
                            } catch (Exception unused) {
                                declaredMethod = null;
                            }
                            if (declaredMethod == null && ((type = field.getType()) == Boolean.TYPE || type == Boolean.class)) {
                                declaredMethod = superclass.getDeclaredMethod(f.b(field.getName()), new Class[0]);
                            }
                            if (declaredMethod != null) {
                                objInvoke = declaredMethod.invoke(e11, new Object[0]);
                            }
                        }
                        if (objInvoke != null || !eVar.g()) {
                            if (z11) {
                                eVar.m(appendable);
                            } else {
                                z11 = true;
                            }
                            d.g(field.getName(), objInvoke, appendable, eVar);
                        }
                    }
                }
            }
            eVar.o(appendable);
        } catch (Exception e12) {
            throw new RuntimeException(e12);
        }
    }
}
