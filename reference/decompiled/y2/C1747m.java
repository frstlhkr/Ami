package y2;

import A.AbstractC0016j;

/* renamed from: y2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1747m implements InterfaceC1749o {

    /* renamed from: a, reason: collision with root package name */
    public final String f14675a;

    public C1747m(String str) {
        n3.i.f("text", str);
        this.f14675a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1747m) && n3.i.a(this.f14675a, ((C1747m) obj).f14675a);
    }

    public final int hashCode() {
        return this.f14675a.hashCode();
    }

    public final String toString() {
        return AbstractC0016j.n(new StringBuilder("Text(text="), this.f14675a, ")");
    }
}
