package com.tplinkra.jobs;

import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.jobs.impl.GetJobProgressRequest;
import com.tplinkra.jobs.impl.GetJobProgressResponse;
import com.tplinkra.jobs.impl.StartJobRequest;
import com.tplinkra.jobs.impl.StartJobResponse;
import com.tplinkra.jobs.impl.StopJobRequest;
import com.tplinkra.jobs.impl.StopJobResponse;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractJob extends Base implements Job {
    public IOTResponse<GetJobProgressResponse> getJobProgress(IOTRequest<GetJobProgressRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "jobs";
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<StartJobResponse> startJob(IOTRequest<StartJobRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<StopJobResponse> stopJob(IOTRequest<StopJobRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "stopJob":
                return stopJob(iOTRequest);
            case "getJobProgress":
                return getJobProgress(iOTRequest);
            case "startJob":
                return startJob(iOTRequest);
            default:
                return null;
        }
    }
}
