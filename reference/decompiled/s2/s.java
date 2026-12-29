package s2;

/* loaded from: classes.dex */
public final class s implements v {

    /* renamed from: a, reason: collision with root package name */
    public final p2.e f12087a;

    public s(p2.e eVar) {
        this.f12087a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && n3.i.a(this.f12087a, ((s) obj).f12087a);
    }

    public final int hashCode() {
        return this.f12087a.hashCode();
    }

    public final String toString() {
        return "Duplicate(existing=" + this.f12087a + ")";
    }
}
