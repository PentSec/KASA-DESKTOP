package com.tplinkra.rangeextender.linkie;

import com.google.gson.j;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.AccessPointCipherType;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import com.tplinkra.iot.devices.common.BindCloudRequest;
import com.tplinkra.iot.devices.common.BindCloudResponse;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.Firmware;
import com.tplinkra.iot.devices.common.GetCloudInfoRequest;
import com.tplinkra.iot.devices.common.GetCloudInfoResponse;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.GetFirmwareListRequest;
import com.tplinkra.iot.devices.common.GetFirmwareListResponse;
import com.tplinkra.iot.devices.common.GetLedRequest;
import com.tplinkra.iot.devices.common.GetLedResponse;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.GetTimeRequest;
import com.tplinkra.iot.devices.common.GetTimeResponse;
import com.tplinkra.iot.devices.common.GetTimeZoneRequest;
import com.tplinkra.iot.devices.common.GetTimeZoneResponse;
import com.tplinkra.iot.devices.common.NetworkType;
import com.tplinkra.iot.devices.common.NextAction;
import com.tplinkra.iot.devices.common.RssiInfo;
import com.tplinkra.iot.devices.common.ScanWiFiRequest;
import com.tplinkra.iot.devices.common.ScanWiFiResponse;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.SetDeviceAliasResponse;
import com.tplinkra.iot.devices.common.SetDeviceLocationRequest;
import com.tplinkra.iot.devices.common.SetDeviceLocationResponse;
import com.tplinkra.iot.devices.common.SetLedRequest;
import com.tplinkra.iot.devices.common.SetLedResponse;
import com.tplinkra.iot.devices.common.SetTimeZoneRequest;
import com.tplinkra.iot.devices.common.SetTimeZoneResponse;
import com.tplinkra.iot.devices.common.StartWiFiScanRequest;
import com.tplinkra.iot.devices.common.StartWiFiScanResponse;
import com.tplinkra.iot.devices.common.TimeZone;
import com.tplinkra.iot.devices.common.UnbindCloudRequest;
import com.tplinkra.iot.devices.common.UnbindCloudResponse;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.devices.common.UpdateFwResponse;
import com.tplinkra.iot.devices.common.WepKeyIndex;
import com.tplinkra.iot.devices.common.WirelessBand;
import com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender;
import com.tplinkra.iot.devices.rangeextender.impl.AddACLRuleRequest;
import com.tplinkra.iot.devices.rangeextender.impl.AddACLRuleResponse;
import com.tplinkra.iot.devices.rangeextender.impl.ApplyChangesRequest;
import com.tplinkra.iot.devices.rangeextender.impl.ApplyChangesResponse;
import com.tplinkra.iot.devices.rangeextender.impl.Client;
import com.tplinkra.iot.devices.rangeextender.impl.DeleteACLRuleRequest;
import com.tplinkra.iot.devices.rangeextender.impl.DeleteACLRuleResponse;
import com.tplinkra.iot.devices.rangeextender.impl.GetACLRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetACLResponse;
import com.tplinkra.iot.devices.rangeextender.impl.GetACLSettingsRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetACLSettingsResponse;
import com.tplinkra.iot.devices.rangeextender.impl.GetClientsRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetClientsResponse;
import com.tplinkra.iot.devices.rangeextender.impl.GetDownlinkWiFiInfoRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetDownlinkWiFiInfoResponse;
import com.tplinkra.iot.devices.rangeextender.impl.GetUplinkWiFiInfoRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetUplinkWiFiInfoResponse;
import com.tplinkra.iot.devices.rangeextender.impl.GetUplinkWiFiRSSIRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetUplinkWiFiRSSIResponse;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderGetSystemInfoResponse;
import com.tplinkra.iot.devices.rangeextender.impl.ResetACLListRequest;
import com.tplinkra.iot.devices.rangeextender.impl.ResetACLListResponse;
import com.tplinkra.iot.devices.rangeextender.impl.SetACLSettingsRequest;
import com.tplinkra.iot.devices.rangeextender.impl.SetACLSettingsResponse;
import com.tplinkra.iot.devices.rangeextender.impl.SetDownlinkWiFiInfoRequest;
import com.tplinkra.iot.devices.rangeextender.impl.SetDownlinkWiFiInfoResponse;
import com.tplinkra.iot.devices.rangeextender.impl.SetLoginCredentialsRequest;
import com.tplinkra.iot.devices.rangeextender.impl.SetLoginCredentialsResponse;
import com.tplinkra.iot.devices.rangeextender.impl.SetUplinkWiFiInfoRequest;
import com.tplinkra.iot.devices.rangeextender.impl.SetUplinkWiFiInfoResponse;
import com.tplinkra.iot.devices.rangeextender.model.AccessControlInfo;
import com.tplinkra.iot.devices.rangeextender.model.AccessControlMode;
import com.tplinkra.iot.devices.router.impl.SetTimeResponse;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.rangeextender.linkie.api.LinkieRECommand;
import com.tplinkra.rangeextender.linkie.api.LinkieREFirmwareUpgradeAgent;
import com.tplinkra.rangeextender.linkie.api.LinkieREUtils;
import com.tplinkra.tpcommon.discovery.TPDiscoveryUtils;
import com.tplinkra.tpcommon.model.smartlife.iot.common.cloud.methods.Bind;
import com.tplinkra.tpcommon.model.smartlife.iot.common.cloud.methods.GetInfo;
import com.tplinkra.tpcommon.model.smartlife.iot.common.cloud.methods.Unbind;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.SetDevAlias;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.SetDevLocation;
import com.tplinkra.tpcommon.model.smartlife.iot.common.timesetting.TimeSetting;
import com.tplinkra.tpcommon.model.smartlife.iot.common.timesetting.methods.GetTime;
import com.tplinkra.tpcommon.model.smartlife.iot.common.timesetting.methods.GetTimeZone;
import com.tplinkra.tpcommon.model.smartlife.iot.common.timesetting.methods.SetTimeZone;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes7.dex */
public class LinkieRE extends AbstractRangeExtender {
    private static final String UTC = "UTC";
    private SDKLogger logger;

    public LinkieRE(MessageBroker messageBroker) {
        super(messageBroker);
        this.logger = SDKLogger.v(LinkieRE.class);
    }

