package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class LegaleseConfig {

    @Element(name = "Database")
    private DatabaseConfig database;

    @Element(name = "DynamoDB", required = false)
    private AWSDynamoDBConfig dynamoDBConfig;

    public DatabaseConfig getDatabase() {
        return this.database;
    }

    public AWSDynamoDBConfig getDynamoDBConfig() {
        return this.dynamoDBConfig;
    }

    public void setDatabase(DatabaseConfig databaseConfig) {
        this.database = databaseConfig;
    }

    public void setDynamoDBConfig(AWSDynamoDBConfig aWSDynamoDBConfig) {
        this.dynamoDBConfig = aWSDynamoDBConfig;
    }
}
