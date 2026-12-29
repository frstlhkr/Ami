package v2;

import A.AbstractC0016j;

/* renamed from: v2.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1477A {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f13071a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13072b;

    public C1477A(String str, boolean z4) {
        n3.i.f("text", str);
        this.f13071a = z4;
        this.f13072b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1477A)) {
            return false;
        }
        C1477A c1477a = (C1477A) obj;
        return this.f13071a == c1477a.f13071a && n3.i.a(this.f13072b, c1477a.f13072b);
    }

    public final int hashCode() {
        return this.f13072b.hashCode() + (Boolean.hashCode(this.f13071a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatLine(fromUser=");
        sb.append(this.f13071a);
        sb.append(", text=");
        return AbstractC0016j.n(sb, this.f13072b, ")");
    }
}
