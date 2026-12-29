package s2;

/* loaded from: classes.dex */
public final class u implements v {

    /* renamed from: a, reason: collision with root package name */
    public final p2.e f12089a;

    public u(p2.e eVar) {
        this.f12089a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && n3.i.a(this.f12089a, ((u) obj).f12089a);
    }

    public final int hashCode() {
        return this.f12089a.hashCode();
    }

    public final String toString() {
        return "Saved(reminder=" + this.f12089a + ")";
    }
}
