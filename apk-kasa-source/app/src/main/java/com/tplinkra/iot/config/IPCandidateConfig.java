package com.tplinkra.iot.config;

import java.util.List;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class IPCandidateConfig {

    @ElementList(entry = "IPCandidate", inline = true, name = "IPCandidate", required = false)
    private List<String> ipCandidates;

    public List<String> getIPCandidates() {
        return this.ipCandidates;
    }

    public void setIPCandidates(List<String> list) {
        this.ipCandidates = list;
    }
}
