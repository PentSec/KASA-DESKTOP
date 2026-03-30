package com.tplinkra.smartplug.linkie;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.device.DeviceClient;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.BindCloudRequest;
import com.tplinkra.iot.devices.common.BindCloudResponse;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.CreateTimerRequest;
import com.tplinkra.iot.devices.common.CreateTimerResponse;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsResponse;
import com.tplinkra.iot.devices.common.DeleteAllTimersRequest;
import com.tplinkra.iot.devices.common.DeleteAllTimersResponse;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.EraseRuntimeStatsRequest;
import com.tplinkra.iot.devices.common.EraseRuntimeStatsResponse;
import com.tplinkra.iot.devices.common.Firmware;
import com.tplinkra.iot.devices.common.GetCloudInfoRequest;
import com.tplinkra.iot.devices.common.GetCloudInfoResponse;
import com.tplinkra.iot.devices.common.GetFirmwareListRequest;
import com.tplinkra.iot.devices.common.GetFirmwareListResponse;
import com.tplinkra.iot.devices.common.GetNextScheduledEventRequest;
import com.tplinkra.iot.devices.common.GetNextScheduledEventResponse;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsRequest;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsResponse;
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
import com.tplinkra.iot.devices.common.NextAction;
import com.tplinkra.iot.devices.common.OnOffState;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.common.SetDeviceServerRequest;
import com.tplinkra.iot.devices.common.SetDeviceServerResponse;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.common.SetRelayStateResponse;
import com.tplinkra.iot.devices.common.SetTimeZoneRequest;
import com.tplinkra.iot.devices.common.SetTimeZoneResponse;
import com.tplinkra.iot.devices.common.Stat;
import com.tplinkra.iot.devices.common.TimeZone;
import com.tplinkra.iot.devices.common.Timer;
import com.tplinkra.iot.devices.common.UnbindCloudRequest;
import com.tplinkra.iot.devices.common.UnbindCloudResponse;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.devices.common.UpdateFwResponse;
import com.tplinkra.iot.devices.common.UpdateScheduledEventRequest;
import com.tplinkra.iot.devices.common.UpdateScheduledEventResponse;
import com.tplinkra.iot.devices.common.UpdateTimerRequest;
import com.tplinkra.iot.devices.common.UpdateTimerResponse;
import com.tplinkra.iot.devices.router.impl.SetTimeRequest;
import com.tplinkra.iot.devices.router.impl.SetTimeResponse;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugSystemInfoResponse;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.smartplug.linkie.api.LinkieSmartPlugCommand;
import com.tplinkra.smartplug.linkie.api.LinkieSmartPlugFirmwareUpgradeAgent;
import com.tplinkra.smartplug.linkie.api.LinkieSmartPlugUtils;
import com.tplinkra.tpcommon.model.smartlife.iot.common.cloud.methods.Bind;
import com.tplinkra.tpcommon.model.smartlife.iot.common.cloud.methods.GetInfo;
import com.tplinkra.tpcommon.model.smartlife.iot.common.cloud.methods.Unbind;
import com.tplinkra.tpcommon.model.smartlife.iot.common.timesetting.TimeSetting;
import com.tplinkra.tpcommon.model.smartlife.iot.common.timesetting.methods.GetTime;
import com.tplinkra.tpcommon.model.smartlife.iot.common.timesetting.methods.GetTimeZone;
import com.tplinkra.tpcommon.model.smartlife.iot.common.timesetting.methods.SetTime;
import com.tplinkra.tpcommon.model.smartlife.iot.common.timesetting.methods.SetTimeZone;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import java.util.ArrayList;
import java.util.List;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class LinkieSmartPlug extends AbstractSmartPlug {
    private static final String UTC = "UTC";
    private SDKLogger logger;

    public LinkieSmartPlug(MessageBroker messageBroker) {
        super(messageBroker);
        this.logger = SDKLogger.v(LinkieSmartPlug.class);
    }

    private void populateCountDownBaseRule(LinkieSmartPlugCommand.CountDown.BaseRuleMethod baseRuleMethod, Timer timer) {
        baseRuleMethod.f73588id = timer.getId();
        baseRuleMethod.name = timer.getName();
        baseRuleMethod.enable = timer.getEnable();
        baseRuleMethod.act = Integer.valueOf(timer.getAction().getValue());
        baseRuleMethod.delay_sec = timer.getDelay();
    }

    public IOTResponse<SetTimeResponse> _setTime(IOTRequest<SetTimeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieSmartPlugCommand linkieSmartPlugCommandNewDateTimeCommand = LinkieSmartPlugUtils.newDateTimeCommand(SetTime.class);
            SetTimeRequest setTimeRequest = (SetTimeRequest) iOTRequest.getData();
            DateTime dateTime = new DateTime(setTimeRequest.getYear().intValue(), setTimeRequest.getMonth().intValue(), setTimeRequest.getDay().intValue(), setTimeRequest.getHour().intValue(), setTimeRequest.getMinute().intValue());
            SetTime setTime = linkieSmartPlugCommandNewDateTimeCommand.dateTime.set_time;
            setTime.mode = "AUTO";
            setTime.epoch_sec = Long.valueOf(dateTime.getMillis() / 1000);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, linkieSmartPlugCommandNewDateTimeCommand).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetTimeResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.dateTime.set_time : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetTimeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<BindCloudResponse> bindCloud(IOTRequest<BindCloudRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieSmartPlugCommand linkieSmartPlugCommandNewCloudCommand = LinkieSmartPlugUtils.newCloudCommand(Bind.class);
            linkieSmartPlugCommandNewCloudCommand.cloud.bind.username = ((BindCloudRequest) iOTRequest.getData()).getUsername();
            linkieSmartPlugCommandNewCloudCommand.cloud.bind.password = ((BindCloudRequest) iOTRequest.getData()).getPassword();
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, linkieSmartPlugCommandNewCloudCommand).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<BindCloudResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.cloud.bind : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new BindCloudResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<CreateScheduledEventResponse> createScheduledEvent(IOTRequest<CreateScheduledEventRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            CreateScheduledEventRequest createScheduledEventRequest = (CreateScheduledEventRequest) iOTRequest.getData();
            LinkieSmartPlugCommand linkieSmartPlugCommandNewScheduleCommand = LinkieSmartPlugUtils.newScheduleCommand(LinkieSmartPlugCommand.Schedule.AddRule.class);
            Schedule schedule = createScheduledEventRequest.getSchedule();
            IOTUtils.b(schedule, "schedule");
            populateBaseRule(linkieSmartPlugCommandNewScheduleCommand.schedule.add_rule, schedule);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, linkieSmartPlugCommandNewScheduleCommand).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<CreateScheduledEventResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.add_rule : null);
            CreateScheduledEventResponse createScheduledEventResponse = new CreateScheduledEventResponse();
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            String str = tPSmartPlugResponse.schedule.add_rule.f73591id;
            if (str != null) {
                createScheduledEventResponse.setId(str);
            }
            String str2 = tPSmartPlugResponse.schedule.add_rule.conflict_id;
            if (str2 != null) {
                createScheduledEventResponse.setConflictId(str2);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, createScheduledEventResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<CreateTimerResponse> createTimer(IOTRequest<CreateTimerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            CreateTimerRequest createTimerRequest = (CreateTimerRequest) iOTRequest.getData();
            LinkieSmartPlugCommand linkieSmartPlugCommandNewCountDownCommand = LinkieSmartPlugUtils.newCountDownCommand(LinkieSmartPlugCommand.CountDown.AddRule.class);
            Timer timer = createTimerRequest.getTimer();
            IOTUtils.b(timer, "countdown");
            if (linkieSmartPlugCommandNewCountDownCommand != null) {
                populateCountDownBaseRule(linkieSmartPlugCommandNewCountDownCommand.countDown.add_rule, timer);
            }
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, linkieSmartPlugCommandNewCountDownCommand).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<CreateTimerResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.countDown.add_rule : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            CreateTimerResponse createTimerResponse = new CreateTimerResponse();
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, createTimerResponse);
            if (tPSmartPlugResponse != null) {
                String str = tPSmartPlugResponse.countDown.add_rule.f73588id;
                if (str != null) {
                    createTimerResponse.setId(str);
                }
                String str2 = tPSmartPlugResponse.countDown.add_rule.conflict_id;
                if (str2 != null) {
                    createTimerResponse.setConflictId(str2);
                }
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, LinkieSmartPlugUtils.newScheduleCommand(LinkieSmartPlugCommand.Schedule.DeleteAllRules.class)).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteAllScheduledEventsResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.delete_all_rules : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteAllScheduledEventsResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteAllTimersResponse> deleteAllTimers(IOTRequest<DeleteAllTimersRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, LinkieSmartPlugUtils.newCountDownCommand(LinkieSmartPlugCommand.CountDown.DeleteAllRules.class)).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteAllTimersResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.countDown.delete_all_rules : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteAllTimersResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteScheduledEventResponse> deleteScheduledEvent(IOTRequest<DeleteScheduledEventRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            DeleteScheduledEventRequest deleteScheduledEventRequest = (DeleteScheduledEventRequest) iOTRequest.getData();
            LinkieSmartPlugCommand linkieSmartPlugCommandNewScheduleCommand = LinkieSmartPlugUtils.newScheduleCommand(LinkieSmartPlugCommand.Schedule.DeleteRule.class);
            linkieSmartPlugCommandNewScheduleCommand.schedule.delete_rule.f73592id = deleteScheduledEventRequest.getId();
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, linkieSmartPlugCommandNewScheduleCommand).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteScheduledEventResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.delete_rule : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteScheduledEventResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<EraseRuntimeStatsResponse> eraseRuntimeStats(IOTRequest<EraseRuntimeStatsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, LinkieSmartPlugUtils.newPlugCommand(LinkieSmartPlugCommand.Plug.EraseRuntimeStat.class)).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<EraseRuntimeStatsResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.plug.erase_runtime_stat : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new EraseRuntimeStatsResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    protected DeviceClient<TPDeviceResponse> getClient(IOTRequest iOTRequest, LinkieSmartPlugCommand linkieSmartPlugCommand) {
        return LinkieSmartPlugUtils.getClient(iOTRequest, linkieSmartPlugCommand);
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetCloudInfoResponse> getCloudInfo(IOTRequest<GetCloudInfoRequest> iOTRequest) {
        GetInfo getInfo;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, LinkieSmartPlugUtils.newCloudCommand(GetInfo.class)).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetCloudInfoResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.cloud.get_info : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetCloudInfoResponse getCloudInfoResponse = new GetCloudInfoResponse();
            LinkieSmartPlugCommand.LinkieCloud linkieCloud = tPSmartPlugResponse.cloud;
            if (linkieCloud != null && (getInfo = linkieCloud.get_info) != null) {
                getCloudInfoResponse.setCertificationStatus(getInfo.illegal_type);
                getCloudInfoResponse.setFwDownloadInfoPage(getInfo.fw_dl_page);
                getCloudInfoResponse.setFwNotifyType(getInfo.fw_notify_type);
                getCloudInfoResponse.setIsBinded(Boolean.valueOf(getInfo.binded.intValue() == 1));
                getCloudInfoResponse.setIsCloudConnectionActive(Boolean.valueOf(getInfo.cld_connection.intValue() == 1));
                getCloudInfoResponse.setServer(getInfo.default_svr);
                getCloudInfoResponse.setStopConnect(getInfo.stop_connect);
                getCloudInfoResponse.setTcspInfo(getInfo.tcsp_info);
                getCloudInfoResponse.setTcspStatus(getInfo.tcsp_status);
                getCloudInfoResponse.setUsername(getInfo.username);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getCloudInfoResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_SWITCH;
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public String getDeviceType() {
        return "IOT.SMARTPLUGSWITCH";
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetFirmwareListResponse> getFirmwareList(IOTRequest<GetFirmwareListRequest> iOTRequest) {
        List<LinkieSmartPlugCommand.LinkieCloud.FwInfo> list;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, LinkieSmartPlugUtils.newCloudCommand(LinkieSmartPlugCommand.LinkieCloud.GetFWList.class)).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetFirmwareListResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.cloud.get_fw_list : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetFirmwareListResponse getFirmwareListResponse = new GetFirmwareListResponse();
            getFirmwareListResponse.setFwList(new ArrayList());
            LinkieSmartPlugCommand.LinkieCloud.GetFWList getFWList = tPSmartPlugResponse.cloud.get_fw_list;
            if (getFWList != null && (list = getFWList.fw_list) != null) {
                for (LinkieSmartPlugCommand.LinkieCloud.FwInfo fwInfo : list) {
                    Firmware firmware = new Firmware();
                    firmware.setFwType(fwInfo.fw_type);
                    firmware.setFwLocation(fwInfo.fw_location);
                    firmware.setFwReleaseDate(fwInfo.fw_release_date);
                    firmware.setFwReleaseLog(fwInfo.fw_release_log);
                    firmware.setFwReleaseLogUrl(fwInfo.fw_release_log_url);
                    firmware.setFwUrl(fwInfo.fw_url);
                    firmware.setFwVersion(fwInfo.fw_ver);
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getFirmwareListResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetNextScheduledEventResponse> getNextScheduledEvent(IOTRequest<GetNextScheduledEventRequest> iOTRequest) {
        LinkieSmartPlugCommand.Plug.GetNextAction getNextAction;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, LinkieSmartPlugUtils.newPlugCommand(LinkieSmartPlugCommand.Plug.GetNextAction.class)).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetNextScheduledEventResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.plug.get_next_action : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetNextScheduledEventResponse getNextScheduledEventResponse = new GetNextScheduledEventResponse();
            if (tPSmartPlugResponse != null && (getNextAction = tPSmartPlugResponse.plug.get_next_action) != null) {
                int iIntValue = getNextAction.err_code.intValue();
                if (iIntValue != 0) {
                    return iOTRequest.clone(iIntValue, tPSmartPlugResponse.plug.get_next_action.err_msg);
                }
                LinkieSmartPlugCommand.Plug.GetNextAction getNextAction2 = tPSmartPlugResponse.plug.get_next_action;
                NextAction nextAction = new NextAction();
                nextAction.setId(getNextAction2.f73590id);
                nextAction.setType(getNextAction2.type);
                nextAction.setAction(getNextAction2.action);
                nextAction.setScheduleTime(getNextAction2.schd_sec);
                getNextScheduledEventResponse.setNextScheduledEvent(nextAction);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getNextScheduledEventResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetRuntimeDailyStatsResponse> getRuntimeDailyStats(IOTRequest<GetRuntimeDailyStatsRequest> iOTRequest) {
        LinkieSmartPlugCommand.Plug plug;
        try {
            checkRequired(iOTRequest);
            LinkieSmartPlugCommand linkieSmartPlugCommandNewPlugCommand = LinkieSmartPlugUtils.newPlugCommand(LinkieSmartPlugCommand.Plug.GetDayStat.class);
            linkieSmartPlugCommandNewPlugCommand.plug.get_day_stat.year = ((GetRuntimeDailyStatsRequest) iOTRequest.getData()).getYear();
            linkieSmartPlugCommandNewPlugCommand.plug.get_day_stat.month = ((GetRuntimeDailyStatsRequest) iOTRequest.getData()).getMonth();
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, linkieSmartPlugCommandNewPlugCommand).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetRuntimeDailyStatsResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.plug.get_day_stat : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetRuntimeDailyStatsResponse getRuntimeDailyStatsResponse = new GetRuntimeDailyStatsResponse();
            if (tPSmartPlugResponse != null && (plug = tPSmartPlugResponse.plug) != null) {
                LinkieSmartPlugCommand.Plug.GetDayStat getDayStat = plug.get_day_stat;
                ArrayList arrayList = new ArrayList();
                getRuntimeDailyStatsResponse.setStats(arrayList);
                List<LinkieSmartPlugCommand.Plug.DayList> list = getDayStat.day_list;
                if (list != null) {
                    for (LinkieSmartPlugCommand.Plug.DayList dayList : list) {
                        Stat stat = new Stat();
                        arrayList.add(stat);
                        stat.setYear(dayList.year);
                        stat.setMonth(dayList.month);
                        stat.setDay(dayList.day);
                        if (dayList.time_min != null) {
                            stat.setStat(Double.valueOf(r3.intValue()));
                        }
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getRuntimeDailyStatsResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetScheduleResponse> getSchedule(IOTRequest<GetScheduleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, LinkieSmartPlugUtils.newScheduleCommand(LinkieSmartPlugCommand.Schedule.GetRules.class)).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetScheduleResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.get_rules : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetScheduleResponse getScheduleResponse = new GetScheduleResponse();
            LinkieSmartPlugCommand.Schedule schedule = tPSmartPlugResponse.schedule;
            if (schedule != null) {
                LinkieSmartPlugCommand.Schedule.GetRules getRules = schedule.get_rules;
                ArrayList arrayList = new ArrayList();
                List<LinkieSmartPlugCommand.Schedule.Rule> list = getRules.rule_list;
                if (list != null) {
                    for (LinkieSmartPlugCommand.Schedule.Rule rule : list) {
                        Schedule schedule2 = new Schedule();
                        arrayList.add(schedule2);
                        schedule2.setId(rule.f73594id);
                        schedule2.setName(rule.name);
                        schedule2.setEnabled(Boolean.valueOf(rule.enable.booleanValue()));
                        schedule2.setRepeating(Boolean.valueOf(rule.repeat.intValue() == 1));
                        schedule2.setMin(rule.smin);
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
                getScheduleResponse.setEnable(getRules.enable);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getScheduleResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, LinkieSmartPlugUtils.newSysInfoCommand(LinkieSmartPlugCommand.SysInfo.GetSysInfo.class)).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSystemInfoResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.sysInfo.get_sysinfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            SmartPlugSystemInfoResponse smartPlugSystemInfoResponse = new SmartPlugSystemInfoResponse();
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, smartPlugSystemInfoResponse);
            LinkieSmartPlugCommand.SysInfo.GetSysInfo getSysInfo = tPSmartPlugResponse.sysInfo.get_sysinfo;
            smartPlugSystemInfoResponse.setRelayState(getSysInfo.relay_state);
            smartPlugSystemInfoResponse.setRssi(getSysInfo.rssi);
            smartPlugSystemInfoResponse.setOnTime(getSysInfo.on_time);
            smartPlugSystemInfoResponse.setLedOff(getSysInfo.led_off);
            smartPlugSystemInfoResponse.setActiveMode(getSysInfo.active_mode);
            smartPlugSystemInfoResponse.setSoftwareVersion(getSysInfo.sw_ver);
            smartPlugSystemInfoResponse.setHardwareVersion(getSysInfo.hw_ver);
            smartPlugSystemInfoResponse.setModel(getSysInfo.model);
            smartPlugSystemInfoResponse.setDeviceName(getSysInfo.dev_name);
            smartPlugSystemInfoResponse.setAlias(getSysInfo.alias);
            smartPlugSystemInfoResponse.setType(getSysInfo.type);
            smartPlugSystemInfoResponse.setMac(getSysInfo.mac);
            smartPlugSystemInfoResponse.setDeviceId(getSysInfo.deviceId);
            smartPlugSystemInfoResponse.setOemId(getSysInfo.oemId);
            smartPlugSystemInfoResponse.setHardwareId(getSysInfo.hwId);
            smartPlugSystemInfoResponse.setFeature(getSysInfo.feature);
            smartPlugSystemInfoResponse.setFirmwareId(getSysInfo.fwId);
            Integer num = getSysInfo.updating;
            if (num == null) {
                smartPlugSystemInfoResponse.setUpdating(Boolean.FALSE);
            } else {
                smartPlugSystemInfoResponse.setUpdating(Boolean.valueOf(num.intValue() != 0));
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetTimeResponse> getTime(IOTRequest<GetTimeRequest> iOTRequest) {
        TimeSetting timeSetting;
        GetTime getTime;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, LinkieSmartPlugUtils.newDateTimeCommand(GetTime.class)).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetTimeResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.dateTime.get_time : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            IOTResponse<GetTimeZoneResponse> timeZone = getTimeZone(iOTRequest.clone(new GetTimeZoneRequest()));
            IOTUtils.a(timeZone);
            GetTimeZoneResponse data = timeZone.getData();
            GetTimeResponse getTimeResponse = new GetTimeResponse();
            if (tPSmartPlugResponse != null && (timeSetting = tPSmartPlugResponse.dateTime) != null && (getTime = timeSetting.get_time) != null) {
                DateTime dateTime = new DateTime(getTime.epoch_sec.longValue() * 1000);
                if (Utils.k0(data.getTimezoneId())) {
                    try {
                        dateTime = dateTime.withZone(DateTimeZone.forID(data.getTimezoneId()));
                    } catch (IllegalArgumentException e11) {
                        this.logger.n(e11.getMessage(), e11);
                    }
                }
                getTimeResponse.setYear(Integer.valueOf(dateTime.getYear()));
                getTimeResponse.setMonth(Integer.valueOf(dateTime.getMonthOfYear()));
                getTimeResponse.setDay(Integer.valueOf(dateTime.getDayOfMonth()));
                getTimeResponse.setHour(Integer.valueOf(dateTime.getHourOfDay()));
                getTimeResponse.setMinutes(Integer.valueOf(dateTime.getMinuteOfHour()));
                getTimeResponse.setSeconds(Integer.valueOf(dateTime.getSecondOfMinute()));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getTimeResponse);
        } catch (Exception e12) {
            this.logger.n(e12.getMessage(), e12);
            return iOTRequest.clone(e12);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetTimeZoneResponse> getTimeZone(IOTRequest<GetTimeZoneRequest> iOTRequest) {
        TimeSetting timeSetting;
        GetTimeZone getTimeZone;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, LinkieSmartPlugUtils.newDateTimeCommand(GetTimeZone.class)).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetTimeZoneResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.dateTime.get_timezone : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetTimeZoneResponse getTimeZoneResponse = new GetTimeZoneResponse();
            if (tPSmartPlugResponse != null && (timeSetting = tPSmartPlugResponse.dateTime) != null && (getTimeZone = timeSetting.get_timezone) != null) {
                getTimeZoneResponse.setTimezoneId(getTimeZone.area);
                getTimeZoneResponse.setUtcOffset(getTimeZone.timezone);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getTimeZoneResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetTimersResponse> getTimers(IOTRequest<GetTimersRequest> iOTRequest) {
        LinkieSmartPlugCommand.CountDown countDown;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, LinkieSmartPlugUtils.newCountDownCommand(LinkieSmartPlugCommand.CountDown.GetRules.class)).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetTimersResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.countDown.get_rules : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetTimersResponse getTimersResponse = new GetTimersResponse();
            if (tPSmartPlugResponse != null && (countDown = tPSmartPlugResponse.countDown) != null) {
                LinkieSmartPlugCommand.CountDown.GetRules getRules = countDown.get_rules;
                ArrayList arrayList = new ArrayList();
                List<LinkieSmartPlugCommand.CountDown.Rule> list = getRules.rule_list;
                if (list != null) {
                    for (LinkieSmartPlugCommand.CountDown.Rule rule : list) {
                        Timer timer = new Timer();
                        timer.setId(rule.f73589id);
                        timer.setName(rule.name);
                        timer.setDelay(rule.delay_sec);
                        timer.setEnable(rule.enable);
                        timer.setRemain(rule.remain_delay);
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
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    public void populateBaseRule(LinkieSmartPlugCommand.Schedule.BaseRuleMethod baseRuleMethod, Schedule schedule) {
        baseRuleMethod.f73591id = schedule.getId();
        baseRuleMethod.name = schedule.getName();
        baseRuleMethod.enable = schedule.getEnabled().booleanValue();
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
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceServerResponse> setDeviceServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieSmartPlugCommand linkieSmartPlugCommandNewCloudCommand = LinkieSmartPlugUtils.newCloudCommand(LinkieSmartPlugCommand.LinkieCloud.SetCloudMod.class);
            String deviceServer = ((SetDeviceServerRequest) iOTRequest.getData()).getDeviceServer();
            linkieSmartPlugCommandNewCloudCommand.cloud.set_cloud_mod.mode = LinkieSmartPlugCommand.LinkieCloud.Mode.PRD.getValue();
            if (deviceServer.contains("devs-beta")) {
                linkieSmartPlugCommandNewCloudCommand.cloud.set_cloud_mod.mode = LinkieSmartPlugCommand.LinkieCloud.Mode.TEST.getValue();
            }
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, linkieSmartPlugCommandNewCloudCommand).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDeviceServerResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.cloud.set_cloud_mod : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceServerResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetRelayStateResponse> setRelayState(IOTRequest<SetRelayStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieSmartPlugCommand linkieSmartPlugCommandNewPlugCommand = LinkieSmartPlugUtils.newPlugCommand(LinkieSmartPlugCommand.Plug.SetStatus.class);
            linkieSmartPlugCommandNewPlugCommand.plug.set_status.enable = OnOffState.fromId(((SetRelayStateRequest) iOTRequest.getData()).getState().intValue()).getDescription();
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, linkieSmartPlugCommandNewPlugCommand).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetRelayStateResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.plug.set_status : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetRelayStateResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetTimeZoneResponse> setTimeZone(IOTRequest<SetTimeZoneRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            IOTUtils.b(((SetTimeZoneRequest) iOTRequest.getData()).getTimezoneId(), "SetTimeZoneRequest.timezoneId");
            LinkieSmartPlugCommand linkieSmartPlugCommandNewDateTimeCommand = LinkieSmartPlugUtils.newDateTimeCommand(SetTimeZone.class);
            String timezoneId = ((SetTimeZoneRequest) iOTRequest.getData()).getTimezoneId();
            SetTimeZone setTimeZone = linkieSmartPlugCommandNewDateTimeCommand.dateTime.set_timezone;
            setTimeZone.area = timezoneId;
            setTimeZone.timezone = TimeZone.getOffsetFromStandardId(timezoneId);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, linkieSmartPlugCommandNewDateTimeCommand).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetTimeZoneResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.dateTime.set_timezone : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetTimeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<UnbindCloudResponse> unbindCloud(IOTRequest<UnbindCloudRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, LinkieSmartPlugUtils.newCloudCommand(Unbind.class)).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<UnbindCloudResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.cloud.unbind : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new UnbindCloudResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<UpdateFwResponse> updateFw(IOTRequest<UpdateFwRequest> iOTRequest) {
        return new LinkieSmartPlugFirmwareUpgradeAgent(iOTRequest).send();
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<UpdateScheduledEventResponse> updateScheduledEvent(IOTRequest<UpdateScheduledEventRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            UpdateScheduledEventRequest updateScheduledEventRequest = (UpdateScheduledEventRequest) iOTRequest.getData();
            LinkieSmartPlugCommand linkieSmartPlugCommandNewScheduleCommand = LinkieSmartPlugUtils.newScheduleCommand(LinkieSmartPlugCommand.Schedule.EditRule.class);
            Schedule schedule = updateScheduledEventRequest.getSchedule();
            IOTUtils.b(schedule, "schedule");
            populateBaseRule(linkieSmartPlugCommandNewScheduleCommand.schedule.edit_rule, schedule);
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, linkieSmartPlugCommandNewScheduleCommand).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<UpdateScheduledEventResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.schedule.edit_rule : null);
            UpdateScheduledEventResponse updateScheduledEventResponse = new UpdateScheduledEventResponse();
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            String str = tPSmartPlugResponse.schedule.edit_rule.conflict_id;
            if (str != null) {
                updateScheduledEventResponse.setConflictId(str);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, updateScheduledEventResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<UpdateTimerResponse> updateTimer(IOTRequest<UpdateTimerRequest> iOTRequest) {
        String str;
        try {
            checkRequired(iOTRequest);
            UpdateTimerRequest updateTimerRequest = (UpdateTimerRequest) iOTRequest.getData();
            LinkieSmartPlugCommand linkieSmartPlugCommandNewCountDownCommand = LinkieSmartPlugUtils.newCountDownCommand(LinkieSmartPlugCommand.CountDown.EditRule.class);
            Timer timer = updateTimerRequest.getTimer();
            IOTUtils.b(timer, "countdown");
            if (linkieSmartPlugCommandNewCountDownCommand != null) {
                populateCountDownBaseRule(linkieSmartPlugCommandNewCountDownCommand.countDown.edit_rule, timer);
            }
            TPDeviceResponse tPDeviceResponseSend = getClient(iOTRequest, linkieSmartPlugCommandNewCountDownCommand).send();
            LinkieSmartPlugCommand tPSmartPlugResponse = LinkieSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<UpdateTimerResponse> iOTResponseCheckError = LinkieSmartPlugUtils.checkError(tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.countDown.edit_rule : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            UpdateTimerResponse updateTimerResponse = new UpdateTimerResponse();
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, updateTimerResponse);
            if (tPSmartPlugResponse != null && (str = tPSmartPlugResponse.countDown.edit_rule.conflict_id) != null) {
                updateTimerResponse.setConflictId(str);
            }
            return iOTResponseClone;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }
}
