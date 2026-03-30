package com.tplink.smarthome.model;

import android.util.Log;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.common.GetScheduleResponse;
import com.tplinkra.iot.devices.common.Schedule;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.json.JSONException;
import org.json.b;

/* JADX INFO: loaded from: classes6.dex */
public class TimeControlRule implements Serializable {
    private static final String TAG = "com.tplink.smarthome.model.TimeControlRule";
    private boolean isEnable = false;
    private List<ScheduleRule> rules = new ArrayList();
    private Integer version;

    class a implements Comparator<ScheduleRule> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ScheduleRule scheduleRule, ScheduleRule scheduleRule2) {
            if (scheduleRule == null || scheduleRule2 == null) {
                return -1;
            }
            return Integer.compare(scheduleRule.getStartMins(), scheduleRule2.getStartMins());
        }
    }

    public static TimeControlRule from(List<? extends Schedule> list, GetScheduleResponse getScheduleResponse) {
        TimeControlRule timeControlRule = new TimeControlRule();
        Boolean enable = getScheduleResponse.getEnable();
        Integer version = getScheduleResponse.getVersion();
        if (list == null) {
            list = Collections.emptyList();
        }
        timeControlRule.setEnable(Utils.O(enable, false));
        timeControlRule.setVersion(Integer.valueOf(Utils.J(version, 1)));
        for (int i11 = 0; i11 < list.size(); i11++) {
            timeControlRule.addTimeRule(list.get(i11) instanceof Schedule ? ScheduleRule.getScheduleRule(list.get(i11)) : null);
        }
        return timeControlRule;
    }

    public static TimeControlRule fromJSON(b bVar) {
        if (bVar == null) {
            return null;
        }
        TimeControlRule timeControlRule = new TimeControlRule();
        timeControlRule.setEnable(qd0.b.a(bVar, PreviewAudio.AUDIO_ENABLE, 0) != 0);
        if (!bVar.has("rule_list")) {
            return null;
        }
        try {
            org.json.a jSONArray = bVar.getJSONArray("rule_list");
            for (int i11 = 0; i11 < jSONArray.g(); i11++) {
                ScheduleRule scheduleRuleFromJSON = ScheduleRule.fromJSON(jSONArray.c(i11));
                if (scheduleRuleFromJSON != null) {
                    timeControlRule.addTimeRule(scheduleRuleFromJSON);
                }
            }
            return timeControlRule;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public void addTimeRule(ScheduleRule scheduleRule) {
        if (scheduleRule != null) {
            if (this.rules == null) {
                this.rules = new ArrayList();
            }
            this.rules.add(scheduleRule);
        }
    }

    public void deleteTimeRule(ScheduleRule scheduleRule) {
        List<ScheduleRule> list;
        if (scheduleRule == null || (list = this.rules) == null) {
            return;
        }
        list.remove(scheduleRule);
    }

    public void deleteTimeRules(List<ScheduleRule> list) {
        List<ScheduleRule> list2;
        if (list == null || (list2 = this.rules) == null) {
            return;
        }
        list2.removeAll(list);
    }

    public int getTimeRuleCount() {
        List<ScheduleRule> list = this.rules;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public List<ScheduleRule> getTimeRules() {
        Collections.sort(this.rules, new a());
        return this.rules;
    }

    public Integer getVersion() {
        return this.version;
    }

    public boolean hasConflictWith(ScheduleRule scheduleRule) {
        if (scheduleRule != null) {
            return false;
        }
        Log.e(TAG, "null rule, debug it!");
        return true;
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public void setEnable(boolean z11) {
        this.isEnable = z11;
    }

    public void setVersion(Integer num) {
        this.version = num;
    }

    public void updateRule(ScheduleRule scheduleRule) {
        if (scheduleRule == null || this.rules == null) {
            return;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= this.rules.size()) {
                break;
            }
            if (this.rules.get(i11).getId().equals(scheduleRule.getId())) {
                this.rules.remove(i11);
                break;
            }
            i11++;
        }
        this.rules.add(scheduleRule);
    }
}
