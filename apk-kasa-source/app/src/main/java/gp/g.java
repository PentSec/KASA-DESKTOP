package gp;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.Observable;
import androidx.exifinterface.media.ExifInterface;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a,\u0010\u0007\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u001a\u0010\u0005\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0003j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0000`\u0004\u001a!\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\t*\u00020\b2\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u000e\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\t*\u00020\r2\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0010\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0000\u001a\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0014\u001a\u00020\u0011¨\u0006\u0016"}, d2 = {"", "src", "e", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "des", "Lpf0/j;", "f", "Ljava/io/Serializable;", ExifInterface.GPS_DIRECTION_TRUE, "obj", "b", "(Ljava/io/Serializable;)Ljava/io/Serializable;", "Landroid/os/Parcelable;", "a", "(Landroid/os/Parcelable;)Landroid/os/Parcelable;", "singleVariable", "", "d", "arrayOrList", "itemPosition", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class g {
    public static final <T extends Parcelable> T a(T obj) {
        j.h(obj, "obj");
        Parcel parcelObtain = Parcel.obtain();
        j.g(parcelObtain, "obtain()");
        parcelObtain.writeParcelable(obj, 0);
        parcelObtain.setDataPosition(0);
        T t11 = (T) parcelObtain.readParcelable(obj.getClass().getClassLoader());
        parcelObtain.recycle();
        return t11;
    }

    public static final <T extends Serializable> T b(T obj) {
        Exception e11;
        T t11;
        j.h(obj, "obj");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(obj);
            objectOutputStream.close();
            ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
            Object object = objectInputStream.readObject();
            j.f(object, "null cannot be cast to non-null type T of com.tplink.iot.adapter.databinding.UtilsKt.cloneSerializableObject");
            t11 = (T) object;
            try {
                objectInputStream.close();
            } catch (Exception e12) {
                e11 = e12;
                e11.printStackTrace();
            }
        } catch (Exception e13) {
            e11 = e13;
            t11 = null;
        }
        return t11;
    }

    public static final Object c(Object obj, int i11) {
        if (obj != null) {
            if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                if (!(objArr.length == 0)) {
                    if (i11 >= objArr.length) {
                        i11 = objArr.length - 1;
                    }
                    return objArr[i11];
                }
            } else if (obj instanceof List) {
                List list = (List) obj;
                if (!list.isEmpty()) {
                    if (i11 >= list.size()) {
                        i11 = list.size() - 1;
                    }
                    return list.get(i11);
                }
            } else {
                if (!obj.getClass().isArray()) {
                    return obj;
                }
                int length = Array.getLength(obj);
                if (length != 0) {
                    if (i11 >= length) {
                        i11 = length - 1;
                    }
                    return Array.get(obj, i11);
                }
            }
        }
        return null;
    }

    public static final int d(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Object[]) {
            return ((Object[]) obj).length;
        }
        if (obj instanceof List) {
            return ((List) obj).size();
        }
        if (obj.getClass().isArray()) {
            return Array.getLength(obj);
        }
        return 1;
    }

    public static final Object e(Object obj) {
        return obj instanceof Observable ? obj : obj instanceof c ? ((c) obj).a() : obj instanceof Serializable ? b((Serializable) obj) : obj instanceof Parcelable ? a((Parcelable) obj) : obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void f(java.lang.Object r6, java.util.ArrayList<java.lang.Object> r7) {
        /*
            java.lang.String r0 = "des"
            kotlin.jvm.internal.j.h(r7, r0)
            if (r6 != 0) goto Ld
            r6 = 0
            r7.add(r6)
            goto Lc4
        Ld:
            boolean r0 = r6 instanceof java.util.List
            r1 = 0
            if (r0 != 0) goto L43
            boolean r0 = r6 instanceof java.lang.Object[]
            if (r0 != 0) goto L43
            java.lang.Class r0 = r6.getClass()
            boolean r0 = r0.isArray()
            if (r0 == 0) goto L21
            goto L43
        L21:
            int r0 = r7.size()
            if (r0 != 0) goto L30
            java.lang.Object r6 = e(r6)
            r7.add(r6)
            goto Lc4
        L30:
            java.lang.Object r0 = r7.get(r1)
            boolean r0 = kotlin.jvm.internal.j.c(r0, r6)
            if (r0 != 0) goto Lc4
            java.lang.Object r6 = e(r6)
            r7.set(r1, r6)
            goto Lc4
        L43:
            int r0 = d(r6)
            r2 = r1
        L48:
            r3 = 1
            if (r2 >= r0) goto Lb5
            java.lang.Object r4 = c(r6, r2)
            boolean r5 = r4 instanceof java.util.List
            if (r5 != 0) goto L88
            boolean r5 = r4 instanceof java.lang.Object[]
            if (r5 != 0) goto L88
            if (r4 == 0) goto L64
            java.lang.Class r5 = r4.getClass()
            boolean r5 = r5.isArray()
            if (r5 != r3) goto L64
            goto L65
        L64:
            r3 = r1
        L65:
            if (r3 == 0) goto L68
            goto L88
        L68:
            int r3 = r7.size()
            if (r3 > r2) goto L76
            java.lang.Object r3 = e(r4)
            r7.add(r3)
            goto Lb2
        L76:
            java.lang.Object r3 = r7.get(r2)
            boolean r3 = kotlin.jvm.internal.j.c(r4, r3)
            if (r3 != 0) goto Lb2
            java.lang.Object r3 = e(r4)
            r7.set(r2, r3)
            goto Lb2
        L88:
            int r3 = r7.size()
            if (r3 > r2) goto L9a
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r7.add(r3)
            f(r4, r3)
            goto Lb2
        L9a:
            java.lang.Object r3 = r7.get(r2)
            boolean r3 = kotlin.jvm.internal.j.c(r4, r3)
            if (r3 != 0) goto Lb2
            java.lang.Object r3 = r7.get(r2)
            java.lang.String r5 = "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }"
            kotlin.jvm.internal.j.f(r3, r5)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            f(r4, r3)
        Lb2:
            int r2 = r2 + 1
            goto L48
        Lb5:
            int r6 = r7.size()
            int r6 = r6 - r3
            if (r0 > r6) goto Lc4
        Lbc:
            r7.remove(r6)
            if (r6 == r0) goto Lc4
            int r6 = r6 + (-1)
            goto Lbc
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gp.g.f(java.lang.Object, java.util.ArrayList):void");
    }
}
