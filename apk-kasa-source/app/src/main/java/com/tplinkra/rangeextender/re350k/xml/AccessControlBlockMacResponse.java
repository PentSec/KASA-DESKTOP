package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "access_control_block_macResponse")
public class AccessControlBlockMacResponse {

    @Element(name = "ActionStatus", required = false)
    private String actionStatus;

    @Element(name = "block_acl_macResult", required = false)
    private String blockAclMacResult;

    public String getActionStatus() {
        return this.actionStatus;
    }

    public String getBlockAclMacResult() {
        return this.blockAclMacResult;
    }

    public void setActionStatus(String str) {
        this.actionStatus = str;
    }

    public void setBlockAclMacResult(String str) {
        this.blockAclMacResult = str;
    }
}
