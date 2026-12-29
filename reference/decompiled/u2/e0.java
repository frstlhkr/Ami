package u2;

import t2.EnumC1367c;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f12752a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC1367c f12753b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f12754c;

    /* renamed from: d, reason: collision with root package name */
    public final Long f12755d;

    public e0(String str, EnumC1367c enumC1367c, boolean z4, Long l) {
        n3.i.f("speech", str);
        n3.i.f("lang", enumC1367c);
        this.f12752a = str;
        this.f12753b = enumC1367c;
        this.f12754c = z4;
        this.f12755d = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return n3.i.a(this.f12752a, e0Var.f12752a) && this.f12753b == e0Var.f12753b && this.f12754c == e0Var.f12754c && n3.i.a(this.f12755d, e0Var.f12755d);
    }

    public final int hashCode() {
        int d4 = f.e.d((this.f12753b.hashCode() + (this.f12752a.hashCode() * 31)) * 31, 31, this.f12754c);
        Long l = this.f12755d;
        return d4 + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "Turn(speech=" + this.f12752a + ", lang=" + this.f12753b + ", expectsReply=" + this.f12754c + ", savedReminderId=" + this.f12755d + ")";
    }
}
