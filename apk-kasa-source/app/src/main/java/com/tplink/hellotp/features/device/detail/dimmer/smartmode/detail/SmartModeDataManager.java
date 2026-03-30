package com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail;

import com.tplinkra.iot.devices.smartplug.impl.model.ManualAction;
import com.tplinkra.iot.devices.smartplug.impl.model.Routine;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public enum SmartModeDataManager {
    INSTANCE;

    private SmartMode mCurrentSmartMode;
    private ManualAction mDefaultManualAction;

    private void addRoutineToSmartMode(Routine routine, int i11) {
        if (routine == null || i11 < 0) {
            return;
        }
        if (this.mCurrentSmartMode == null) {
            createDefaultSmartMode();
        }
        List<Routine> routineList = this.mCurrentSmartMode.getRoutineList();
        if (routineList == null) {
            routineList = new ArrayList<>();
        }
        routineList.add(i11, routine);
        this.mCurrentSmartMode.setRoutineList(routineList);
    }

    private List<Routine> getRoutineList() {
        List<Routine> routineList;
        SmartMode smartMode = this.mCurrentSmartMode;
        if (smartMode == null || (routineList = smartMode.getRoutineList()) == null || routineList.isEmpty()) {
            return null;
        }
        return routineList;
    }

    private boolean isValidPosition(List<Routine> list, int i11) {
        return list != null && !list.isEmpty() && i11 >= 0 && i11 < list.size();
    }

    public void addDefaultRoutineToSmartMode(int i11, int i12, int i13, int i14) {
        addRoutineToSmartMode(createDefaultRoutine(i11, i12, i13), i14);
    }

    public void clearData() {
        this.mCurrentSmartMode = null;
        this.mDefaultManualAction = null;
    }

    public Routine createDefaultRoutine(int i11, int i12, int i13) {
        ManualAction manualAction = new ManualAction();
        manualAction.setOnSleepType(0);
        manualAction.setOnSleepSeconds(300);
        manualAction.setOnSleepCertainTime(0);
        manualAction.setOffSleepType(0);
        manualAction.setOffSleepSeconds(300);
        manualAction.setOffSleepCertainTime(0);
        manualAction.setOnBrightnessResumeType(1);
        manualAction.setOnBrightnessResumeValue(100);
        manualAction.setOnFadeInTime(2);
        manualAction.setOnFadeOutTime(5);
        Routine routine = new Routine();
        routine.setStartTime(i11);
        routine.setEndTime(i12);
        routine.setColor(i13);
        routine.setOnTriggerType(2);
        routine.setOffTriggerType(2);
        routine.setOffWaitTime(60);
        routine.setOnStatus(1);
        routine.setOnBrightness(100);
        routine.setOnFadeTime(2);
        routine.setOffFadeTime(5);
        routine.setManualAction(manualAction);
        return routine;
    }

    public void createDefaultSmartMode() {
        if (this.mCurrentSmartMode == null) {
            this.mCurrentSmartMode = new SmartMode();
        }
        this.mCurrentSmartMode.setEnable(1);
        this.mCurrentSmartMode.setName("");
        this.mCurrentSmartMode.setWeekdays(new ArrayList(Arrays.asList(1, 1, 1, 1, 1, 1, 1)));
        this.mCurrentSmartMode.setRoutineList(new ArrayList());
    }

    public void deleteRoutineByPosition(int i11) {
        List<Routine> routineList = getRoutineList();
        if (routineList != null && isValidPosition(routineList, i11)) {
            routineList.remove(i11);
        }
    }

    public SmartMode getCurrentSmartMode() {
        return this.mCurrentSmartMode;
    }

    public ManualAction getDefaultManualAction() {
        return this.mDefaultManualAction;
    }

    public Routine getRoutineByPosition(int i11) {
        List<Routine> routineList = getRoutineList();
        if (routineList != null && isValidPosition(routineList, i11)) {
            return routineList.get(i11);
        }
        return null;
    }

    public void setCurrentSmartMode(SmartMode smartMode) {
        this.mCurrentSmartMode = smartMode;
    }

    public void setDefaultManualAction(ManualAction manualAction) {
        this.mDefaultManualAction = manualAction;
    }

    public void updateCurrentRoutine(List<Routine> list) {
        if (this.mCurrentSmartMode == null) {
            createDefaultSmartMode();
        }
        this.mCurrentSmartMode.setRoutineList(list);
    }

    public void updateRoutineByPosition(int i11, Routine routine) {
        List<Routine> routineList = getRoutineList();
        if (routineList != null && isValidPosition(routineList, i11)) {
            routineList.set(i11, routine);
        }
    }
}
