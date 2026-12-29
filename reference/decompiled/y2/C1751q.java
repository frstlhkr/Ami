package y2;

import A.AbstractC0016j;
import t2.EnumC1367c;

/* renamed from: y2.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1751q {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1367c f14678a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14679b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14680c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14681d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14682e;

    public C1751q(EnumC1367c enumC1367c, String str, int i4, String str2, boolean z4) {
        this.f14678a = enumC1367c;
        this.f14679b = str;
        this.f14680c = i4;
        this.f14681d = str2;
        this.f14682e = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1751q)) {
            return false;
        }
        C1751q c1751q = (C1751q) obj;
        return this.f14678a == c1751q.f14678a && this.f14679b.equals(c1751q.f14679b) && this.f14680c == c1751q.f14680c && this.f14681d.equals(c1751q.f14681d) && this.f14682e == c1751q.f14682e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f14682e) + AbstractC0016j.f(this.f14681d, (((Integer.hashCode(this.f14680c) + AbstractC0016j.f(this.f14679b, this.f14678a.hashCode() * 31, 31)) * 31) + 1829226434) * 31, 31);
    }

    public final String toString() {
        return "ModelInfo(lang=" + this.f14678a + ", id=" + this.f14679b + ", sizeMb=" + this.f14680c + ", license=Apache 2.0, note=" + this.f14681d + ", supportsGrammar=" + this.f14682e + ")";
    }
}
