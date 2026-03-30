package com.tplinkra.smartactions.model.execution;

import com.google.gson.j;

/* JADX INFO: loaded from: classes7.dex */
public class PlanItemStep {
    private Long end;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73556id;
    private j request;
    private j response;
    private Long start;

    public static final class PlanItemStepBuilder {
        private Long end;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f73557id;
        private j request;
        private j response;
        private Long start;

        public static PlanItemStepBuilder aPlanItemStep() {
            return new PlanItemStepBuilder();
        }

        public PlanItemStep build() {
            PlanItemStep planItemStep = new PlanItemStep();
            planItemStep.setId(this.f73557id);
            planItemStep.setStart(this.start);
            planItemStep.setEnd(this.end);
            planItemStep.setRequest(this.request);
            planItemStep.setResponse(this.response);
            return planItemStep;
        }

        public PlanItemStepBuilder end(Long l11) {
            this.end = l11;
            return this;
        }

        public PlanItemStepBuilder id(String str) {
            this.f73557id = str;
            return this;
        }

        public PlanItemStepBuilder request(j jVar) {
            this.request = jVar;
            return this;
        }

        public PlanItemStepBuilder response(j jVar) {
            this.response = jVar;
            return this;
        }

        public PlanItemStepBuilder start(Long l11) {
            this.start = l11;
            return this;
        }

        private PlanItemStepBuilder() {
        }
    }

    public static PlanItemStepBuilder builder() {
        return new PlanItemStepBuilder();
    }

    public Long getEnd() {
        return this.end;
    }

    public String getId() {
        return this.f73556id;
    }

    public j getRequest() {
        return this.request;
    }

    public j getResponse() {
        return this.response;
    }

    public Long getStart() {
        return this.start;
    }

    public void setEnd(Long l11) {
        this.end = l11;
    }

    public void setId(String str) {
        this.f73556id = str;
    }

    public void setRequest(j jVar) {
        this.request = jVar;
    }

    public void setResponse(j jVar) {
        this.response = jVar;
    }

    public void setStart(Long l11) {
        this.start = l11;
    }
}
