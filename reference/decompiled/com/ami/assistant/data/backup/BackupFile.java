package com.ami.assistant.data.backup;

import K3.C0264c;
import K3.M;
import f.e;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.KSerializer;
import n3.i;
import u.AbstractC1395i;

/* loaded from: classes.dex */
public final class BackupFile {
    public static final a Companion = new a();

    /* renamed from: e, reason: collision with root package name */
    public static final KSerializer[] f9021e = {null, null, null, new C0264c(BackupReminder$$serializer.INSTANCE)};

    /* renamed from: a, reason: collision with root package name */
    public final String f9022a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9023b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9024c;

    /* renamed from: d, reason: collision with root package name */
    public final List f9025d;

    public /* synthetic */ BackupFile(int i4, String str, int i5, long j2, List list) {
        if (12 != (i4 & 12)) {
            M.e(i4, 12, BackupFile$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f9022a = (i4 & 1) == 0 ? "Ami" : str;
        if ((i4 & 2) == 0) {
            this.f9023b = 1;
        } else {
            this.f9023b = i5;
        }
        this.f9024c = j2;
        this.f9025d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackupFile)) {
            return false;
        }
        BackupFile backupFile = (BackupFile) obj;
        return i.a(this.f9022a, backupFile.f9022a) && this.f9023b == backupFile.f9023b && this.f9024c == backupFile.f9024c && i.a(this.f9025d, backupFile.f9025d);
    }

    public final int hashCode() {
        return this.f9025d.hashCode() + e.c(AbstractC1395i.a(this.f9023b, this.f9022a.hashCode() * 31, 31), 31, this.f9024c);
    }

    public final String toString() {
        return "BackupFile(app=" + this.f9022a + ", format=" + this.f9023b + ", exportedAt=" + this.f9024c + ", reminders=" + this.f9025d + ")";
    }

    public BackupFile(long j2, ArrayList arrayList) {
        this.f9022a = "Ami";
        this.f9023b = 1;
        this.f9024c = j2;
        this.f9025d = arrayList;
    }
}
