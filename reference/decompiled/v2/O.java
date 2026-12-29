package v2;

import A.AbstractC0016j;

/* loaded from: classes.dex */
public final class O implements Q {

    /* renamed from: a, reason: collision with root package name */
    public final String f13119a;

    public O(String str) {
        n3.i.f("message", str);
        this.f13119a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof O) && n3.i.a(this.f13119a, ((O) obj).f13119a);
    }

    public final int hashCode() {
        return this.f13119a.hashCode();
    }

    public final String toString() {
        return AbstractC0016j.n(new StringBuilder("Failed(message="), this.f13119a, ")");
    }
}
