package u2;

import t2.EnumC1367c;

/* renamed from: u2.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1439u implements InterfaceC1443y {

    /* renamed from: a, reason: collision with root package name */
    public final U f12806a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC1367c f12807b;

    public C1439u(U u4, EnumC1367c enumC1367c) {
        this.f12806a = u4;
        this.f12807b = enumC1367c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1439u)) {
            return false;
        }
        C1439u c1439u = (C1439u) obj;
        return n3.i.a(this.f12806a, c1439u.f12806a) && this.f12807b == c1439u.f12807b;
    }

    public final int hashCode() {
        return this.f12807b.hashCode() + (this.f12806a.hashCode() * 31);
    }

    public final String toString() {
        return "AwaitMoveTime(target=" + this.f12806a + ", lang=" + this.f12807b + ")";
    }
}
