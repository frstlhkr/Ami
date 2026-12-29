package com.ami.assistant.data.backup;

import A.AbstractC0016j;
import K3.M;
import com.sun.jna.Function;
import f.e;
import n3.i;
import u.AbstractC1395i;

/* loaded from: classes.dex */
public final class BackupReminder {
    public static final b Companion = new b();

    /* renamed from: a, reason: collision with root package name */
    public final String f9026a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9027b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9028c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9029d;

    /* renamed from: e, reason: collision with root package name */
    public final String f9030e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f9031f;
    public final String g;

    /* renamed from: h, reason: collision with root package name */
    public final int f9032h;

    /* renamed from: i, reason: collision with root package name */
    public final int f9033i;

    /* renamed from: j, reason: collision with root package name */
    public final int f9034j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f9035m;

    /* renamed from: n, reason: collision with root package name */
    public final long f9036n;

    /* renamed from: o, reason: collision with root package name */
    public final String f9037o;

    public /* synthetic */ BackupReminder(int i4, String str, long j2, String str2, String str3, String str4, boolean z4, String str5, int i5, int i6, int i7, String str6, String str7, String str8, long j4, String str9) {
        if (8223 != (i4 & 8223)) {
            M.e(i4, 8223, BackupReminder$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f9026a = str;
        this.f9027b = j2;
        this.f9028c = str2;
        this.f9029d = str3;
        this.f9030e = str4;
        if ((i4 & 32) == 0) {
            this.f9031f = false;
        } else {
            this.f9031f = z4;
        }
        this.g = (i4 & 64) == 0 ? "NONE" : str5;
        this.f9032h = (i4 & 128) == 0 ? 1 : i5;
        if ((i4 & Function.MAX_NARGS) == 0) {
            this.f9033i = 0;
        } else {
            this.f9033i = i6;
        }
        if ((i4 & 512) == 0) {
            this.f9034j = 0;
        } else {
            this.f9034j = i7;
        }
        this.k = (i4 & 1024) == 0 ? "NOTIFICATION" : str6;
        this.l = (i4 & 2048) == 0 ? "ACTIVE" : str7;
        this.f9035m = (i4 & 4096) == 0 ? "en" : str8;
        this.f9036n = j4;
        if ((i4 & 16384) == 0) {
            this.f9037o = null;
        } else {
            this.f9037o = str9;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackupReminder)) {
            return false;
        }
        BackupReminder backupReminder = (BackupReminder) obj;
        return i.a(this.f9026a, backupReminder.f9026a) && this.f9027b == backupReminder.f9027b && i.a(this.f9028c, backupReminder.f9028c) && i.a(this.f9029d, backupReminder.f9029d) && i.a(this.f9030e, backupReminder.f9030e) && this.f9031f == backupReminder.f9031f && i.a(this.g, backupReminder.g) && this.f9032h == backupReminder.f9032h && this.f9033i == backupReminder.f9033i && this.f9034j == backupReminder.f9034j && i.a(this.k, backupReminder.k) && i.a(this.l, backupReminder.l) && i.a(this.f9035m, backupReminder.f9035m) && this.f9036n == backupReminder.f9036n && i.a(this.f9037o, backupReminder.f9037o);
    }

    public final int hashCode() {
        int c4 = e.c(AbstractC0016j.f(this.f9035m, AbstractC0016j.f(this.l, AbstractC0016j.f(this.k, AbstractC1395i.a(this.f9034j, AbstractC1395i.a(this.f9033i, AbstractC1395i.a(this.f9032h, AbstractC0016j.f(this.g, e.d(AbstractC0016j.f(this.f9030e, AbstractC0016j.f(this.f9029d, AbstractC0016j.f(this.f9028c, e.c(this.f9026a.hashCode() * 31, 31, this.f9027b), 31), 31), 31), 31, this.f9031f), 31), 31), 31), 31), 31), 31), 31), 31, this.f9036n);
        String str = this.f9037o;
        return c4 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "BackupReminder(text=" + this.f9026a + ", triggerAt=" + this.f9027b + ", localDate=" + this.f9028c + ", localTime=" + this.f9029d + ", zoneId=" + this.f9030e + ", fixedInstant=" + this.f9031f + ", recurrenceType=" + this.g + ", recurrenceInterval=" + this.f9032h + ", daysOfWeekMask=" + this.f9033i + ", dayOfMonth=" + this.f9034j + ", deliveryMode=" + this.k + ", status=" + this.l + ", language=" + this.f9035m + ", createdAt=" + this.f9036n + ", audioPath=" + this.f9037o + ")";
    }

    public BackupReminder(String str, long j2, String str2, String str3, String str4, boolean z4, String str5, int i4, int i5, int i6, String str6, String str7, String str8, long j4, String str9) {
        i.f("text", str);
        i.f("localDate", str2);
        i.f("localTime", str3);
        i.f("zoneId", str4);
        i.f("recurrenceType", str5);
        i.f("deliveryMode", str6);
        i.f("status", str7);
        i.f("language", str8);
        this.f9026a = str;
        this.f9027b = j2;
        this.f9028c = str2;
        this.f9029d = str3;
        this.f9030e = str4;
        this.f9031f = z4;
        this.g = str5;
        this.f9032h = i4;
        this.f9033i = i5;
        this.f9034j = i6;
        this.k = str6;
        this.l = str7;
        this.f9035m = str8;
        this.f9036n = j4;
        this.f9037o = str9;
    }
}
