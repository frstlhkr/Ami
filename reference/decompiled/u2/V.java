package u2;

import A.AbstractC0016j;

/* loaded from: classes.dex */
public final class V implements Y {

    /* renamed from: a, reason: collision with root package name */
    public final String f12704a;

    public V(String str) {
        this.f12704a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof V) && n3.i.a(this.f12704a, ((V) obj).f12704a);
    }

    public final int hashCode() {
        return this.f12704a.hashCode();
    }

    public final String toString() {
        return AbstractC0016j.n(new StringBuilder("Invalid(reason="), this.f12704a, ")");
    }
}
