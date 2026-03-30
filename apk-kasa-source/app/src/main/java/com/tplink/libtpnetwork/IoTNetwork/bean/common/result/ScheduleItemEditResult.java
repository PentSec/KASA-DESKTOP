package com.tplink.libtpnetwork.IoTNetwork.bean.common.result;

/* JADX INFO: loaded from: classes6.dex */
public class ScheduleItemEditResult {
    private int position;
    ScheduleRuleBean scheduleRule;
    private Integer stateResult;

    public int getPosition() {
        return this.position;
    }

    public ScheduleRuleBean getScheduleRule() {
        return this.scheduleRule;
    }

    public Integer getStateResult() {
        return this.stateResult;
    }

    public void setPosition(int i11) {
        this.position = i11;
    }

    public void setScheduleRule(ScheduleRuleBean scheduleRuleBean) {
        this.scheduleRule = scheduleRuleBean;
    }

    public void setStateResult(Integer num) {
        this.stateResult = num;
    }
}
