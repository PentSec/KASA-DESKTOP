package com.tplink.libtputility.log.tiny.bean;

import com.google.gson.Gson;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import org.simpleframework.xml.strategy.Name;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class LogFactoryBean {

    @c("block_list")
    private List<a> blockList;

    @c("compaction_algorithm")
    private String compactionAlgorithm;

    @c("encrypt_type")
    private String encryptType;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @c("encrypt_key")
        private String f71373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @c(Name.LENGTH)
        private long f71374b;

        public void a(String str) {
            this.f71373a = str;
        }

        public void b(long j11) {
            this.f71374b = j11;
        }
    }

    public LogFactoryBean() {
        this.blockList = new ArrayList();
    }

    public List<a> getBlockList() {
        return this.blockList;
    }

    public String getCompactionAlgorithm() {
        return this.compactionAlgorithm;
    }

    public String getEncryptType() {
        return this.encryptType;
    }

    public void setBlockList(List<a> list) {
        this.blockList = list;
    }

    public void setCompactionAlgorithm(String str) {
        this.compactionAlgorithm = str;
    }

    public void setEncryptType(String str) {
        this.encryptType = str;
    }

    public byte[] toJsonByte() {
        try {
            return new Gson().u(this).getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public LogFactoryBean(List<ub0.a> list) {
        this.blockList = new ArrayList();
        this.encryptType = "aes-ecb";
        this.compactionAlgorithm = "zlib";
        for (ub0.a aVar : list) {
            if (aVar.h() != null && aVar.g() > 0) {
                a aVar2 = new a();
                aVar2.a(aVar.e());
                aVar2.b(aVar.g());
                this.blockList.add(aVar2);
            }
        }
    }
}
