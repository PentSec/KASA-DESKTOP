package com.tplinkra.smartactions.model.actions;

/* JADX INFO: loaded from: classes7.dex */
public class BeforeStart {
    private Long delay;

    public static final class BeforeStartBuilder {
        private Long delay;

        public static BeforeStartBuilder aBeforeStart() {
            return new BeforeStartBuilder();
        }

        public BeforeStart build() {
            BeforeStart beforeStart = new BeforeStart();
            beforeStart.setDelay(this.delay);
            return beforeStart;
        }

        public BeforeStartBuilder delay(Long l11) {
            this.delay = l11;
            return this;
        }

        private BeforeStartBuilder() {
        }
    }

    public static BeforeStartBuilder builder() {
        return new BeforeStartBuilder();
    }

    public Long getDelay() {
        return this.delay;
    }

    public void setDelay(Long l11) {
        this.delay = l11;
    }
}
