package com.tplinkra.smartactions.model.execution;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class PlanItem {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73554id;
    private PlanItemStatus status;
    private List<PlanItemStep> steps;

    public static final class PlanItemBuilder {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f73555id;
        private PlanItemStatus status;
        private List<PlanItemStep> steps;

        public static PlanItemBuilder aPlanItem() {
            return new PlanItemBuilder();
        }

        public PlanItem build() {
            PlanItem planItem = new PlanItem();
            planItem.setId(this.f73555id);
            planItem.setStatus(this.status);
            planItem.setSteps(this.steps);
            return planItem;
        }

        public PlanItemBuilder id(String str) {
            this.f73555id = str;
            return this;
        }

        public PlanItemBuilder status(PlanItemStatus planItemStatus) {
            this.status = planItemStatus;
            return this;
        }

        public PlanItemBuilder steps(List<PlanItemStep> list) {
            this.steps = list;
            return this;
        }

        private PlanItemBuilder() {
        }
    }

    public static PlanItemBuilder builder() {
        return new PlanItemBuilder();
    }

    public String getId() {
        return this.f73554id;
    }

    public PlanItemStatus getStatus() {
        return this.status;
    }

    public List<PlanItemStep> getSteps() {
        return this.steps;
    }

    public void setId(String str) {
        this.f73554id = str;
    }

    public void setStatus(PlanItemStatus planItemStatus) {
        this.status = planItemStatus;
    }

    public void setSteps(List<PlanItemStep> list) {
        this.steps = list;
    }
}
