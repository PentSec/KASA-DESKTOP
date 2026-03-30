package com.tplinkra.smartactions.model.actions;

/* JADX INFO: loaded from: classes7.dex */
public class AfterStop {
    private Long delay;

    public static final class AfterStopBuilder {
        private Long delay;

        public static AfterStopBuilder anAfterStop() {
            return new AfterStopBuilder();
        }

        public AfterStop build() {
            AfterStop afterStop = new AfterStop();
            afterStop.setDelay(this.delay);
            return afterStop;
        }

        public AfterStopBuilder delay(Long l11) {
            this.delay = l11;
            return this;
        }

        private AfterStopBuilder() {
        }
    }

    public static AfterStopBuilder builder() {
        return new AfterStopBuilder();
    }

    public Long getDelay() {
        return this.delay;
    }

    public void setDelay(Long l11) {
        this.delay = l11;
    }
}
