package z4;

import b5.d;
import b5.e;
import b5.f;
import com.jayway.jsonpath.InvalidPathException;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.simpleframework.xml.strategy.Name;

/* JADX INFO: compiled from: PathFunctionFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map<String, Class> f93552a;

    static {
        HashMap map = new HashMap();
        map.put("avg", b5.b.class);
        map.put("stddev", e.class);
        map.put("sum", f.class);
        map.put("min", d.class);
        map.put("max", b5.c.class);
        map.put("concat", c5.a.class);
        map.put(Name.LENGTH, c5.b.class);
        map.put("size", c5.b.class);
        map.put(RtspHeaders.Values.APPEND, a5.a.class);
        f93552a = Collections.unmodifiableMap(map);
    }

    public static b a(String str) throws InvalidPathException {
        Class cls = f93552a.get(str);
        if (cls == null) {
            throw new InvalidPathException("Function with name: " + str + " does not exists.");
        }
        try {
            return (b) cls.newInstance();
        } catch (Exception e11) {
            throw new InvalidPathException("Function of name: " + str + " cannot be created", e11);
        }
    }
}
