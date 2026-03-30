package com.tplink.hellotp.model;

import android.util.Log;
import com.google.gson.internal.LinkedTreeMap;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.NextAction;
import java.io.Serializable;
import org.json.b;

/* JADX INFO: loaded from: classes3.dex */
public class NextActionItem implements Serializable {
    public static final int ACTION_OFF = 0;
    public static final int ACTION_ON = 1;
    private static final String TAG = "NextActionItem";
    public static final int TYPE_ANTI_THEFT = 3;
    public static final int TYPE_COUNT_DOWN = 2;
    public static final int TYPE_NONE = -1;
    public static final int TYPE_SCHEDULE = 1;
    private static final long serialVersionUID = 3214774548078082609L;
    private String mId = null;
    private int mType = -1;
    private int mSchdTime = 0;
    private int mAction = 0;

    public static NextActionItem fromJSON(b bVar) {
        if (bVar == null) {
            return null;
        }
        NextActionItem nextActionItem = new NextActionItem();
        nextActionItem.setId(String.valueOf(bVar.optInt("id", 0)));
        nextActionItem.setType(bVar.optInt("type", -1));
        nextActionItem.setSchdTime(bVar.optInt("schd_time", 0));
        nextActionItem.setAction(bVar.optInt("action", 0));
        return nextActionItem;
    }

    public static NextActionItem getNextActionItem(DeviceState deviceState) {
        if (deviceState == null || deviceState.getNextAction() == null) {
            return null;
        }
        NextActionItem nextActionItem = new NextActionItem();
        NextAction nextAction = deviceState.getNextAction();
        nextActionItem.setType(Utils.J(nextAction.getType(), -1));
        if (nextAction.getType().intValue() > 0) {
            try {
                nextActionItem.setId(nextAction.getId());
            } catch (NumberFormatException e11) {
                e11.printStackTrace();
            }
            nextActionItem.setAction(resolveAction(nextAction));
            if (nextAction.getScheduleTime() != null) {
                nextActionItem.setSchdTime(nextAction.getScheduleTime().intValue());
            }
        }
        return nextActionItem;
    }

    private static int resolveAction(NextAction nextAction) {
        Integer action = nextAction.getAction();
        if (action == null) {
            return Action.OFF.getValue();
        }
        if (action.intValue() != Action.CUSTOM.getValue() && action.intValue() != Action.CUSTOM_DIMMER.getValue()) {
            return action.intValue();
        }
        if (com.tplinkra.iot.devices.common.LightState.class.isInstance(nextAction.getData())) {
            try {
                com.tplinkra.iot.devices.common.LightState lightState = (com.tplinkra.iot.devices.common.LightState) nextAction.getData();
                if (lightState != null) {
                    return (Utils.J(lightState.getRelayState(), 0) >= 1 ? Action.ON : Action.OFF).getValue();
                }
            } catch (ClassCastException e11) {
                r.b(TAG, Log.getStackTraceString(e11));
            }
        } else if (LinkedTreeMap.class.isInstance(nextAction.getData())) {
            try {
                LinkedTreeMap linkedTreeMap = (LinkedTreeMap) nextAction.getData();
                if (linkedTreeMap != null && linkedTreeMap.containsKey("relayState")) {
                    Double d11 = (Double) linkedTreeMap.get("relayState");
                    return (Utils.J(Integer.valueOf(d11 != null ? d11.intValue() : 0), 0) >= 1 ? Action.ON : Action.OFF).getValue();
                }
            } catch (ClassCastException | NumberFormatException e12) {
                r.b(TAG, Log.getStackTraceString(e12));
            }
        }
        return Action.OFF.getValue();
    }

    public int getAction() {
        return this.mAction;
    }

    public String getId() {
        return this.mId;
    }

    public NextAction getSDKNextAction() {
        NextAction nextAction = new NextAction();
        nextAction.setId(String.valueOf(getId()));
        nextAction.setType(Integer.valueOf(getType()));
        nextAction.setAction(Integer.valueOf(getAction()));
        nextAction.setScheduleTime(Integer.valueOf(getSchdTime()));
        return nextAction;
    }

    public int getSchdTime() {
        return this.mSchdTime;
    }

    public int getType() {
        return this.mType;
    }

    public void setAction(int i11) {
        this.mAction = i11;
    }

    public void setId(String str) {
        this.mId = str;
    }

    public void setSchdTime(int i11) {
        this.mSchdTime = i11;
    }

    public void setType(int i11) {
        this.mType = i11;
    }
}
