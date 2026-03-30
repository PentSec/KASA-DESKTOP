package com.tplink.cloud.bean.mfa.result;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TerminalInfoListByPageResult {
    private int currentIndex;
    private List<TerminalInfo> terminalInfoList;
    private int totalNum;

    public int getCurrentIndex() {
        return this.currentIndex;
    }

    public List<TerminalInfo> getTerminalInfoList() {
        return this.terminalInfoList;
    }

    public int getTotalNum() {
        return this.totalNum;
    }

    public void setCurrentIndex(int i11) {
        this.currentIndex = i11;
    }

    public void setTerminalInfoList(List<TerminalInfo> list) {
        this.terminalInfoList = list;
    }

    public void setTotalNum(int i11) {
        this.totalNum = i11;
    }
}
