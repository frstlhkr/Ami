package s2;

import A.AbstractC0016j;
import com.sun.jna.Function;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1367c;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f12000a;

    /* renamed from: b, reason: collision with root package name */
    public final LocalDate f12001b;

    /* renamed from: c, reason: collision with root package name */
    public final LocalTime f12002c;

    /* renamed from: d, reason: collision with root package name */
    public final ZoneId f12003d;

    /* renamed from: e, reason: collision with root package name */
    public final C1369e f12004e;

    /* renamed from: f, reason: collision with root package name */
    public final EnumC1365a f12005f;
    public final EnumC1367c g;

    /* renamed from: h, reason: collision with root package name */
    public final Instant f12006h;

    /* renamed from: i, reason: collision with root package name */
    public final String f12007i;

    public c(String str, LocalDate localDate, LocalTime localTime, ZoneId zoneId, C1369e c1369e, EnumC1365a enumC1365a, EnumC1367c enumC1367c, Instant instant, String str2, int i4) {
        instant = (i4 & 128) != 0 ? null : instant;
        str2 = (i4 & Function.MAX_NARGS) != 0 ? null : str2;
        n3.i.f("text", str);
        n3.i.f("recurrence", c1369e);
        n3.i.f("delivery", enumC1365a);
        n3.i.f("lang", enumC1367c);
        this.f12000a = str;
        this.f12001b = localDate;
        this.f12002c = localTime;
        this.f12003d = zoneId;
        this.f12004e = c1369e;
        this.f12005f = enumC1365a;
        this.g = enumC1367c;
        this.f12006h = instant;
        this.f12007i = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return n3.i.a(this.f12000a, cVar.f12000a) && n3.i.a(this.f12001b, cVar.f12001b) && n3.i.a(this.f12002c, cVar.f12002c) && n3.i.a(this.f12003d, cVar.f12003d) && n3.i.a(this.f12004e, cVar.f12004e) && this.f12005f == cVar.f12005f && this.g == cVar.g && n3.i.a(this.f12006h, cVar.f12006h) && n3.i.a(this.f12007i, cVar.f12007i);
    }

    public final int hashCode() {
        int hashCode = (this.g.hashCode() + ((this.f12005f.hashCode() + ((this.f12004e.hashCode() + ((this.f12003d.hashCode() + ((this.f12002c.hashCode() + ((this.f12001b.hashCode() + (this.f12000a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Instant instant = this.f12006h;
        int hashCode2 = (hashCode + (instant == null ? 0 : instant.hashCode())) * 31;
        String str = this.f12007i;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NewReminder(text=");
        sb.append(this.f12000a);
        sb.append(", date=");
        sb.append(this.f12001b);
        sb.append(", time=");
        sb.append(this.f12002c);
        sb.append(", zone=");
        sb.append(this.f12003d);
        sb.append(", recurrence=");
        sb.append(this.f12004e);
        sb.append(", delivery=");
        sb.append(this.f12005f);
        sb.append(", lang=");
        sb.append(this.g);
        sb.append(", fixedAt=");
        sb.append(this.f12006h);
        sb.append(", audioPath=");
        return AbstractC0016j.n(sb, this.f12007i, ")");
    }
}
