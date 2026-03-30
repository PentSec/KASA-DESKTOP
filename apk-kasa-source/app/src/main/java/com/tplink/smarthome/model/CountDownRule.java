package com.tplink.smarthome.model;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.Timer;
import com.tplinkra.smartactions.AbstractSmartActions;
import java.io.Serializable;
import org.json.JSONException;
import org.json.a;
import org.json.b;

/* JADX INFO: loaded from: classes6.dex */
public class CountDownRule implements Serializable, Cloneable {
    private static final String TAG = "CountDownRule";
    private static final long serialVersionUID = -8084308680735901234L;
    private boolean rule_enable;
    private int rule_remain;
    private String rule_id = "";
    private String rule_name = "";
    private int rule_action = 1;
    private int rule_delay = 1800;

    public static CountDownRule fromJSON(b bVar) {
        CountDownRule countDownRule = new CountDownRule();
        if (bVar.has("rule_list")) {
            try {
                a jSONArray = bVar.getJSONArray("rule_list");
                boolean z11 = true;
                if (jSONArray.g() < 1) {
                    return countDownRule;
                }
                b bVarC = jSONArray.c(0);
                if (qd0.b.a(bVarC, PreviewAudio.AUDIO_ENABLE, 0) == 0) {
                    z11 = false;
                }
                countDownRule.rule_enable = z11;
                countDownRule.rule_id = bVarC.getString("id");
                countDownRule.rule_name = bVarC.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                countDownRule.rule_delay = bVarC.getInt(AbstractSmartActions.delay);
                countDownRule.rule_action = bVarC.getInt("act");
                countDownRule.rule_remain = bVarC.getInt("remain");
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return countDownRule;
    }

    public static CountDownRule fromTimer(Timer timer) {
        CountDownRule countDownRule = new CountDownRule();
        countDownRule.setAction(Utils.J(Integer.valueOf(timer.getAction().getValue()), 0));
        countDownRule.setDelay(Utils.J(timer.getDelay(), 0));
        countDownRule.setRemain(Utils.J(timer.getRemain(), 0));
        countDownRule.setEnable(Utils.O(timer.getEnable(), false));
        countDownRule.setId(timer.getId());
        countDownRule.setName(timer.getName());
        return countDownRule;
    }

    public static Timer toTimer(CountDownRule countDownRule) {
        Timer timer = new Timer();
        timer.setAction(Action.fromValue(countDownRule.getAction()));
        timer.setDelay(Integer.valueOf(countDownRule.getDelay()));
        timer.setRemain(Integer.valueOf(countDownRule.getRemain()));
        timer.setEnable(Boolean.valueOf(countDownRule.getEnable()));
        timer.setId(countDownRule.getId());
        timer.setName(countDownRule.getName());
        return timer;
    }

    public int getAction() {
        return this.rule_action;
    }

    public int getDelay() {
        return this.rule_delay;
    }

    public boolean getEnable() {
        return this.rule_enable;
    }

    public String getId() {
        return this.rule_id;
    }

    public String getName() {
        return this.rule_name;
    }

    public int getRemain() {
        return this.rule_remain;
    }

    public boolean hasRule() {
        return this.rule_id.length() > 0;
    }

    public boolean isRuleEnable() {
        return this.rule_enable;
    }

    public void setAction(int i11) {
        this.rule_action = i11;
    }

    public void setDelay(int i11) {
        this.rule_delay = i11;
    }

    public void setEnable(boolean z11) {
        this.rule_enable = z11;
    }

    public void setId(String str) {
        this.rule_id = str;
    }

    public void setName(String str) {
        this.rule_name = str;
    }

    public void setRemain(int i11) {
        this.rule_remain = i11;
    }

    public String toString() {
        return (("enable: " + this.rule_enable) + ", rule ID: " + this.rule_id) + ", rule Action: " + this.rule_action + "\n";
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CountDownRule m113clone() {
        try {
            return (CountDownRule) super.clone();
        } catch (CloneNotSupportedException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
