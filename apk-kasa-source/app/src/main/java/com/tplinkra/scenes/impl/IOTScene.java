package com.tplinkra.scenes.impl;

import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.tplinkra.scenes.SceneUtils;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.List;
import z3.b;

/* JADX INFO: loaded from: classes7.dex */
@b(SceneDeserializer.class)
public class IOTScene {

    @Deprecated
    private String _id;
    private Long accountId;
    private String alias;
    private List<SceneControl> controls;
    private Date createdOn;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73512id;

    @Deprecated
    private String image;
    private String imageUrl;
    private Date lastPlayed;

    @Deprecated
    private String ownerEmail;

    @Deprecated
    private String ownerId;

    @Deprecated
    private String status;
    private Date updatedOn;
    private Long usageCount;

    public static final class SceneDeserializer implements g<IOTScene> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public IOTScene deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            return SceneUtils.convert(hVar.f());
        }
    }

    @Deprecated
    public String _id() {
        return this._id;
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public String getAlias() {
        return this.alias;
    }

    public List<SceneControl> getControls() {
        return this.controls;
    }

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public Long getId() {
        return this.f73512id;
    }

    @Deprecated
    public String getImage() {
        return this.image;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public Date getLastPlayed() {
        return this.lastPlayed;
    }

    @Deprecated
    public String getOwnerEmail() {
        return this.ownerEmail;
    }

    @Deprecated
    public String getOwnerId() {
        return this.ownerId;
    }

    @Deprecated
    public String getStatus() {
        return this.status;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public Long getUsageCount() {
        return this.usageCount;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setControls(List<SceneControl> list) {
        this.controls = list;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setId(Long l11) {
        this.f73512id = l11;
    }

    @Deprecated
    public void setImage(String str) {
        this.image = str;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setLastPlayed(Date date) {
        this.lastPlayed = date;
    }

    @Deprecated
    public void setOwnerEmail(String str) {
        this.ownerEmail = str;
    }

    @Deprecated
    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    @Deprecated
    public void setStatus(SceneStatus sceneStatus) {
        this.status = sceneStatus.name();
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }

    public void setUsageCount(Long l11) {
        this.usageCount = l11;
    }

    @Deprecated
    public void _id(String str) {
        this._id = str;
    }
}
