package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class UserFeedbackConfig {

    @Element(name = "SNSTopicArn")
    private String snsTopicArn;

    public String getSnsTopicArn() {
        return this.snsTopicArn;
    }

    public void setSnsTopicArn(String str) {
        this.snsTopicArn = str;
    }
}