    private AccessControlInfo accessClInfoFromAclInfo(LinkieRECommand.AccessControl.AclInfo aclInfo) {
        AccessControlInfo accessControlInfo = new AccessControlInfo();
        accessControlInfo.setMacAddress(aclInfo.mac_addr);
        accessControlInfo.setName(aclInfo.name);
        return accessControlInfo;
    }

    private NetworkType getNetworkType(String str) {
        if (Utils.h0(str)) {
            return null;
        }
        str.hashCode();
        switch (str) {
        }
        return null;
    }

    private DeviceState getREDeviceState(j jVar) {
        j jVarU;
        j jVarU2 = jVar.u("system");
        if (jVarU2 == null || (jVarU = jVarU2.u("get_sysinfo")) == null) {
            return null;
        }
        j jVarU3 = jVarU.u("rangeextender.wireless");
        j jVarU4 = jVarU.u("system");
        RangeExtenderDeviceState rangeExtenderDeviceState = new RangeExtenderDeviceState();
        if (jVarU3 != null) {
            rangeExtenderDeviceState.setMac2g(Utils.W(jVarU3, "w2g_mac"));
            rangeExtenderDeviceState.setMac5g(Utils.W(jVarU3, "w5g_mac"));
            rangeExtenderDeviceState.setEnabledUplink2G(Utils.R(jVarU3, "w2g_uplink_enabled"));
            rangeExtenderDeviceState.setEnabledUplink5G(Utils.R(jVarU3, "w5g_uplink_enabled"));
            rangeExtenderDeviceState.setUplinkTime2G(Utils.U(jVarU3, "w2g_uplink_time"));
            rangeExtenderDeviceState.setUplinkTime5G(Utils.U(jVarU3, "w5g_uplink_time"));
            rangeExtenderDeviceState.setConnectedUplink2G(Utils.R(jVarU3, "w2g_uplink_connected"));
            rangeExtenderDeviceState.setConnectedUplink5G(Utils.R(jVarU3, "w5g_uplink_connected"));
            rangeExtenderDeviceState.setEnabledDownlink2G(Utils.R(jVarU3, "w2g_downlink_enabled"));
            rangeExtenderDeviceState.setEnabledDownlink5G(Utils.R(jVarU3, "w5g_downlink_enabled"));
            rangeExtenderDeviceState.setClientNum2G(Utils.U(jVarU3, "w2g_client_count"));
            rangeExtenderDeviceState.setClientNum5G(Utils.U(jVarU3, "w5g_client_count"));
            rangeExtenderDeviceState.setRssi2G(Utils.U(jVarU3, "w2g_rssi"));
            rangeExtenderDeviceState.setRssi5G(Utils.U(jVarU3, "w5g_rssi"));
            rangeExtenderDeviceState.setLedStatus(Integer.valueOf(EventConstants.Device.NAME_ON.equals(Utils.W(jVarU3, "led_status")) ? 1 : 0));
        }
        if (jVarU4 != null) {
            rangeExtenderDeviceState.setEthernetMac(Utils.W(jVarU4, "ethernet_mac"));
        }
        return rangeExtenderDeviceState;
    }

    private DeviceState getSPDeviceState(j jVar) {
        j jVarU;
        j jVarU2 = jVar.u("system");
        if (jVarU2 == null || (jVarU = jVarU2.u("get_sysinfo")) == null) {
            return null;
        }
        j jVarU3 = jVarU.u("plug");
        j jVarU4 = jVarU.u("system");
        SmartPlugDeviceState smartPlugDeviceState = new SmartPlugDeviceState();
        if (jVarU3 != null) {
            String strW = Utils.W(jVarU3, "relay_status");
            if (!TextUtils.a(strW)) {
                smartPlugDeviceState.setRelayState(Integer.valueOf(strW.equals(EventConstants.Device.NAME_ON) ? 1 : 0));
            }
            smartPlugDeviceState.setOnTime(Utils.U(jVarU3, "on_time"));
            smartPlugDeviceState.setFeature(Utils.W(jVarU3, "feature"));
            j jVarU5 = jVarU3.u("next_action");
            if (jVarU5 != null) {
                NextAction nextAction = new NextAction();
                nextAction.setId(Utils.W(jVarU5, "id"));
                nextAction.setScheduleTime(Utils.U(jVarU5, "schd_sec"));
                nextAction.setType(Utils.U(jVarU5, "type"));
                nextAction.setAction(Utils.U(jVarU5, "action"));
                smartPlugDeviceState.setNextAction(nextAction);
            }
        }
        if (jVarU4 != null) {
            smartPlugDeviceState.setUpdating(Utils.R(jVarU4, "updating"));
            smartPlugDeviceState.setSystemTime(Utils.V(jVarU4, "system_time"));
        }
        return smartPlugDeviceState;
    }

