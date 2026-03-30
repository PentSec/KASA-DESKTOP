package com.tplink.iot.cloud.bean.thing.common;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ThingModel {
    private List<ThingProperty> properties = new ArrayList();
    private List<ThingService> services = new ArrayList();
    private List<ThingEvent> events = new ArrayList();
    private List<ThingFeature> features = new ArrayList();

    public List<ThingEvent> getEvents() {
        return this.events;
    }

    public List<ThingFeature> getFeatures() {
        return this.features;
    }

    public List<ThingProperty> getProperties() {
        return this.properties;
    }

    public List<ThingService> getServices() {
        return this.services;
    }

    public ThingEvent getThingEvent(@NonNull String str) {
        for (ThingEvent thingEvent : this.events) {
            if (str.equals(thingEvent.getId())) {
                return thingEvent;
            }
        }
        return null;
    }

    public ThingFeature getThingFeature(@NonNull String str) {
        for (ThingFeature thingFeature : this.features) {
            if (str.equals(thingFeature.getId())) {
                return thingFeature;
            }
        }
        return null;
    }

    public ThingProperty getThingProperty(@NonNull String str) {
        for (ThingProperty thingProperty : this.properties) {
            if (str.equals(thingProperty.getId())) {
                return thingProperty;
            }
        }
        return null;
    }

    public ThingService getThingService(@NonNull String str) {
        for (ThingService thingService : this.services) {
            if (str.equals(thingService.getId())) {
                return thingService;
            }
        }
        return null;
    }

    public void setEvents(List<ThingEvent> list) {
        this.events = list;
    }

    public void setFeatures(List<ThingFeature> list) {
        this.features = list;
    }

    public void setProperties(List<ThingProperty> list) {
        this.properties = list;
    }

    public void setServices(List<ThingService> list) {
        this.services = list;
    }
}
