package androidx.versionedparcelable;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.NetworkOnMainThreadException;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseBooleanArray;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class VersionedParcel {
    private static final int EX_BAD_PARCELABLE = -2;
    private static final int EX_ILLEGAL_ARGUMENT = -3;
    private static final int EX_ILLEGAL_STATE = -5;
    private static final int EX_NETWORK_MAIN_THREAD = -6;
    private static final int EX_NULL_POINTER = -4;
    private static final int EX_PARCELABLE = -9;
    private static final int EX_SECURITY = -1;
    private static final int EX_UNSUPPORTED_OPERATION = -7;
    private static final String TAG = "VersionedParcel";
    private static final int TYPE_BINDER = 5;
    private static final int TYPE_FLOAT = 8;
    private static final int TYPE_INTEGER = 7;
    private static final int TYPE_PARCELABLE = 2;
    private static final int TYPE_SERIALIZABLE = 3;
    private static final int TYPE_STRING = 4;
    private static final int TYPE_VERSIONED_PARCELABLE = 1;
    protected final ArrayMap<String, Class> mParcelizerCache;
    protected final ArrayMap<String, Method> mReadCache;
    protected final ArrayMap<String, Method> mWriteCache;

    public static class ParcelException extends RuntimeException {
        public ParcelException(Throwable th2) {
            super(th2);
        }
    }

    public VersionedParcel(ArrayMap<String, Method> arrayMap, ArrayMap<String, Method> arrayMap2, ArrayMap<String, Class> arrayMap3) {
        this.mReadCache = arrayMap;
        this.mWriteCache = arrayMap2;
        this.mParcelizerCache = arrayMap3;
    }

    private Exception createException(int i11, String str) {
        switch (i11) {
            case EX_PARCELABLE /* -9 */:
                return (Exception) readParcelable();
            case -8:
            default:
                return new RuntimeException("Unknown exception code: " + i11 + " msg " + str);
            case EX_UNSUPPORTED_OPERATION /* -7 */:
                return new UnsupportedOperationException(str);
            case EX_NETWORK_MAIN_THREAD /* -6 */:
                return new NetworkOnMainThreadException();
            case EX_ILLEGAL_STATE /* -5 */:
                return new IllegalStateException(str);
            case -4:
                return new NullPointerException(str);
            case -3:
                return new IllegalArgumentException(str);
            case -2:
                return new BadParcelableException(str);
            case -1:
                return new SecurityException(str);
        }
    }

    private Class findParcelClass(Class<? extends VersionedParcelable> cls) throws ClassNotFoundException {
        Class cls2 = this.mParcelizerCache.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.mParcelizerCache.put(cls.getName(), cls3);
        return cls3;
    }

    private Method getReadMethod(String str) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.mReadCache.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", VersionedParcel.class);
        this.mReadCache.put(str, declaredMethod);
        return declaredMethod;
    }

    @NonNull
    protected static Throwable getRootCause(@NonNull Throwable th2) {
        while (th2.getCause() != null) {
            th2 = th2.getCause();
        }
        return th2;
    }

    private <T> int getType(T t11) {
        if (t11 instanceof String) {
            return 4;
        }
        if (t11 instanceof Parcelable) {
            return 2;
        }
        if (t11 instanceof VersionedParcelable) {
            return 1;
        }
        if (t11 instanceof Serializable) {
            return 3;
        }
        if (t11 instanceof IBinder) {
            return 5;
        }
        if (t11 instanceof Integer) {
            return 7;
        }
        if (t11 instanceof Float) {
            return 8;
        }
        throw new IllegalArgumentException(t11.getClass().getName() + " cannot be VersionedParcelled");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Method getWriteMethod(Class cls) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.mWriteCache.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsFindParcelClass = findParcelClass(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsFindParcelClass.getDeclaredMethod("write", cls, VersionedParcel.class);
        this.mWriteCache.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    private <T, S extends Collection<T>> S readCollection(S s11) {
        int i11 = readInt();
        if (i11 < 0) {
            return null;
        }
        if (i11 != 0) {
            int i12 = readInt();
            if (i11 < 0) {
                return null;
            }
            if (i12 == 1) {
                while (i11 > 0) {
                    s11.add(readVersionedParcelable());
                    i11--;
                }
            } else if (i12 == 2) {
                while (i11 > 0) {
                    s11.add(readParcelable());
                    i11--;
                }
            } else if (i12 == 3) {
                while (i11 > 0) {
                    s11.add(readSerializable());
                    i11--;
                }
            } else if (i12 == 4) {
                while (i11 > 0) {
                    s11.add(readString());
                    i11--;
                }
            } else if (i12 == 5) {
                while (i11 > 0) {
                    s11.add(readStrongBinder());
                    i11--;
                }
            }
        }
        return s11;
    }

    private int readExceptionCode() {
        return readInt();
    }

    private <T> void writeCollection(Collection<T> collection, int i11) {
        setOutputField(i11);
        writeCollection(collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void writeVersionedParcelableCreator(VersionedParcelable versionedParcelable) {
        try {
            writeString(findParcelClass(versionedParcelable.getClass()).getName());
        } catch (ClassNotFoundException e11) {
            throw new RuntimeException(versionedParcelable.getClass().getSimpleName() + " does not have a Parcelizer", e11);
        }
    }

    protected abstract void closeField();

    protected abstract VersionedParcel createSubParcel();

    public boolean isStream() {
        return false;
    }

    public <T> T[] readArray(T[] tArr, int i11) {
        return !readField(i11) ? tArr : (T[]) readArray(tArr);
    }

    protected abstract boolean readBoolean();

    public boolean readBoolean(boolean z11, int i11) {
        return !readField(i11) ? z11 : readBoolean();
    }

    public boolean[] readBooleanArray(boolean[] zArr, int i11) {
        return !readField(i11) ? zArr : readBooleanArray();
    }

    protected abstract Bundle readBundle();

    public Bundle readBundle(Bundle bundle, int i11) {
        return !readField(i11) ? bundle : readBundle();
    }

    public byte readByte(byte b11, int i11) {
        return !readField(i11) ? b11 : (byte) (readInt() & 255);
    }

    protected abstract byte[] readByteArray();

    public byte[] readByteArray(byte[] bArr, int i11) {
        return !readField(i11) ? bArr : readByteArray();
    }

    public char[] readCharArray(char[] cArr, int i11) {
        if (!readField(i11)) {
            return cArr;
        }
        int i12 = readInt();
        if (i12 < 0) {
            return null;
        }
        char[] cArr2 = new char[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            cArr2[i13] = (char) readInt();
        }
        return cArr2;
    }

    protected abstract CharSequence readCharSequence();

    public CharSequence readCharSequence(CharSequence charSequence, int i11) {
        return !readField(i11) ? charSequence : readCharSequence();
    }

    protected abstract double readDouble();

    public double readDouble(double d11, int i11) {
        return !readField(i11) ? d11 : readDouble();
    }

    public double[] readDoubleArray(double[] dArr, int i11) {
        return !readField(i11) ? dArr : readDoubleArray();
    }

    public Exception readException(Exception exc, int i11) {
        int exceptionCode;
        return (readField(i11) && (exceptionCode = readExceptionCode()) != 0) ? readException(exceptionCode, readString()) : exc;
    }

    protected abstract boolean readField(int i11);

    protected abstract float readFloat();

    public float readFloat(float f11, int i11) {
        return !readField(i11) ? f11 : readFloat();
    }

    public float[] readFloatArray(float[] fArr, int i11) {
        return !readField(i11) ? fArr : readFloatArray();
    }

    protected <T extends VersionedParcelable> T readFromParcel(String str, VersionedParcel versionedParcel) {
        try {
            return (T) getReadMethod(str).invoke(null, versionedParcel);
        } catch (ClassNotFoundException e11) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e11);
        } catch (IllegalAccessException e12) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e12);
        } catch (NoSuchMethodException e13) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e13);
        } catch (InvocationTargetException e14) {
            if (e14.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e14.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e14);
        }
    }

    protected abstract int readInt();

    public int readInt(int i11, int i12) {
        return !readField(i12) ? i11 : readInt();
    }

    public int[] readIntArray(int[] iArr, int i11) {
        return !readField(i11) ? iArr : readIntArray();
    }

    public <T> List<T> readList(List<T> list, int i11) {
        return !readField(i11) ? list : (List) readCollection(new ArrayList());
    }

    protected abstract long readLong();

    public long readLong(long j11, int i11) {
        return !readField(i11) ? j11 : readLong();
    }

    public long[] readLongArray(long[] jArr, int i11) {
        return !readField(i11) ? jArr : readLongArray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K, V> Map<K, V> readMap(Map<K, V> map, int i11) {
        if (!readField(i11)) {
            return map;
        }
        int i12 = readInt();
        if (i12 < 0) {
            return null;
        }
        ArrayMap arrayMap = new ArrayMap();
        if (i12 == 0) {
            return arrayMap;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        readCollection(arrayList);
        readCollection(arrayList2);
        for (int i13 = 0; i13 < i12; i13++) {
            arrayMap.put(arrayList.get(i13), arrayList2.get(i13));
        }
        return arrayMap;
    }

    protected abstract <T extends Parcelable> T readParcelable();

    public <T extends Parcelable> T readParcelable(T t11, int i11) {
        return !readField(i11) ? t11 : (T) readParcelable();
    }

    protected Serializable readSerializable() {
        String string = readString();
        if (string == null) {
            return null;
        }
        try {
            return (Serializable) new ObjectInputStream(new ByteArrayInputStream(readByteArray())) { // from class: androidx.versionedparcelable.VersionedParcel.1
                @Override // java.io.ObjectInputStream
                protected Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException, IOException {
                    Class<?> cls = Class.forName(objectStreamClass.getName(), false, getClass().getClassLoader());
                    return cls != null ? cls : super.resolveClass(objectStreamClass);
                }
            }.readObject();
        } catch (IOException e11) {
            throw new RuntimeException("VersionedParcelable encountered IOException reading a Serializable object (name = " + string + ")", e11);
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("VersionedParcelable encountered ClassNotFoundException reading a Serializable object (name = " + string + ")", e12);
        }
    }

    public <T> Set<T> readSet(Set<T> set, int i11) {
        return !readField(i11) ? set : (Set) readCollection(new ArraySet());
    }

    @RequiresApi(api = 21)
    public Size readSize(Size size, int i11) {
        if (!readField(i11)) {
            return size;
        }
        if (readBoolean()) {
            return new Size(readInt(), readInt());
        }
        return null;
    }

    @RequiresApi(api = 21)
    public SizeF readSizeF(SizeF sizeF, int i11) {
        if (!readField(i11)) {
            return sizeF;
        }
        if (readBoolean()) {
            return new SizeF(readFloat(), readFloat());
        }
        return null;
    }

    public SparseBooleanArray readSparseBooleanArray(SparseBooleanArray sparseBooleanArray, int i11) {
        if (!readField(i11)) {
            return sparseBooleanArray;
        }
        int i12 = readInt();
        if (i12 < 0) {
            return null;
        }
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray(i12);
        for (int i13 = 0; i13 < i12; i13++) {
            sparseBooleanArray2.put(readInt(), readBoolean());
        }
        return sparseBooleanArray2;
    }

    protected abstract String readString();

    public String readString(String str, int i11) {
        return !readField(i11) ? str : readString();
    }

    protected abstract IBinder readStrongBinder();

    public IBinder readStrongBinder(IBinder iBinder, int i11) {
        return !readField(i11) ? iBinder : readStrongBinder();
    }

    public <T extends VersionedParcelable> T readVersionedParcelable(T t11, int i11) {
        return !readField(i11) ? t11 : (T) readVersionedParcelable();
    }

    protected abstract void setOutputField(int i11);

    public <T> void writeArray(T[] tArr, int i11) {
        setOutputField(i11);
        writeArray(tArr);
    }

    protected abstract void writeBoolean(boolean z11);

    public void writeBoolean(boolean z11, int i11) {
        setOutputField(i11);
        writeBoolean(z11);
    }

    public void writeBooleanArray(boolean[] zArr, int i11) {
        setOutputField(i11);
        writeBooleanArray(zArr);
    }

    protected abstract void writeBundle(Bundle bundle);

    public void writeBundle(Bundle bundle, int i11) {
        setOutputField(i11);
        writeBundle(bundle);
    }

    public void writeByte(byte b11, int i11) {
        setOutputField(i11);
        writeInt(b11);
    }

    protected abstract void writeByteArray(byte[] bArr);

    public void writeByteArray(byte[] bArr, int i11) {
        setOutputField(i11);
        writeByteArray(bArr);
    }

    protected abstract void writeByteArray(byte[] bArr, int i11, int i12);

    public void writeCharArray(char[] cArr, int i11) {
        setOutputField(i11);
        if (cArr == null) {
            writeInt(-1);
            return;
        }
        writeInt(cArr.length);
        for (char c11 : cArr) {
            writeInt(c11);
        }
    }

    protected abstract void writeCharSequence(CharSequence charSequence);

    public void writeCharSequence(CharSequence charSequence, int i11) {
        setOutputField(i11);
        writeCharSequence(charSequence);
    }

    protected abstract void writeDouble(double d11);

    public void writeDouble(double d11, int i11) {
        setOutputField(i11);
        writeDouble(d11);
    }

    public void writeDoubleArray(double[] dArr, int i11) {
        setOutputField(i11);
        writeDoubleArray(dArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void writeException(Exception exc, int i11) {
        setOutputField(i11);
        if (exc == 0) {
            writeNoException();
            return;
        }
        int i12 = ((exc instanceof Parcelable) && exc.getClass().getClassLoader() == Parcelable.class.getClassLoader()) ? EX_PARCELABLE : exc instanceof SecurityException ? -1 : exc instanceof BadParcelableException ? -2 : exc instanceof IllegalArgumentException ? -3 : exc instanceof NullPointerException ? -4 : exc instanceof IllegalStateException ? EX_ILLEGAL_STATE : exc instanceof NetworkOnMainThreadException ? EX_NETWORK_MAIN_THREAD : exc instanceof UnsupportedOperationException ? EX_UNSUPPORTED_OPERATION : 0;
        writeInt(i12);
        if (i12 == 0) {
            if (!(exc instanceof RuntimeException)) {
                throw new RuntimeException(exc);
            }
            throw ((RuntimeException) exc);
        }
        writeString(exc.getMessage());
        if (i12 != EX_PARCELABLE) {
            return;
        }
        writeParcelable((Parcelable) exc);
    }

    protected abstract void writeFloat(float f11);

    public void writeFloat(float f11, int i11) {
        setOutputField(i11);
        writeFloat(f11);
    }

    public void writeFloatArray(float[] fArr, int i11) {
        setOutputField(i11);
        writeFloatArray(fArr);
    }

    protected abstract void writeInt(int i11);

    public void writeInt(int i11, int i12) {
        setOutputField(i12);
        writeInt(i11);
    }

    public void writeIntArray(int[] iArr, int i11) {
        setOutputField(i11);
        writeIntArray(iArr);
    }

    public <T> void writeList(List<T> list, int i11) {
        writeCollection(list, i11);
    }

    protected abstract void writeLong(long j11);

    public void writeLong(long j11, int i11) {
        setOutputField(i11);
        writeLong(j11);
    }

    public void writeLongArray(long[] jArr, int i11) {
        setOutputField(i11);
        writeLongArray(jArr);
    }

    public <K, V> void writeMap(Map<K, V> map, int i11) {
        setOutputField(i11);
        if (map == null) {
            writeInt(-1);
            return;
        }
        int size = map.size();
        writeInt(size);
        if (size == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            arrayList.add(entry.getKey());
            arrayList2.add(entry.getValue());
        }
        writeCollection(arrayList);
        writeCollection(arrayList2);
    }

    protected void writeNoException() {
        writeInt(0);
    }

    protected abstract void writeParcelable(Parcelable parcelable);

    public void writeParcelable(Parcelable parcelable, int i11) {
        setOutputField(i11);
        writeParcelable(parcelable);
    }

    public void writeSerializable(Serializable serializable, int i11) {
        setOutputField(i11);
        writeSerializable(serializable);
    }

    public <T> void writeSet(Set<T> set, int i11) {
        writeCollection(set, i11);
    }

    @RequiresApi(api = 21)
    public void writeSize(Size size, int i11) {
        setOutputField(i11);
        writeBoolean(size != null);
        if (size != null) {
            writeInt(size.getWidth());
            writeInt(size.getHeight());
        }
    }

    @RequiresApi(api = 21)
    public void writeSizeF(SizeF sizeF, int i11) {
        setOutputField(i11);
        writeBoolean(sizeF != null);
        if (sizeF != null) {
            writeFloat(sizeF.getWidth());
            writeFloat(sizeF.getHeight());
        }
    }

    public void writeSparseBooleanArray(SparseBooleanArray sparseBooleanArray, int i11) {
        setOutputField(i11);
        if (sparseBooleanArray == null) {
            writeInt(-1);
            return;
        }
        int size = sparseBooleanArray.size();
        writeInt(size);
        for (int i12 = 0; i12 < size; i12++) {
            writeInt(sparseBooleanArray.keyAt(i12));
            writeBoolean(sparseBooleanArray.valueAt(i12));
        }
    }

    protected abstract void writeString(String str);

    public void writeString(String str, int i11) {
        setOutputField(i11);
        writeString(str);
    }

    protected abstract void writeStrongBinder(IBinder iBinder);

    public void writeStrongBinder(IBinder iBinder, int i11) {
        setOutputField(i11);
        writeStrongBinder(iBinder);
    }

    protected abstract void writeStrongInterface(IInterface iInterface);

    public void writeStrongInterface(IInterface iInterface, int i11) {
        setOutputField(i11);
        writeStrongInterface(iInterface);
    }

    protected <T extends VersionedParcelable> void writeToParcel(T t11, VersionedParcel versionedParcel) {
        try {
            getWriteMethod(t11.getClass()).invoke(null, t11, versionedParcel);
        } catch (ClassNotFoundException e11) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e11);
        } catch (IllegalAccessException e12) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e12);
        } catch (NoSuchMethodException e13) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e13);
        } catch (InvocationTargetException e14) {
            if (!(e14.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e14);
            }
            throw ((RuntimeException) e14.getCause());
        }
    }

    public void writeVersionedParcelable(VersionedParcelable versionedParcelable, int i11) {
        setOutputField(i11);
        writeVersionedParcelable(versionedParcelable);
    }

    private <T> void writeCollection(Collection<T> collection) {
        if (collection == null) {
            writeInt(-1);
        }
        int size = collection.size();
        writeInt(size);
        if (size > 0) {
            int type = getType(collection.iterator().next());
            writeInt(type);
            switch (type) {
                case 1:
                    Iterator<T> it = collection.iterator();
                    while (it.hasNext()) {
                        writeVersionedParcelable((VersionedParcelable) it.next());
                    }
                    break;
                case 2:
                    Iterator<T> it2 = collection.iterator();
                    while (it2.hasNext()) {
                        writeParcelable((Parcelable) it2.next());
                    }
                    break;
                case 3:
                    Iterator<T> it3 = collection.iterator();
                    while (it3.hasNext()) {
                        writeSerializable((Serializable) it3.next());
                    }
                    break;
                case 4:
                    Iterator<T> it4 = collection.iterator();
                    while (it4.hasNext()) {
                        writeString((String) it4.next());
                    }
                    break;
                case 5:
                    Iterator<T> it5 = collection.iterator();
                    while (it5.hasNext()) {
                        writeStrongBinder((IBinder) it5.next());
                    }
                    break;
                case 7:
                    Iterator<T> it6 = collection.iterator();
                    while (it6.hasNext()) {
                        writeInt(((Integer) it6.next()).intValue());
                    }
                    break;
                case 8:
                    Iterator<T> it7 = collection.iterator();
                    while (it7.hasNext()) {
                        writeFloat(((Float) it7.next()).floatValue());
                    }
                    break;
            }
        }
    }

    private void writeSerializable(Serializable serializable) {
        if (serializable == null) {
            writeString(null);
            return;
        }
        String name = serializable.getClass().getName();
        writeString(name);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(serializable);
            objectOutputStream.close();
            writeByteArray(byteArrayOutputStream.toByteArray());
        } catch (IOException e11) {
            throw new RuntimeException("VersionedParcelable encountered IOException writing serializable object (name = " + name + ")", e11);
        }
    }

    protected <T> T[] readArray(T[] tArr) {
        int i11 = readInt();
        if (i11 < 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i11);
        if (i11 != 0) {
            int i12 = readInt();
            if (i11 < 0) {
                return null;
            }
            if (i12 == 1) {
                while (i11 > 0) {
                    arrayList.add(readVersionedParcelable());
                    i11--;
                }
            } else if (i12 == 2) {
                while (i11 > 0) {
                    arrayList.add(readParcelable());
                    i11--;
                }
            } else if (i12 == 3) {
                while (i11 > 0) {
                    arrayList.add(readSerializable());
                    i11--;
                }
            } else if (i12 == 4) {
                while (i11 > 0) {
                    arrayList.add(readString());
                    i11--;
                }
            } else if (i12 == 5) {
                while (i11 > 0) {
                    arrayList.add(readStrongBinder());
                    i11--;
                }
            }
        }
        return (T[]) arrayList.toArray(tArr);
    }

    protected boolean[] readBooleanArray() {
        int i11 = readInt();
        if (i11 < 0) {
            return null;
        }
        boolean[] zArr = new boolean[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            zArr[i12] = readInt() != 0;
        }
        return zArr;
    }

    protected double[] readDoubleArray() {
        int i11 = readInt();
        if (i11 < 0) {
            return null;
        }
        double[] dArr = new double[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            dArr[i12] = readDouble();
        }
        return dArr;
    }

    protected float[] readFloatArray() {
        int i11 = readInt();
        if (i11 < 0) {
            return null;
        }
        float[] fArr = new float[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            fArr[i12] = readFloat();
        }
        return fArr;
    }

    protected int[] readIntArray() {
        int i11 = readInt();
        if (i11 < 0) {
            return null;
        }
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i12] = readInt();
        }
        return iArr;
    }

    protected long[] readLongArray() {
        int i11 = readInt();
        if (i11 < 0) {
            return null;
        }
        long[] jArr = new long[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            jArr[i12] = readLong();
        }
        return jArr;
    }

    protected <T extends VersionedParcelable> T readVersionedParcelable() {
        String string = readString();
        if (string == null) {
            return null;
        }
        return (T) readFromParcel(string, createSubParcel());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected <T> void writeArray(T[] tArr) {
        if (tArr == 0) {
            writeInt(-1);
            return;
        }
        int length = tArr.length;
        writeInt(length);
        if (length > 0) {
            int i11 = 0;
            int type = getType(tArr[0]);
            writeInt(type);
            if (type == 1) {
                while (i11 < length) {
                    writeVersionedParcelable((VersionedParcelable) tArr[i11]);
                    i11++;
                }
                return;
            }
            if (type == 2) {
                while (i11 < length) {
                    writeParcelable((Parcelable) tArr[i11]);
                    i11++;
                }
                return;
            }
            if (type == 3) {
                while (i11 < length) {
                    writeSerializable((Serializable) tArr[i11]);
                    i11++;
                }
            } else if (type == 4) {
                while (i11 < length) {
                    writeString((String) tArr[i11]);
                    i11++;
                }
            } else {
                if (type != 5) {
                    return;
                }
                while (i11 < length) {
                    writeStrongBinder((IBinder) tArr[i11]);
                    i11++;
                }
            }
        }
    }

    protected void writeBooleanArray(boolean[] zArr) {
        if (zArr != null) {
            writeInt(zArr.length);
            for (boolean z11 : zArr) {
                writeInt(z11 ? 1 : 0);
            }
            return;
        }
        writeInt(-1);
    }

    public void writeByteArray(byte[] bArr, int i11, int i12, int i13) {
        setOutputField(i13);
        writeByteArray(bArr, i11, i12);
    }

    protected void writeDoubleArray(double[] dArr) {
        if (dArr != null) {
            writeInt(dArr.length);
            for (double d11 : dArr) {
                writeDouble(d11);
            }
            return;
        }
        writeInt(-1);
    }

    protected void writeFloatArray(float[] fArr) {
        if (fArr != null) {
            writeInt(fArr.length);
            for (float f11 : fArr) {
                writeFloat(f11);
            }
            return;
        }
        writeInt(-1);
    }

    protected void writeIntArray(int[] iArr) {
        if (iArr != null) {
            writeInt(iArr.length);
            for (int i11 : iArr) {
                writeInt(i11);
            }
            return;
        }
        writeInt(-1);
    }

    protected void writeLongArray(long[] jArr) {
        if (jArr != null) {
            writeInt(jArr.length);
            for (long j11 : jArr) {
                writeLong(j11);
            }
            return;
        }
        writeInt(-1);
    }

    protected void writeVersionedParcelable(VersionedParcelable versionedParcelable) {
        if (versionedParcelable == null) {
            writeString(null);
            return;
        }
        writeVersionedParcelableCreator(versionedParcelable);
        VersionedParcel versionedParcelCreateSubParcel = createSubParcel();
        writeToParcel(versionedParcelable, versionedParcelCreateSubParcel);
        versionedParcelCreateSubParcel.closeField();
    }

    private Exception readException(int i11, String str) {
        return createException(i11, str);
    }

    public void setSerializationFlags(boolean z11, boolean z12) {
    }
}
