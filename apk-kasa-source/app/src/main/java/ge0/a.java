package ge0;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX WARN: Method from annotation default annotation not found: nullSafe */
/* JADX INFO: compiled from: TLVCustomAdapter.java */
/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.FIELD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface a {
    Class<?> value();
}
