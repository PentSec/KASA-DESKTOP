package com.google.gson.internal;

import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: Streams.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h {
    public static com.google.gson.h a(JsonReader jsonReader) throws JsonParseException {
        boolean z11;
        try {
            try {
                jsonReader.peek();
                z11 = false;
                try {
                    return TypeAdapters.X.read(jsonReader);
                } catch (EOFException e11) {
                    e = e11;
                    if (z11) {
                        return com.google.gson.i.f8113a;
                    }
                    throw new JsonSyntaxException(e);
                }
            } catch (MalformedJsonException e12) {
                throw new JsonSyntaxException(e12);
            } catch (IOException e13) {
                throw new JsonIOException(e13);
            } catch (NumberFormatException e14) {
                throw new JsonSyntaxException(e14);
            }
        } catch (EOFException e15) {
            e = e15;
            z11 = true;
        }
    }

    public static void b(com.google.gson.h hVar, JsonWriter jsonWriter) throws IOException {
        TypeAdapters.X.write(jsonWriter, hVar);
    }

    public static Writer c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }

    /* JADX INFO: compiled from: Streams.java */
    private static final class a extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Appendable f8303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0167a f8304b = new C0167a();

        /* JADX INFO: renamed from: com.google.gson.internal.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Streams.java */
        static class C0167a implements CharSequence {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            char[] f8305a;

            C0167a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i11) {
                return this.f8305a[i11];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f8305a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i11, int i12) {
                return new String(this.f8305a, i11, i12 - i11);
            }
        }

        a(Appendable appendable) {
            this.f8303a = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i11, int i12) throws IOException {
            C0167a c0167a = this.f8304b;
            c0167a.f8305a = cArr;
            this.f8303a.append(c0167a, i11, i12 + i11);
        }

        @Override // java.io.Writer
        public void write(int i11) throws IOException {
            this.f8303a.append((char) i11);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }
}
