package vl;

import com.tplink.hellotp.features.rules.RouterRuleType;
import vl.a;

/* JADX INFO: compiled from: Builder.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a<T extends a> {
    RouterRuleType a();

    T b(RouterRuleType routerRuleType);

    String getName();

    void reset();

    T setName(String str);
}
