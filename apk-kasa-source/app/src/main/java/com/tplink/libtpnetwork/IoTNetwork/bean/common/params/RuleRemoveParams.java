package com.tplink.libtpnetwork.IoTNetwork.bean.common.params;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class RuleRemoveParams {

    @c("remove_all")
    private boolean removeAll;

    @c("rule_list")
    private List<RuleIdParams> ruleList;

    public RuleRemoveParams() {
    }

    public List<RuleIdParams> getRuleList() {
        return this.ruleList;
    }

    public boolean isRemoveAll() {
        return this.removeAll;
    }

    public void setRemoveAll(boolean z11) {
        this.removeAll = z11;
    }

    public void setRuleList(List<RuleIdParams> list) {
        this.ruleList = list;
    }

    public RuleRemoveParams(boolean z11, List<String> list) {
        this.removeAll = z11;
        if (list != null) {
            this.ruleList = new ArrayList();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.ruleList.add(new RuleIdParams(it.next()));
            }
        }
    }
}
