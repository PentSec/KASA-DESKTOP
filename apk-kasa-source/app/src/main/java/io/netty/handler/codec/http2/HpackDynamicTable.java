package io.netty.handler.codec.http2;

/* JADX INFO: loaded from: classes7.dex */
final class HpackDynamicTable {
    private long capacity = -1;
    int head;
    HpackHeaderField[] hpackHeaderFields;
    private long size;
    int tail;

    HpackDynamicTable(long j11) {
        setCapacity(j11);
    }

    public void add(HpackHeaderField hpackHeaderField) {
        long j11;
        long size = hpackHeaderField.size();
        if (size > this.capacity) {
            clear();
            return;
        }
        while (true) {
            long j12 = this.capacity;
            j11 = this.size;
            if (j12 - j11 >= size) {
                break;
            } else {
                remove();
            }
        }
        HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
        int i11 = this.head;
        this.head = i11 + 1;
        hpackHeaderFieldArr[i11] = hpackHeaderField;
        this.size = j11 + ((long) hpackHeaderField.size());
        if (this.head == this.hpackHeaderFields.length) {
            this.head = 0;
        }
    }

    public long capacity() {
        return this.capacity;
    }

    public void clear() {
        while (true) {
            int i11 = this.tail;
            if (i11 == this.head) {
                this.head = 0;
                this.tail = 0;
                this.size = 0L;
                return;
            } else {
                HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
                int i12 = i11 + 1;
                this.tail = i12;
                hpackHeaderFieldArr[i11] = null;
                if (i12 == hpackHeaderFieldArr.length) {
                    this.tail = 0;
                }
            }
        }
    }

    public HpackHeaderField getEntry(int i11) {
        if (i11 > 0 && i11 <= length()) {
            int i12 = this.head - i11;
            if (i12 >= 0) {
                return this.hpackHeaderFields[i12];
            }
            HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
            return hpackHeaderFieldArr[i12 + hpackHeaderFieldArr.length];
        }
        throw new IndexOutOfBoundsException("Index " + i11 + " out of bounds for length " + length());
    }

    public int length() {
        int i11 = this.head;
        int i12 = this.tail;
        return i11 < i12 ? (this.hpackHeaderFields.length - i12) + i11 : i11 - i12;
    }

    public HpackHeaderField remove() {
        HpackHeaderField hpackHeaderField = this.hpackHeaderFields[this.tail];
        if (hpackHeaderField == null) {
            return null;
        }
        this.size -= (long) hpackHeaderField.size();
        HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
        int i11 = this.tail;
        int i12 = i11 + 1;
        this.tail = i12;
        hpackHeaderFieldArr[i11] = null;
        if (i12 == hpackHeaderFieldArr.length) {
            this.tail = 0;
        }
        return hpackHeaderField;
    }

    public void setCapacity(long j11) {
        if (j11 < 0 || j11 > 4294967295L) {
            throw new IllegalArgumentException("capacity is invalid: " + j11);
        }
        if (this.capacity == j11) {
            return;
        }
        this.capacity = j11;
        if (j11 == 0) {
            clear();
        } else {
            while (this.size > j11) {
                remove();
            }
        }
        int i11 = (int) (j11 / 32);
        if (j11 % 32 != 0) {
            i11++;
        }
        HpackHeaderField[] hpackHeaderFieldArr = this.hpackHeaderFields;
        if (hpackHeaderFieldArr == null || hpackHeaderFieldArr.length != i11) {
            HpackHeaderField[] hpackHeaderFieldArr2 = new HpackHeaderField[i11];
            int length = length();
            int i12 = this.tail;
            for (int i13 = 0; i13 < length; i13++) {
                HpackHeaderField[] hpackHeaderFieldArr3 = this.hpackHeaderFields;
                int i14 = i12 + 1;
                hpackHeaderFieldArr2[i13] = hpackHeaderFieldArr3[i12];
                i12 = i14 == hpackHeaderFieldArr3.length ? 0 : i14;
            }
            this.tail = 0;
            this.head = 0 + length;
            this.hpackHeaderFields = hpackHeaderFieldArr2;
        }
    }

    public long size() {
        return this.size;
    }
}
