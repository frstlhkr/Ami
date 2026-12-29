package u2;

import t2.EnumC1367c;

/* renamed from: u2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1430k implements InterfaceC1432m {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1367c f12769a;

    /* renamed from: b, reason: collision with root package name */
    public final d0 f12770b;

    public C1430k(EnumC1367c enumC1367c, d0 d0Var) {
        this.f12769a = enumC1367c;
        this.f12770b = d0Var;
    }

    @Override // u2.InterfaceC1432m
    public final EnumC1367c a() {
        return this.f12769a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1430k)) {
            return false;
        }
        C1430k c1430k = (C1430k) obj;
        return this.f12769a == c1430k.f12769a && n3.i.a(this.f12770b, c1430k.f12770b);
    }

    public final int hashCode() {
        return this.f12770b.hashCode() + (this.f12769a.hashCode() * 31);
    }

    public final String toString() {
        return "Reschedule(lang=" + this.f12769a + ", time=" + this.f12770b + ")";
    }
}
