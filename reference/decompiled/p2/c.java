package p2;

import A.AbstractC0016j;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f11520a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11521b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11522c;

    /* renamed from: d, reason: collision with root package name */
    public final long f11523d;

    /* renamed from: e, reason: collision with root package name */
    public final long f11524e;

    /* renamed from: f, reason: collision with root package name */
    public final String f11525f;
    public final String g;

    public c(long j2, long j4, String str, long j5, long j6, String str2, String str3) {
        n3.i.f("text", str);
        n3.i.f("outcome", str2);
        n3.i.f("deliveryMode", str3);
        this.f11520a = j2;
        this.f11521b = j4;
        this.f11522c = str;
        this.f11523d = j5;
        this.f11524e = j6;
        this.f11525f = str2;
        this.g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f11520a == cVar.f11520a && this.f11521b == cVar.f11521b && n3.i.a(this.f11522c, cVar.f11522c) && this.f11523d == cVar.f11523d && this.f11524e == cVar.f11524e && n3.i.a(this.f11525f, cVar.f11525f) && n3.i.a(this.g, cVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + AbstractC0016j.f(this.f11525f, f.e.c(f.e.c(AbstractC0016j.f(this.f11522c, f.e.c(Long.hashCode(this.f11520a) * 31, 31, this.f11521b), 31), 31, this.f11523d), 31, this.f11524e), 31);
    }

    public final String toString() {
        return "HistoryEntry(id=" + this.f11520a + ", reminderId=" + this.f11521b + ", text=" + this.f11522c + ", scheduledAt=" + this.f11523d + ", eventAt=" + this.f11524e + ", outcome=" + this.f11525f + ", deliveryMode=" + this.g + ")";
    }
}
