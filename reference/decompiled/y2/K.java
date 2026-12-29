package y2;

import A.AbstractC0016j;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final String f14581a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14582b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14583c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14584d;

    public K(String str, String str2, boolean z4, int i4) {
        this.f14581a = str;
        this.f14582b = str2;
        this.f14583c = z4;
        this.f14584d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k = (K) obj;
        return n3.i.a(this.f14581a, k.f14581a) && n3.i.a(this.f14582b, k.f14582b) && this.f14583c == k.f14583c && this.f14584d == k.f14584d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f14584d) + f.e.d(AbstractC0016j.f(this.f14582b, this.f14581a.hashCode() * 31, 31), 31, this.f14583c);
    }

    public final String toString() {
        return "VoiceInfo(name=" + this.f14581a + ", localeName=" + this.f14582b + ", offline=" + this.f14583c + ", quality=" + this.f14584d + ")";
    }
}
