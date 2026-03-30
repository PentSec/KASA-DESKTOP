package com.tplinkra.smartplug.hsall;

import com.google.gson.j;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.SetDeviceLocationRequest;
import com.tplinkra.iot.devices.common.SetDeviceLocationResponse;
import com.tplinkra.iot.devices.common.Stat;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.devices.common.UpdateFwResponse;
import com.tplinkra.iot.devices.smartplug.impl.AddWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.AddWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.CloseDeviceBleRequest;
import com.tplinkra.iot.devices.smartplug.impl.CloseDeviceBleResponse;
import com.tplinkra.iot.devices.smartplug.impl.DeleteWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.DeleteWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.EditWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.EditWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetCurrentAmbianceRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetCurrentAmbianceResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetDefaultManualActionRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetDefaultManualActionResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetLightSensorConfigRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetLightSensorConfigResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetModeRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetModeResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetMotionSensorAdcValueRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetMotionSensorAdcValueResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetMotionSensorConfigRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetMotionSensorConfigResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionDailyStatsRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionDailyStatsResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionMonthlyStatsRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionMonthlyStatsResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetRealTimePowerConsumptionRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetRealTimePowerConsumptionResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetSetupInfoRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetSetupInfoResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetBrightnessLevelRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetBrightnessLevelResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetDefaultManualActionRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetDefaultManualActionResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetLightSensorDarkIndexRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetLightSensorDarkIndexResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetLightSensorEnableRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetLightSensorEnableResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetModeRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetModeResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetMotionSensorCodeTimeRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetMotionSensorCodeTimeResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetMotionSensorEnableRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetMotionSensorEnableResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetMotionSensorTriggerSensitivityRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetMotionSensorTriggerSensitivityResponse;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import com.tplinkra.iot.devices.smartplug.impl.model.ManualAction;
import com.tplinkra.iot.devices.smartplug.impl.model.Routine;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.smartplug.hsall.api.SmartPlugFirmwareUpgradeAgent;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugCommand;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class TPSmartPlugV2 extends TPSmartPlug {
    private static final SDKLogger logger = SDKLogger.v(TPSmartPlugV2.class);

    public TPSmartPlugV2(MessageBroker messageBroker) {
        super(messageBroker);
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<AddWeekdayRoutineResponse> addWeekdayRoutine(IOTRequest<AddWeekdayRoutineRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewSensorTriggerCommand = TPSmartPlugUtils.newSensorTriggerCommand(TPSmartPlugCommand.SensorTrigger.AddWeekdayRoutine.class);
            SmartMode smartMode = ((AddWeekdayRoutineRequest) iOTRequest.getData()).getSmartMode();
            if (smartMode != null) {
                tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.add_weekday_routine.f73579en = Integer.valueOf(smartMode.isEnable());
                tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.add_weekday_routine.name = smartMode.getName();
                tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.add_weekday_routine.wday = smartMode.getWeekdays();
                ArrayList arrayList = new ArrayList();
                tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.add_weekday_routine.array = arrayList;
                List<Routine> routineList = smartMode.getRoutineList();
                if (routineList != null) {
                    for (int i11 = 0; i11 < routineList.size(); i11++) {
                        TPSmartPlugCommand.SensorTrigger.OriginRoutine originRoutine = new TPSmartPlugCommand.SensorTrigger.OriginRoutine();
                        TPSmartPlugCommand.SensorTrigger.DefaultManualAction defaultManualAction = new TPSmartPlugCommand.SensorTrigger.DefaultManualAction();
                        arrayList.add(originRoutine);
                        Routine routine = routineList.get(i11);
                        originRoutine.sT = Integer.valueOf(routine.getStartTime());
                        originRoutine.eT = Integer.valueOf(routine.getEndTime());
                        originRoutine.clr = Integer.valueOf(routine.getColor());
                        originRoutine.onTT = Integer.valueOf(routine.getOnTriggerType());
                        originRoutine.offTT = Integer.valueOf(routine.getOffTriggerType());
                        originRoutine.offWT = Integer.valueOf(routine.getOffWaitTime());
                        originRoutine.onST = Integer.valueOf(routine.getOnStatus());
                        originRoutine.onBrt = Integer.valueOf(routine.getOnBrightness());
                        ManualAction manualAction = routine.getManualAction();
                        if (manualAction != null) {
                            defaultManualAction.onToT = manualAction.getOnSleepType();
                            defaultManualAction.onToS = manualAction.getOnSleepSeconds();
                            defaultManualAction.onToM = manualAction.getOnSleepCertainTime();
                            defaultManualAction.offToT = manualAction.getOffSleepType();
                            defaultManualAction.offToS = manualAction.getOffSleepSeconds();
                            defaultManualAction.offToM = manualAction.getOffSleepCertainTime();
                            defaultManualAction.onST = manualAction.getOnBrightnessResumeType();
                            defaultManualAction.onBrt = manualAction.getOnBrightnessResumeValue();
                            defaultManualAction.onFT = manualAction.getOnFadeInTime();
                            defaultManualAction.offFT = manualAction.getOnFadeOutTime();
                        }
                    }
                }
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSensorTriggerCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<AddWeekdayRoutineResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.sensorTrigger.add_weekday_routine : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            AddWeekdayRoutineResponse addWeekdayRoutineResponse = new AddWeekdayRoutineResponse();
            TPSmartPlugCommand.SensorTrigger.AddWeekdayRoutine addWeekdayRoutine = tPSmartPlugResponse.sensorTrigger.add_weekday_routine;
            String str = addWeekdayRoutine.f73580id;
            if (str != null) {
                addWeekdayRoutineResponse.setId(str);
            }
            String str2 = addWeekdayRoutine.conflict_id;
            if (str2 != null) {
                addWeekdayRoutineResponse.setConflictId(str2);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, addWeekdayRoutineResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<CloseDeviceBleResponse> closeDeviceBle(IOTRequest<CloseDeviceBleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.CloseDeviceBle.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<CloseDeviceBleResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.close_device_ble : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new CloseDeviceBleResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteWeekdayRoutineResponse> deleteWeekdayRoutine(IOTRequest<DeleteWeekdayRoutineRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewSensorTriggerCommand = TPSmartPlugUtils.newSensorTriggerCommand(TPSmartPlugCommand.SensorTrigger.DeleteWeekdayRoutine.class);
            tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.delete_weekday_routine.f73581id = ((DeleteWeekdayRoutineRequest) iOTRequest.getData()).getId();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSensorTriggerCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteWeekdayRoutineResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.sensorTrigger.delete_weekday_routine : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteWeekdayRoutineResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<EditWeekdayRoutineResponse> editWeekdayRoutine(IOTRequest<EditWeekdayRoutineRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewSensorTriggerCommand = TPSmartPlugUtils.newSensorTriggerCommand(TPSmartPlugCommand.SensorTrigger.EditWeekdayRoutine.class);
            SmartMode smartMode = ((EditWeekdayRoutineRequest) iOTRequest.getData()).getSmartMode();
            if (smartMode != null) {
                tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.edit_weekday_routine.f73583id = smartMode.getId();
                tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.edit_weekday_routine.f73582en = Integer.valueOf(smartMode.isEnable());
                tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.edit_weekday_routine.name = smartMode.getName();
                tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.edit_weekday_routine.wday = smartMode.getWeekdays();
                ArrayList arrayList = new ArrayList();
                tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.edit_weekday_routine.array = arrayList;
                List<Routine> routineList = smartMode.getRoutineList();
                if (routineList != null) {
                    for (int i11 = 0; i11 < routineList.size(); i11++) {
                        TPSmartPlugCommand.SensorTrigger.OriginRoutine originRoutine = new TPSmartPlugCommand.SensorTrigger.OriginRoutine();
                        TPSmartPlugCommand.SensorTrigger.DefaultManualAction defaultManualAction = new TPSmartPlugCommand.SensorTrigger.DefaultManualAction();
                        arrayList.add(originRoutine);
                        Routine routine = routineList.get(i11);
                        originRoutine.sT = Integer.valueOf(routine.getStartTime());
                        originRoutine.eT = Integer.valueOf(routine.getEndTime());
                        originRoutine.clr = Integer.valueOf(routine.getColor());
                        originRoutine.onTT = Integer.valueOf(routine.getOnTriggerType());
                        originRoutine.offTT = Integer.valueOf(routine.getOffTriggerType());
                        originRoutine.offWT = Integer.valueOf(routine.getOffWaitTime());
                        originRoutine.onST = Integer.valueOf(routine.getOnStatus());
                        originRoutine.onBrt = Integer.valueOf(routine.getOnBrightness());
                        ManualAction manualAction = routine.getManualAction();
                        if (manualAction != null) {
                            defaultManualAction.onToT = manualAction.getOnSleepType();
                            defaultManualAction.onToS = manualAction.getOnSleepSeconds();
                            defaultManualAction.onToM = manualAction.getOnSleepCertainTime();
                            defaultManualAction.offToT = manualAction.getOffSleepType();
                            defaultManualAction.offToS = manualAction.getOffSleepSeconds();
                            defaultManualAction.offToM = manualAction.getOffSleepCertainTime();
                            defaultManualAction.onST = manualAction.getOnBrightnessResumeType();
                            defaultManualAction.onBrt = manualAction.getOnBrightnessResumeValue();
                            defaultManualAction.onFT = manualAction.getOnFadeInTime();
                            defaultManualAction.offFT = manualAction.getOnFadeOutTime();
                        }
                    }
                }
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSensorTriggerCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<EditWeekdayRoutineResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.sensorTrigger.edit_weekday_routine : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            EditWeekdayRoutineResponse editWeekdayRoutineResponse = new EditWeekdayRoutineResponse();
            String str = tPSmartPlugResponse.sensorTrigger.edit_weekday_routine.conflict_id;
            if (str != null) {
                editWeekdayRoutineResponse.setConflictId(str);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, editWeekdayRoutineResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetLightSensorConfigResponse> getCurrentBrightness(IOTRequest<GetCurrentAmbianceRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewLASCommand = TPSmartPlugUtils.newLASCommand(TPSmartPlugCommand.LightSensor.GetCurrentBrt.class);
            tPSmartPlugCommandNewLASCommand.lightSensor.get_current_brt.hw_id = ((GetCurrentAmbianceRequest) iOTRequest.getData()).getHwId();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewLASCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLightSensorConfigResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.lightSensor.get_current_brt : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetCurrentAmbianceResponse getCurrentAmbianceResponse = new GetCurrentAmbianceResponse();
            Integer num = tPSmartPlugResponse.lightSensor.get_current_brt.value;
            if (num != null) {
                getCurrentAmbianceResponse.setValue(num);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getCurrentAmbianceResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetDefaultManualActionResponse> getDefaultManualAction(IOTRequest<GetDefaultManualActionRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newSensorTriggerCommand(TPSmartPlugCommand.SensorTrigger.GetDefaultManualAction.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetDefaultManualActionResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.sensorTrigger.get_default_manual_action : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetDefaultManualActionResponse getDefaultManualActionResponse = new GetDefaultManualActionResponse();
            TPSmartPlugCommand.SensorTrigger.GetDefaultManualAction getDefaultManualAction = tPSmartPlugResponse.sensorTrigger.get_default_manual_action;
            ManualAction manualAction = new ManualAction();
            Integer num = getDefaultManualAction.onToT;
            manualAction.setOnSleepType(Integer.valueOf(num != null ? num.intValue() : 0));
            Integer num2 = getDefaultManualAction.onToS;
            manualAction.setOnSleepSeconds(Integer.valueOf(num2 != null ? num2.intValue() : 0));
            Integer num3 = getDefaultManualAction.onToM;
            manualAction.setOnSleepCertainTime(Integer.valueOf(num3 != null ? num3.intValue() : 0));
            Integer num4 = getDefaultManualAction.offToT;
            manualAction.setOffSleepType(Integer.valueOf(num4 != null ? num4.intValue() : 0));
            Integer num5 = getDefaultManualAction.offToS;
            manualAction.setOffSleepSeconds(Integer.valueOf(num5 != null ? num5.intValue() : 0));
            Integer num6 = getDefaultManualAction.offToM;
            manualAction.setOffSleepCertainTime(Integer.valueOf(num6 != null ? num6.intValue() : 0));
            Integer num7 = getDefaultManualAction.onST;
            manualAction.setOnBrightnessResumeType(Integer.valueOf(num7 != null ? num7.intValue() : 0));
            Integer num8 = getDefaultManualAction.onBrt;
            manualAction.setOnBrightnessResumeValue(Integer.valueOf(num8 != null ? num8.intValue() : 0));
            Integer num9 = getDefaultManualAction.onFT;
            manualAction.setOnFadeInTime(Integer.valueOf(num9 != null ? num9.intValue() : 0));
            Integer num10 = getDefaultManualAction.offFT;
            manualAction.setOnFadeOutTime(Integer.valueOf(num10 != null ? num10.intValue() : 0));
            getDefaultManualActionResponse.setManualAction(manualAction);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDefaultManualActionResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetLightSensorConfigResponse> getLightSensorConfig(IOTRequest<GetLightSensorConfigRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newLASCommand(TPSmartPlugCommand.LightSensor.GetConfig.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLightSensorConfigResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.lightSensor.get_config : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            new GetLightSensorConfigResponse();
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, TPSmartPlugUtils.convert(tPSmartPlugResponse.lightSensor.get_config));
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetModeResponse> getMode(IOTRequest<GetModeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newSensorTriggerCommand(TPSmartPlugCommand.SensorTrigger.GetMode.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetModeResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.sensorTrigger.get_mode : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetModeResponse getModeResponse = new GetModeResponse();
            TPSmartPlugCommand.SensorTrigger.GetMode getMode = tPSmartPlugResponse.sensorTrigger.get_mode;
            CurrentSmartMode currentSmartMode = new CurrentSmartMode();
            String str = getMode.mode;
            if (str == null) {
                str = "manual";
            }
            currentSmartMode.setMode(str);
            Integer num = getMode.bAuto;
            currentSmartMode.setIsInEffect(num != null ? num.intValue() : 0);
            if (getMode.item != null) {
                SmartMode smartMode = new SmartMode();
                Integer num2 = getMode.item.f73584en;
                if (num2 != null) {
                    smartMode.setEnable(num2.intValue());
                }
                String str2 = getMode.item.name;
                if (str2 != null) {
                    smartMode.setName(str2);
                }
                List<Integer> list = getMode.item.wday;
                if (list != null) {
                    smartMode.setWeekdays(list);
                }
                List<TPSmartPlugCommand.SensorTrigger.OriginRoutine> list2 = getMode.item.array;
                ArrayList arrayList = new ArrayList();
                if (list2 != null) {
                    for (int i11 = 0; i11 < list2.size(); i11++) {
                        Routine routine = new Routine();
                        arrayList.add(routine);
                        ManualAction manualAction = new ManualAction();
                        routine.setManualAction(manualAction);
                        TPSmartPlugCommand.SensorTrigger.OriginRoutine originRoutine = list2.get(i11);
                        if (originRoutine != null) {
                            Integer num3 = originRoutine.sT;
                            if (num3 != null) {
                                routine.setStartTime(num3.intValue());
                            }
                            Integer num4 = originRoutine.eT;
                            if (num4 != null) {
                                routine.setEndTime(num4.intValue());
                            }
                            Integer num5 = originRoutine.clr;
                            if (num5 != null) {
                                routine.setColor(num5.intValue());
                            }
                            Integer num6 = originRoutine.onTT;
                            if (num6 != null) {
                                routine.setOnTriggerType(num6.intValue());
                            }
                            Integer num7 = originRoutine.offTT;
                            if (num7 != null) {
                                routine.setOffTriggerType(num7.intValue());
                            }
                            Integer num8 = originRoutine.offWT;
                            if (num8 != null) {
                                routine.setOffWaitTime(num8.intValue());
                            }
                            Integer num9 = originRoutine.onST;
                            if (num9 != null) {
                                routine.setOnStatus(num9.intValue());
                            }
                            Integer num10 = originRoutine.onBrt;
                            if (num10 != null) {
                                routine.setOnBrightness(num10.intValue());
                            }
                            Integer num11 = originRoutine.onFT;
                            if (num11 != null) {
                                routine.setOnFadeTime(num11.intValue());
                            }
                            Integer num12 = originRoutine.offFT;
                            if (num12 != null) {
                                routine.setOffFadeTime(num12.intValue());
                            }
                            TPSmartPlugCommand.SensorTrigger.DefaultManualAction defaultManualAction = originRoutine.MA;
                            if (defaultManualAction != null) {
                                Integer num13 = defaultManualAction.onToT;
                                if (num13 != null) {
                                    manualAction.setOnSleepType(num13);
                                }
                                Integer num14 = defaultManualAction.onToS;
                                if (num14 != null) {
                                    manualAction.setOnSleepSeconds(num14);
                                }
                                Integer num15 = defaultManualAction.onToM;
                                if (num15 != null) {
                                    manualAction.setOnSleepCertainTime(num15);
                                }
                                Integer num16 = defaultManualAction.offToT;
                                if (num16 != null) {
                                    manualAction.setOffSleepType(num16);
                                }
                                Integer num17 = defaultManualAction.offToS;
                                if (num17 != null) {
                                    manualAction.setOffSleepSeconds(num17);
                                }
                                Integer num18 = defaultManualAction.offToM;
                                if (num18 != null) {
                                    manualAction.setOffSleepCertainTime(num18);
                                }
                                Integer num19 = defaultManualAction.onST;
                                if (num19 != null) {
                                    manualAction.setOnBrightnessResumeType(num19);
                                }
                                Integer num20 = defaultManualAction.onBrt;
                                if (num20 != null) {
                                    manualAction.setOnBrightnessResumeValue(num20);
                                }
                                Integer num21 = defaultManualAction.onFT;
                                if (num21 != null) {
                                    manualAction.setOnFadeInTime(num21);
                                }
                                Integer num22 = defaultManualAction.offFT;
                                if (num22 != null) {
                                    manualAction.setOnFadeOutTime(num22);
                                }
                            }
                        }
                    }
                }
                smartMode.setRoutineList(arrayList);
                currentSmartMode.setSmartMode(smartMode);
            }
            getModeResponse.setCurrentSmartMode(currentSmartMode);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getModeResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetMotionSensorAdcValueResponse> getMotionSensorAdcValue(IOTRequest<GetMotionSensorAdcValueRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newPIRCommand(TPSmartPlugCommand.MotionSensor.GetAdcValue.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetMotionSensorAdcValueResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.motionSensor.get_config : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetMotionSensorAdcValueResponse getMotionSensorAdcValueResponse = new GetMotionSensorAdcValueResponse();
            Integer num = tPSmartPlugResponse.motionSensor.get_adc_value.code_time;
            if (num != null) {
                getMotionSensorAdcValueResponse.setValue(num);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getMotionSensorAdcValueResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetMotionSensorConfigResponse> getMotionSensorConfigRequest(IOTRequest<GetMotionSensorConfigRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newPIRCommand(TPSmartPlugCommand.MotionSensor.GetConfig.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetMotionSensorConfigResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.motionSensor.get_config : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetMotionSensorConfigResponse getMotionSensorConfigResponse = new GetMotionSensorConfigResponse();
            TPSmartPlugCommand.MotionSensor.GetConfig getConfig = tPSmartPlugResponse.motionSensor.get_config;
            Integer num = getConfig.enable;
            if (num != null) {
                getMotionSensorConfigResponse.setEnable(num);
            }
            Integer num2 = getConfig.code_time;
            if (num2 != null) {
                getMotionSensorConfigResponse.setCodeTime(num2);
            }
            Integer num3 = getConfig.max_adc;
            if (num3 != null) {
                getMotionSensorConfigResponse.setMaxAdc(num3);
            }
            Integer num4 = getConfig.min_adc;
            if (num4 != null) {
                getMotionSensorConfigResponse.setMinAdc(num4);
            }
            List<Integer> list = getConfig.array;
            if (list != null) {
                getMotionSensorConfigResponse.setSensitivityArray(list);
            }
            Integer num5 = getConfig.trigger_index;
            if (num5 != null) {
                getMotionSensorConfigResponse.setTriggerIndex(num5);
            }
            String str = getConfig.ver;
            if (str != null) {
                getMotionSensorConfigResponse.setVersion(str);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getMotionSensorConfigResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartplug.hsall.TPSmartPlug, com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetPowerConsumptionDailyStatsResponse> getPowerConsumptionDailyStats(IOTRequest<GetPowerConsumptionDailyStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewEMeterCommand = TPSmartPlugUtils.newEMeterCommand(TPSmartPlugCommand.EMeter.GetDayStat.class);
            tPSmartPlugCommandNewEMeterCommand.emeter.get_daystat.month = ((GetPowerConsumptionDailyStatsRequest) iOTRequest.getData()).getMonth();
            tPSmartPlugCommandNewEMeterCommand.emeter.get_daystat.year = ((GetPowerConsumptionDailyStatsRequest) iOTRequest.getData()).getYear();
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewEMeterCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewEMeterCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPowerConsumptionDailyStatsResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.emeter.get_daystat : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPowerConsumptionDailyStatsResponse getPowerConsumptionDailyStatsResponse = new GetPowerConsumptionDailyStatsResponse();
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, getPowerConsumptionDailyStatsResponse);
            TPSmartPlugCommand.EMeter.GetDayStat getDayStat = tPSmartPlugResponse.emeter.get_daystat;
            ArrayList arrayList = new ArrayList();
            getPowerConsumptionDailyStatsResponse.setStats(arrayList);
            if (getDayStat.day_list != null) {
                for (int i11 = 0; i11 < getDayStat.day_list.size(); i11++) {
                    Stat stat = new Stat();
                    arrayList.add(stat);
                    j jVar = getDayStat.day_list.get(i11);
                    if (jVar.v("year")) {
                        stat.setYear(Integer.valueOf(jVar.s("year").c()));
                    }
                    if (jVar.v("month")) {
                        stat.setMonth(Integer.valueOf(jVar.s("month").c()));
                    }
                    if (jVar.v("day")) {
                        stat.setDay(Integer.valueOf(jVar.s("day").c()));
                    }
                    if (jVar.v("energy_wh")) {
                        stat.setStat(Double.valueOf(Integer.valueOf(jVar.s("energy_wh").c()).doubleValue() / 1000.0d));
                    }
                }
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartplug.hsall.TPSmartPlug, com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetPowerConsumptionMonthlyStatsResponse> getPowerConsumptionMonthlyStats(IOTRequest<GetPowerConsumptionMonthlyStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewEMeterCommand = TPSmartPlugUtils.newEMeterCommand(TPSmartPlugCommand.EMeter.GetMonthStat.class);
            tPSmartPlugCommandNewEMeterCommand.emeter.get_monthstat.year = ((GetPowerConsumptionMonthlyStatsRequest) iOTRequest.getData()).getYear();
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewEMeterCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewEMeterCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPowerConsumptionMonthlyStatsResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.emeter.get_monthstat : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPowerConsumptionMonthlyStatsResponse getPowerConsumptionMonthlyStatsResponse = new GetPowerConsumptionMonthlyStatsResponse();
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, getPowerConsumptionMonthlyStatsResponse);
            TPSmartPlugCommand.EMeter.GetMonthStat getMonthStat = tPSmartPlugResponse.emeter.get_monthstat;
            ArrayList arrayList = new ArrayList();
            getPowerConsumptionMonthlyStatsResponse.setStats(arrayList);
            if (getMonthStat.month_list != null) {
                for (int i11 = 0; i11 < getMonthStat.month_list.size(); i11++) {
                    Stat stat = new Stat();
                    arrayList.add(stat);
                    j jVar = getMonthStat.month_list.get(i11);
                    if (jVar.v("year")) {
                        stat.setYear(Integer.valueOf(jVar.s("year").c()));
                    }
                    if (jVar.v("month")) {
                        stat.setMonth(Integer.valueOf(jVar.s("month").c()));
                    }
                    if (jVar.v("energy_wh")) {
                        stat.setStat(Double.valueOf(Integer.valueOf(jVar.s("energy_wh").c()).doubleValue() / 1000.0d));
                    }
                }
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartplug.hsall.TPSmartPlug, com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetRealTimePowerConsumptionResponse> getRealTimePowerConsumption(IOTRequest<GetRealTimePowerConsumptionRequest> iOTRequest) {
        try {
            TPSmartPlugCommand tPSmartPlugCommandNewEMeterCommand = TPSmartPlugUtils.newEMeterCommand(TPSmartPlugCommand.EMeter.GetRealTime.class);
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewEMeterCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewEMeterCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetRealTimePowerConsumptionResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.emeter.get_realtime : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetRealTimePowerConsumptionResponse getRealTimePowerConsumptionResponse = new GetRealTimePowerConsumptionResponse();
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, getRealTimePowerConsumptionResponse);
            TPSmartPlugCommand.EMeter.GetRealTime getRealTime = tPSmartPlugResponse.emeter.get_realtime;
            getRealTimePowerConsumptionResponse.setCurrent(Double.valueOf(getRealTime.current_ma.doubleValue() / 1000.0d));
            getRealTimePowerConsumptionResponse.setPower(Double.valueOf(getRealTime.power_mw.doubleValue() / 1000.0d));
            getRealTimePowerConsumptionResponse.setTotal(Double.valueOf(getRealTime.total_wh.doubleValue() / 1000.0d));
            getRealTimePowerConsumptionResponse.setVoltage(Double.valueOf(getRealTime.voltage_mv.doubleValue() / 1000.0d));
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetSetupInfoResponse> getSetupInfo(IOTRequest<GetSetupInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newHomeKitCommand(TPSmartPlugCommand.HomeKit.GetSetupInfo.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSetupInfoResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.homeKit.setup_info_get : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetSetupInfoResponse getSetupInfoResponse = new GetSetupInfoResponse();
            TPSmartPlugCommand.HomeKit.GetSetupInfo getSetupInfo = tPSmartPlugResponse.homeKit.setup_info_get;
            getSetupInfoResponse.setSetupCode(getSetupInfo.setup_code);
            getSetupInfoResponse.setSetupPayload(getSetupInfo.setup_payload);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getSetupInfoResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartplug.hsall.TPSmartPlug, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient((IOTRequest) iOTRequest, TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.GetSysInfo.class), false).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSystemInfoResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.get_sysinfo : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, TPSmartPlugUtils.convert(tPSmartPlugResponse.system.get_sysinfo, TPSmartPlugUtils.NOT_SUPPORT_FLOATING));
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetWeekdayRoutineResponse> getWeekdayRoutine(IOTRequest<GetWeekdayRoutineRequest> iOTRequest) {
        List<TPSmartPlugCommand.SensorTrigger.WeekdayRoutineItem> list;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newSensorTriggerCommand(TPSmartPlugCommand.SensorTrigger.GetWeekdayRoutine.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetWeekdayRoutineResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.sensorTrigger.get_weekday_routine : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetWeekdayRoutineResponse getWeekdayRoutineResponse = new GetWeekdayRoutineResponse();
            ArrayList arrayList = new ArrayList();
            getWeekdayRoutineResponse.setSmartModeList(arrayList);
            TPSmartPlugCommand.SensorTrigger.GetWeekdayRoutine getWeekdayRoutine = tPSmartPlugResponse.sensorTrigger.get_weekday_routine;
            if (getWeekdayRoutine != null && (list = getWeekdayRoutine.array) != null) {
                for (int i11 = 0; i11 < list.size(); i11++) {
                    TPSmartPlugCommand.SensorTrigger.WeekdayRoutineItem weekdayRoutineItem = list.get(i11);
                    if (weekdayRoutineItem != null) {
                        SmartMode smartMode = new SmartMode();
                        arrayList.add(smartMode);
                        String str = weekdayRoutineItem.f73586id;
                        if (str != null) {
                            smartMode.setId(str);
                        }
                        String str2 = weekdayRoutineItem.name;
                        if (str2 != null) {
                            smartMode.setName(str2);
                        }
                        Integer num = weekdayRoutineItem.f73585en;
                        if (num != null) {
                            smartMode.setEnable(num.intValue());
                        }
                        List<Integer> list2 = weekdayRoutineItem.wday;
                        if (list2 != null) {
                            smartMode.setWeekdays(list2);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        smartMode.setRoutineList(arrayList2);
                        List<TPSmartPlugCommand.SensorTrigger.OriginRoutine> list3 = weekdayRoutineItem.array;
                        if (list3 != null) {
                            for (int i12 = 0; i12 < list3.size(); i12++) {
                                TPSmartPlugCommand.SensorTrigger.OriginRoutine originRoutine = list3.get(i12);
                                if (originRoutine != null) {
                                    Routine routine = new Routine();
                                    arrayList2.add(routine);
                                    Integer num2 = originRoutine.sT;
                                    if (num2 != null) {
                                        routine.setStartTime(num2.intValue());
                                    }
                                    Integer num3 = originRoutine.eT;
                                    if (num3 != null) {
                                        routine.setEndTime(num3.intValue());
                                    }
                                    Integer num4 = originRoutine.clr;
                                    if (num4 != null) {
                                        routine.setColor(num4.intValue());
                                    }
                                    Integer num5 = originRoutine.onTT;
                                    if (num5 != null) {
                                        routine.setOnTriggerType(num5.intValue());
                                    }
                                    Integer num6 = originRoutine.offTT;
                                    if (num6 != null) {
                                        routine.setOffTriggerType(num6.intValue());
                                    }
                                    Integer num7 = originRoutine.offWT;
                                    if (num7 != null) {
                                        routine.setOffWaitTime(num7.intValue());
                                    }
                                    Integer num8 = originRoutine.onST;
                                    if (num8 != null) {
                                        routine.setOnStatus(num8.intValue());
                                    }
                                    Integer num9 = originRoutine.onBrt;
                                    if (num9 != null) {
                                        routine.setOnBrightness(num9.intValue());
                                    }
                                    Integer num10 = originRoutine.onFT;
                                    if (num10 != null) {
                                        routine.setOnFadeTime(num10.intValue());
                                    }
                                    Integer num11 = originRoutine.offFT;
                                    if (num11 != null) {
                                        routine.setOffFadeTime(num11.intValue());
                                    }
                                    ManualAction manualAction = new ManualAction();
                                    routine.setManualAction(manualAction);
                                    TPSmartPlugCommand.SensorTrigger.DefaultManualAction defaultManualAction = originRoutine.MA;
                                    if (defaultManualAction != null) {
                                        Integer num12 = defaultManualAction.onToT;
                                        if (num12 != null) {
                                            manualAction.setOnSleepType(num12);
                                        }
                                        Integer num13 = defaultManualAction.onToS;
                                        if (num13 != null) {
                                            manualAction.setOnSleepSeconds(num13);
                                        }
                                        Integer num14 = defaultManualAction.onToM;
                                        if (num14 != null) {
                                            manualAction.setOnSleepCertainTime(num14);
                                        }
                                        Integer num15 = defaultManualAction.offToT;
                                        if (num15 != null) {
                                            manualAction.setOffSleepType(num15);
                                        }
                                        Integer num16 = defaultManualAction.offToS;
                                        if (num16 != null) {
                                            manualAction.setOffSleepSeconds(num16);
                                        }
                                        Integer num17 = defaultManualAction.offToM;
                                        if (num17 != null) {
                                            manualAction.setOffSleepCertainTime(num17);
                                        }
                                        Integer num18 = defaultManualAction.onST;
                                        if (num18 != null) {
                                            manualAction.setOnBrightnessResumeType(num18);
                                        }
                                        Integer num19 = defaultManualAction.onBrt;
                                        if (num19 != null) {
                                            manualAction.setOnBrightnessResumeValue(num19);
                                        }
                                        Integer num20 = defaultManualAction.onFT;
                                        if (num20 != null) {
                                            manualAction.setOnFadeInTime(num20);
                                        }
                                        Integer num21 = defaultManualAction.offFT;
                                        if (num21 != null) {
                                            manualAction.setOnFadeOutTime(num21);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getWeekdayRoutineResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetBrightnessLevelResponse> setBrightnessLevel(IOTRequest<SetBrightnessLevelRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewLASCommand = TPSmartPlugUtils.newLASCommand(TPSmartPlugCommand.LightSensor.SetBrtLevel.class);
            tPSmartPlugCommandNewLASCommand.lightSensor.set_brt_level.hw_id = ((SetBrightnessLevelRequest) iOTRequest.getData()).getHwId();
            tPSmartPlugCommandNewLASCommand.lightSensor.set_brt_level.index = ((SetBrightnessLevelRequest) iOTRequest.getData()).getIndex();
            tPSmartPlugCommandNewLASCommand.lightSensor.set_brt_level.name = ((SetBrightnessLevelRequest) iOTRequest.getData()).getName();
            tPSmartPlugCommandNewLASCommand.lightSensor.set_brt_level.value = ((SetBrightnessLevelRequest) iOTRequest.getData()).getValue();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewLASCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetBrightnessLevelResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.lightSensor.set_brt_level : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetBrightnessLevelResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetDefaultManualActionResponse> setDefaultManualAction(IOTRequest<SetDefaultManualActionRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewSensorTriggerCommand = TPSmartPlugUtils.newSensorTriggerCommand(TPSmartPlugCommand.SensorTrigger.SetDefaultManualAction.class);
            tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.set_default_manual_action.onToT = ((SetDefaultManualActionRequest) iOTRequest.getData()).getManualAction().getOnSleepType();
            tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.set_default_manual_action.onToS = ((SetDefaultManualActionRequest) iOTRequest.getData()).getManualAction().getOnSleepSeconds();
            tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.set_default_manual_action.onToM = ((SetDefaultManualActionRequest) iOTRequest.getData()).getManualAction().getOnSleepCertainTime();
            tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.set_default_manual_action.offToT = ((SetDefaultManualActionRequest) iOTRequest.getData()).getManualAction().getOffSleepType();
            tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.set_default_manual_action.offToS = ((SetDefaultManualActionRequest) iOTRequest.getData()).getManualAction().getOffSleepSeconds();
            tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.set_default_manual_action.offToM = ((SetDefaultManualActionRequest) iOTRequest.getData()).getManualAction().getOffSleepCertainTime();
            tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.set_default_manual_action.onST = ((SetDefaultManualActionRequest) iOTRequest.getData()).getManualAction().getOnBrightnessResumeType();
            tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.set_default_manual_action.onBrt = ((SetDefaultManualActionRequest) iOTRequest.getData()).getManualAction().getOnBrightnessResumeValue();
            tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.set_default_manual_action.onFT = ((SetDefaultManualActionRequest) iOTRequest.getData()).getManualAction().getOnFadeInTime();
            tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.set_default_manual_action.offFT = ((SetDefaultManualActionRequest) iOTRequest.getData()).getManualAction().getOnFadeOutTime();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSensorTriggerCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDefaultManualActionResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.sensorTrigger.set_default_manual_action : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDefaultManualActionResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartplug.hsall.TPSmartPlug, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceLocationResponse> setDeviceLocation(IOTRequest<SetDeviceLocationRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewSystemCommand = TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.SetDeviceLocation.class);
            Double dValueOf = Double.valueOf(Utils.I(((SetDeviceLocationRequest) iOTRequest.getData()).getLatitude(), -300.0d));
            Double dValueOf2 = Double.valueOf(Utils.I(((SetDeviceLocationRequest) iOTRequest.getData()).getLongitude(), -300.0d));
            Double dValueOf3 = Double.valueOf(dValueOf.doubleValue() * 10000.0d);
            Double dValueOf4 = Double.valueOf(dValueOf2.doubleValue() * 10000.0d);
            tPSmartPlugCommandNewSystemCommand.system.set_dev_location.latitude_i = Integer.valueOf(dValueOf3.intValue());
            tPSmartPlugCommandNewSystemCommand.system.set_dev_location.longitude_i = Integer.valueOf(dValueOf4.intValue());
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSystemCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDeviceLocationResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.set_dev_location : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceLocationResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetLightSensorDarkIndexResponse> setLightSensorDarkIndex(IOTRequest<SetLightSensorDarkIndexRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewLASCommand = TPSmartPlugUtils.newLASCommand(TPSmartPlugCommand.LightSensor.SetDarkIndex.class);
            tPSmartPlugCommandNewLASCommand.lightSensor.set_dark_index.hw_id = ((SetLightSensorDarkIndexRequest) iOTRequest.getData()).getHwId();
            tPSmartPlugCommandNewLASCommand.lightSensor.set_dark_index.dark_index = ((SetLightSensorDarkIndexRequest) iOTRequest.getData()).getDarkIndex();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewLASCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetLightSensorDarkIndexResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.lightSensor.set_dark_index : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetLightSensorEnableResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetLightSensorEnableResponse> setLightSensorEnable(IOTRequest<SetLightSensorEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewLASCommand = TPSmartPlugUtils.newLASCommand(TPSmartPlugCommand.LightSensor.SetEnable.class);
            tPSmartPlugCommandNewLASCommand.lightSensor.set_enable.hw_id = ((SetLightSensorEnableRequest) iOTRequest.getData()).getHwId();
            tPSmartPlugCommandNewLASCommand.lightSensor.set_enable.enable = ((SetLightSensorEnableRequest) iOTRequest.getData()).getEnable();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewLASCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetLightSensorEnableResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.lightSensor.set_enable : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetLightSensorEnableResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetModeResponse> setMode(IOTRequest<SetModeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewSensorTriggerCommand = TPSmartPlugUtils.newSensorTriggerCommand(TPSmartPlugCommand.SensorTrigger.SetMode.class);
            tPSmartPlugCommandNewSensorTriggerCommand.sensorTrigger.set_mode.mode = ((SetModeRequest) iOTRequest.getData()).getMode();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSensorTriggerCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetModeResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.sensorTrigger.set_mode : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetModeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetMotionSensorCodeTimeResponse> setMotionSensorCodeTime(IOTRequest<SetMotionSensorCodeTimeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewPIRCommand = TPSmartPlugUtils.newPIRCommand(TPSmartPlugCommand.MotionSensor.SetColdTime.class);
            tPSmartPlugCommandNewPIRCommand.motionSensor.set_code_time.code_time = ((SetMotionSensorCodeTimeRequest) iOTRequest.getData()).getCodeTime();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewPIRCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetMotionSensorCodeTimeResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.motionSensor.set_code_time : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetMotionSensorEnableResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetMotionSensorEnableResponse> setMotionSensorEnableRequest(IOTRequest<SetMotionSensorEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewPIRCommand = TPSmartPlugUtils.newPIRCommand(TPSmartPlugCommand.MotionSensor.SetEnable.class);
            tPSmartPlugCommandNewPIRCommand.motionSensor.set_enable.enable = ((SetMotionSensorEnableRequest) iOTRequest.getData()).getEnable();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewPIRCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetMotionSensorEnableResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.motionSensor.set_enable : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetMotionSensorEnableResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetMotionSensorTriggerSensitivityResponse> setMotionSensorTriggerSensitivity(IOTRequest<SetMotionSensorTriggerSensitivityRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewPIRCommand = TPSmartPlugUtils.newPIRCommand(TPSmartPlugCommand.MotionSensor.SetTriggerSens.class);
            tPSmartPlugCommandNewPIRCommand.motionSensor.set_trigger_sens.index = ((SetMotionSensorTriggerSensitivityRequest) iOTRequest.getData()).getIndex();
            if (((SetMotionSensorTriggerSensitivityRequest) iOTRequest.getData()).getValue() != null) {
                tPSmartPlugCommandNewPIRCommand.motionSensor.set_trigger_sens.value = ((SetMotionSensorTriggerSensitivityRequest) iOTRequest.getData()).getValue();
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewPIRCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetMotionSensorTriggerSensitivityResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.motionSensor.set_trigger_sens : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetMotionSensorEnableResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartplug.hsall.TPSmartPlug, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<UpdateFwResponse> updateFw(IOTRequest<UpdateFwRequest> iOTRequest) {
        return new SmartPlugFirmwareUpgradeAgent(iOTRequest, SmartPlugFirmwareUpgradeAgent.FirmwareUpgradeVersion.v2).send();
    }
}
