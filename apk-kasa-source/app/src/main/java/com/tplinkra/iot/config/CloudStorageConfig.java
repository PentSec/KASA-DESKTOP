package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class CloudStorageConfig {

    @Element(name = "Database")
    private DatabaseConfig database;

    public DatabaseConfig getDatabase() {
        return this.database;
    }

    public void setDatabase(DatabaseConfig databaseConfig) {
        this.database = databaseConfig;
    }
}
