package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class ApprovalsConfig {

    @Element(name = "DynamoDB")
    private AWSDynamoDBConfig dynamoDB;

    public AWSDynamoDBConfig getDynamoDB() {
        return this.dynamoDB;
    }

    public void setDynamoDB(AWSDynamoDBConfig aWSDynamoDBConfig) {
        this.dynamoDB = aWSDynamoDBConfig;
    }
}
