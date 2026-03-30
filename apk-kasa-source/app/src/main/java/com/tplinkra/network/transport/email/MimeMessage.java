package com.tplinkra.network.transport.email;

import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class MimeMessage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EmailAddress f73367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<EmailAddress> f73368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<EmailAddress> f73369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<EmailAddress> f73370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f73371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f73372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MimeMessageType f73373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Charset f73374h;

    public List<EmailAddress> getBcc() {
        return this.f73370d;
    }

    public List<EmailAddress> getCc() {
        return this.f73369c;
    }

    public Charset getCharset() {
        return this.f73374h;
    }

    public String getData() {
        return this.f73372f;
    }

    public EmailAddress getFrom() {
        return this.f73367a;
    }

    public String getSubject() {
        return this.f73371e;
    }

    public List<EmailAddress> getTo() {
        return this.f73368b;
    }

    public MimeMessageType getType() {
        return this.f73373g;
    }

    public void setBcc(List<EmailAddress> list) {
        this.f73370d = list;
    }

    public void setCc(List<EmailAddress> list) {
        this.f73369c = list;
    }

    public void setCharset(Charset charset) {
        this.f73374h = charset;
    }

    public void setData(String str) {
        this.f73372f = str;
    }

    public void setFrom(EmailAddress emailAddress) {
        this.f73367a = emailAddress;
    }

    public void setSubject(String str) {
        this.f73371e = str;
    }

    public void setTo(List<EmailAddress> list) {
        this.f73368b = list;
    }

    public void setType(MimeMessageType mimeMessageType) {
        this.f73373g = mimeMessageType;
    }
}