    private Map<String, DeviceContext> getVirtualDevices(j jVar) {
        List<DeviceContext> listResolveVirtualDevices = resolveVirtualDevices(TPDiscoveryUtils.toDeviceContext(jVar));
        HashMap map = new HashMap();
        for (DeviceContext deviceContext : listResolveVirtualDevices) {
            if (!Utils.h0(deviceContext.getDeviceKey())) {
                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
                String deviceKey = deviceContext.getDeviceKey();
                deviceKey.hashCode();
                if (deviceKey.equals("IOT.RANGEEXTENDER.SMARTPLUG")) {
                    deviceContextImpl.setDeviceState(getREDeviceState(jVar));
                } else if (deviceKey.equals("IOT.SMARTPLUGSWITCH")) {
                    deviceContextImpl.setDeviceState(getSPDeviceState(jVar));
                }
                map.put(deviceContext.getDeviceKey(), deviceContext);
            }
        }
        return map;
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<AddACLRuleResponse> addACLRule(IOTRequest<AddACLRuleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            AddACLRuleRequest addACLRuleRequest = (AddACLRuleRequest) iOTRequest.getData();
            LinkieRECommand linkieRECommandNewAccessControlCommand = LinkieREUtils.newAccessControlCommand(LinkieRECommand.AccessControl.AddAclRule.class);
            linkieRECommandNewAccessControlCommand.accessControl.add_acl_rule.mac_addr = addACLRuleRequest.getMacAddress();
            linkieRECommandNewAccessControlCommand.accessControl.add_acl_rule.type = addACLRuleRequest.getType().getValue();
            linkieRECommandNewAccessControlCommand.accessControl.add_acl_rule.name = addACLRuleRequest.getName();
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewAccessControlCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<AddACLRuleResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.accessControl.add_acl_rule : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new AddACLRuleResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<ApplyChangesResponse> applyChanges(IOTRequest<ApplyChangesRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieRECommand linkieRECommandNewWirelessCommand = LinkieREUtils.newWirelessCommand(LinkieRECommand.Wireless.ApplyChanges.class);
            if (((ApplyChangesRequest) iOTRequest.getData()).getDelay() != null) {
                linkieRECommandNewWirelessCommand.wireless.apply_changes.delay = ((ApplyChangesRequest) iOTRequest.getData()).getDelay();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewWirelessCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ApplyChangesResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.wireless.apply_changes : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new ApplyChangesResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<BindCloudResponse> bindCloud(IOTRequest<BindCloudRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieRECommand linkieRECommandNewCloudCommand = LinkieREUtils.newCloudCommand(Bind.class);
            linkieRECommandNewCloudCommand.cloud.bind.username = ((BindCloudRequest) iOTRequest.getData()).getUsername();
            linkieRECommandNewCloudCommand.cloud.bind.password = ((BindCloudRequest) iOTRequest.getData()).getPassword();
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewCloudCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<BindCloudResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.cloud.bind : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new BindCloudResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<DeleteACLRuleResponse> deleteACLRule(IOTRequest<DeleteACLRuleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            DeleteACLRuleRequest deleteACLRuleRequest = (DeleteACLRuleRequest) iOTRequest.getData();
            LinkieRECommand linkieRECommandNewAccessControlCommand = LinkieREUtils.newAccessControlCommand(LinkieRECommand.AccessControl.DeleteAclRule.class);
            linkieRECommandNewAccessControlCommand.accessControl.del_acl_rule.mac_addr = deleteACLRuleRequest.getMacAddress();
            linkieRECommandNewAccessControlCommand.accessControl.del_acl_rule.type = deleteACLRuleRequest.getType().getValue();
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewAccessControlCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteACLRuleResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.accessControl.del_acl_rule : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteACLRuleResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<GetACLResponse> getACL(IOTRequest<GetACLRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, LinkieREUtils.newAccessControlCommand(LinkieRECommand.AccessControl.GetAclList.class)).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetACLResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.accessControl.get_acl_list : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetACLResponse getACLResponse = new GetACLResponse();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            getACLResponse.setWhiteList(arrayList);
            getACLResponse.setBlackList(arrayList2);
            getACLResponse.setReservedList(arrayList3);
            List<LinkieRECommand.AccessControl.AclInfo> list = tPREResponse.accessControl.get_acl_list.black_list;
            if (list != null) {
                Iterator<LinkieRECommand.AccessControl.AclInfo> it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(accessClInfoFromAclInfo(it.next()));
                }
            }
            List<LinkieRECommand.AccessControl.AclInfo> list2 = tPREResponse.accessControl.get_acl_list.white_list;
            if (list2 != null) {
                Iterator<LinkieRECommand.AccessControl.AclInfo> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(accessClInfoFromAclInfo(it2.next()));
                }
            }
            List<LinkieRECommand.AccessControl.AclInfo> list3 = tPREResponse.accessControl.get_acl_list.reserved_list;
            if (list3 != null) {
                Iterator<LinkieRECommand.AccessControl.AclInfo> it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(accessClInfoFromAclInfo(it3.next()));
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getACLResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<GetACLSettingsResponse> getACLSettings(IOTRequest<GetACLSettingsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, LinkieREUtils.newAccessControlCommand(LinkieRECommand.AccessControl.GetAclSetting.class)).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetACLSettingsResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.accessControl.get_acl_setting : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetACLSettingsResponse getACLSettingsResponse = new GetACLSettingsResponse();
            LinkieRECommand.AccessControl.GetAclSetting getAclSetting = tPREResponse.accessControl.get_acl_setting;
            getACLSettingsResponse.setEnable(getAclSetting.enable);
            getACLSettingsResponse.setAccessControlMode(AccessControlMode.fromValue(getAclSetting.mode));
            getACLSettingsResponse.setMaxRules(getAclSetting.max_rules);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getACLSettingsResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<GetClientsResponse> getClients(IOTRequest<GetClientsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, LinkieREUtils.newWirelessCommand(LinkieRECommand.Wireless.GetClientList.class)).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetClientsResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.wireless.get_client_list : null);
            if (iOTResponseCheckError != null || tPREResponse == null) {
                return iOTResponseCheckError;
            }
            GetClientsResponse getClientsResponse = new GetClientsResponse();
            LinkieRECommand.Wireless.GetClientList getClientList = tPREResponse.wireless.get_client_list;
            ArrayList arrayList = new ArrayList();
            List<LinkieRECommand.Wireless.Client> list = getClientList.client_info;
            if (list != null) {
                for (LinkieRECommand.Wireless.Client client : list) {
                    Client client2 = new Client();
                    client2.setConnTime(client.conn_time);
                    client2.setHostname(client.hostname);
                    client2.setIpAddress(client.ip_addr);
                    client2.setLinkSpeed(client.link_speed);
                    client2.setMacAddress(client.mac_addr);
                    String str = client.network_type;
                    if (str != null) {
                        client2.setNetworkType(getNetworkType(str));
                    }
                    arrayList.add(client2);
                }
            }
            getClientsResponse.setClients(arrayList);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getClientsResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetCloudInfoResponse> getCloudInfo(IOTRequest<GetCloudInfoRequest> iOTRequest) {
        LinkieRECommand.LinkieCloud linkieCloud;
        GetInfo getInfo;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, LinkieREUtils.newCloudCommand(GetInfo.class)).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetCloudInfoResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.cloud.get_info : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetCloudInfoResponse getCloudInfoResponse = new GetCloudInfoResponse();
            if (tPREResponse != null && (linkieCloud = tPREResponse.cloud) != null && (getInfo = linkieCloud.get_info) != null) {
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
        return DeviceCategory.DEVICE_RANGE_EXTENDER;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.Discoverable
    public DeviceContext getDeviceContext(String str) {
        j jVarS0 = Utils.s0(str);
        DeviceContextImpl deviceContext = TPDiscoveryUtils.toDeviceContext(jVarS0);
        deviceContext.setIPAddress(Utils.W(jVarS0, Device.IP_ADDRESS));
        deviceContext.setVirtualDevices(getVirtualDevices(jVarS0));
        return deviceContext;
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public String getDeviceType() {
        return "IOT.RANGEEXTENDER.SMARTPLUG";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<GetDownlinkWiFiInfoResponse> getDownlinkWiFiInfo(IOTRequest<GetDownlinkWiFiInfoRequest> iOTRequest) {
        List<LinkieRECommand.NetworkInfo> list;
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, LinkieREUtils.newWirelessCommand(LinkieRECommand.Wireless.GetDownlink.class)).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.wireless.get_downlink : null);
            if (iOTResponseCheckError == null) {
                GetDownlinkWiFiInfoResponse getDownlinkWiFiInfoResponse = new GetDownlinkWiFiInfoResponse();
                ArrayList arrayList = new ArrayList();
                getDownlinkWiFiInfoResponse.setDownlinkWifiInfo(arrayList);
                iOTResponseCheckError = iOTRequest.clone(IOTResponseStatus.SUCCESS, getDownlinkWiFiInfoResponse);
                LinkieRECommand.Wireless.GetDownlink getDownlink = tPREResponse.wireless.get_downlink;
                if (getDownlink != null && (list = getDownlink.downlink_info) != null) {
                    for (LinkieRECommand.NetworkInfo networkInfo : list) {
                        AccessPoint accessPoint = new AccessPoint();
                        arrayList.add(accessPoint);
                        String str = networkInfo.band;
                        if (str != null) {
                            accessPoint.setWirelessBand(str);
                        }
                        accessPoint.setSsid(networkInfo.ssid);
                        accessPoint.setSsidHidden(networkInfo.ssid_hidden);
                        String str2 = networkInfo.channel;
                        if (str2 != null) {
                            try {
                                accessPoint.setChannel(Integer.valueOf(Integer.parseInt(str2)));
                            } catch (NumberFormatException e11) {
                                this.logger.n(e11.getMessage(), e11);
                            }
                        }
                        String str3 = networkInfo.encryption;
                        if (str3 != null) {
                            AccessPointKeyType accessPointKeyType = AccessPointKeyType.WEP;
                            if (str3.equals(accessPointKeyType.getValue())) {
                                accessPoint.setKeyType(accessPointKeyType);
                                accessPoint.setCipherType(AccessPointCipherType.NONE);
                            } else {
                                accessPoint.setCipherType(AccessPointCipherType.fromValue(networkInfo.encryption));
                            }
                        }
                        String str4 = networkInfo.wpa_mode;
                        if (str4 != null) {
                            accessPoint.setKeyType(AccessPointKeyType.fromValue(str4));
                        }
                        accessPoint.setEnabled(networkInfo.enable);
                        accessPoint.setPassword(networkInfo.passphrase);
                        accessPoint.setBssid(networkInfo.bssid);
                        String str5 = networkInfo.key_index;
                        if (str5 != null) {
                            accessPoint.setWepIndex(WepKeyIndex.fromValue(str5));
                        }
                    }
                }
            }
            return iOTResponseCheckError;
        } catch (Exception e12) {
            this.logger.n(e12.getMessage(), e12);
            return iOTRequest.clone(e12);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetFirmwareListResponse> getFirmwareList(IOTRequest<GetFirmwareListRequest> iOTRequest) {
        List<LinkieRECommand.LinkieCloud.FwInfo> list;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, LinkieREUtils.newCloudCommand(LinkieRECommand.LinkieCloud.GetFWList.class)).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetFirmwareListResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.cloud.get_fw_list : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetFirmwareListResponse getFirmwareListResponse = new GetFirmwareListResponse();
            ArrayList arrayList = new ArrayList();
            getFirmwareListResponse.setFwList(arrayList);
            LinkieRECommand.LinkieCloud.GetFWList getFWList = tPREResponse.cloud.get_fw_list;
            if (getFWList != null && (list = getFWList.fw_list) != null) {
                for (LinkieRECommand.LinkieCloud.FwInfo fwInfo : list) {
                    Firmware firmware = new Firmware();
                    firmware.setFwType(fwInfo.fw_type);
                    firmware.setFwLocation(fwInfo.fw_location);
                    firmware.setFwReleaseDate(fwInfo.fw_release_date);
                    firmware.setFwReleaseLog(fwInfo.fw_release_log);
                    firmware.setFwReleaseLogUrl(fwInfo.fw_release_log_url);
                    firmware.setFwUrl(fwInfo.fw_url);
                    firmware.setFwVersion(fwInfo.fw_ver);
                    if (!TextUtils.a(firmware.getFwUrl())) {
                        arrayList.add(firmware);
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getFirmwareListResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<GetLedResponse> getLed(IOTRequest<GetLedRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, LinkieREUtils.newLedCommand(LinkieRECommand.Led.GetStatus.class)).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLedResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.led.get_status : null);
            if (iOTResponseCheckError != null || tPREResponse == null) {
                return iOTResponseCheckError;
            }
            GetLedResponse getLedResponse = new GetLedResponse();
            if (EventConstants.Device.NAME_ON.equals(tPREResponse.led.get_status.enable)) {
                getLedResponse.setEnable(1);
            } else {
                getLedResponse.setEnable(0);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getLedResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, LinkieREUtils.newSysInfoCommand(LinkieRECommand.SysInfo.GetSysInfo.class)).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSystemInfoResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.sysInfo.get_sysinfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            RangeExtenderGetSystemInfoResponse rangeExtenderGetSystemInfoResponse = new RangeExtenderGetSystemInfoResponse();
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, rangeExtenderGetSystemInfoResponse);
            LinkieRECommand.SysInfo.GetSysInfo getSysInfo = tPREResponse.sysInfo.get_sysinfo;
            rangeExtenderGetSystemInfoResponse.setFeature(getSysInfo.plug.feature);
            int i11 = 1;
            rangeExtenderGetSystemInfoResponse.setRelayState(Integer.valueOf(getSysInfo.plug.relay_status.equals(EventConstants.Device.NAME_ON) ? 1 : 0));
            rangeExtenderGetSystemInfoResponse.setOnTime(getSysInfo.plug.on_time);
            rangeExtenderGetSystemInfoResponse.setMac2g(getSysInfo.reWireless.w2g_mac);
            rangeExtenderGetSystemInfoResponse.setMac5g(getSysInfo.reWireless.w5g_mac);
            rangeExtenderGetSystemInfoResponse.setClientCount2g(getSysInfo.reWireless.w2g_client_count);
            rangeExtenderGetSystemInfoResponse.setClientCount5g(getSysInfo.reWireless.w5g_client_count);
            rangeExtenderGetSystemInfoResponse.setUplinkTime2g(Integer.valueOf(getSysInfo.reWireless.w2g_uplink_time));
            rangeExtenderGetSystemInfoResponse.setUplinkTime5g(Integer.valueOf(getSysInfo.reWireless.w5g_uplink_time));
            rangeExtenderGetSystemInfoResponse.setUplinkEnabled2g(getSysInfo.reWireless.w2g_uplink_enabled);
            rangeExtenderGetSystemInfoResponse.setUplinkEnabled5g(getSysInfo.reWireless.w5g_uplink_enabled);
            rangeExtenderGetSystemInfoResponse.setDownlinkEnabled2g(getSysInfo.reWireless.w2g_downlink_enabled);
            rangeExtenderGetSystemInfoResponse.setDownlinkEnabled5g(getSysInfo.reWireless.w5g_downlink_enabled);
            rangeExtenderGetSystemInfoResponse.setRssi2g(getSysInfo.reWireless.w2g_rssi);
            rangeExtenderGetSystemInfoResponse.setRssi5g(getSysInfo.reWireless.w5g_rssi);
            rangeExtenderGetSystemInfoResponse.setUplinkConnected2g(getSysInfo.reWireless.w2g_uplink_connected);
            rangeExtenderGetSystemInfoResponse.setUplinkConnected5g(getSysInfo.reWireless.w5g_uplink_connected);
            rangeExtenderGetSystemInfoResponse.setMacEthernet(getSysInfo.system.ethernet_mac);
            rangeExtenderGetSystemInfoResponse.setType(getSysInfo.system.type);
            rangeExtenderGetSystemInfoResponse.setOemId(getSysInfo.system.oemId);
            rangeExtenderGetSystemInfoResponse.setSystemTime(getSysInfo.system.system_time);
            rangeExtenderGetSystemInfoResponse.setUpdating(getSysInfo.system.updating);
            rangeExtenderGetSystemInfoResponse.setDeviceId(getSysInfo.system.deviceId);
            rangeExtenderGetSystemInfoResponse.setSoftwareVersion(getSysInfo.system.sw_ver);
            rangeExtenderGetSystemInfoResponse.setHardwareId(getSysInfo.system.hwId);
            if (!getSysInfo.system.led_status.equals(EventConstants.Device.NAME_ON)) {
                i11 = 0;
            }
            rangeExtenderGetSystemInfoResponse.setLedOff(Integer.valueOf(i11));
            rangeExtenderGetSystemInfoResponse.setModel(getSysInfo.system.model);
            rangeExtenderGetSystemInfoResponse.setHardwareVersion(getSysInfo.system.hw_ver);
            rangeExtenderGetSystemInfoResponse.setAlias(getSysInfo.system.alias);
            rangeExtenderGetSystemInfoResponse.setDeviceName(getSysInfo.system.dev_name);
            if (getSysInfo.plug.next_action != null) {
                NextAction nextAction = new NextAction();
                rangeExtenderGetSystemInfoResponse.setNextAction(nextAction);
                nextAction.setId(getSysInfo.plug.next_action.f73505id);
                nextAction.setType(getSysInfo.plug.next_action.type);
                nextAction.setAction(getSysInfo.plug.next_action.action);
                nextAction.setScheduleTime(getSysInfo.plug.next_action.schd_sec);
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
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, LinkieREUtils.newDateTimeCommand(GetTime.class)).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetTimeResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.dateTime.get_time : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            IOTResponse<GetTimeZoneResponse> timeZone = getTimeZone(iOTRequest.clone(new GetTimeZoneRequest()));
            IOTUtils.a(timeZone);
            GetTimeZoneResponse data = timeZone.getData();
            GetTimeResponse getTimeResponse = new GetTimeResponse();
            if (tPREResponse != null && (timeSetting = tPREResponse.dateTime) != null && (getTime = timeSetting.get_time) != null) {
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
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, LinkieREUtils.newDateTimeCommand(GetTimeZone.class)).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetTimeZoneResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.dateTime.get_timezone : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetTimeZoneResponse getTimeZoneResponse = new GetTimeZoneResponse();
            if (tPREResponse != null && (timeSetting = tPREResponse.dateTime) != null && (getTimeZone = timeSetting.get_timezone) != null) {
                if (Utils.k0(getTimeZone.area)) {
                    getTimeZoneResponse.setTimezoneId(getTimeZone.area);
                }
                if (Utils.k0(getTimeZone.timezone)) {
                    getTimeZoneResponse.setUtcOffset(TimeZone.getOffsetFromStandardId(getTimeZone.area));
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getTimeZoneResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<GetUplinkWiFiInfoResponse> getUplinkWiFiInfo(IOTRequest<GetUplinkWiFiInfoRequest> iOTRequest) {
        List<LinkieRECommand.NetworkInfo> list;
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, LinkieREUtils.newWirelessCommand(LinkieRECommand.Wireless.GetUplink.class)).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.wireless.get_uplink : null);
            if (iOTResponseCheckError == null) {
                GetUplinkWiFiInfoResponse getUplinkWiFiInfoResponse = new GetUplinkWiFiInfoResponse();
                ArrayList arrayList = new ArrayList();
                getUplinkWiFiInfoResponse.setUplinkWifiInfo(arrayList);
                iOTResponseCheckError = iOTRequest.clone(IOTResponseStatus.SUCCESS, getUplinkWiFiInfoResponse);
                LinkieRECommand.Wireless.GetUplink getUplink = tPREResponse.wireless.get_uplink;
                if (getUplink != null && (list = getUplink.uplink_info) != null) {
                    for (LinkieRECommand.NetworkInfo networkInfo : list) {
                        AccessPoint accessPoint = new AccessPoint();
                        arrayList.add(accessPoint);
                        String str = networkInfo.band;
                        if (str != null) {
                            accessPoint.setWirelessBand(str);
                        }
                        accessPoint.setConnected(networkInfo.connected);
                        accessPoint.setSsid(networkInfo.ssid);
                        String str2 = networkInfo.channel;
                        if (str2 != null) {
                            try {
                                accessPoint.setChannel(Integer.valueOf(Integer.parseInt(str2)));
                            } catch (NumberFormatException e11) {
                                this.logger.n(e11.getMessage(), e11);
                            }
                        }
                        String str3 = networkInfo.encryption;
                        if (str3 != null) {
                            AccessPointKeyType accessPointKeyType = AccessPointKeyType.WEP;
                            if (str3.equals(accessPointKeyType.getValue())) {
                                accessPoint.setKeyType(accessPointKeyType);
                                accessPoint.setCipherType(AccessPointCipherType.NONE);
                            } else {
                                accessPoint.setCipherType(AccessPointCipherType.fromValue(networkInfo.encryption));
                            }
                        }
                        String str4 = networkInfo.wpa_mode;
                        if (str4 != null) {
                            accessPoint.setKeyType(AccessPointKeyType.fromValue(str4));
                        }
                        accessPoint.setEnabled(networkInfo.enable);
                        accessPoint.setRssi(networkInfo.rssi);
                        accessPoint.setPassword(networkInfo.passphrase);
                        accessPoint.setUplinkSpeed(networkInfo.uplink_speed);
                        accessPoint.setBssid(networkInfo.mac_addr);
                        accessPoint.setBssid(networkInfo.bssid);
                        String str5 = networkInfo.key_index;
                        if (str5 != null) {
                            accessPoint.setWepIndex(WepKeyIndex.fromValue(str5));
                        }
                    }
                }
            }
            return iOTResponseCheckError;
        } catch (Exception e12) {
            this.logger.n(e12.getMessage(), e12);
            return iOTRequest.clone(e12);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<GetUplinkWiFiRSSIResponse> getUplinkWiFiRSSI(IOTRequest<GetUplinkWiFiRSSIRequest> iOTRequest) {
        List<LinkieRECommand.Wireless.RssiInfo> list;
        try {
            checkRequired(iOTRequest);
            GetUplinkWiFiRSSIRequest getUplinkWiFiRSSIRequest = (GetUplinkWiFiRSSIRequest) iOTRequest.getData();
            LinkieRECommand linkieRECommandNewWirelessCommand = LinkieREUtils.newWirelessCommand(LinkieRECommand.Wireless.GetUplinkRssi.class);
            LinkieRECommand.Wireless.GetUplinkRssi getUplinkRssi = linkieRECommandNewWirelessCommand.wireless.get_uplink_rssi;
            if (getUplinkWiFiRSSIRequest.getBand() != null) {
                getUplinkRssi.band = getUplinkWiFiRSSIRequest.getBand().getValue();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewWirelessCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetUplinkWiFiRSSIResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.wireless.get_uplink_rssi : null);
            if (iOTResponseCheckError != null || tPREResponse == null) {
                return iOTResponseCheckError;
            }
            GetUplinkWiFiRSSIResponse getUplinkWiFiRSSIResponse = new GetUplinkWiFiRSSIResponse();
            LinkieRECommand.Wireless.GetUplinkRssi getUplinkRssi2 = tPREResponse.wireless.get_uplink_rssi;
            ArrayList arrayList = new ArrayList();
            if (getUplinkRssi2 != null && (list = getUplinkRssi2.rssi_info) != null) {
                for (LinkieRECommand.Wireless.RssiInfo rssiInfo : list) {
                    RssiInfo rssiInfo2 = new RssiInfo();
                    String str = rssiInfo.band;
                    if (str != null) {
                        rssiInfo2.setBand(WirelessBand.fromValue(str));
                    }
                    rssiInfo2.setConnected(rssiInfo.connected);
                    Integer num = rssiInfo.rssi;
                    if (num != null) {
                        rssiInfo2.setRssi(Long.valueOf(num.longValue()));
                    }
                    arrayList.add(rssiInfo2);
                }
            }
            getUplinkWiFiRSSIResponse.setRssiInfoList(arrayList);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getUplinkWiFiRSSIResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<ResetACLListResponse> resetACLList(IOTRequest<ResetACLListRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            ResetACLListRequest resetACLListRequest = (ResetACLListRequest) iOTRequest.getData();
            LinkieRECommand linkieRECommandNewAccessControlCommand = LinkieREUtils.newAccessControlCommand(LinkieRECommand.AccessControl.ResetACLList.class);
            LinkieRECommand.AccessControl.ResetACLList resetACLList = linkieRECommandNewAccessControlCommand.accessControl.reset_acl_list;
            if (resetACLListRequest.getAclType() != null) {
                resetACLList.aclType = resetACLListRequest.getAclType().getValue();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewAccessControlCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ResetACLListResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.accessControl.reset_acl_list : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ResetACLListResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public List<DeviceContext> resolveVirtualDevices(DeviceContext deviceContext) {
        ArrayList arrayList = new ArrayList();
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        arrayList.add(deviceContextImpl);
        deviceContextImpl.setDeviceType("IOT.SMARTPLUGSWITCH");
        deviceContextImpl.setDeviceKey("IOT.SMARTPLUGSWITCH");
        deviceContextImpl.setDeviceCategory(DeviceCategory.DEVICE_SMART_PLUG);
        DeviceContextImpl deviceContextImpl2 = (DeviceContextImpl) deviceContext.m129clone();
        arrayList.add(deviceContextImpl2);
        deviceContextImpl2.setDeviceType("IOT.RANGEEXTENDER.SMARTPLUG");
        deviceContextImpl2.setDeviceKey("IOT.RANGEEXTENDER.SMARTPLUG");
        deviceContextImpl2.setDeviceCategory(DeviceCategory.DEVICE_RANGE_EXTENDER);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<ScanWiFiResponse> scanWiFi(IOTRequest<ScanWiFiRequest> iOTRequest) {
        List<LinkieRECommand.NetworkInfo> list;
        try {
            checkRequired(iOTRequest);
            ScanWiFiRequest scanWiFiRequest = (ScanWiFiRequest) iOTRequest.getData();
            LinkieRECommand linkieRECommandNewWirelessCommand = LinkieREUtils.newWirelessCommand(LinkieRECommand.Wireless.GetAPList.class);
            if (scanWiFiRequest != null) {
                if (scanWiFiRequest.getBand() != null) {
                    linkieRECommandNewWirelessCommand.wireless.get_ap_list.band = scanWiFiRequest.getBand().getValue();
                }
                if (scanWiFiRequest.getRefresh() != null) {
                    linkieRECommandNewWirelessCommand.wireless.get_ap_list.scan = Boolean.valueOf(scanWiFiRequest.getRefresh().intValue() > 0);
                }
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewWirelessCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.wireless.get_ap_list : null);
            if (iOTResponseCheckError == null) {
                ScanWiFiResponse scanWiFiResponse = new ScanWiFiResponse();
                ArrayList arrayList = new ArrayList();
                scanWiFiResponse.setAccessPoints(arrayList);
                iOTResponseCheckError = iOTRequest.clone(IOTResponseStatus.SUCCESS, scanWiFiResponse);
                LinkieRECommand.Wireless.GetAPList getAPList = tPREResponse.wireless.get_ap_list;
                if (getAPList != null && (list = getAPList.ap_info) != null) {
                    for (LinkieRECommand.NetworkInfo networkInfo : list) {
                        AccessPoint accessPoint = new AccessPoint();
                        arrayList.add(accessPoint);
                        accessPoint.setSsid(networkInfo.ssid);
                        accessPoint.setBssid(networkInfo.bssid);
                        accessPoint.setSecured(networkInfo.secured);
                        if (!Utils.h0(networkInfo.encryption)) {
                            if (networkInfo.encryption.equals("WEP")) {
                                accessPoint.setKeyType(AccessPointKeyType.WEP);
                                accessPoint.setCipherType(AccessPointCipherType.NONE);
                            } else {
                                accessPoint.setKeyType(AccessPointKeyType.fromValue(networkInfo.wpa_mode));
                                accessPoint.setCipherType(AccessPointCipherType.fromValue(networkInfo.encryption));
                            }
                        }
                        accessPoint.setRssi(networkInfo.rssi);
                        try {
                            accessPoint.setChannel(Integer.valueOf(Integer.parseInt(networkInfo.channel)));
                        } catch (NumberFormatException e11) {
                            this.logger.n(e11.getMessage(), e11);
                        }
                    }
                }
            }
            return iOTResponseCheckError;
        } catch (Exception e12) {
            this.logger.n(e12.getMessage(), e12);
            return iOTRequest.clone(e12);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<SetACLSettingsResponse> setACLSettings(IOTRequest<SetACLSettingsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetACLSettingsRequest setACLSettingsRequest = (SetACLSettingsRequest) iOTRequest.getData();
            LinkieRECommand linkieRECommandNewAccessControlCommand = LinkieREUtils.newAccessControlCommand(LinkieRECommand.AccessControl.SetAclSetting.class);
            linkieRECommandNewAccessControlCommand.accessControl.set_acl_setting.enable = setACLSettingsRequest.getEnable();
            linkieRECommandNewAccessControlCommand.accessControl.set_acl_setting.mode = setACLSettingsRequest.getAccessControlMode().getValue();
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewAccessControlCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetACLSettingsResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.accessControl.set_acl_setting : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetACLSettingsResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceAliasResponse> setDeviceAlias(IOTRequest<SetDeviceAliasRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieRECommand linkieRECommandNewSystemCommand = LinkieREUtils.newSystemCommand(SetDevAlias.class);
            linkieRECommandNewSystemCommand.system.set_dev_alias.alias = ((SetDeviceAliasRequest) iOTRequest.getData()).getAlias();
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewSystemCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDeviceAliasResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.system.set_dev_alias : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceAliasResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceLocationResponse> setDeviceLocation(IOTRequest<SetDeviceLocationRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieRECommand linkieRECommandNewSystemCommand = LinkieREUtils.newSystemCommand(SetDevLocation.class);
            SetDeviceLocationRequest setDeviceLocationRequest = (SetDeviceLocationRequest) iOTRequest.getData();
            linkieRECommandNewSystemCommand.system.set_dev_location.latitude = Double.valueOf(Math.round(setDeviceLocationRequest.getLatitude().doubleValue() * 1000000.0d) / 1000000.0d);
            linkieRECommandNewSystemCommand.system.set_dev_location.longitude = Double.valueOf(Math.round(setDeviceLocationRequest.getLongitude().doubleValue() * 1000000.0d) / 1000000.0d);
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewSystemCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDeviceLocationResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.system.set_dev_location : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceLocationResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<SetDownlinkWiFiInfoResponse> setDownlinkWiFiInfo(IOTRequest<SetDownlinkWiFiInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetDownlinkWiFiInfoRequest setDownlinkWiFiInfoRequest = (SetDownlinkWiFiInfoRequest) iOTRequest.getData();
            LinkieRECommand linkieRECommandNewWirelessCommand = LinkieREUtils.newWirelessCommand(LinkieRECommand.Wireless.SetDownlink.class);
            LinkieRECommand.Wireless.SetDownlink setDownlink = linkieRECommandNewWirelessCommand.wireless.set_downlink;
            if (setDownlinkWiFiInfoRequest.getBand() != null) {
                setDownlink.band = setDownlinkWiFiInfoRequest.getBand().getValue();
            }
            if (setDownlinkWiFiInfoRequest.getApply() != null) {
                setDownlink.apply = setDownlinkWiFiInfoRequest.getApply();
            }
            AccessPoint accessPoint = setDownlinkWiFiInfoRequest.getAccessPoint();
            if (accessPoint.getKeyType() != null) {
                AccessPointKeyType keyType = accessPoint.getKeyType();
                AccessPointKeyType accessPointKeyType = AccessPointKeyType.WEP;
                if (keyType == accessPointKeyType) {
                    setDownlink.encryption = accessPointKeyType.getValue();
                    setDownlink.wpa_mode = AccessPointKeyType.NONE.getValue();
                } else {
                    setDownlink.wpa_mode = accessPoint.getKeyType().getValue().replace('-', '_');
                    if (accessPoint.getCipherType() != null) {
                        setDownlink.encryption = accessPoint.getCipherType().getValue();
                    }
                }
            }
            if (accessPoint.getWepIndex() != null) {
                setDownlink.key_index = accessPoint.getWepIndex().getValue();
            }
            setDownlink.ssid = accessPoint.getSsid();
            setDownlink.passphrase = accessPoint.getPassword();
            setDownlink.ssid_hidden = accessPoint.getSsidHidden();
            setDownlink.enable = accessPoint.getEnabled();
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewWirelessCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDownlinkWiFiInfoResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.wireless.set_downlink : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDownlinkWiFiInfoResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<SetLedResponse> setLed(IOTRequest<SetLedRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetLedRequest setLedRequest = (SetLedRequest) iOTRequest.getData();
            LinkieRECommand linkieRECommandNewLedCommand = LinkieREUtils.newLedCommand(LinkieRECommand.Led.SetStatus.class);
            if (linkieRECommandNewLedCommand != null && setLedRequest.getEnable() != null && setLedRequest.getEnable().intValue() == 1) {
                linkieRECommandNewLedCommand.led.set_status.enable = EventConstants.Device.NAME_ON;
            } else if (linkieRECommandNewLedCommand != null) {
                linkieRECommandNewLedCommand.led.set_status.enable = EventConstants.Device.NAME_OFF;
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewLedCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetLedResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.led.set_status : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetLedResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<SetLoginCredentialsResponse> setLoginCredentials(IOTRequest<SetLoginCredentialsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieRECommand linkieRECommandNewSystemCommand = LinkieREUtils.newSystemCommand(LinkieRECommand.RESystem.SetAdminCredential.class);
            SetLoginCredentialsRequest setLoginCredentialsRequest = (SetLoginCredentialsRequest) iOTRequest.getData();
            linkieRECommandNewSystemCommand.system.set_admin_credential.username = setLoginCredentialsRequest.getUsername();
            linkieRECommandNewSystemCommand.system.set_admin_credential.password = setLoginCredentialsRequest.getPassword();
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewSystemCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetLoginCredentialsResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.system.set_admin_credential : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetLoginCredentialsResponse());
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
            LinkieRECommand linkieRECommandNewDateTimeCommand = LinkieREUtils.newDateTimeCommand(SetTimeZone.class);
            String timezoneId = ((SetTimeZoneRequest) iOTRequest.getData()).getTimezoneId();
            SetTimeZone setTimeZone = linkieRECommandNewDateTimeCommand.dateTime.set_timezone;
            setTimeZone.area = timezoneId;
            setTimeZone.timezone = TimeZone.getOffsetFromStandardId(timezoneId);
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewDateTimeCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetTimeZoneResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.dateTime.set_timezone : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetTimeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<SetUplinkWiFiInfoResponse> setUplinkWiFiInfo(IOTRequest<SetUplinkWiFiInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetUplinkWiFiInfoRequest setUplinkWiFiInfoRequest = (SetUplinkWiFiInfoRequest) iOTRequest.getData();
            LinkieRECommand linkieRECommandNewWirelessCommand = LinkieREUtils.newWirelessCommand(LinkieRECommand.Wireless.SetUplink.class);
            LinkieRECommand.Wireless.SetUplink setUplink = linkieRECommandNewWirelessCommand.wireless.set_uplink;
            if (setUplinkWiFiInfoRequest.getBand() != null) {
                setUplink.band = setUplinkWiFiInfoRequest.getBand().getValue();
            }
            if (setUplinkWiFiInfoRequest.getApply() != null) {
                setUplink.apply = setUplinkWiFiInfoRequest.getApply();
            }
            AccessPoint accessPoint = setUplinkWiFiInfoRequest.getAccessPoint();
            if (accessPoint.getKeyType() != null) {
                AccessPointKeyType keyType = accessPoint.getKeyType();
                AccessPointKeyType accessPointKeyType = AccessPointKeyType.WEP;
                if (keyType == accessPointKeyType) {
                    setUplink.encryption = accessPointKeyType.getValue();
                    setUplink.wpa_mode = AccessPointKeyType.NONE.getValue();
                    setUplink.key_index = WepKeyIndex.WEP_INDEX_1.getValue();
                } else {
                    setUplink.wpa_mode = accessPoint.getKeyType().getValue().replace('-', '_');
                    if (accessPoint.getCipherType() != null) {
                        setUplink.encryption = accessPoint.getCipherType().getValue();
                    }
                }
            }
            setUplink.ssid = accessPoint.getSsid();
            setUplink.passphrase = accessPoint.getPassword();
            setUplink.enable = accessPoint.getEnabled();
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewWirelessCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetUplinkWiFiInfoResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.wireless.set_uplink : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetUplinkWiFiInfoResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<StartWiFiScanResponse> startWiFiScan(IOTRequest<StartWiFiScanRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            StartWiFiScanRequest startWiFiScanRequest = (StartWiFiScanRequest) iOTRequest.getData();
            LinkieRECommand linkieRECommandNewWirelessCommand = LinkieREUtils.newWirelessCommand(LinkieRECommand.Wireless.StartScan.class);
            if (startWiFiScanRequest != null && startWiFiScanRequest.getBand() != null) {
                linkieRECommandNewWirelessCommand.wireless.start_scan.band = startWiFiScanRequest.getBand().getValue();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, linkieRECommandNewWirelessCommand).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<StartWiFiScanResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.wireless.start_scan : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new StartWiFiScanResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<UnbindCloudResponse> unbindCloud(IOTRequest<UnbindCloudRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieREUtils.getClient(iOTRequest, LinkieREUtils.newCloudCommand(Unbind.class)).send();
            LinkieRECommand tPREResponse = LinkieREUtils.getTPREResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<UnbindCloudResponse> iOTResponseCheckError = LinkieREUtils.checkError(tPDeviceResponseSend, tPREResponse != null ? tPREResponse.cloud.unbind : null);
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
        return new LinkieREFirmwareUpgradeAgent(iOTRequest).send();
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest) {
        try {
            IOTResponse<GetSystemInfoResponse> systemInfo = getSystemInfo(iOTRequest.clone(new GetSystemInfoRequest()));
            IOTResponseStatus status = systemInfo.getStatus();
            IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
            if (status == iOTResponseStatus) {
                RangeExtenderGetSystemInfoResponse rangeExtenderGetSystemInfoResponse = (RangeExtenderGetSystemInfoResponse) systemInfo.getData();
                GetDeviceContextResponse getDeviceContextResponse = new GetDeviceContextResponse();
                getDeviceContextResponse.setDeviceContext(rangeExtenderGetSystemInfoResponse.getDeviceContext());
                return iOTRequest.clone(iOTResponseStatus, getDeviceContextResponse);
            }
            throw new IOTRuntimeException(systemInfo.getErrorCode(), systemInfo.getMsg());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }
}
