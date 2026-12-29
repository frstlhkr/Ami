package w2;

import A.AbstractC0016j;
import P.AbstractC0431p4;
import P.Z1;
import P1.AbstractC0509w;
import S.C0576q;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import m3.InterfaceC1088e;
import t2.EnumC1365a;
import t2.EnumC1366b;

/* renamed from: w2.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1609l0 implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14050d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p2.c f14051e;

    public /* synthetic */ C1609l0(p2.c cVar, int i4) {
        this.f14050d = i4;
        this.f14051e = cVar;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        Object t4;
        switch (this.f14050d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
                    c0576q.R();
                } else {
                    AbstractC0431p4.b(this.f14051e.f11522c, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q, 0, 0, 131070);
                }
                break;
            case 1:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    p2.c cVar = this.f14051e;
                    cVar.getClass();
                    try {
                        t4 = EnumC1366b.valueOf(cVar.f11525f);
                    } catch (Throwable th) {
                        t4 = AbstractC0509w.t(th);
                    }
                    Object obj3 = EnumC1366b.f12244d;
                    if (t4 instanceof Z2.k) {
                        t4 = obj3;
                    }
                    String z4 = r2.F.z((EnumC1366b) t4, c0576q2);
                    String format = Instant.ofEpochMilli(cVar.f11524e).atZone(ZoneId.systemDefault()).format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM, FormatStyle.SHORT));
                    n3.i.e("format(...)", format);
                    AbstractC0431p4.b(AbstractC0016j.l(z4, " · ", format), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q2, 0, 0, 131070);
                }
                break;
            default:
                C0576q c0576q3 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q3.D()) {
                    c0576q3.R();
                } else {
                    androidx.lifecycle.S s4 = EnumC1365a.f12239d;
                    String str = this.f14051e.g;
                    s4.getClass();
                    Z1.a(r2.F.u(androidx.lifecycle.S.g(str)), null, null, 0L, c0576q3, 48, 12);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
