package w10;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: CloneUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static <T extends Serializable> T a(T t11) {
        Exception e11;
        T t12;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(t11);
            objectOutputStream.close();
            ObjectInputStream objectInputStream = new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
            t12 = (T) objectInputStream.readObject();
            try {
                objectInputStream.close();
            } catch (Exception e12) {
                e11 = e12;
                qb0.a.e(e11.toString());
            }
        } catch (Exception e13) {
            e11 = e13;
            t12 = null;
        }
        return t12;
    }
}
