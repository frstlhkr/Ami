package u2;

import A.AbstractC0016j;
import java.time.ZonedDateTime;
import t2.C1369e;
import t2.EnumC1365a;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public final long f12699a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12700b;

    /* renamed from: c, reason: collision with root package name */
    public final ZonedDateTime f12701c;

    /* renamed from: d, reason: collision with root package name */
    public final C1369e f12702d;

    /* renamed from: e, reason: collision with root package name */
    public final EnumC1365a f12703e;

    public U(long j2, String str, ZonedDateTime zonedDateTime, C1369e c1369e, EnumC1365a enumC1365a) {
        n3.i.f("text", str);
        this.f12699a = j2;
        this.f12700b = str;
        this.f12701c = zonedDateTime;
        this.f12702d = c1369e;
        this.f12703e = enumC1365a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u4 = (U) obj;
        return this.f12699a == u4.f12699a && n3.i.a(this.f12700b, u4.f12700b) && n3.i.a(this.f12701c, u4.f12701c) && n3.i.a(this.f12702d, u4.f12702d) && this.f12703e == u4.f12703e;
    }

    public final int hashCode() {
        return this.f12703e.hashCode() + ((this.f12702d.hashCode() + ((this.f12701c.hashCode() + AbstractC0016j.f(this.f12700b, Long.hashCode(this.f12699a) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ReminderSnapshot(id=" + this.f12699a + ", text=" + this.f12700b + ", at=" + this.f12701c + ", recurrence=" + this.f12702d + ", delivery=" + this.f12703e + ")";
    }
}
