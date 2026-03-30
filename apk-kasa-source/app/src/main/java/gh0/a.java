package gh0;

import java.util.List;
import java.util.Set;
import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: compiled from: ExceptionContext.java */
/* JADX INFO: loaded from: classes8.dex */
public interface a {
    a addContextValue(String str, Object obj);

    List<Pair<String, Object>> getContextEntries();

    Set<String> getContextLabels();

    List<Object> getContextValues(String str);

    Object getFirstContextValue(String str);

    String getFormattedExceptionMessage(String str);

    a setContextValue(String str, Object obj);
}
