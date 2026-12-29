package v2;

import r0.C1278e;
import u.AbstractC1395i;

/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f13243a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13244b;

    /* renamed from: c, reason: collision with root package name */
    public final C1278e f13245c;

    public r0(String str, int i4, C1278e c1278e) {
        this.f13243a = str;
        this.f13244b = i4;
        this.f13245c = c1278e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return this.f13243a.equals(r0Var.f13243a) && this.f13244b == r0Var.f13244b && this.f13245c.equals(r0Var.f13245c);
    }

    public final int hashCode() {
        return this.f13245c.hashCode() + AbstractC1395i.a(this.f13244b, this.f13243a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Tab(route=" + this.f13243a + ", label=" + this.f13244b + ", icon=" + this.f13245c + ")";
    }
}
