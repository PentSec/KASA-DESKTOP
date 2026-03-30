package j6;

import i6.c;
import i6.g;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: compiled from: ForwardingLogger.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    g f79902a;

    public a(g gVar, String str) {
        super(gVar.getName(), str);
        this.f79902a = gVar;
    }

    @Override // java.util.logging.Logger
    public void log(LogRecord logRecord) {
        c cVarA = b.a(logRecord.getLevel());
        String strC = i6.b.c(logRecord.getResourceBundleName(), logRecord.getMessage(), logRecord.getParameters());
        Throwable thrown = logRecord.getThrown();
        String sourceClassName = logRecord.getSourceClassName();
        String sourceMethodName = logRecord.getSourceMethodName();
        if (!(sourceMethodName != null) || !(sourceClassName != null)) {
            this.f79902a.i(cVarA, strC, thrown);
        } else {
            this.f79902a.g(cVarA, sourceClassName, sourceMethodName, strC, thrown);
        }
    }
}
