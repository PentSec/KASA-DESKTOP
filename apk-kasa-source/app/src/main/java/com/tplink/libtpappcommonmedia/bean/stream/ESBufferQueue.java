package com.tplink.libtpappcommonmedia.bean.stream;

import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.stream.ESBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ESBufferQueue<T extends ESBuffer> {
    private static final int AUDIO = 1;
    private static final long MIN_PTS_OFFSET = 1000000;
    private static final int VIDEO = 0;
    private final Object LOCK;
    private final List<T> elements;
    private boolean flush;
    private final long[] interval;
    private final long[] lastPts;
    private final long[] lastUnadjustedPts;
    private int lockCount;
    private final boolean[] needToAdjust;

    public ESBufferQueue() {
        this(0);
    }

    private void clearElements() {
        this.elements.clear();
        this.flush = false;
    }

    private void insertLastElement(T buffer) {
        if (!this.elements.isEmpty()) {
            List<T> list = this.elements;
            buffer.setPtsUs(list.get(list.size() - 1).getPtsUs());
        }
        this.elements.add(buffer);
        if (this.elements.size() > this.lockCount) {
            this.flush = true;
        }
    }

    private void insertPacket(T buffer) {
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= this.elements.size()) {
                break;
            }
            if (buffer.getPtsUs() < this.elements.get(i11).getPtsUs()) {
                this.elements.add(i11, buffer);
                z11 = true;
                break;
            }
            i11++;
        }
        if (!z11) {
            this.elements.add(buffer);
        }
        if (this.elements.size() > this.lockCount) {
            this.flush = true;
        }
    }

    private void resetStatus() {
        clearElements();
        Arrays.fill(this.needToAdjust, false);
        Arrays.fill(this.interval, 0L);
        Arrays.fill(this.lastPts, 0L);
        Arrays.fill(this.lastUnadjustedPts, 0L);
    }

    public void clear() {
        synchronized (this.LOCK) {
            resetStatus();
        }
    }

    public void drain() {
        synchronized (this.LOCK) {
            this.flush = true;
        }
    }

    public List<T> flushAll() {
        ArrayList arrayList;
        synchronized (this.LOCK) {
            arrayList = new ArrayList(this.elements);
            clearElements();
        }
        return arrayList;
    }

    public void notifyLock(int lockNumber) {
        synchronized (this.LOCK) {
            this.lockCount = lockNumber;
        }
    }

    public void offer(@NonNull T buffer) {
        synchronized (this.LOCK) {
            if (buffer.isLastElement()) {
                insertLastElement(buffer);
                return;
            }
            if (buffer.isVideo()) {
                long jAbs = Math.abs(buffer.getPtsUs() - this.lastUnadjustedPts[0]);
                if (this.lastUnadjustedPts[0] > 0 && jAbs > MIN_PTS_OFFSET) {
                    this.needToAdjust[0] = true;
                }
                if (!this.flush && this.needToAdjust[0]) {
                    resetStatus();
                    return;
                }
                boolean[] zArr = this.needToAdjust;
                if (zArr[0]) {
                    zArr[0] = false;
                    this.interval[0] = buffer.getPtsUs() - this.lastPts[0];
                }
                this.lastUnadjustedPts[0] = buffer.getPtsUs();
                buffer.setPtsUs(buffer.getPtsUs() - this.interval[0]);
                this.lastPts[0] = buffer.getPtsUs();
                insertPacket(buffer);
            } else {
                long jAbs2 = Math.abs(buffer.getPtsUs() - this.lastUnadjustedPts[1]);
                if (this.lastUnadjustedPts[1] > 0 && jAbs2 > MIN_PTS_OFFSET) {
                    this.needToAdjust[1] = true;
                }
                if (!this.flush && this.needToAdjust[1]) {
                    resetStatus();
                    return;
                }
                boolean[] zArr2 = this.needToAdjust;
                if (zArr2[1]) {
                    zArr2[1] = false;
                    this.interval[1] = buffer.getPtsUs() - this.lastPts[1];
                }
                this.lastUnadjustedPts[1] = buffer.getPtsUs();
                buffer.setPtsUs(buffer.getPtsUs() - this.interval[1]);
                this.lastPts[1] = buffer.getPtsUs();
                insertPacket(buffer);
            }
        }
    }

    public int size() {
        return this.elements.size();
    }

    public T take() {
        synchronized (this.LOCK) {
            if (this.elements.size() > (this.flush ? 0 : this.lockCount)) {
                return this.elements.remove(0);
            }
            return null;
        }
    }

    public ESBufferQueue(int lockSize) {
        this.elements = new ArrayList();
        this.LOCK = new Object();
        this.needToAdjust = new boolean[2];
        this.interval = new long[2];
        this.lastPts = new long[2];
        this.lastUnadjustedPts = new long[2];
        resetStatus();
        this.lockCount = lockSize;
    }
}
