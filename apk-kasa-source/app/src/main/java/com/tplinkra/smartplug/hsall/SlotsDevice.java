package com.tplinkra.smartplug.hsall;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.slot.Slots;
import com.tplinkra.iot.devices.slot.impl.GetSlotsInfoRequest;
import com.tplinkra.iot.devices.slot.impl.GetSlotsInfoResponse;
import com.tplinkra.iot.devices.slot.impl.SetSlotsInfoRequest;
import com.tplinkra.iot.devices.slot.impl.SetSlotsInfoResponse;
import com.tplinkra.iot.devices.slot.impl.SlotInfo;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugCommand;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class SlotsDevice implements Slots {
    @Override // com.tplinkra.iot.devices.slot.Slots
    public IOTResponse<GetSlotsInfoResponse> getSlotsInfo(IOTRequest<GetSlotsInfoRequest> iOTRequest) {
        List<TPSmartPlugCommand.Manage.SlotInfo> list;
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newManageCommand(TPSmartPlugCommand.Manage.GetRelationship.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSlotsInfoResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.manage.get_relationship : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetSlotsInfoResponse getSlotsInfoResponse = new GetSlotsInfoResponse();
            TPSmartPlugCommand.Manage.GetRelationship getRelationship = tPSmartPlugResponse.manage.get_relationship;
            if (getRelationship != null && (list = getRelationship.data) != null && !list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (TPSmartPlugCommand.Manage.SlotInfo slotInfo : getRelationship.data) {
                    arrayList.add(new SlotInfo(slotInfo.child_id, slotInfo.hw_slot));
                }
                getSlotsInfoResponse.setSlotInfoList(arrayList);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getSlotsInfoResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.slot.Slots
    public IOTResponse<SetSlotsInfoResponse> setSlotsInfo(IOTRequest<SetSlotsInfoRequest> iOTRequest) {
        try {
            TPSmartPlugCommand tPSmartPlugCommandNewManageCommand = TPSmartPlugUtils.newManageCommand(TPSmartPlugCommand.Manage.SetRelationship.class);
            List<SlotInfo> slotInfoList = ((SetSlotsInfoRequest) iOTRequest.getData()).getSlotInfoList();
            tPSmartPlugCommandNewManageCommand.manage.set_relationship.data = new ArrayList();
            for (SlotInfo slotInfo : slotInfoList) {
                TPSmartPlugCommand.Manage.SlotInfo slotInfo2 = new TPSmartPlugCommand.Manage.SlotInfo();
                slotInfo2.child_id = slotInfo.getDeviceId();
                slotInfo2.hw_slot = slotInfo.getHwSlotIndex();
                tPSmartPlugCommandNewManageCommand.manage.set_relationship.data.add(slotInfo2);
            }
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewManageCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetSlotsInfoResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.manage.set_relationship : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetSlotsInfoResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }
}
