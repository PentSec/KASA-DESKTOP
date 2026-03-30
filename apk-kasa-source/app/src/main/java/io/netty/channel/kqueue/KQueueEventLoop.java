package io.netty.channel.kqueue;

import io.netty.channel.EventLoopGroup;
import io.netty.channel.EventLoopTaskQueueFactory;
import io.netty.channel.SelectStrategy;
import io.netty.channel.SingleThreadEventLoop;
import io.netty.channel.kqueue.AbstractKQueueChannel;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.IovArray;
import io.netty.util.IntSupplier;
import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.concurrent.RejectedExecutionHandler;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
final class KQueueEventLoop extends SingleThreadEventLoop {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int KQUEUE_WAKE_UP_IDENT = 0;
    private final boolean allowGrowing;
    private final KQueueEventArray changeList;
    private final IntObjectMap<AbstractKQueueChannel> channels;
    private final KQueueEventArray eventList;
    private volatile int ioRatio;
    private final IovArray iovArray;
    private final FileDescriptor kqueueFd;
    private final IntSupplier selectNowSupplier;
    private final SelectStrategy selectStrategy;
    private volatile int wakenUp;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) KQueueEventLoop.class);
    private static final AtomicIntegerFieldUpdater<KQueueEventLoop> WAKEN_UP_UPDATER = AtomicIntegerFieldUpdater.newUpdater(KQueueEventLoop.class, "wakenUp");

    static {
        KQueue.ensureAvailability();
    }

    KQueueEventLoop(EventLoopGroup eventLoopGroup, Executor executor, int i11, SelectStrategy selectStrategy, RejectedExecutionHandler rejectedExecutionHandler, EventLoopTaskQueueFactory eventLoopTaskQueueFactory) {
        super(eventLoopGroup, executor, false, newTaskQueue(eventLoopTaskQueueFactory), newTaskQueue(eventLoopTaskQueueFactory), rejectedExecutionHandler);
        this.iovArray = new IovArray();
        this.selectNowSupplier = new IntSupplier() { // from class: io.netty.channel.kqueue.KQueueEventLoop.1
            @Override // io.netty.util.IntSupplier
            public int get() throws Exception {
                return KQueueEventLoop.this.kqueueWaitNow();
            }
        };
        this.channels = new IntObjectHashMap(4096);
        this.ioRatio = 50;
        this.selectStrategy = (SelectStrategy) ObjectUtil.checkNotNull(selectStrategy, "strategy");
        FileDescriptor fileDescriptorNewKQueue = Native.newKQueue();
        this.kqueueFd = fileDescriptorNewKQueue;
        if (i11 == 0) {
            this.allowGrowing = true;
            i11 = 4096;
        } else {
            this.allowGrowing = false;
        }
        this.changeList = new KQueueEventArray(i11);
        this.eventList = new KQueueEventArray(i11);
        int iKeventAddUserEvent = Native.keventAddUserEvent(fileDescriptorNewKQueue.intValue(), 0);
        if (iKeventAddUserEvent >= 0) {
            return;
        }
        cleanup();
        throw new IllegalStateException("kevent failed to add user event with errno: " + (-iKeventAddUserEvent));
    }

    private void closeAll() {
        try {
            kqueueWaitNow();
        } catch (IOException unused) {
        }
        for (AbstractKQueueChannel abstractKQueueChannel : (AbstractKQueueChannel[]) this.channels.values().toArray(new AbstractKQueueChannel[0])) {
            abstractKQueueChannel.unsafe().close(abstractKQueueChannel.unsafe().voidPromise());
        }
    }

    private static void handleLoopException(Throwable th2) {
        logger.warn("Unexpected exception in the selector loop.", th2);
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException unused) {
        }
    }

    private int kqueueWait(boolean z11) throws IOException {
        if (z11 && hasTasks()) {
            return kqueueWaitNow();
        }
        long jDelayNanos = delayNanos(System.nanoTime());
        int iMin = (int) Math.min(jDelayNanos / 1000000000, 2147483647L);
        return kqueueWait(iMin, (int) Math.min(jDelayNanos - (((long) iMin) * 1000000000), 2147483647L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int kqueueWaitNow() throws IOException {
        return kqueueWait(0, 0);
    }

    private static Queue<Runnable> newTaskQueue(EventLoopTaskQueueFactory eventLoopTaskQueueFactory) {
        return eventLoopTaskQueueFactory == null ? newTaskQueue0(SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS) : eventLoopTaskQueueFactory.newTaskQueue(SingleThreadEventLoop.DEFAULT_MAX_PENDING_TASKS);
    }

    private static Queue<Runnable> newTaskQueue0(int i11) {
        return i11 == Integer.MAX_VALUE ? PlatformDependent.newMpscQueue() : PlatformDependent.newMpscQueue(i11);
    }

    private void processReady(int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            short sFilter = this.eventList.filter(i12);
            short sFlags = this.eventList.flags(i12);
            int iFd = this.eventList.fd(i12);
            if (sFilter != Native.EVFILT_USER && (Native.EV_ERROR & sFlags) == 0) {
                AbstractKQueueChannel abstractKQueueChannel = this.channels.get(iFd);
                if (abstractKQueueChannel == null) {
                    logger.warn("events[{}]=[{}, {}] had no channel!", Integer.valueOf(i12), Integer.valueOf(this.eventList.fd(i12)), Short.valueOf(sFilter));
                } else {
                    AbstractKQueueChannel.AbstractKQueueUnsafe abstractKQueueUnsafe = (AbstractKQueueChannel.AbstractKQueueUnsafe) abstractKQueueChannel.unsafe();
                    if (sFilter == Native.EVFILT_WRITE) {
                        abstractKQueueUnsafe.writeReady();
                    } else if (sFilter == Native.EVFILT_READ) {
                        abstractKQueueUnsafe.readReady(this.eventList.data(i12));
                    } else if (sFilter == Native.EVFILT_SOCK && (this.eventList.fflags(i12) & Native.NOTE_RDHUP) != 0) {
                        abstractKQueueUnsafe.readEOF();
                    }
                    if ((Native.EV_EOF & sFlags) != 0) {
                        abstractKQueueUnsafe.readEOF();
                    }
                }
            }
        }
    }

    void add(AbstractKQueueChannel abstractKQueueChannel) {
        this.channels.put(abstractKQueueChannel.fd().intValue(), abstractKQueueChannel);
    }

    IovArray cleanArray() {
        this.iovArray.clear();
        return this.iovArray;
    }

    @Override // io.netty.util.concurrent.SingleThreadEventExecutor
    protected void cleanup() {
        try {
            try {
                this.kqueueFd.close();
            } catch (IOException e11) {
                logger.warn("Failed to close the kqueue fd.", (Throwable) e11);
            }
        } finally {
            this.changeList.free();
            this.eventList.free();
        }
    }

    void evSet(AbstractKQueueChannel abstractKQueueChannel, short s11, short s12, int i11) {
        this.changeList.evSet(abstractKQueueChannel, s11, s12, i11);
    }

    public int getIoRatio() {
        return this.ioRatio;
    }

    @Override // io.netty.channel.SingleThreadEventLoop
    public int registeredChannels() {
        return this.channels.size();
    }

    void remove(AbstractKQueueChannel abstractKQueueChannel) throws Exception {
        int iIntValue = abstractKQueueChannel.fd().intValue();
        AbstractKQueueChannel abstractKQueueChannelRemove = this.channels.remove(iIntValue);
        if (abstractKQueueChannelRemove != null && abstractKQueueChannelRemove != abstractKQueueChannel) {
            this.channels.put(iIntValue, abstractKQueueChannelRemove);
        } else if (abstractKQueueChannel.isOpen()) {
            abstractKQueueChannel.unregisterFilters();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:55|2|(1:56)(2:4|(2:62|61)(13:57|6|(1:8)|16|17|(2:(2:51|20)|25)(3:26|(2:53|28)|33)|34|(1:38)|49|42|60|(3:58|44|(2:59|46)(1:64))(1:63)|61))|9|(1:11)(1:12)|13|(1:15)|16|17|(0)(0)|34|(2:36|38)|49|42|60|(0)(0)|61) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0091, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0092, code lost:
    
        handleLoopException(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043 A[Catch: all -> 0x007d, TRY_LEAVE, TryCatch #3 {all -> 0x007d, blocks: (B:2:0x0000, B:16:0x002e, B:25:0x003f, B:34:0x006b, B:36:0x006f, B:38:0x0077, B:23:0x003b, B:24:0x003e, B:26:0x0043, B:33:0x005d, B:31:0x004e, B:32:0x005c, B:9:0x0017, B:13:0x0023, B:15:0x002b, B:20:0x0036, B:28:0x0049), top: B:55:0x0000, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0000 A[SYNTHETIC] */
    @Override // io.netty.util.concurrent.SingleThreadEventExecutor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void run() {
        /*
            r7 = this;
        L0:
            io.netty.channel.SelectStrategy r0 = r7.selectStrategy     // Catch: java.lang.Throwable -> L7d
            io.netty.util.IntSupplier r1 = r7.selectNowSupplier     // Catch: java.lang.Throwable -> L7d
            boolean r2 = r7.hasTasks()     // Catch: java.lang.Throwable -> L7d
            int r0 = r0.calculateStrategy(r1, r2)     // Catch: java.lang.Throwable -> L7d
            r1 = -3
            r2 = 0
            if (r0 == r1) goto L17
            r1 = -2
            if (r0 == r1) goto L0
            r1 = -1
            if (r0 == r1) goto L17
            goto L2e
        L17:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater<io.netty.channel.kqueue.KQueueEventLoop> r0 = io.netty.channel.kqueue.KQueueEventLoop.WAKEN_UP_UPDATER     // Catch: java.lang.Throwable -> L7d
            int r0 = r0.getAndSet(r7, r2)     // Catch: java.lang.Throwable -> L7d
            r1 = 1
            if (r0 != r1) goto L22
            r0 = r1
            goto L23
        L22:
            r0 = r2
        L23:
            int r0 = r7.kqueueWait(r0)     // Catch: java.lang.Throwable -> L7d
            int r3 = r7.wakenUp     // Catch: java.lang.Throwable -> L7d
            if (r3 != r1) goto L2e
            r7.wakeup()     // Catch: java.lang.Throwable -> L7d
        L2e:
            int r1 = r7.ioRatio     // Catch: java.lang.Throwable -> L7d
            r3 = 100
            if (r1 != r3) goto L43
            if (r0 <= 0) goto L3f
            r7.processReady(r0)     // Catch: java.lang.Throwable -> L3a
            goto L3f
        L3a:
            r0 = move-exception
            r7.runAllTasks()     // Catch: java.lang.Throwable -> L7d
            throw r0     // Catch: java.lang.Throwable -> L7d
        L3f:
            r7.runAllTasks()     // Catch: java.lang.Throwable -> L7d
            goto L6b
        L43:
            long r3 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L7d
            if (r0 <= 0) goto L5d
            r7.processReady(r0)     // Catch: java.lang.Throwable -> L4d
            goto L5d
        L4d:
            r0 = move-exception
            long r5 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L7d
            long r5 = r5 - r3
            int r2 = 100 - r1
            long r2 = (long) r2     // Catch: java.lang.Throwable -> L7d
            long r5 = r5 * r2
            long r1 = (long) r1     // Catch: java.lang.Throwable -> L7d
            long r5 = r5 / r1
            r7.runAllTasks(r5)     // Catch: java.lang.Throwable -> L7d
            throw r0     // Catch: java.lang.Throwable -> L7d
        L5d:
            long r5 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L7d
            long r5 = r5 - r3
            int r3 = 100 - r1
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L7d
            long r5 = r5 * r3
            long r3 = (long) r1     // Catch: java.lang.Throwable -> L7d
            long r5 = r5 / r3
            r7.runAllTasks(r5)     // Catch: java.lang.Throwable -> L7d
        L6b:
            boolean r1 = r7.allowGrowing     // Catch: java.lang.Throwable -> L7d
            if (r1 == 0) goto L81
            io.netty.channel.kqueue.KQueueEventArray r1 = r7.eventList     // Catch: java.lang.Throwable -> L7d
            int r1 = r1.capacity()     // Catch: java.lang.Throwable -> L7d
            if (r0 != r1) goto L81
            io.netty.channel.kqueue.KQueueEventArray r0 = r7.eventList     // Catch: java.lang.Throwable -> L7d
            r0.realloc(r2)     // Catch: java.lang.Throwable -> L7d
            goto L81
        L7d:
            r0 = move-exception
            handleLoopException(r0)
        L81:
            boolean r0 = r7.isShuttingDown()     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L0
            r7.closeAll()     // Catch: java.lang.Throwable -> L91
            boolean r0 = r7.confirmShutdown()     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L0
            return
        L91:
            r0 = move-exception
            handleLoopException(r0)
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.channel.kqueue.KQueueEventLoop.run():void");
    }

    public void setIoRatio(int i11) {
        if (i11 > 0 && i11 <= 100) {
            this.ioRatio = i11;
            return;
        }
        throw new IllegalArgumentException("ioRatio: " + i11 + " (expected: 0 < ioRatio <= 100)");
    }

    @Override // io.netty.util.concurrent.SingleThreadEventExecutor
    protected void wakeup(boolean z11) {
        if (z11 || !WAKEN_UP_UPDATER.compareAndSet(this, 0, 1)) {
            return;
        }
        wakeup();
    }

    private void wakeup() {
        Native.keventTriggerUserEvent(this.kqueueFd.intValue(), 0);
    }

    @Override // io.netty.util.concurrent.SingleThreadEventExecutor
    protected Queue<Runnable> newTaskQueue(int i11) {
        return newTaskQueue0(i11);
    }

    private int kqueueWait(int i11, int i12) throws IOException {
        int iKeventWait = Native.keventWait(this.kqueueFd.intValue(), this.changeList, this.eventList, i11, i12);
        this.changeList.clear();
        return iKeventWait;
    }
}
