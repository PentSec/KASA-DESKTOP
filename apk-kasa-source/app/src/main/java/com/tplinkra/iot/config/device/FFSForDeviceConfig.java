package com.tplinkra.iot.config.device;

import com.tplinkra.iot.config.AWSDynamoDBConfig;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class FFSForDeviceConfig {

    @Element(name = "DynamoDBConfig", required = false)
    private AWSDynamoDBConfig dynamoDB;

    public AWSDynamoDBConfig getDynamoDB() {
        return this.dynamoDB;
    }

    public void setDynamoDB(AWSDynamoDBConfig aWSDynamoDBConfig) {
        this.dynamoDB = aWSDynamoDBConfig;
    }
}
