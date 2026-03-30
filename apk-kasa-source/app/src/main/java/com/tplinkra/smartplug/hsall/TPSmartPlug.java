package com.tplinkra.smartplug.hsall;

import com.google.gson.j;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.discovery.DeviceCollector;
import com.tplinkra.discovery.DiscoveryAgentFactory;
import com.tplinkra.discovery.DiscoveryContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import com.tplinkra.iot.devices.common.AccountSyncRequest;
import com.tplinkra.iot.devices.common.AccountSyncResponse;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.BindCloudRequest;
import com.tplinkra.iot.devices.common.BindCloudResponse;
import com.tplinkra.iot.devices.common.CreateAwayModeScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateAwayModeScheduledEventResponse;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.CreateTimerRequest;
import com.tplinkra.iot.devices.common.CreateTimerResponse;
import com.tplinkra.iot.devices.common.DeleteAllAwayModeScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllAwayModeScheduledEventsResponse;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsResponse;
import com.tplinkra.iot.devices.common.DeleteAllTimersRequest;
import com.tplinkra.iot.devices.common.DeleteAllTimersResponse;
import com.tplinkra.iot.devices.common.DeleteAwayModeScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteAwayModeScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteTimerRequest;
import com.tplinkra.iot.devices.common.DeleteTimerResponse;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.DeviceCommonConstant;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.DiscoveryRequest;
import com.tplinkra.iot.devices.common.DiscoveryResponse;
import com.tplinkra.iot.devices.common.EraseRuntimeStatsRequest;
import com.tplinkra.iot.devices.common.EraseRuntimeStatsResponse;
import com.tplinkra.iot.devices.common.Firmware;
import com.tplinkra.iot.devices.common.GetAwayModeScheduleRequest;
import com.tplinkra.iot.devices.common.GetAwayModeScheduleResponse;
import com.tplinkra.iot.devices.common.GetCloudInfoRequest;
import com.tplinkra.iot.devices.common.GetCloudInfoResponse;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.GetDeviceIconRequest;
import com.tplinkra.iot.devices.common.GetDeviceIconResponse;
import com.tplinkra.iot.devices.common.GetFirmwareListRequest;
import com.tplinkra.iot.devices.common.GetFirmwareListResponse;
import com.tplinkra.iot.devices.common.GetLedRequest;
import com.tplinkra.iot.devices.common.GetLedResponse;
import com.tplinkra.iot.devices.common.GetLinkieOnRequest;
import com.tplinkra.iot.devices.common.GetLinkieOnResponse;
import com.tplinkra.iot.devices.common.GetNextScheduledEventRequest;
import com.tplinkra.iot.devices.common.GetNextScheduledEventResponse;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsRequest;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsResponse;
import com.tplinkra.iot.devices.common.GetRuntimeMonthlyStatsRequest;
import com.tplinkra.iot.devices.common.GetRuntimeMonthlyStatsResponse;
import com.tplinkra.iot.devices.common.GetScheduleRequest;
import com.tplinkra.iot.devices.common.GetScheduleResponse;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.GetTimeRequest;
import com.tplinkra.iot.devices.common.GetTimeResponse;
import com.tplinkra.iot.devices.common.GetTimeZoneRequest;
import com.tplinkra.iot.devices.common.GetTimeZoneResponse;
import com.tplinkra.iot.devices.common.GetTimersRequest;
import com.tplinkra.iot.devices.common.GetTimersResponse;
import com.tplinkra.iot.devices.common.GetWiFiInfoRequest;
import com.tplinkra.iot.devices.common.GetWiFiInfoResponse;
import com.tplinkra.iot.devices.common.NextAction;
import com.tplinkra.iot.devices.common.RebootRequest;
import com.tplinkra.iot.devices.common.RebootResponse;
import com.tplinkra.iot.devices.common.ResetRequest;
import com.tplinkra.iot.devices.common.ResetResponse;
import com.tplinkra.iot.devices.common.ScanWiFiRequest;
import com.tplinkra.iot.devices.common.ScanWiFiResponse;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.common.SetAwayModeRequest;
import com.tplinkra.iot.devices.common.SetAwayModeResponse;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.SetDeviceAliasResponse;
import com.tplinkra.iot.devices.common.SetDeviceIconRequest;
import com.tplinkra.iot.devices.common.SetDeviceIconResponse;
import com.tplinkra.iot.devices.common.SetDeviceLocationRequest;
import com.tplinkra.iot.devices.common.SetDeviceLocationResponse;
import com.tplinkra.iot.devices.common.SetDeviceServerRequest;
import com.tplinkra.iot.devices.common.SetDeviceServerResponse;
import com.tplinkra.iot.devices.common.SetLedRequest;
import com.tplinkra.iot.devices.common.SetLedResponse;
import com.tplinkra.iot.devices.common.SetLinkieOnRequest;
import com.tplinkra.iot.devices.common.SetLinkieOnResponse;
import com.tplinkra.iot.devices.common.SetOnboardingStatusRequest;
import com.tplinkra.iot.devices.common.SetOnboardingStatusResponse;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.common.SetRelayStateResponse;
import com.tplinkra.iot.devices.common.SetScheduleRequest;
import com.tplinkra.iot.devices.common.SetScheduleResponse;
import com.tplinkra.iot.devices.common.SetTimeZoneRequest;
import com.tplinkra.iot.devices.common.SetTimeZoneResponse;
import com.tplinkra.iot.devices.common.SetWiFiInfoRequest;
import com.tplinkra.iot.devices.common.SetWiFiInfoResponse;
import com.tplinkra.iot.devices.common.Stat;
import com.tplinkra.iot.devices.common.TimeZone;
import com.tplinkra.iot.devices.common.Timer;
import com.tplinkra.iot.devices.common.UnbindCloudRequest;
import com.tplinkra.iot.devices.common.UnbindCloudResponse;
import com.tplinkra.iot.devices.common.UpdateAwayModeScheduledEventRequest;
import com.tplinkra.iot.devices.common.UpdateAwayModeScheduledEventResponse;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.devices.common.UpdateFwResponse;
import com.tplinkra.iot.devices.common.UpdateScheduledEventRequest;
import com.tplinkra.iot.devices.common.UpdateScheduledEventResponse;
import com.tplinkra.iot.devices.common.UpdateTimerRequest;
import com.tplinkra.iot.devices.common.UpdateTimerResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetSupHoldOnRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetSupHoldOnResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetSupHoldOnRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetSupHoldOnResponse;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import com.tplinkra.iot.devices.smartplug.impl.ErasePowerConsumptionStatsRequest;
import com.tplinkra.iot.devices.smartplug.impl.ErasePowerConsumptionStatsResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionDailyStatsRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionDailyStatsResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionMonthlyStatsRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionMonthlyStatsResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetRealTimePowerConsumptionRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetRealTimePowerConsumptionResponse;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugSystemInfoResponse;
import com.tplinkra.iot.discovery.DiscoveryType;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.smartplug.hsall.api.SmartPlugFirmwareUpgradeAgent;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugCommand;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugUtils;
import com.tplinkra.tpcommon.discovery.TPCommonDiscoveryAgent;
import com.tplinkra.tpcommon.discovery.TPDiscoveryUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class TPSmartPlug extends AbstractSmartPlug {
    public static final int ERR_CODE_RULE_CONFLICT = -12;
    private int delayTime;
    private SDKLogger logger;

    public TPSmartPlug(MessageBroker messageBroker) {
        super(messageBroker);
        this.logger = SDKLogger.v(TPSmartPlug.class);
        this.delayTime = 0;
    }

    private void populateAntiTheftBaseRule(TPSmartPlugCommand.AntiTheft.BaseRuleMethod baseRuleMethod, Schedule schedule) {
        baseRuleMethod.f73568id = schedule.getId();
        baseRuleMethod.name = schedule.getName();
        baseRuleMethod.enable = Integer.valueOf(schedule.getEnabled().booleanValue() ? 1 : 0);
        baseRuleMethod.stime_opt = Integer.valueOf(schedule.getTimeOption().getValue());
        baseRuleMethod.smin = schedule.getMin();
        baseRuleMethod.etime_opt = Integer.valueOf(schedule.getEndTimeOption().getValue());
        baseRuleMethod.emin = schedule.getEndMin();
        baseRuleMethod.repeat = Integer.valueOf(schedule.getRepeating().booleanValue() ? 1 : 0);
        baseRuleMethod.year = schedule.getYear();
        baseRuleMethod.month = schedule.getMonth();
        baseRuleMethod.day = schedule.getDay();
        baseRuleMethod.frequency = schedule.getFrequency();
        baseRuleMethod.wday = schedule.getWday();
        baseRuleMethod.duration = schedule.getDuration();
        baseRuleMethod.lastFor = schedule.getLastFor();
        baseRuleMethod.force = schedule.getForce();
        baseRuleMethod.latitude = schedule.getLatitude();
        baseRuleMethod.longitude = schedule.getLongitude();
    }

    private void populateCountDownBaseRule(TPSmartPlugCommand.CountDown.BaseRuleMethod baseRuleMethod, Timer timer) {
        baseRuleMethod.f73572id = timer.getId();
        baseRuleMethod.name = timer.getName();
        baseRuleMethod.enable = Integer.valueOf(timer.getEnable().booleanValue() ? 1 : 0);
        baseRuleMethod.act = Integer.valueOf(timer.getAction().getValue());
        baseRuleMethod.delay = timer.getDelay();
    }

    private void setLegacyDeviceSefServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewCloudCommand = TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.LegacySetSefServerUrl.class);
            SetDeviceServerRequest setDeviceServerRequest = (SetDeviceServerRequest) iOTRequest.getData();
            tPSmartPlugCommandNewCloudCommand.cnCloud.set_sefserver_url.server = IOTUtils.y(setDeviceServerRequest.getSefServer());
            TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewCloudCommand).send();
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
    }

    private void setLegacyDeviceServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewCloudCommand = TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.LegacySetServerUrl.class);
            SetDeviceServerRequest setDeviceServerRequest = (SetDeviceServerRequest) iOTRequest.getData();
            tPSmartPlugCommandNewCloudCommand.cnCloud.set_server_url.server = IOTUtils.y(setDeviceServerRequest.getDeviceServer());
            TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewCloudCommand).send();
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
    }

    private IOTResponse<SetDeviceServerResponse> setSefServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewCloudCommand = TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.SetSefServerUrl.class);
            tPSmartPlugCommandNewCloudCommand.cnCloud.set_n_sefserver_url.server = ((SetDeviceServerRequest) iOTRequest.getData()).getSefServer();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewCloudCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.set_n_sefserver_url : null);
            IOTResponse iOTResponseClone = iOTResponseCheckError;
            if (iOTResponseCheckError == null) {
                iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceServerResponse());
            }
            setLegacyDeviceSefServer(iOTRequest);
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<AccountSyncResponse> accountSync(IOTRequest<AccountSyncRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewCloudCommand = TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.AccountSync.class);
            if (((AccountSyncRequest) iOTRequest.getData()).getNewKlap() == null || !((AccountSyncRequest) iOTRequest.getData()).getNewKlap().booleanValue()) {
                tPSmartPlugCommandNewCloudCommand.cnCloud.account_sync.username_md5 = ((AccountSyncRequest) iOTRequest.getData()).getUsernameMd5();
                tPSmartPlugCommandNewCloudCommand.cnCloud.account_sync.pwd_md5 = ((AccountSyncRequest) iOTRequest.getData()).getPasswordMd5();
            } else {
                tPSmartPlugCommandNewCloudCommand.cnCloud.account_sync.username_sha1 = ((AccountSyncRequest) iOTRequest.getData()).getUsernameSha1();
                tPSmartPlugCommandNewCloudCommand.cnCloud.account_sync.pwd_sha1 = ((AccountSyncRequest) iOTRequest.getData()).getPasswordSha1();
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewCloudCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<AccountSyncResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.bind : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new AccountSyncResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<BindCloudResponse> bindCloud(IOTRequest<BindCloudRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewCloudCommand = TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.Bind.class);
            tPSmartPlugCommandNewCloudCommand.cnCloud.bind.username = ((BindCloudRequest) iOTRequest.getData()).getUsername();
            tPSmartPlugCommandNewCloudCommand.cnCloud.bind.password = ((BindCloudRequest) iOTRequest.getData()).getPassword();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewCloudCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<BindCloudResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.bind : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new BindCloudResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<CreateAwayModeScheduledEventResponse> createAwayModeScheduledEvent(IOTRequest<CreateAwayModeScheduledEventRequest> iOTRequest) {
        IOTResponse iOTResponseClone;
        try {
            checkRequired(iOTRequest);
            CreateAwayModeScheduledEventRequest createAwayModeScheduledEventRequest = (CreateAwayModeScheduledEventRequest) iOTRequest.getData();
            TPSmartPlugCommand tPSmartPlugCommandNewAntiTheftCommand = TPSmartPlugUtils.newAntiTheftCommand(TPSmartPlugCommand.AntiTheft.AddRule.class);
            Schedule awayModeSchedule = createAwayModeScheduledEventRequest.getAwayModeSchedule();
            if (awayModeSchedule == null) {
                return null;
            }
            tPSmartPlugCommandNewAntiTheftCommand.anti_theft.set_overall_enable.enable = 1;
            populateAntiTheftBaseRule(tPSmartPlugCommandNewAntiTheftCommand.anti_theft.add_rule, awayModeSchedule);
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewAntiTheftCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewAntiTheftCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.anti_theft.add_rule : null);
            CreateAwayModeScheduledEventResponse createAwayModeScheduledEventResponse = new CreateAwayModeScheduledEventResponse();
            if (iOTResponseCheckError == null) {
                iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, createAwayModeScheduledEventResponse);
            } else {
                iOTResponseCheckError.setData(createAwayModeScheduledEventResponse);
                iOTResponseClone = iOTResponseCheckError;
            }
            String str = tPSmartPlugResponse.anti_theft.add_rule.f73568id;
            if (str != null) {
                createAwayModeScheduledEventResponse.setId(str);
            }
            String str2 = tPSmartPlugResponse.anti_theft.add_rule.conflict_id;
            if (str2 != null) {
                createAwayModeScheduledEventResponse.setConflictId(str2);
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<CreateScheduledEventResponse> createScheduledEvent(IOTRequest<CreateScheduledEventRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            CreateScheduledEventRequest createScheduledEventRequest = (CreateScheduledEventRequest) iOTRequest.getData();
            TPSmartPlugCommand tPSmartPlugCommandNewScheduleCommand = TPSmartPlugUtils.newScheduleCommand(TPSmartPlugCommand.Schedule.AddRule.class);
            Schedule schedule = createScheduledEventRequest.getSchedule();
            if (schedule == null) {
                return null;
            }
            populateBaseRule(tPSmartPlugCommandNewScheduleCommand.schedule.add_rule, schedule);
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewScheduleCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewScheduleCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<CreateScheduledEventResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.add_rule : null);
            CreateScheduledEventResponse createScheduledEventResponse = new CreateScheduledEventResponse();
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            if (tPSmartPlugResponse != null) {
                String str = tPSmartPlugResponse.schedule.add_rule.f73576id;
                if (str != null) {
                    createScheduledEventResponse.setId(str);
                }
                String str2 = tPSmartPlugResponse.schedule.add_rule.conflict_id;
                if (str2 != null) {
                    createScheduledEventResponse.setConflictId(str2);
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, createScheduledEventResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<CreateTimerResponse> createTimer(IOTRequest<CreateTimerRequest> iOTRequest) {
        IOTResponse iOTResponseClone;
        try {
            checkRequired(iOTRequest);
            CreateTimerRequest createTimerRequest = (CreateTimerRequest) iOTRequest.getData();
            TPSmartPlugCommand tPSmartPlugCommandNewCountDownCommand = TPSmartPlugUtils.newCountDownCommand(TPSmartPlugCommand.CountDown.AddRule.class);
            Timer timer = createTimerRequest.getTimer();
            if (timer == null) {
                throw new InvalidRequestException("data.timers is required");
            }
            if (tPSmartPlugCommandNewCountDownCommand != null) {
                populateCountDownBaseRule(tPSmartPlugCommandNewCountDownCommand.count_down.add_rule, timer);
            }
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewCountDownCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewCountDownCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.count_down.add_rule : null);
            CreateTimerResponse createTimerResponse = new CreateTimerResponse();
            if (iOTResponseCheckError == null) {
                iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, createTimerResponse);
            } else {
                iOTResponseCheckError.setData(createTimerResponse);
                iOTResponseClone = iOTResponseCheckError;
            }
            if (tPSmartPlugResponse != null) {
                String str = tPSmartPlugResponse.count_down.add_rule.f73572id;
                if (str != null) {
                    createTimerResponse.setId(str);
                }
                String str2 = tPSmartPlugResponse.count_down.add_rule.conflict_id;
                if (str2 != null) {
                    createTimerResponse.setConflictId(str2);
                }
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteAllAwayModeScheduledEventsResponse> deleteAllAwayModeScheduledEvents(IOTRequest<DeleteAllAwayModeScheduledEventsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewAntiTheftCommand = TPSmartPlugUtils.newAntiTheftCommand(TPSmartPlugCommand.AntiTheft.DeleteAllRules.class);
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewAntiTheftCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewAntiTheftCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteAllAwayModeScheduledEventsResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.anti_theft.delete_all_rules : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteAllAwayModeScheduledEventsResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newScheduleCommand(TPSmartPlugCommand.Schedule.DeleteAllRules.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteAllScheduledEventsResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.delete_all_rules : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteAllScheduledEventsResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteAllTimersResponse> deleteAllTimers(IOTRequest<DeleteAllTimersRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewCountDownCommand = TPSmartPlugUtils.newCountDownCommand(TPSmartPlugCommand.CountDown.DeleteAllRules.class);
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewCountDownCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewCountDownCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteAllTimersResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.count_down.delete_all_rules : null);
            DeleteAllTimersResponse deleteAllTimersResponse = new DeleteAllTimersResponse();
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, deleteAllTimersResponse);
            }
            iOTResponseCheckError.setData(deleteAllTimersResponse);
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteAwayModeScheduledEventResponse> deleteAwayModeScheduledEvent(IOTRequest<DeleteAwayModeScheduledEventRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            DeleteAwayModeScheduledEventRequest deleteAwayModeScheduledEventRequest = (DeleteAwayModeScheduledEventRequest) iOTRequest.getData();
            TPSmartPlugCommand tPSmartPlugCommandNewAntiTheftCommand = TPSmartPlugUtils.newAntiTheftCommand(TPSmartPlugCommand.AntiTheft.DeleteRule.class);
            tPSmartPlugCommandNewAntiTheftCommand.anti_theft.delete_rule.f73569id = deleteAwayModeScheduledEventRequest.getId();
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewAntiTheftCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewAntiTheftCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteAwayModeScheduledEventResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.anti_theft.delete_rule : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteAwayModeScheduledEventResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteScheduledEventResponse> deleteScheduledEvent(IOTRequest<DeleteScheduledEventRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            DeleteScheduledEventRequest deleteScheduledEventRequest = (DeleteScheduledEventRequest) iOTRequest.getData();
            TPSmartPlugCommand tPSmartPlugCommandNewScheduleCommand = TPSmartPlugUtils.newScheduleCommand(TPSmartPlugCommand.Schedule.DeleteRule.class);
            tPSmartPlugCommandNewScheduleCommand.schedule.delete_rule.f73577id = deleteScheduledEventRequest.getId();
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewScheduleCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewScheduleCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteScheduledEventResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.delete_rule : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteScheduledEventResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteTimerResponse> deleteTimer(IOTRequest<DeleteTimerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            DeleteTimerRequest deleteTimerRequest = (DeleteTimerRequest) iOTRequest.getData();
            TPSmartPlugCommand tPSmartPlugCommandNewCountDownCommand = TPSmartPlugUtils.newCountDownCommand(TPSmartPlugCommand.CountDown.DeleteRule.class);
            if (tPSmartPlugCommandNewCountDownCommand != null) {
                tPSmartPlugCommandNewCountDownCommand.count_down.delete_rule.f73573id = deleteTimerRequest.getId();
            }
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewCountDownCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewCountDownCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteTimerResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.count_down.delete_rule : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteTimerResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.Discoverable
    public IOTResponse<DiscoveryResponse> discover(IOTRequest<DiscoveryRequest> iOTRequest) {
        try {
            TPCommonDiscoveryAgent tPCommonDiscoveryAgent = new TPCommonDiscoveryAgent(DiscoveryAgentFactory.getDiscoveryAgentConfig(DeviceRegistry.DiscoveryKeys.TPLINK_V1));
            DiscoveryContext discoveryContext = new DiscoveryContext();
            ArrayList arrayList = new ArrayList();
            discoveryContext.setDeviceCollector(new a(arrayList));
            tPCommonDiscoveryAgent.setDiscoveryContext(discoveryContext);
            tPCommonDiscoveryAgent.discoverLocal();
            DiscoveryResponse discoveryResponse = new DiscoveryResponse();
            discoveryResponse.setDevices(arrayList);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, discoveryResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<ErasePowerConsumptionStatsResponse> erasePowerConsumptionStats(IOTRequest<ErasePowerConsumptionStatsRequest> iOTRequest) {
        checkRequired(iOTRequest);
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newEMeterCommand(TPSmartPlugCommand.EMeter.EraseEMeterStat.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ErasePowerConsumptionStatsResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.emeter.erase_emeter_stat : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ErasePowerConsumptionStatsResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<EraseRuntimeStatsResponse> eraseRuntimeStats(IOTRequest<EraseRuntimeStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newScheduleCommand(TPSmartPlugCommand.Schedule.EraseRuntimeStat.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<EraseRuntimeStatsResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.erase_runtime_stat : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new EraseRuntimeStatsResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetAwayModeScheduleResponse> getAwayModeSchedule(IOTRequest<GetAwayModeScheduleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewAntiTheftCommand = TPSmartPlugUtils.newAntiTheftCommand(TPSmartPlugCommand.AntiTheft.GetRules.class);
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewAntiTheftCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewAntiTheftCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetAwayModeScheduleResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.anti_theft.get_rules : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetAwayModeScheduleResponse getAwayModeScheduleResponse = new GetAwayModeScheduleResponse();
            TPSmartPlugCommand.AntiTheft antiTheft = tPSmartPlugResponse.anti_theft;
            if (antiTheft != null) {
                TPSmartPlugCommand.AntiTheft.GetRules getRules = antiTheft.get_rules;
                ArrayList arrayList = new ArrayList();
                List<TPSmartPlugCommand.AntiTheft.Rule> list = getRules.rule_list;
                if (list != null) {
                    for (TPSmartPlugCommand.AntiTheft.Rule rule : list) {
                        Schedule schedule = new Schedule();
                        arrayList.add(schedule);
                        schedule.setId(rule.f73570id);
                        schedule.setName(rule.name);
                        schedule.setEnabled(Boolean.valueOf(Utils.J(rule.enable, 0) == 1));
                        schedule.setRepeating(Boolean.valueOf(Utils.J(rule.repeat, 0) == 1));
                        schedule.setMin(rule.smin);
                        schedule.setEndMin(rule.emin);
                        schedule.setFrequency(rule.frequency);
                        Integer num = rule.stime_opt;
                        if (num != null) {
                            schedule.setTimeOption(Schedule.TimeOption.fromValue(num.intValue()));
                        }
                        Integer num2 = rule.etime_opt;
                        if (num2 != null) {
                            schedule.setEndTimeOption(Schedule.TimeOption.fromValue(num2.intValue()));
                        }
                        schedule.setYear(rule.year);
                        schedule.setMonth(rule.month);
                        schedule.setDay(rule.day);
                        List<Integer> list2 = rule.wday;
                        if (list2 != null) {
                            schedule.setWday(list2);
                        }
                    }
                }
                getAwayModeScheduleResponse.setAwayModeSchedules(arrayList);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getAwayModeScheduleResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetCloudInfoResponse> getCloudInfo(IOTRequest<GetCloudInfoRequest> iOTRequest) {
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.GetInfo.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetCloudInfoResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.get_info : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            TPSmartPlugCommand.CnCloud.GetInfo getInfo = tPSmartPlugResponse.cnCloud.get_info;
            GetCloudInfoResponse getCloudInfoResponse = new GetCloudInfoResponse();
            getCloudInfoResponse.setCertificationStatus(getInfo.illegalType);
            getCloudInfoResponse.setFwDownloadInfoPage(getInfo.fwDIPage);
            getCloudInfoResponse.setFwNotifyType(getInfo.fwNotifyType);
            getCloudInfoResponse.setIsBinded(Boolean.valueOf(getInfo.binded.intValue() == 1));
            getCloudInfoResponse.setIsCloudConnectionActive(Boolean.valueOf(getInfo.cld_connection.intValue() == 1));
            getCloudInfoResponse.setServer(getInfo.server);
            getCloudInfoResponse.setStopConnect(getInfo.stopConnect);
            getCloudInfoResponse.setTcspInfo(getInfo.tcspInfo);
            getCloudInfoResponse.setTcspStatus(getInfo.tcspStatus);
            getCloudInfoResponse.setUsername(getInfo.username);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getCloudInfoResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_SWITCH;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.Discoverable
    public DeviceContext getDeviceContext(String str) {
        j jVarS0 = Utils.s0(str);
        DeviceContextImpl deviceContext = TPDiscoveryUtils.toDeviceContext(jVarS0);
        deviceContext.setDeviceState(getDeviceState(jVarS0));
        return deviceContext;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetDeviceIconResponse> getDeviceIcon(IOTRequest<GetDeviceIconRequest> iOTRequest) {
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.GetDeviceIcon.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetDeviceIconResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.get_dev_icon : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            TPSmartPlugCommand.System.GetDeviceIcon getDeviceIcon = tPSmartPlugResponse.system.get_dev_icon;
            GetDeviceIconResponse getDeviceIconResponse = new GetDeviceIconResponse();
            getDeviceIconResponse.setHash(getDeviceIcon.hash);
            getDeviceIconResponse.setIcon(getDeviceIcon.icon);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDeviceIconResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    protected DeviceState getDeviceState(j jVar) {
        j jVarU;
        j jVarU2 = jVar.u("system");
        if (jVarU2 == null || (jVarU = jVarU2.u("get_sysinfo")) == null) {
            return null;
        }
        SmartPlugDeviceState smartPlugDeviceState = new SmartPlugDeviceState();
        smartPlugDeviceState.setRelayState(Integer.valueOf(jVarU.s("relay_state").c()));
        smartPlugDeviceState.setOnTime(Integer.valueOf(jVarU.s("on_time").c()));
        smartPlugDeviceState.setActiveMode(jVarU.s("active_mode").j());
        smartPlugDeviceState.setFeature(jVarU.s("feature").j());
        if (jVarU.v("ntc_state")) {
            smartPlugDeviceState.setOverheatState(Integer.valueOf(jVarU.s("ntc_state").c()));
        }
        if (jVarU.v("relay_mode")) {
            smartPlugDeviceState.setRelayMode(jVarU.s("relay_mode").j());
        }
        j jVarU3 = jVarU.u("next_action");
        if (jVarU3 != null) {
            NextAction nextAction = new NextAction();
            nextAction.setId(Utils.W(jVarU3, "id"));
            nextAction.setScheduleTime(Utils.U(jVarU3, "schd_sec"));
            nextAction.setType(Utils.U(jVarU3, "type"));
            nextAction.setAction(Utils.U(jVarU3, "action"));
            smartPlugDeviceState.setNextAction(nextAction);
        }
        Integer numValueOf = Integer.valueOf(jVarU.s("updating").c());
        smartPlugDeviceState.setUpdating(Boolean.valueOf(numValueOf != null && numValueOf.intValue() > 0));
        return smartPlugDeviceState;
    }

    public String getDeviceType() {
        return "IOT.SMARTPLUGSWITCH";
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetFirmwareListResponse> getFirmwareList(IOTRequest<GetFirmwareListRequest> iOTRequest) {
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.GetIntlFwList.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetFirmwareListResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.get_intl_fw_list : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetFirmwareListResponse getFirmwareListResponse = new GetFirmwareListResponse();
            ArrayList arrayList = new ArrayList();
            getFirmwareListResponse.setFwList(arrayList);
            TPSmartPlugCommand.CnCloud.GetIntlFwList getIntlFwList = tPSmartPlugResponse.cnCloud.get_intl_fw_list;
            if (getIntlFwList != null && getIntlFwList.fw_list != null) {
                for (int i11 = 0; i11 < getIntlFwList.fw_list.size(); i11++) {
                    j jVar = getIntlFwList.fw_list.get(i11);
                    Firmware firmware = new Firmware();
                    arrayList.add(firmware);
                    if (jVar.v(DeviceCommonConstant.KEY_FW_TYPE)) {
                        firmware.setFwType(Integer.valueOf(jVar.s(DeviceCommonConstant.KEY_FW_TYPE).c()));
                    }
                    if (jVar.v(DeviceCommonConstant.KEY_FW_VER)) {
                        firmware.setFwVersion(jVar.s(DeviceCommonConstant.KEY_FW_VER).j());
                    }
                    if (jVar.v(DeviceCommonConstant.KEY_FW_RELEASE_DATE)) {
                        firmware.setFwReleaseDate(jVar.s(DeviceCommonConstant.KEY_FW_RELEASE_DATE).j());
                    }
                    if (jVar.v(DeviceCommonConstant.KEY_FW_URL)) {
                        firmware.setFwUrl(jVar.s(DeviceCommonConstant.KEY_FW_URL).j());
                    }
                    if (jVar.v(DeviceCommonConstant.KEY_FW_RELEASE_LOG)) {
                        firmware.setFwReleaseLog(jVar.s(DeviceCommonConstant.KEY_FW_RELEASE_LOG).j());
                    }
                    if (jVar.v(DeviceCommonConstant.KEY_FW_RELEASE_LOG_URL)) {
                        firmware.setFwReleaseLogUrl(jVar.s(DeviceCommonConstant.KEY_FW_RELEASE_LOG_URL).j());
                    }
                    if (jVar.v(DeviceCommonConstant.KEY_FW_LOCATION)) {
                        firmware.setFwLocation(Integer.valueOf(jVar.s(DeviceCommonConstant.KEY_FW_LOCATION).c()));
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getFirmwareListResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetLedResponse> getLed(IOTRequest<GetLedRequest> iOTRequest) {
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(IOTRequest.builder().withRequest(new GetSystemInfoRequest()).withIotContext(iOTRequest.getIotContext()).build(), TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.GetSysInfo.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLedResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.get_sysinfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            TPSmartPlugCommand.System.GetSysInfo getSysInfo = tPSmartPlugResponse.system.get_sysinfo;
            GetLedResponse getLedResponse = new GetLedResponse();
            getLedResponse.setEnable(Integer.valueOf(Utils.J(getSysInfo.led_off, 0) == 0 ? 1 : 0));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getLedResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetLinkieOnResponse> getLinkieOn(IOTRequest<GetLinkieOnRequest> iOTRequest) {
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.GetLinkieOn.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLinkieOnResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.get_lnk_on : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            TPSmartPlugCommand.System.GetLinkieOn getLinkieOn = tPSmartPlugResponse.system.get_lnk_on;
            GetLinkieOnResponse getLinkieOnResponse = new GetLinkieOnResponse();
            getLinkieOnResponse.setLnkOn(getLinkieOn.lnk_on);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getLinkieOnResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetNextScheduledEventResponse> getNextScheduledEvent(IOTRequest<GetNextScheduledEventRequest> iOTRequest) {
        TPSmartPlugCommand.Schedule.GetNextAction getNextAction;
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewScheduleCommand = TPSmartPlugUtils.newScheduleCommand(TPSmartPlugCommand.Schedule.GetNextAction.class);
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewScheduleCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewScheduleCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetNextScheduledEventResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.get_next_action : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetNextScheduledEventResponse getNextScheduledEventResponse = new GetNextScheduledEventResponse();
            if (tPSmartPlugResponse != null && (getNextAction = tPSmartPlugResponse.schedule.get_next_action) != null) {
                int iIntValue = getNextAction.err_code.intValue();
                if (iIntValue != 0) {
                    return iOTRequest.clone(iIntValue, tPSmartPlugResponse.schedule.get_next_action.err_msg);
                }
                TPSmartPlugCommand.Schedule.GetNextAction getNextAction2 = tPSmartPlugResponse.schedule.get_next_action;
                NextAction nextAction = new NextAction();
                nextAction.setId(getNextAction2.f73578id);
                nextAction.setScheduleTime(getNextAction2.schd_time);
                nextAction.setType(getNextAction2.type);
                nextAction.setAction(getNextAction2.action);
                getNextScheduledEventResponse.setNextScheduledEvent(nextAction);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getNextScheduledEventResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetPowerConsumptionResponse> getPowerConsumption(IOTRequest<GetPowerConsumptionRequest> iOTRequest) {
        try {
            TPSmartPlugCommand tPSmartPlugCommandNewEMeterCommand = TPSmartPlugUtils.newEMeterCommand(TPSmartPlugCommand.EMeter.GetSaveInfo.class);
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewEMeterCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewEMeterCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPowerConsumptionResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.emeter.get_saveinfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPowerConsumptionResponse getPowerConsumptionResponse = new GetPowerConsumptionResponse();
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, getPowerConsumptionResponse);
            TPSmartPlugCommand.EMeter.GetSaveInfo getSaveInfo = tPSmartPlugResponse.emeter.get_saveinfo;
            getPowerConsumptionResponse.setEnable(getSaveInfo.enable);
            getPowerConsumptionResponse.setPower(getSaveInfo.power);
            getPowerConsumptionResponse.setTime(getSaveInfo.time);
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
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
                    if (jVar.v("energy")) {
                        stat.setStat(Double.valueOf(jVar.s("energy").b()));
                    }
                }
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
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
                    stat.setYear(Utils.U(jVar, "year"));
                    stat.setMonth(Utils.U(jVar, "month"));
                    stat.setStat(Utils.T(jVar, "energy"));
                }
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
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
            getRealTimePowerConsumptionResponse.setCurrent(getRealTime.current);
            getRealTimePowerConsumptionResponse.setPower(getRealTime.power);
            getRealTimePowerConsumptionResponse.setTotal(getRealTime.total);
            getRealTimePowerConsumptionResponse.setVoltage(getRealTime.voltage);
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetRuntimeDailyStatsResponse> getRuntimeDailyStats(IOTRequest<GetRuntimeDailyStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewScheduleCommand = TPSmartPlugUtils.newScheduleCommand(TPSmartPlugCommand.Schedule.GetDayStat.class);
            tPSmartPlugCommandNewScheduleCommand.schedule.get_daystat.month = ((GetRuntimeDailyStatsRequest) iOTRequest.getData()).getMonth();
            tPSmartPlugCommandNewScheduleCommand.schedule.get_daystat.year = ((GetRuntimeDailyStatsRequest) iOTRequest.getData()).getYear();
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewScheduleCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewScheduleCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetRuntimeDailyStatsResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.get_daystat : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetRuntimeDailyStatsResponse getRuntimeDailyStatsResponse = new GetRuntimeDailyStatsResponse();
            TPSmartPlugCommand.Schedule schedule = tPSmartPlugResponse.schedule;
            if (schedule != null) {
                TPSmartPlugCommand.Schedule.GetDayStat getDayStat = schedule.get_daystat;
                ArrayList arrayList = new ArrayList();
                getRuntimeDailyStatsResponse.setStats(arrayList);
                List<j> list = getDayStat.day_list;
                if (list != null) {
                    for (j jVar : list) {
                        Stat stat = new Stat();
                        arrayList.add(stat);
                        if (jVar.v("year")) {
                            stat.setYear(Integer.valueOf(jVar.s("year").c()));
                        }
                        if (jVar.v("month")) {
                            stat.setMonth(Integer.valueOf(jVar.s("month").c()));
                        }
                        if (jVar.v("day")) {
                            stat.setDay(Integer.valueOf(jVar.s("day").c()));
                        }
                        if (jVar.v("time")) {
                            stat.setStat(Double.valueOf(jVar.s("time").b()));
                        }
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getRuntimeDailyStatsResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetRuntimeMonthlyStatsResponse> getRuntimeMonthlyStats(IOTRequest<GetRuntimeMonthlyStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewScheduleCommand = TPSmartPlugUtils.newScheduleCommand(TPSmartPlugCommand.Schedule.GetMonthStat.class);
            tPSmartPlugCommandNewScheduleCommand.schedule.get_monthstat.year = ((GetRuntimeMonthlyStatsRequest) iOTRequest.getData()).getYear();
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewScheduleCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewScheduleCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetRuntimeMonthlyStatsResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.get_monthstat : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetRuntimeMonthlyStatsResponse getRuntimeMonthlyStatsResponse = new GetRuntimeMonthlyStatsResponse();
            TPSmartPlugCommand.Schedule schedule = tPSmartPlugResponse.schedule;
            if (schedule != null) {
                TPSmartPlugCommand.Schedule.GetMonthStat getMonthStat = schedule.get_monthstat;
                ArrayList arrayList = new ArrayList();
                getRuntimeMonthlyStatsResponse.setStats(arrayList);
                List<j> list = getMonthStat.month_list;
                if (list != null) {
                    for (j jVar : list) {
                        Stat stat = new Stat();
                        arrayList.add(stat);
                        if (jVar.v("year")) {
                            stat.setYear(Integer.valueOf(jVar.s("year").c()));
                        }
                        if (jVar.v("month")) {
                            stat.setMonth(Integer.valueOf(jVar.s("month").c()));
                        }
                        if (jVar.v("time")) {
                            stat.setStat(Double.valueOf(jVar.s("time").b()));
                        }
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getRuntimeMonthlyStatsResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetScheduleResponse> getSchedule(IOTRequest<GetScheduleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewScheduleCommand = TPSmartPlugUtils.newScheduleCommand(TPSmartPlugCommand.Schedule.GetRules.class);
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewScheduleCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewScheduleCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetScheduleResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.get_rules : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetScheduleResponse getScheduleResponse = new GetScheduleResponse();
            TPSmartPlugCommand.Schedule schedule = tPSmartPlugResponse.schedule;
            if (schedule != null) {
                TPSmartPlugCommand.Schedule.GetRules getRules = schedule.get_rules;
                ArrayList arrayList = new ArrayList();
                List<TPSmartPlugCommand.Rule> list = getRules.rule_list;
                if (list != null) {
                    for (TPSmartPlugCommand.Rule rule : list) {
                        Schedule schedule2 = new Schedule();
                        arrayList.add(schedule2);
                        schedule2.setId(rule.f73575id);
                        schedule2.setName(rule.name);
                        schedule2.setEnabled(Boolean.valueOf(rule.enable.intValue() == 1));
                        schedule2.setRepeating(Boolean.valueOf(rule.repeat.intValue() == 1));
                        schedule2.setMin(rule.smin);
                        schedule2.setSoffset(rule.soffset);
                        Integer num = rule.stime_opt;
                        if (num != null) {
                            schedule2.setTimeOption(Schedule.TimeOption.fromValue(num.intValue()));
                        }
                        Integer num2 = rule.sact;
                        if (num2 != null) {
                            schedule2.setAction(Action.fromValue(num2.intValue()));
                        }
                        schedule2.setYear(rule.year);
                        schedule2.setMonth(rule.month);
                        schedule2.setDay(rule.day);
                        List<Integer> list2 = rule.wday;
                        if (list2 != null) {
                            schedule2.setWday(list2);
                        }
                    }
                }
                getScheduleResponse.setScheduleList(arrayList);
                getScheduleResponse.setEnable(Boolean.valueOf(Utils.J(tPSmartPlugResponse.schedule.get_rules.enable, 0) > 0));
                getScheduleResponse.setVersion(tPSmartPlugResponse.schedule.get_rules.version);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getScheduleResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetSupHoldOnResponse> getSupHoldOn(IOTRequest<GetSupHoldOnRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.GetSupHoldOn.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSupHoldOnResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.get_sup_hold_on : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetSupHoldOnResponse getSupHoldOnResponse = new GetSupHoldOnResponse();
            TPSmartPlugCommand.System.GetSupHoldOn getSupHoldOn = tPSmartPlugResponse.system.get_sup_hold_on;
            if (getSupHoldOn != null) {
                getSupHoldOnResponse.setSupHoldOn(getSupHoldOn.sup_hold_on);
                getSupHoldOnResponse.setHoTime(getSupHoldOn.ho_time);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getSupHoldOnResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.GetSysInfo.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSystemInfoResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.get_sysinfo : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, TPSmartPlugUtils.convert(tPSmartPlugResponse.system.get_sysinfo, TPSmartPlugUtils.SUPPORT_FLOATING));
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetTimeResponse> getTime(IOTRequest<GetTimeRequest> iOTRequest) {
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newTimeCommand(TPSmartPlugCommand.Time.GetTime.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetTimeResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.time.get_time : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            TPSmartPlugCommand.Time.GetTime getTime = tPSmartPlugResponse.time.get_time;
            GetTimeResponse getTimeResponse = new GetTimeResponse();
            getTimeResponse.setDay(getTime.mday);
            getTimeResponse.setMonth(getTime.month);
            getTimeResponse.setYear(getTime.year);
            getTimeResponse.setHour(getTime.hour);
            getTimeResponse.setMinutes(getTime.min);
            getTimeResponse.setSeconds(getTime.sec);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getTimeResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetTimeZoneResponse> getTimeZone(IOTRequest<GetTimeZoneRequest> iOTRequest) {
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newTimeCommand(TPSmartPlugCommand.Time.GetTimeZone.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetTimeZoneResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.time.get_timezone : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetTimeZoneResponse getTimeZoneResponse = new GetTimeZoneResponse();
            Integer num = tPSmartPlugResponse.time.get_timezone.index;
            TimeZone timeZoneFromId = num != null ? TimeZone.fromId(num.intValue()) : null;
            if (timeZoneFromId != null) {
                String strResolveStandardIdFromTimeZone = TimeZone.resolveStandardIdFromTimeZone(timeZoneFromId);
                getTimeZoneResponse.setTimezoneId(strResolveStandardIdFromTimeZone);
                if (Utils.k0(strResolveStandardIdFromTimeZone)) {
                    getTimeZoneResponse.setUtcOffset(TimeZone.getOffsetFromStandardId(strResolveStandardIdFromTimeZone));
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getTimeZoneResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetTimersResponse> getTimers(IOTRequest<GetTimersRequest> iOTRequest) {
        TPSmartPlugCommand.CountDown countDown;
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewCountDownCommand = TPSmartPlugUtils.newCountDownCommand(TPSmartPlugCommand.CountDown.GetRules.class);
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewCountDownCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewCountDownCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetTimersResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.count_down.get_rules : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetTimersResponse getTimersResponse = new GetTimersResponse();
            if (tPSmartPlugResponse != null && (countDown = tPSmartPlugResponse.count_down) != null) {
                TPSmartPlugCommand.CountDown.GetRules getRules = countDown.get_rules;
                ArrayList arrayList = new ArrayList();
                List<TPSmartPlugCommand.CountDown.Rule> list = getRules.rule_list;
                if (list != null) {
                    for (TPSmartPlugCommand.CountDown.Rule rule : list) {
                        Timer timer = new Timer();
                        timer.setId(rule.f73574id);
                        timer.setName(rule.name);
                        if (rule.delay.intValue() != 0) {
                            this.delayTime = rule.delay.intValue();
                        }
                        timer.setDelay(Integer.valueOf(rule.delay.intValue() == 0 ? this.delayTime : rule.delay.intValue()));
                        boolean z11 = true;
                        if (rule.enable.intValue() != 1) {
                            z11 = false;
                        }
                        timer.setEnable(Boolean.valueOf(z11));
                        timer.setRemain(rule.remain);
                        Integer num = rule.act;
                        if (num != null) {
                            timer.setAction(Action.fromValue(num.intValue()));
                        }
                        arrayList.add(timer);
                    }
                }
                getTimersResponse.setTimers(arrayList);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getTimersResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetWiFiInfoResponse> getWiFiInfo(IOTRequest<GetWiFiInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newNetIfCommand(TPSmartPlugCommand.NetIf.GetStaInfo.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetWiFiInfoResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.netif.get_stainfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetWiFiInfoResponse getWiFiInfoResponse = new GetWiFiInfoResponse();
            ArrayList arrayList = new ArrayList();
            getWiFiInfoResponse.setWifiInfoList(arrayList);
            TPSmartPlugCommand.NetIf.GetStaInfo getStaInfo = tPSmartPlugResponse.netif.get_stainfo;
            if (getStaInfo != null) {
                AccessPoint accessPoint = new AccessPoint();
                accessPoint.setSsid(getStaInfo.ssid);
                Integer num = getStaInfo.key_type;
                if (num != null) {
                    accessPoint.setKeyType(AccessPointKeyType.fromId(num));
                }
                Integer num2 = getStaInfo.rssi;
                if (num2 != null) {
                    accessPoint.setRssi(num2);
                } else {
                    IOTResponse<GetDeviceContextResponse> deviceContext = getDeviceContext(iOTRequest.clone(new GetDeviceContextRequest()));
                    IOTUtils.a(deviceContext);
                    DeviceContext deviceContext2 = deviceContext.getData().getDeviceContext();
                    accessPoint.setMacAddress(deviceContext2.getDeviceAddress());
                    accessPoint.setRssi(deviceContext2.getRSSI());
                }
                arrayList.add(accessPoint);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getWiFiInfoResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    public void populateBaseRule(TPSmartPlugCommand.Schedule.BaseRuleMethod baseRuleMethod, Schedule schedule) {
        baseRuleMethod.f73576id = schedule.getId();
        baseRuleMethod.name = schedule.getName();
        baseRuleMethod.enable = Integer.valueOf(schedule.getEnabled().booleanValue() ? 1 : 0);
        baseRuleMethod.stime_opt = Integer.valueOf(schedule.getTimeOption().getValue());
        baseRuleMethod.smin = schedule.getMin();
        baseRuleMethod.sact = Integer.valueOf(schedule.getAction().getValue());
        baseRuleMethod.etime_opt = Integer.valueOf(Schedule.TimeOption.NONE.getValue());
        baseRuleMethod.emin = 0;
        baseRuleMethod.eact = Integer.valueOf(Action.NONE.getValue());
        baseRuleMethod.repeat = Integer.valueOf(schedule.getRepeating().booleanValue() ? 1 : 0);
        baseRuleMethod.year = schedule.getYear();
        baseRuleMethod.month = schedule.getMonth();
        baseRuleMethod.day = schedule.getDay();
        baseRuleMethod.wday = schedule.getWday();
        baseRuleMethod.eoffset = schedule.getEoffset();
        baseRuleMethod.soffset = schedule.getSoffset();
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<RebootResponse> reboot(IOTRequest<RebootRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewSystemCommand = TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.Reboot.class);
            tPSmartPlugCommandNewSystemCommand.system.reboot.delay = Integer.valueOf(((RebootRequest) iOTRequest.getData()).getDelay());
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSystemCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<RebootResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.reboot : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new RebootResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<ResetResponse> reset(IOTRequest<ResetRequest> iOTRequest) {
        try {
            TPSmartPlugCommand tPSmartPlugCommandNewSystemCommand = TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.Reset.class);
            tPSmartPlugCommandNewSystemCommand.system.reset.delay = ((ResetRequest) iOTRequest.getData()).getDelay();
            tPSmartPlugCommandNewSystemCommand.system.reset.no_reboot = ((ResetRequest) iOTRequest.getData()).getNoReboot();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSystemCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ResetResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.reset : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ResetResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<ScanWiFiResponse> scanWiFi(IOTRequest<ScanWiFiRequest> iOTRequest) {
        try {
            TPSmartPlugCommand tPSmartPlugCommandNewNetIfCommand = TPSmartPlugUtils.newNetIfCommand(TPSmartPlugCommand.NetIf.GetScanInfo.class);
            tPSmartPlugCommandNewNetIfCommand.netif.get_scaninfo.refresh = ((ScanWiFiRequest) iOTRequest.getData()).getRefresh();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewNetIfCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ScanWiFiResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.netif.get_scaninfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            TPSmartPlugCommand.NetIf.GetScanInfo getScanInfo = tPSmartPlugResponse.netif.get_scaninfo;
            ScanWiFiResponse scanWiFiResponse = new ScanWiFiResponse();
            ArrayList arrayList = new ArrayList();
            scanWiFiResponse.setAccessPoints(arrayList);
            if (getScanInfo != null) {
                Integer num = getScanInfo.wpa3_support;
                if (num == null) {
                    scanWiFiResponse.setWpa3Support(null);
                } else {
                    int iIntValue = num.intValue();
                    boolean z11 = true;
                    if (iIntValue != 1) {
                        z11 = false;
                    }
                    scanWiFiResponse.setWpa3Support(Boolean.valueOf(z11));
                }
                List<j> list = getScanInfo.ap_list;
                if (list != null) {
                    for (j jVar : list) {
                        AccessPoint accessPoint = new AccessPoint();
                        if (jVar.v("ssid")) {
                            accessPoint.setSsid(jVar.s("ssid").j());
                        }
                        if (jVar.v("key_type")) {
                            accessPoint.setKeyType(AccessPointKeyType.fromId(Integer.valueOf(jVar.s("key_type").c())));
                        }
                        if (jVar.v("rssi")) {
                            accessPoint.setRssi(Integer.valueOf(jVar.s("rssi").c()));
                        }
                        if (!Utils.h0(accessPoint.getSsid())) {
                            arrayList.add(accessPoint);
                        }
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, scanWiFiResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetAwayModeResponse> setAwayMode(IOTRequest<SetAwayModeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetAwayModeRequest setAwayModeRequest = (SetAwayModeRequest) iOTRequest.getData();
            TPSmartPlugCommand tPSmartPlugCommandNewAntiTheftCommand = TPSmartPlugUtils.newAntiTheftCommand(TPSmartPlugCommand.AntiTheft.SetOverallEnable.class);
            tPSmartPlugCommandNewAntiTheftCommand.anti_theft.set_overall_enable.enable = setAwayModeRequest.getEnable();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewAntiTheftCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetAwayModeResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.anti_theft.set_overall_enable : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetAwayModeResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceAliasResponse> setDeviceAlias(IOTRequest<SetDeviceAliasRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewSystemCommand = TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.SetDeviceAlias.class);
            tPSmartPlugCommandNewSystemCommand.system.set_dev_alias.alias = ((SetDeviceAliasRequest) iOTRequest.getData()).getAlias();
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewSystemCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSystemCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDeviceAliasResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.set_dev_alias : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceAliasResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceIconResponse> setDeviceIcon(IOTRequest<SetDeviceIconRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewSystemCommand = TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.SetDeviceIcon.class);
            tPSmartPlugCommandNewSystemCommand.system.set_dev_icon.icon = ((SetDeviceIconRequest) iOTRequest.getData()).getIcon();
            tPSmartPlugCommandNewSystemCommand.system.set_dev_icon.hash = ((SetDeviceIconRequest) iOTRequest.getData()).getHash();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSystemCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDeviceIconResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.set_dev_icon : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceIconResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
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
            TPSmartPlugCommand.System.SetDeviceLocation setDeviceLocation = tPSmartPlugCommandNewSystemCommand.system.set_dev_location;
            setDeviceLocation.latitude = dValueOf;
            setDeviceLocation.longitude = dValueOf2;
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

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceServerResponse> setDeviceServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewCloudCommand = TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.SetServerUrl.class);
            SetDeviceServerRequest setDeviceServerRequest = (SetDeviceServerRequest) iOTRequest.getData();
            tPSmartPlugCommandNewCloudCommand.cnCloud.set_n_server_url.server = setDeviceServerRequest.getDeviceServer();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewCloudCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.set_n_server_url : null);
            IOTResponse iOTResponseClone = iOTResponseCheckError;
            if (iOTResponseCheckError == null) {
                iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceServerResponse());
            }
            if (!TextUtils.a(setDeviceServerRequest.getSefServer())) {
                setSefServer(iOTRequest);
            }
            setLegacyDeviceServer(iOTRequest);
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetLedResponse> setLed(IOTRequest<SetLedRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewSystemCommand = TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.SetLEDOff.class);
            tPSmartPlugCommandNewSystemCommand.system.set_led_off.off = Integer.valueOf(((SetLedRequest) iOTRequest.getData()).getEnable().intValue() == 1 ? 0 : 1);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSystemCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetLedResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.set_led_off : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetLedResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetLinkieOnResponse> setLinkieOn(IOTRequest<SetLinkieOnRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewSystemCommand = TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.SetLinkieOn.class);
            tPSmartPlugCommandNewSystemCommand.system.set_lnk_on.lnk_on = ((SetLinkieOnRequest) iOTRequest.getData()).getLnkOn();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSystemCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetLinkieOnResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.set_lnk_on : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetLinkieOnResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetOnboardingStatusResponse> setOnboardingStatus(IOTRequest<SetOnboardingStatusRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewSystemCommand = TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.SetOnboardingStatus.class);
            tPSmartPlugCommandNewSystemCommand.system.set_onboarding_status.value = ((SetOnboardingStatusRequest) iOTRequest.getData()).getStatus();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSystemCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetOnboardingStatusResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.set_onboarding_status : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetOnboardingStatusResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetRelayStateResponse> setRelayState(IOTRequest<SetRelayStateRequest> iOTRequest) {
        try {
            checkRequired((IOTRequest) iOTRequest, true);
            TPSmartPlugCommand tPSmartPlugCommandNewSystemCommand = TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.SetRelayState.class);
            tPSmartPlugCommandNewSystemCommand.system.set_relay_state.state = ((SetRelayStateRequest) iOTRequest.getData()).getState();
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewSystemCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSystemCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetRelayStateResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.set_relay_state : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetRelayStateResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetScheduleResponse> setSchedule(IOTRequest<SetScheduleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewScheduleCommand = TPSmartPlugUtils.newScheduleCommand(TPSmartPlugCommand.Schedule.SetOverallEnable.class);
            tPSmartPlugCommandNewScheduleCommand.schedule.set_overall_enable.enable = ((SetScheduleRequest) iOTRequest.getData()).getEnable();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewScheduleCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetScheduleResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.set_overall_enable : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetScheduleResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetSupHoldOnResponse> setSupHoldOn(IOTRequest<SetSupHoldOnRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetSupHoldOnRequest setSupHoldOnRequest = (SetSupHoldOnRequest) iOTRequest.getData();
            TPSmartPlugCommand tPSmartPlugCommandNewSystemCommand = TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.SetSupHoldOn.class);
            tPSmartPlugCommandNewSystemCommand.system.set_sup_hold_on.sup_hold_on = setSupHoldOnRequest.getSupHoldOn();
            tPSmartPlugCommandNewSystemCommand.system.set_sup_hold_on.ho_time = setSupHoldOnRequest.getHoTime();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewSystemCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetSupHoldOnResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.set_sup_hold_on : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetSupHoldOnResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetTimeZoneResponse> setTimeZone(IOTRequest<SetTimeZoneRequest> iOTRequest) {
        try {
            IOTUtils.b(((SetTimeZoneRequest) iOTRequest.getData()).getTimezoneId(), "SetTimeZoneRequest.timezoneId");
            TPSmartPlugCommand tPSmartPlugCommandNewTimeCommand = TPSmartPlugUtils.newTimeCommand(TPSmartPlugCommand.Time.SetTimeZone.class);
            Calendar calendar = Calendar.getInstance();
            tPSmartPlugCommandNewTimeCommand.time.set_timezone.mday = Integer.valueOf(calendar.get(5));
            tPSmartPlugCommandNewTimeCommand.time.set_timezone.month = Integer.valueOf(calendar.get(2) + 1);
            tPSmartPlugCommandNewTimeCommand.time.set_timezone.year = Integer.valueOf(calendar.get(1));
            tPSmartPlugCommandNewTimeCommand.time.set_timezone.hour = Integer.valueOf(calendar.get(11));
            tPSmartPlugCommandNewTimeCommand.time.set_timezone.min = Integer.valueOf(calendar.get(12));
            tPSmartPlugCommandNewTimeCommand.time.set_timezone.sec = Integer.valueOf(calendar.get(13));
            TimeZone timeZoneResolveFromStandardId = TimeZone.resolveFromStandardId(((SetTimeZoneRequest) iOTRequest.getData()).getTimezoneId());
            if (timeZoneResolveFromStandardId != null) {
                tPSmartPlugCommandNewTimeCommand.time.set_timezone.index = Integer.valueOf(timeZoneResolveFromStandardId.getId());
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewTimeCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetTimeZoneResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.time.set_timezone : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetTimeZoneResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetWiFiInfoResponse> setWiFiInfo(IOTRequest<SetWiFiInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewNetIfCommand = TPSmartPlugUtils.newNetIfCommand(TPSmartPlugCommand.NetIf.SetStaInfo.class);
            tPSmartPlugCommandNewNetIfCommand.netif.set_stainfo.ssid = ((SetWiFiInfoRequest) iOTRequest.getData()).getSsid();
            tPSmartPlugCommandNewNetIfCommand.netif.set_stainfo.key_type = Integer.valueOf(((SetWiFiInfoRequest) iOTRequest.getData()).getKeyType().getId());
            tPSmartPlugCommandNewNetIfCommand.netif.set_stainfo.password = ((SetWiFiInfoRequest) iOTRequest.getData()).getPassword();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewNetIfCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetWiFiInfoResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.netif.set_stainfo : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetWiFiInfoResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<UnbindCloudResponse> unbindCloud(IOTRequest<UnbindCloudRequest> iOTRequest) {
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.Unbind.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<UnbindCloudResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.unbind : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new UnbindCloudResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<UpdateAwayModeScheduledEventResponse> updateAwayModeScheduledEvent(IOTRequest<UpdateAwayModeScheduledEventRequest> iOTRequest) {
        IOTResponse iOTResponseClone;
        try {
            checkRequired(iOTRequest);
            UpdateAwayModeScheduledEventRequest updateAwayModeScheduledEventRequest = (UpdateAwayModeScheduledEventRequest) iOTRequest.getData();
            TPSmartPlugCommand tPSmartPlugCommandNewAntiTheftCommand = TPSmartPlugUtils.newAntiTheftCommand(TPSmartPlugCommand.AntiTheft.EditRule.class);
            Schedule awayModeSchedule = updateAwayModeScheduledEventRequest.getAwayModeSchedule();
            if (awayModeSchedule == null) {
                return null;
            }
            tPSmartPlugCommandNewAntiTheftCommand.anti_theft.set_overall_enable.enable = 1;
            populateAntiTheftBaseRule(tPSmartPlugCommandNewAntiTheftCommand.anti_theft.edit_rule, awayModeSchedule);
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewAntiTheftCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewAntiTheftCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.anti_theft.edit_rule : null);
            UpdateAwayModeScheduledEventResponse updateAwayModeScheduledEventResponse = new UpdateAwayModeScheduledEventResponse();
            if (iOTResponseCheckError == null) {
                iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, updateAwayModeScheduledEventResponse);
            } else {
                iOTResponseCheckError.setData(updateAwayModeScheduledEventResponse);
                iOTResponseClone = iOTResponseCheckError;
            }
            String str = tPSmartPlugResponse.anti_theft.edit_rule.conflict_id;
            if (str != null) {
                updateAwayModeScheduledEventResponse.setConflictId(str);
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<UpdateFwResponse> updateFw(IOTRequest<UpdateFwRequest> iOTRequest) {
        return new SmartPlugFirmwareUpgradeAgent(iOTRequest, SmartPlugFirmwareUpgradeAgent.FirmwareUpgradeVersion.v1).send();
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<UpdateScheduledEventResponse> updateScheduledEvent(IOTRequest<UpdateScheduledEventRequest> iOTRequest) {
        String str;
        try {
            checkRequired(iOTRequest);
            UpdateScheduledEventRequest updateScheduledEventRequest = (UpdateScheduledEventRequest) iOTRequest.getData();
            TPSmartPlugCommand tPSmartPlugCommandNewScheduleCommand = TPSmartPlugUtils.newScheduleCommand(TPSmartPlugCommand.Schedule.EditRule.class);
            Schedule schedule = updateScheduledEventRequest.getSchedule();
            if (schedule == null) {
                return null;
            }
            populateBaseRule(tPSmartPlugCommandNewScheduleCommand.schedule.edit_rule, schedule);
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewScheduleCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewScheduleCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<UpdateScheduledEventResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.edit_rule : null);
            UpdateScheduledEventResponse updateScheduledEventResponse = new UpdateScheduledEventResponse();
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            if (tPSmartPlugResponse != null && (str = tPSmartPlugResponse.schedule.edit_rule.conflict_id) != null) {
                updateScheduledEventResponse.setConflictId(str);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, updateScheduledEventResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<UpdateTimerResponse> updateTimer(IOTRequest<UpdateTimerRequest> iOTRequest) {
        IOTResponse iOTResponseClone;
        String str;
        try {
            checkRequired(iOTRequest);
            UpdateTimerRequest updateTimerRequest = (UpdateTimerRequest) iOTRequest.getData();
            TPSmartPlugCommand tPSmartPlugCommandNewCountDownCommand = TPSmartPlugUtils.newCountDownCommand(TPSmartPlugCommand.CountDown.EditRule.class);
            Timer timer = updateTimerRequest.getTimer();
            IOTUtils.b(timer, "data.timer");
            if (tPSmartPlugCommandNewCountDownCommand != null) {
                populateCountDownBaseRule(tPSmartPlugCommandNewCountDownCommand.count_down.edit_rule, timer);
            }
            if (IOTUtils.R(iOTRequest)) {
                TPSmartPlugUtils.setContextForChild(iOTRequest, tPSmartPlugCommandNewCountDownCommand);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewCountDownCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.count_down.edit_rule : null);
            UpdateTimerResponse updateTimerResponse = new UpdateTimerResponse();
            if (iOTResponseCheckError == null) {
                iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, updateTimerResponse);
            } else {
                iOTResponseCheckError.setData(updateTimerResponse);
                iOTResponseClone = iOTResponseCheckError;
            }
            if (tPSmartPlugResponse != null && (str = tPSmartPlugResponse.count_down.edit_rule.conflict_id) != null) {
                updateTimerResponse.setConflictId(str);
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest) {
        try {
            IOTResponse<GetSystemInfoResponse> systemInfo = getSystemInfo(iOTRequest.clone(new GetSystemInfoRequest()));
            IOTResponseStatus status = systemInfo.getStatus();
            IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
            if (status == iOTResponseStatus) {
                SmartPlugSystemInfoResponse smartPlugSystemInfoResponse = (SmartPlugSystemInfoResponse) systemInfo.getData();
                GetDeviceContextResponse getDeviceContextResponse = new GetDeviceContextResponse();
                getDeviceContextResponse.setDeviceContext(smartPlugSystemInfoResponse.getDeviceContext());
                return iOTRequest.clone(iOTResponseStatus, getDeviceContextResponse);
            }
            throw new IOTRuntimeException(systemInfo.getErrorCode(), systemInfo.getMsg());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    class a implements DeviceCollector {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f73559a;

        a(List list) {
            this.f73559a = list;
        }

        @Override // com.tplinkra.discovery.DeviceCollector
        public void f(DeviceContext deviceContext) {
            this.f73559a.add((DeviceContextImpl) deviceContext);
        }

        @Override // com.tplinkra.discovery.DeviceCollector
        public void c(String str, DiscoveryType discoveryType) {
        }

        @Override // com.tplinkra.discovery.DeviceCollector
        public void d(String str, DiscoveryType discoveryType) {
        }

        @Override // com.tplinkra.discovery.DeviceCollector
        public void b(List<DeviceContext> list, String str, DiscoveryType discoveryType) {
        }

        @Override // com.tplinkra.discovery.DeviceCollector
        public void e(DeviceContext deviceContext, List<DeviceContext> list, String str, DiscoveryType discoveryType) {
        }
    }
}
