package y2;

import A.AbstractC0016j;

/* renamed from: y2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1745k implements InterfaceC1749o {

    /* renamed from: a, reason: collision with root package name */
    public final String f14673a;

    public C1745k(String str) {
        n3.i.f("message", str);
        this.f14673a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1745k) && n3.i.a(this.f14673a, ((C1745k) obj).f14673a);
    }

    public final int hashCode() {
        return this.f14673a.hashCode();
    }

    public final String toString() {
        return AbstractC0016j.n(new StringBuilder("Error(message="), this.f14673a, ")");
    }
}
