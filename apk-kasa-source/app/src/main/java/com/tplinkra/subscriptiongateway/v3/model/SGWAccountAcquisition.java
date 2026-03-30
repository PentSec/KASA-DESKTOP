package com.tplinkra.subscriptiongateway.v3.model;

/* JADX INFO: loaded from: classes7.dex */
public class SGWAccountAcquisition {
    private String campaign;
    private String channel;
    private SGWAccountAcquisitionCost cost;
    private String subchannel;

    public String getCampaign() {
        return this.campaign;
    }

    public String getChannel() {
        return this.channel;
    }

    public SGWAccountAcquisitionCost getCost() {
        return this.cost;
    }

    public String getSubchannel() {
        return this.subchannel;
    }

    public void setCampaign(String str) {
        this.campaign = str;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public void setCost(SGWAccountAcquisitionCost sGWAccountAcquisitionCost) {
        this.cost = sGWAccountAcquisitionCost;
    }

    public void setSubchannel(String str) {
        this.subchannel = str;
    }
}
