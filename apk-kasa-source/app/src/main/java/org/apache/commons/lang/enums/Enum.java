package org.apache.commons.lang.enums;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.commons.lang.d;
import org.apache.commons.lang.e;

/* JADX INFO: loaded from: classes8.dex */
public abstract class Enum implements Comparable, Serializable {
    private static final Map EMPTY_MAP = Collections.unmodifiableMap(new HashMap(0));
    private static Map cEnumClasses = new WeakHashMap();
    static /* synthetic */ Class class$org$apache$commons$lang$enums$Enum = null;
    static /* synthetic */ Class class$org$apache$commons$lang$enums$ValuedEnum = null;
    private static final long serialVersionUID = -487045951170455942L;
    private final transient int iHashCode;
    private final String iName;
    protected transient String iToString = null;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map f84617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map f84618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final List f84619c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final List f84620d;

        protected a() {
            HashMap map = new HashMap();
            this.f84617a = map;
            this.f84618b = Collections.unmodifiableMap(map);
            ArrayList arrayList = new ArrayList(25);
            this.f84619c = arrayList;
            this.f84620d = Collections.unmodifiableList(arrayList);
        }
    }

    protected Enum(String str) {
        init(str);
        this.iName = str;
        this.iHashCode = getEnumClass().hashCode() + 7 + (str.hashCode() * 3);
    }

    static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    private static a createEntry(Class cls) {
        a aVar = new a();
        Class superclass = cls.getSuperclass();
        while (true) {
            if (superclass == null) {
                break;
            }
            Class clsClass$ = class$org$apache$commons$lang$enums$Enum;
            if (clsClass$ == null) {
                clsClass$ = class$("org.apache.commons.lang.enums.Enum");
                class$org$apache$commons$lang$enums$Enum = clsClass$;
            }
            if (superclass == clsClass$) {
                break;
            }
            Class clsClass$2 = class$org$apache$commons$lang$enums$ValuedEnum;
            if (clsClass$2 == null) {
                clsClass$2 = class$("org.apache.commons.lang.enums.ValuedEnum");
                class$org$apache$commons$lang$enums$ValuedEnum = clsClass$2;
            }
            if (superclass == clsClass$2) {
                break;
            }
            a aVar2 = (a) cEnumClasses.get(superclass);
            if (aVar2 != null) {
                aVar.f84619c.addAll(aVar2.f84619c);
                aVar.f84617a.putAll(aVar2.f84617a);
                break;
            }
            superclass = superclass.getSuperclass();
        }
        return aVar;
    }

    private static a getEntry(Class cls) {
        if (cls == null) {
            throw new IllegalArgumentException("The Enum Class must not be null");
        }
        Class clsClass$ = class$org$apache$commons$lang$enums$Enum;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.lang.enums.Enum");
            class$org$apache$commons$lang$enums$Enum = clsClass$;
        }
        if (!clsClass$.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("The Class must be a subclass of Enum");
        }
        a aVar = (a) cEnumClasses.get(cls);
        if (aVar != null) {
            return aVar;
        }
        try {
            Class.forName(cls.getName(), true, cls.getClassLoader());
            return (a) cEnumClasses.get(cls);
        } catch (Exception unused) {
            return aVar;
        }
    }

    protected static Enum getEnum(Class cls, String str) {
        a entry = getEntry(cls);
        if (entry == null) {
            return null;
        }
        return (Enum) entry.f84617a.get(str);
    }

    protected static List getEnumList(Class cls) {
        a entry = getEntry(cls);
        return entry == null ? Collections.EMPTY_LIST : entry.f84620d;
    }

    protected static Map getEnumMap(Class cls) {
        a entry = getEntry(cls);
        return entry == null ? EMPTY_MAP : entry.f84618b;
    }

    private String getNameInOtherClassLoader(Object obj) {
        try {
            return (String) obj.getClass().getMethod("getName", null).invoke(obj, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            throw new IllegalStateException("This should not happen");
        }
    }

    private void init(String str) {
        boolean z11;
        a aVarCreateEntry;
        if (e.d(str)) {
            throw new IllegalArgumentException("The Enum name must not be empty or null");
        }
        Class<?> enumClass = getEnumClass();
        if (enumClass == null) {
            throw new IllegalArgumentException("getEnumClass() must not be null");
        }
        for (Class<?> superclass = getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            Class<?> clsClass$ = class$org$apache$commons$lang$enums$Enum;
            if (clsClass$ == null) {
                clsClass$ = class$("org.apache.commons.lang.enums.Enum");
                class$org$apache$commons$lang$enums$Enum = clsClass$;
            }
            if (superclass == clsClass$) {
                break;
            }
            Class<?> clsClass$2 = class$org$apache$commons$lang$enums$ValuedEnum;
            if (clsClass$2 == null) {
                clsClass$2 = class$("org.apache.commons.lang.enums.ValuedEnum");
                class$org$apache$commons$lang$enums$ValuedEnum = clsClass$2;
            }
            if (superclass == clsClass$2) {
                break;
            }
            if (superclass == enumClass) {
                z11 = true;
                break;
            }
        }
        z11 = false;
        if (!z11) {
            throw new IllegalArgumentException("getEnumClass() must return a superclass of this class");
        }
        Class clsClass$3 = class$org$apache$commons$lang$enums$Enum;
        if (clsClass$3 == null) {
            clsClass$3 = class$("org.apache.commons.lang.enums.Enum");
            class$org$apache$commons$lang$enums$Enum = clsClass$3;
        }
        synchronized (clsClass$3) {
            aVarCreateEntry = (a) cEnumClasses.get(enumClass);
            if (aVarCreateEntry == null) {
                aVarCreateEntry = createEntry(enumClass);
                WeakHashMap weakHashMap = new WeakHashMap();
                weakHashMap.putAll(cEnumClasses);
                weakHashMap.put(enumClass, aVarCreateEntry);
                cEnumClasses = weakHashMap;
            }
        }
        if (aVarCreateEntry.f84617a.containsKey(str)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("The Enum name must be unique, '");
            stringBuffer.append(str);
            stringBuffer.append("' has already been added");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
        aVarCreateEntry.f84617a.put(str, this);
        aVarCreateEntry.f84619c.add(this);
    }

    protected static Iterator iterator(Class cls) {
        return getEnumList(cls).iterator();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj == this) {
            return 0;
        }
        if (obj.getClass() == getClass()) {
            return this.iName.compareTo(((Enum) obj).iName);
        }
        if (obj.getClass().getName().equals(getClass().getName())) {
            return this.iName.compareTo(getNameInOtherClassLoader(obj));
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Different enum class '");
        stringBuffer.append(d.c(obj.getClass()));
        stringBuffer.append("'");
        throw new ClassCastException(stringBuffer.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (obj.getClass() == getClass()) {
            return this.iName.equals(((Enum) obj).iName);
        }
        if (obj.getClass().getName().equals(getClass().getName())) {
            return this.iName.equals(getNameInOtherClassLoader(obj));
        }
        return false;
    }

    public Class getEnumClass() {
        return getClass();
    }

    public final String getName() {
        return this.iName;
    }

    public final int hashCode() {
        return this.iHashCode;
    }

    protected Object readResolve() {
        a aVar = (a) cEnumClasses.get(getEnumClass());
        if (aVar == null) {
            return null;
        }
        return aVar.f84617a.get(getName());
    }

    public String toString() {
        if (this.iToString == null) {
            String strC = d.c(getEnumClass());
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(strC);
            stringBuffer.append("[");
            stringBuffer.append(getName());
            stringBuffer.append("]");
            this.iToString = stringBuffer.toString();
        }
        return this.iToString;
    }
}
