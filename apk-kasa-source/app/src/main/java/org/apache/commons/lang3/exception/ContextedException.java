package org.apache.commons.lang3.exception;

import gh0.a;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: loaded from: classes8.dex */
public class ContextedException extends Exception implements a {
    private static final long serialVersionUID = 20110706;
    private final a exceptionContext;

    public ContextedException() {
        this.exceptionContext = new DefaultExceptionContext();
    }

    @Override // gh0.a
    public List<Pair<String, Object>> getContextEntries() {
        return this.exceptionContext.getContextEntries();
    }

    @Override // gh0.a
    public Set<String> getContextLabels() {
        return this.exceptionContext.getContextLabels();
    }

    @Override // gh0.a
    public List<Object> getContextValues(String str) {
        return this.exceptionContext.getContextValues(str);
    }

    @Override // gh0.a
    public Object getFirstContextValue(String str) {
        return this.exceptionContext.getFirstContextValue(str);
    }

    @Override // gh0.a
    public String getFormattedExceptionMessage(String str) {
        return this.exceptionContext.getFormattedExceptionMessage(str);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return getFormattedExceptionMessage(super.getMessage());
    }

    public String getRawMessage() {
        return super.getMessage();
    }

    @Override // gh0.a
    public ContextedException addContextValue(String str, Object obj) {
        this.exceptionContext.addContextValue(str, obj);
        return this;
    }

    @Override // gh0.a
    public ContextedException setContextValue(String str, Object obj) {
        this.exceptionContext.setContextValue(str, obj);
        return this;
    }

    public ContextedException(String str) {
        super(str);
        this.exceptionContext = new DefaultExceptionContext();
    }

    public ContextedException(Throwable th2) {
        super(th2);
        this.exceptionContext = new DefaultExceptionContext();
    }

    public ContextedException(String str, Throwable th2) {
        super(str, th2);
        this.exceptionContext = new DefaultExceptionContext();
    }

    public ContextedException(String str, Throwable th2, a aVar) {
        super(str, th2);
        this.exceptionContext = aVar == null ? new DefaultExceptionContext() : aVar;
    }
}
