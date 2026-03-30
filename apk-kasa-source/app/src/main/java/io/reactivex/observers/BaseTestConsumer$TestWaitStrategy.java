package io.reactivex.observers;

/* JADX INFO: loaded from: classes4.dex */
public enum BaseTestConsumer$TestWaitStrategy implements Runnable {
    SPIN { // from class: io.reactivex.observers.BaseTestConsumer$TestWaitStrategy.1
        @Override // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy, java.lang.Runnable
        public void run() {
        }
    },
    YIELD { // from class: io.reactivex.observers.BaseTestConsumer$TestWaitStrategy.2
        @Override // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy, java.lang.Runnable
        public void run() {
            Thread.yield();
        }
    },
    SLEEP_1MS { // from class: io.reactivex.observers.BaseTestConsumer$TestWaitStrategy.3
        @Override // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy, java.lang.Runnable
        public void run() {
            BaseTestConsumer$TestWaitStrategy.sleep(1);
        }
    },
    SLEEP_10MS { // from class: io.reactivex.observers.BaseTestConsumer$TestWaitStrategy.4
        @Override // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy, java.lang.Runnable
        public void run() {
            BaseTestConsumer$TestWaitStrategy.sleep(10);
        }
    },
    SLEEP_100MS { // from class: io.reactivex.observers.BaseTestConsumer$TestWaitStrategy.5
        @Override // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy, java.lang.Runnable
        public void run() {
            BaseTestConsumer$TestWaitStrategy.sleep(100);
        }
    },
    SLEEP_1000MS { // from class: io.reactivex.observers.BaseTestConsumer$TestWaitStrategy.6
        @Override // io.reactivex.observers.BaseTestConsumer$TestWaitStrategy, java.lang.Runnable
        public void run() {
            BaseTestConsumer$TestWaitStrategy.sleep(1000);
        }
    };

    static void sleep(int i11) {
        try {
            Thread.sleep(i11);
        } catch (InterruptedException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // java.lang.Runnable
    public abstract void run();
}
