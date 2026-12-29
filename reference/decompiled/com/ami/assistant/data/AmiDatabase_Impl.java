package com.ami.assistant.data;

import D.a0;
import c2.h;
import c2.n;
import f2.InterfaceC0859a;
import g2.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p2.l;

/* loaded from: classes.dex */
public final class AmiDatabase_Impl extends AmiDatabase {

    /* renamed from: m, reason: collision with root package name */
    public volatile l f9020m;

    @Override // com.ami.assistant.data.AmiDatabase
    public final n c() {
        return new n(this, new HashMap(0), new HashMap(0), "reminders", "history");
    }

    @Override // com.ami.assistant.data.AmiDatabase
    public final InterfaceC0859a d(h hVar) {
        return new g(hVar.f8967a, "ami.db", new a0(hVar, new U.g(18, this)));
    }

    @Override // com.ami.assistant.data.AmiDatabase
    public final l e() {
        l lVar;
        if (this.f9020m != null) {
            return this.f9020m;
        }
        synchronized (this) {
            try {
                if (this.f9020m == null) {
                    this.f9020m = new l(this);
                }
                lVar = this.f9020m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar;
    }

    @Override // com.ami.assistant.data.AmiDatabase
    public final List f(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // com.ami.assistant.data.AmiDatabase
    public final Set h() {
        return new HashSet();
    }

    @Override // com.ami.assistant.data.AmiDatabase
    public final Map i() {
        HashMap hashMap = new HashMap();
        hashMap.put(l.class, Collections.emptyList());
        return hashMap;
    }
}
