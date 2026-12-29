package s2;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final p2.e f11997a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11998b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f11999c;

    public b(p2.e eVar, long j2, boolean z4) {
        n3.i.f("reminder", eVar);
        this.f11997a = eVar;
        this.f11998b = j2;
        this.f11999c = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return n3.i.a(this.f11997a, bVar.f11997a) && this.f11998b == bVar.f11998b && this.f11999c == bVar.f11999c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f11999c) + f.e.c(this.f11997a.hashCode() * 31, 31, this.f11998b);
    }

    public final String toString() {
        return "Delivery(reminder=" + this.f11997a + ", occurrenceAt=" + this.f11998b + ", late=" + this.f11999c + ")";
    }
}
