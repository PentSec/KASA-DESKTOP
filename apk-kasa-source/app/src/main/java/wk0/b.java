package wk0;

import java.util.HashMap;
import java.util.logging.Logger;
import org.slf4j.ILoggerFactory;

/* JADX INFO: compiled from: AndroidLoggerFactory.java */
/* JADX INFO: loaded from: classes8.dex */
public class b implements ILoggerFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, a> f92206a = new HashMap<>();

    private a a(String str) {
        j.d();
        return new a(Logger.getLogger(str));
    }

    @Override // org.slf4j.ILoggerFactory
    public org.slf4j.Logger getLogger(String str) {
        a aVarA = this.f92206a.get(str);
        if (aVarA == null) {
            synchronized (this.f92206a) {
                aVarA = this.f92206a.get(str);
                if (aVarA == null) {
                    aVarA = a(str);
                    this.f92206a.put(str, aVarA);
                }
            }
        }
        return aVarA;
    }
}
