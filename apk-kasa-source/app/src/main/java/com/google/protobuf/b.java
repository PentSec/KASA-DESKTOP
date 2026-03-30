package com.google.protobuf;

import com.google.protobuf.ByteString;
import com.google.protobuf.b;
import com.google.protobuf.b.a;
import com.google.protobuf.f0;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b<MessageType extends b<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements f0 {
    protected int memoizedHashCode = 0;

    @Deprecated
    protected static <T> void addAll(Iterable<T> iterable, Collection<? super T> collection) {
        a.d(iterable, (List) collection);
    }

    protected static void checkByteStringIsUtf8(ByteString byteString) throws IllegalArgumentException {
        if (!byteString.isValidUtf8()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    private String getSerializingExceptionMessage(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    int getMemoizedSerializedSize() {
        throw new UnsupportedOperationException();
    }

    UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException(this);
    }

    void setMemoizedSerializedSize(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.f0
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            CodedOutputStream codedOutputStreamA0 = CodedOutputStream.a0(bArr);
            writeTo(codedOutputStreamA0);
            codedOutputStreamA0.d();
            return bArr;
        } catch (IOException e11) {
            throw new RuntimeException(getSerializingExceptionMessage("byte array"), e11);
        }
    }

    @Override // com.google.protobuf.f0
    public ByteString toByteString() {
        try {
            ByteString.e eVarNewCodedBuilder = ByteString.newCodedBuilder(getSerializedSize());
            writeTo(eVarNewCodedBuilder.b());
            return eVarNewCodedBuilder.a();
        } catch (IOException e11) {
            throw new RuntimeException(getSerializingExceptionMessage("ByteString"), e11);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        CodedOutputStream codedOutputStreamZ = CodedOutputStream.Z(outputStream, CodedOutputStream.G(CodedOutputStream.I(serializedSize) + serializedSize));
        codedOutputStreamZ.E0(serializedSize);
        writeTo(codedOutputStreamZ);
        codedOutputStreamZ.W();
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        CodedOutputStream codedOutputStreamZ = CodedOutputStream.Z(outputStream, CodedOutputStream.G(getSerializedSize()));
        writeTo(codedOutputStreamZ);
        codedOutputStreamZ.W();
    }

    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class a<MessageType extends b<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements f0.a {
        protected static <T> void d(Iterable<T> iterable, List<? super T> list) {
            w.a(iterable);
            if (!(iterable instanceof a0)) {
                if (iterable instanceof n0) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    e(iterable, list);
                    return;
                }
            }
            List<?> listG = ((a0) iterable).G();
            a0 a0Var = (a0) list;
            int size = list.size();
            for (Object obj : listG) {
                if (obj == null) {
                    String str = "Element at index " + (a0Var.size() - size) + " is null.";
                    for (int size2 = a0Var.size() - 1; size2 >= size; size2--) {
                        a0Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof ByteString) {
                    a0Var.d((ByteString) obj);
                } else {
                    a0Var.add((String) obj);
                }
            }
        }

        private static <T> void e(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T t11 : iterable) {
                if (t11 == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t11);
            }
        }

        private String f(String str) {
            return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
        }

        public BuilderType g(ByteString byteString, s sVar) throws InvalidProtocolBufferException {
            try {
                k kVarNewCodedInput = byteString.newCodedInput();
                w(kVarNewCodedInput, sVar);
                kVarNewCodedInput.a(0);
                return this;
            } catch (InvalidProtocolBufferException e11) {
                throw e11;
            } catch (IOException e12) {
                throw new RuntimeException(f("ByteString"), e12);
            }
        }

        public abstract BuilderType h(k kVar) throws IOException;

        /* JADX INFO: renamed from: j */
        public abstract BuilderType w(k kVar, s sVar) throws IOException;

        public BuilderType k(byte[] bArr) throws InvalidProtocolBufferException {
            return (BuilderType) m(bArr, 0, bArr.length);
        }

        public BuilderType m(byte[] bArr, int i11, int i12) throws InvalidProtocolBufferException {
            try {
                k kVarK = k.k(bArr, i11, i12);
                h(kVarK);
                kVarK.a(0);
                return this;
            } catch (InvalidProtocolBufferException e11) {
                throw e11;
            } catch (IOException e12) {
                throw new RuntimeException(f("byte array"), e12);
            }
        }

        public BuilderType n(byte[] bArr, int i11, int i12, s sVar) throws InvalidProtocolBufferException {
            try {
                k kVarK = k.k(bArr, i11, i12);
                w(kVarK, sVar);
                kVarK.a(0);
                return this;
            } catch (InvalidProtocolBufferException e11) {
                throw e11;
            } catch (IOException e12) {
                throw new RuntimeException(f("byte array"), e12);
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractMessageLite.java */
        static final class C0173a extends FilterInputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f8946a;

            C0173a(InputStream inputStream, int i11) {
                super(inputStream);
                this.f8946a = i11;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() throws IOException {
                return Math.min(super.available(), this.f8946a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f8946a <= 0) {
                    return -1;
                }
                int i11 = super.read();
                if (i11 >= 0) {
                    this.f8946a--;
                }
                return i11;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j11) throws IOException {
                long jSkip = super.skip(Math.min(j11, this.f8946a));
                if (jSkip >= 0) {
                    this.f8946a = (int) (((long) this.f8946a) - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i11, int i12) throws IOException {
                int i13 = this.f8946a;
                if (i13 <= 0) {
                    return -1;
                }
                int i14 = super.read(bArr, i11, Math.min(i12, i13));
                if (i14 >= 0) {
                    this.f8946a -= i14;
                }
                return i14;
            }
        }
    }

    protected static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        a.d(iterable, list);
    }
}
