package com.tplinkra.iot.devices.dimmable;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.dimmable.impl.DecrementPercentageRequest;
import com.tplinkra.iot.devices.dimmable.impl.DecrementPercentageResponse;
import com.tplinkra.iot.devices.dimmable.impl.IncrementPercentageRequest;
import com.tplinkra.iot.devices.dimmable.impl.IncrementPercentageResponse;
import com.tplinkra.iot.devices.dimmable.impl.SetPercentageRequest;
import com.tplinkra.iot.devices.dimmable.impl.SetPercentageResponse;

/* JADX INFO: loaded from: classes7.dex */
public interface Dimmable {
    IOTResponse<DecrementPercentageResponse> decrementPercentage(IOTRequest<DecrementPercentageRequest> iOTRequest);

    IOTResponse<IncrementPercentageResponse> incrementPercentage(IOTRequest<IncrementPercentageRequest> iOTRequest);

    IOTResponse<SetPercentageResponse> setPercentage(IOTRequest<SetPercentageRequest> iOTRequest);
}
