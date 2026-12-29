package y2;

import A.AbstractC0016j;

/* renamed from: y2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1748n implements InterfaceC1749o {

    /* renamed from: a, reason: collision with root package name */
    public final String f14676a;

    public C1748n(String str) {
        n3.i.f("reason", str);
        this.f14676a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1748n) && n3.i.a(this.f14676a, ((C1748n) obj).f14676a);
    }

    public final int hashCode() {
        return this.f14676a.hashCode();
    }

    public final String toString() {
        return AbstractC0016j.n(new StringBuilder("Unavailable(reason="), this.f14676a, ")");
    }
}
