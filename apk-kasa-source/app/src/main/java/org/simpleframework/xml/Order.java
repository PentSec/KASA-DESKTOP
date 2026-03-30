package org.simpleframework.xml;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes8.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface Order {
    String[] attributes() default {};

    String[] elements() default {};
}
