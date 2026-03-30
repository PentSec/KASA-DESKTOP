package f3;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MediaChunkIterator.java */
/* JADX INFO: loaded from: classes.dex */
public interface e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f75644a = new a();

    /* JADX INFO: compiled from: MediaChunkIterator.java */
    class a implements e {
        a() {
        }

        @Override // f3.e
        public long a() {
            throw new NoSuchElementException();
        }

        @Override // f3.e
        public long b() {
            throw new NoSuchElementException();
        }

        @Override // f3.e
        public boolean next() {
            return false;
        }
    }

    long a();

    long b();

    boolean next();
}
