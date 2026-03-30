package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.model.AppToAppLinking;
import com.tplinkra.iot.authentication.model.Integration;
import com.tplinkra.iot.authentication.model.LinkedAccount;
import com.tplinkra.iot.authentication.model.LinkedEntity;
import com.tplinkra.iot.authentication.model.LinkedTerminal;
import com.tplinkra.iot.common.Response;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class IsLinkedResponse extends Response {
    private AppToAppLinking appToAppLinking;
    private String authorizationUrl;
    private String integrationState;
    private List<Integration> integrations;
    private Boolean isLinked;
    private LinkedAccount linkedAccount;
    private transient LinkedEntity linkedEntity;
    private LinkedTerminal linkedTerminal;

    public AppToAppLinking getAppToAppLinking() {
        return this.appToAppLinking;
    }

    public String getAuthorizationUrl() {
        return this.authorizationUrl;
    }

    public String getIntegrationState() {
        return this.integrationState;
    }

    public List<Integration> getIntegrations() {
        return this.integrations;
    }

    public Boolean getLinked() {
        return this.isLinked;
    }

    @Deprecated
    public LinkedAccount getLinkedAccount() {
        return this.linkedAccount;
    }

    public LinkedEntity getLinkedEntity() {
        return this.linkedEntity;
    }

    public LinkedTerminal getLinkedTerminal() {
        return this.linkedTerminal;
    }

    public void setAppToAppLinking(AppToAppLinking appToAppLinking) {
        this.appToAppLinking = appToAppLinking;
    }

    public void setAuthorizationUrl(String str) {
        this.authorizationUrl = str;
    }

    public void setIntegrationState(String str) {
        this.integrationState = str;
    }

    public void setIntegrations(List<Integration> list) {
        this.integrations = list;
    }

    public void setLinked(Boolean bool) {
        this.isLinked = bool;
    }

    public void setLinkedAccount(LinkedAccount linkedAccount) {
        this.linkedAccount = linkedAccount;
    }

    public void setLinkedEntity(LinkedEntity linkedEntity) {
        this.linkedEntity = linkedEntity;
    }

    public void setLinkedTerminal(LinkedTerminal linkedTerminal) {
        this.linkedTerminal = linkedTerminal;
    }
}
