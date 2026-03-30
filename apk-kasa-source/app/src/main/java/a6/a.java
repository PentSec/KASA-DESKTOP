package a6;

import i6.c;
import i6.d;
import i6.g;
import java.beans.IndexedPropertyDescriptor;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.beans.PropertyEditor;
import java.beans.PropertyEditorManager;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: BeansUtils.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final g f117a = d.e(a.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Object[] f118b = new Object[0];

    private a() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    public static void a(StringBuffer stringBuffer, Object obj, Collection collection) throws IntrospectionException {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        b(treeMap, obj, collection);
        boolean z11 = true;
        for (String str : treeMap.keySet()) {
            Object obj2 = treeMap.get(str);
            if (z11) {
                z11 = false;
            } else {
                stringBuffer.append(", ");
            }
            stringBuffer.append(str);
            stringBuffer.append(" -> ");
            stringBuffer.append(obj2);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    public static void b(Map map, Object obj, Collection collection) throws IntrospectionException {
        String name = null;
        try {
            for (PropertyDescriptor propertyDescriptor : Introspector.getBeanInfo(obj.getClass(), Object.class).getPropertyDescriptors()) {
                name = propertyDescriptor.getName();
                if (!collection.contains(name)) {
                    map.put(name, propertyDescriptor.getReadMethod().invoke(obj, f118b));
                }
            }
        } catch (IntrospectionException e11) {
            g gVar = f117a;
            if (gVar.f(c.f77867l)) {
                gVar.a("Problem occurred while overwriting property: " + name);
            }
            c cVar = c.f77861f;
            if (gVar.f(cVar)) {
                String name2 = a.class.getName();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(name != null ? "Problem occurred while overwriting property: " + name : "");
                sb2.append(" throwing...");
                gVar.g(cVar, name2, "extractAccessiblePropertiesToMap( Map fillMe, Object bean, Collection ignoreProps )", sb2.toString(), e11);
            }
            throw e11;
        } catch (Exception e12) {
            g gVar2 = f117a;
            c cVar2 = c.f77861f;
            if (gVar2.f(cVar2)) {
                gVar2.g(cVar2, a.class.getName(), "extractAccessiblePropertiesToMap( Map fillMe, Object bean, Collection ignoreProps )", "Caught unexpected Exception; Converting to IntrospectionException.", e12);
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(e12.toString());
            sb3.append(name != null ? " [" + name + ']' : "");
            throw new IntrospectionException(sb3.toString());
        }
    }

    public static PropertyEditor c(PropertyDescriptor propertyDescriptor) {
        Class propertyEditorClass;
        PropertyEditor propertyEditor = null;
        try {
            propertyEditorClass = propertyDescriptor.getPropertyEditorClass();
            if (propertyEditorClass != null) {
                try {
                    propertyEditor = (PropertyEditor) propertyEditorClass.newInstance();
                } catch (Exception e11) {
                    e = e11;
                    g gVar = f117a;
                    c cVar = c.f77867l;
                    if (gVar.f(cVar)) {
                        gVar.i(cVar, "Bad property editor class " + propertyEditorClass.getName() + " registered for property " + propertyDescriptor.getName(), e);
                    }
                }
            }
        } catch (Exception e12) {
            e = e12;
            propertyEditorClass = null;
        }
        return propertyEditor == null ? PropertyEditorManager.findEditor(propertyDescriptor.getPropertyType()) : propertyEditor;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: java.beans.IntrospectionException */
    public static void d(Map map, Object obj, boolean z11, Collection collection, boolean z12, c cVar, c cVar2, boolean z13) throws IntrospectionException {
        Set set;
        PropertyDescriptor[] propertyDescriptorArr;
        int i11;
        Collection collection2 = collection;
        c cVar3 = cVar == null ? c.f77867l : cVar;
        c cVar4 = cVar2 == null ? c.f77867l : cVar2;
        Set setKeySet = map.keySet();
        PropertyDescriptor[] propertyDescriptors = Introspector.getBeanInfo(obj.getClass(), Object.class).getPropertyDescriptors();
        int i12 = 0;
        for (int length = propertyDescriptors.length; i12 < length; length = i11) {
            PropertyDescriptor propertyDescriptor = propertyDescriptors[i12];
            String name = propertyDescriptor.getName();
            if (setKeySet.contains(name) && (collection2 == null || !collection2.contains(name))) {
                Object obj2 = map.get(name);
                if (obj2 != null || !z11) {
                    Method writeMethod = propertyDescriptor.getWriteMethod();
                    Class propertyType = propertyDescriptor.getPropertyType();
                    if (writeMethod == null) {
                        if (propertyDescriptor instanceof IndexedPropertyDescriptor) {
                            g gVar = f117a;
                            if (gVar.f(c.f77862g)) {
                                gVar.d("BeansUtils.overwriteAccessiblePropertiesFromMap() does not support indexed properties that do not provide single-valued array getters and setters! [The indexed methods provide no means of modifying the size of the array in the destination bean if it does not match the source.]");
                            }
                        }
                        g gVar2 = f117a;
                        if (gVar2.f(cVar3)) {
                            String str = "Property inaccessible for overwriting: " + name;
                            gVar2.h(cVar3, str);
                            if (z13) {
                                throw new IntrospectionException(str);
                            }
                        }
                    } else {
                        set = setKeySet;
                        propertyDescriptorArr = propertyDescriptors;
                        if (!z12 || obj2 == null) {
                            i11 = length;
                        } else {
                            i11 = length;
                            if (obj2.getClass() == String.class && (propertyType = propertyDescriptor.getPropertyType()) != String.class && h6.a.a(propertyType)) {
                                try {
                                    writeMethod.invoke(obj, h6.a.f((String) obj2, propertyType));
                                } catch (IllegalArgumentException e11) {
                                    String str2 = "Failed to coerce property: " + name + " [propVal: " + obj2 + "; propType: " + propertyType + "]";
                                    g gVar3 = f117a;
                                    if (gVar3.f(cVar4)) {
                                        gVar3.i(cVar4, str2, e11);
                                    }
                                    if (z13) {
                                        throw new IntrospectionException(str2);
                                    }
                                } catch (Exception e12) {
                                    String str3 = "Failed to set property: " + name + " [propVal: " + obj2 + "; propType: " + propertyType + "]";
                                    g gVar4 = f117a;
                                    if (gVar4.f(cVar3)) {
                                        gVar4.i(cVar3, str3, e12);
                                    }
                                    if (z13) {
                                        throw new IntrospectionException(str3);
                                    }
                                }
                            }
                        }
                        try {
                            Object[] objArr = new Object[1];
                            try {
                                objArr[0] = obj2;
                                writeMethod.invoke(obj, objArr);
                            } catch (Exception e13) {
                                e = e13;
                                String str4 = "Failed to set property: " + name + " [propVal: " + obj2 + "; propType: " + propertyType + "]";
                                g gVar5 = f117a;
                                if (gVar5.f(cVar3)) {
                                    gVar5.i(cVar3, str4, e);
                                }
                                if (z13) {
                                    throw new IntrospectionException(str4);
                                }
                            }
                        } catch (Exception e14) {
                            e = e14;
                        }
                    }
                }
                i12++;
                collection2 = collection;
                setKeySet = set;
                propertyDescriptors = propertyDescriptorArr;
            }
            set = setKeySet;
            propertyDescriptorArr = propertyDescriptors;
            i11 = length;
            i12++;
            collection2 = collection;
            setKeySet = set;
            propertyDescriptors = propertyDescriptorArr;
        }
    }
}
