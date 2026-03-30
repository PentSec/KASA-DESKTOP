package com.tplink.iot.weeklyreport.network.bean.result;

import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes5.dex */
public class WeeklyReport {

    @c("data")
    private List<String> data;

    @c("page")
    private String page;

    @c("pageSize")
    private String pageSize;

    @c("total")
    private String total;

    public List<String> getData() {
        return this.data;
    }

    public String getPage() {
        return this.page;
    }

    public String getPageSize() {
        return this.pageSize;
    }

    public String getTotal() {
        return this.total;
    }

    public void setData(List<String> list) {
        this.data = list;
    }

    public void setPage(String str) {
        this.page = str;
    }

    public void setPageSize(String str) {
        this.pageSize = str;
    }

    public void setTotal(String str) {
        this.total = str;
    }

    public String toString() {
        return "WeeklyReport{data=" + this.data + ", total='" + this.total + "', page='" + this.page + "', pageSize='" + this.pageSize + "'}";
    }
}
