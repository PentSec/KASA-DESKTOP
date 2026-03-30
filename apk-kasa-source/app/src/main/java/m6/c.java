package m6;

import com.mchange.v2.ser.IndirectlySerialized;
import i6.d;
import i6.g;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: compiled from: SerializableUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final g f82552a = d.e(c.class);

    private c() {
    }

    public static Object a(byte[] bArr) throws IOException, ClassNotFoundException {
        return new ObjectInputStream(new ByteArrayInputStream(bArr)).readObject();
    }

    public static Object b(byte[] bArr) throws IOException, ClassNotFoundException {
        Object objA = a(bArr);
        return objA instanceof IndirectlySerialized ? ((IndirectlySerialized) objA).getObject() : objA;
    }

    public static byte[] c(Object obj) throws NotSerializableException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new ObjectOutputStream(byteArrayOutputStream).writeObject(obj);
            return byteArrayOutputStream.toByteArray();
        } catch (NotSerializableException e11) {
            e11.fillInStackTrace();
            throw e11;
        } catch (IOException e12) {
            g gVar = f82552a;
            i6.c cVar = i6.c.f77866k;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "An IOException occurred while writing into a ByteArrayOutputStream?!?", e12);
            }
            throw new Error("IOException writing to a byte array!");
        }
    }

    public static byte[] d(Object obj) throws NotSerializableException {
        return c(obj);
    }

    public static byte[] e(Object obj, b bVar, a aVar) throws NotSerializableException {
        try {
            try {
                if (aVar == a.f82548b) {
                    if (bVar != null) {
                        return d(bVar.a(obj));
                    }
                    throw new IllegalArgumentException("null indirector is not consistent with " + aVar);
                }
                if (aVar != a.f82549c) {
                    if (aVar == a.f82550d) {
                        return d(obj);
                    }
                    throw new InternalError("unknown indirecting policy: " + aVar);
                }
                if (bVar != null) {
                    try {
                        return d(obj);
                    } catch (NotSerializableException unused) {
                        return e(obj, bVar, a.f82548b);
                    }
                }
                throw new IllegalArgumentException("null indirector is not consistent with " + aVar);
            } catch (NotSerializableException e11) {
                throw e11;
            }
        } catch (Exception e12) {
            g gVar = f82552a;
            i6.c cVar = i6.c.f77867l;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "An Exception occurred while serializing an Object to a byte[] with an Indirector.", e12);
            }
            throw new NotSerializableException(e12.toString());
        }
    }
}
