package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "notify_onboarding_status")
public class NotifyOnboardingStatus {

    @Element(name = "MobileDeviceInfo", required = false)
    private MobileDeviceInfo mobileDeviceInfo;

    @Element(name = "status", required = false)
    private OnboardingStatus status;

    public MobileDeviceInfo getMobileDeviceInfo() {
        return this.mobileDeviceInfo;
    }

    public OnboardingStatus getStatus() {
        return this.status;
    }

    public void setMobileDeviceInfo(MobileDeviceInfo mobileDeviceInfo) {
        this.mobileDeviceInfo = mobileDeviceInfo;
    }

    public void setStatus(OnboardingStatus onboardingStatus) {
        this.status = onboardingStatus;
    }
}
