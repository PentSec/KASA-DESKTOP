package io.netty.handler.codec.spdy;

import io.netty.channel.ChannelPromise;
import io.netty.util.internal.PlatformDependent;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
final class SpdySession {
    private final AtomicInteger receiveWindowSize;
    private final AtomicInteger sendWindowSize;
    private final AtomicInteger activeLocalStreams = new AtomicInteger();
    private final AtomicInteger activeRemoteStreams = new AtomicInteger();
    private final Map<Integer, StreamState> activeStreams = PlatformDependent.newConcurrentHashMap();
    private final StreamComparator streamComparator = new StreamComparator();

    public static final class PendingWrite {
        final ChannelPromise promise;
        final SpdyDataFrame spdyDataFrame;

        PendingWrite(SpdyDataFrame spdyDataFrame, ChannelPromise channelPromise) {
            this.spdyDataFrame = spdyDataFrame;
            this.promise = channelPromise;
        }

        void fail(Throwable th2) {
            this.spdyDataFrame.release();
            this.promise.setFailure(th2);
        }
    }

    private final class StreamComparator implements Comparator<Integer> {
        StreamComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Integer num, Integer num2) {
            int priority = ((StreamState) SpdySession.this.activeStreams.get(num)).getPriority() - ((StreamState) SpdySession.this.activeStreams.get(num2)).getPriority();
            return priority != 0 ? priority : num.intValue() - num2.intValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class StreamState {
        private boolean localSideClosed;
        private final Queue<PendingWrite> pendingWriteQueue = new ConcurrentLinkedQueue();
        private final byte priority;
        private final AtomicInteger receiveWindowSize;
        private int receiveWindowSizeLowerBound;
        private boolean receivedReply;
        private boolean remoteSideClosed;
        private final AtomicInteger sendWindowSize;

        StreamState(byte b11, boolean z11, boolean z12, int i11, int i12) {
            this.priority = b11;
            this.remoteSideClosed = z11;
            this.localSideClosed = z12;
            this.sendWindowSize = new AtomicInteger(i11);
            this.receiveWindowSize = new AtomicInteger(i12);
        }

        void clearPendingWrites(Throwable th2) {
            while (true) {
                PendingWrite pendingWritePoll = this.pendingWriteQueue.poll();
                if (pendingWritePoll == null) {
                    return;
                } else {
                    pendingWritePoll.fail(th2);
                }
            }
        }

        void closeLocalSide() {
            this.localSideClosed = true;
        }

        void closeRemoteSide() {
            this.remoteSideClosed = true;
        }

        PendingWrite getPendingWrite() {
            return this.pendingWriteQueue.peek();
        }

        byte getPriority() {
            return this.priority;
        }

        int getReceiveWindowSizeLowerBound() {
            return this.receiveWindowSizeLowerBound;
        }

        int getSendWindowSize() {
            return this.sendWindowSize.get();
        }

        boolean hasReceivedReply() {
            return this.receivedReply;
        }

        boolean isLocalSideClosed() {
            return this.localSideClosed;
        }

        boolean isRemoteSideClosed() {
            return this.remoteSideClosed;
        }

        boolean putPendingWrite(PendingWrite pendingWrite) {
            return this.pendingWriteQueue.offer(pendingWrite);
        }

        void receivedReply() {
            this.receivedReply = true;
        }

        PendingWrite removePendingWrite() {
            return this.pendingWriteQueue.poll();
        }

        void setReceiveWindowSizeLowerBound(int i11) {
            this.receiveWindowSizeLowerBound = i11;
        }

        int updateReceiveWindowSize(int i11) {
            return this.receiveWindowSize.addAndGet(i11);
        }

        int updateSendWindowSize(int i11) {
            return this.sendWindowSize.addAndGet(i11);
        }
    }

    SpdySession(int i11, int i12) {
        this.sendWindowSize = new AtomicInteger(i11);
        this.receiveWindowSize = new AtomicInteger(i12);
    }

    private StreamState removeActiveStream(int i11, boolean z11) {
        StreamState streamStateRemove = this.activeStreams.remove(Integer.valueOf(i11));
        if (streamStateRemove != null) {
            if (z11) {
                this.activeRemoteStreams.decrementAndGet();
            } else {
                this.activeLocalStreams.decrementAndGet();
            }
        }
        return streamStateRemove;
    }

    void acceptStream(int i11, byte b11, boolean z11, boolean z12, int i12, int i13, boolean z13) {
        if (!(z11 && z12) && this.activeStreams.put(Integer.valueOf(i11), new StreamState(b11, z11, z12, i12, i13)) == null) {
            if (z13) {
                this.activeRemoteStreams.incrementAndGet();
            } else {
                this.activeLocalStreams.incrementAndGet();
            }
        }
    }

    Map<Integer, StreamState> activeStreams() {
        TreeMap treeMap = new TreeMap(this.streamComparator);
        treeMap.putAll(this.activeStreams);
        return treeMap;
    }

    void closeLocalSide(int i11, boolean z11) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i11));
        if (streamState != null) {
            streamState.closeLocalSide();
            if (streamState.isRemoteSideClosed()) {
                removeActiveStream(i11, z11);
            }
        }
    }

    void closeRemoteSide(int i11, boolean z11) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i11));
        if (streamState != null) {
            streamState.closeRemoteSide();
            if (streamState.isLocalSideClosed()) {
                removeActiveStream(i11, z11);
            }
        }
    }

    PendingWrite getPendingWrite(int i11) {
        PendingWrite pendingWrite;
        if (i11 != 0) {
            StreamState streamState = this.activeStreams.get(Integer.valueOf(i11));
            if (streamState != null) {
                return streamState.getPendingWrite();
            }
            return null;
        }
        Iterator<Map.Entry<Integer, StreamState>> it = activeStreams().entrySet().iterator();
        while (it.hasNext()) {
            StreamState value = it.next().getValue();
            if (value.getSendWindowSize() > 0 && (pendingWrite = value.getPendingWrite()) != null) {
                return pendingWrite;
            }
        }
        return null;
    }

    int getReceiveWindowSizeLowerBound(int i11) {
        StreamState streamState;
        if (i11 == 0 || (streamState = this.activeStreams.get(Integer.valueOf(i11))) == null) {
            return 0;
        }
        return streamState.getReceiveWindowSizeLowerBound();
    }

    int getSendWindowSize(int i11) {
        if (i11 == 0) {
            return this.sendWindowSize.get();
        }
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i11));
        if (streamState != null) {
            return streamState.getSendWindowSize();
        }
        return -1;
    }

    boolean hasReceivedReply(int i11) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i11));
        return streamState != null && streamState.hasReceivedReply();
    }

    boolean isActiveStream(int i11) {
        return this.activeStreams.containsKey(Integer.valueOf(i11));
    }

    boolean isLocalSideClosed(int i11) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i11));
        return streamState == null || streamState.isLocalSideClosed();
    }

    boolean isRemoteSideClosed(int i11) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i11));
        return streamState == null || streamState.isRemoteSideClosed();
    }

    boolean noActiveStreams() {
        return this.activeStreams.isEmpty();
    }

    int numActiveStreams(boolean z11) {
        return z11 ? this.activeRemoteStreams.get() : this.activeLocalStreams.get();
    }

    boolean putPendingWrite(int i11, PendingWrite pendingWrite) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i11));
        return streamState != null && streamState.putPendingWrite(pendingWrite);
    }

    void receivedReply(int i11) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i11));
        if (streamState != null) {
            streamState.receivedReply();
        }
    }

    PendingWrite removePendingWrite(int i11) {
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i11));
        if (streamState != null) {
            return streamState.removePendingWrite();
        }
        return null;
    }

    void removeStream(int i11, Throwable th2, boolean z11) {
        StreamState streamStateRemoveActiveStream = removeActiveStream(i11, z11);
        if (streamStateRemoveActiveStream != null) {
            streamStateRemoveActiveStream.clearPendingWrites(th2);
        }
    }

    void updateAllReceiveWindowSizes(int i11) {
        for (StreamState streamState : this.activeStreams.values()) {
            streamState.updateReceiveWindowSize(i11);
            if (i11 < 0) {
                streamState.setReceiveWindowSizeLowerBound(i11);
            }
        }
    }

    void updateAllSendWindowSizes(int i11) {
        Iterator<StreamState> it = this.activeStreams.values().iterator();
        while (it.hasNext()) {
            it.next().updateSendWindowSize(i11);
        }
    }

    int updateReceiveWindowSize(int i11, int i12) {
        if (i11 == 0) {
            return this.receiveWindowSize.addAndGet(i12);
        }
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i11));
        if (streamState == null) {
            return -1;
        }
        if (i12 > 0) {
            streamState.setReceiveWindowSizeLowerBound(0);
        }
        return streamState.updateReceiveWindowSize(i12);
    }

    int updateSendWindowSize(int i11, int i12) {
        if (i11 == 0) {
            return this.sendWindowSize.addAndGet(i12);
        }
        StreamState streamState = this.activeStreams.get(Integer.valueOf(i11));
        if (streamState != null) {
            return streamState.updateSendWindowSize(i12);
        }
        return -1;
    }
}
