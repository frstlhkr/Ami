package w2;

import A.AbstractC0008e;
import A.AbstractC0020n;
import A.AbstractC0028w;
import A.C0030y;
import C0.C0101h;
import C0.C0102i;
import C0.C0103j;
import C0.InterfaceC0104k;
import P.AbstractC0385i0;
import P.AbstractC0431p4;
import P.AbstractC0456u0;
import P.C0444s0;
import P.V4;
import P.W4;
import P.Z1;
import S.C0550d;
import S.C0568m;
import S.C0576q;
import S.InterfaceC0563j0;
import a0.AbstractC0624f;
import a3.AbstractC0645n;
import com.ami.assistant.R;
import com.sun.jna.Function;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Iterator;
import java.util.List;
import l0.C1025Q;
import l0.C1048t;
import m3.InterfaceC1084a;
import m3.InterfaceC1089f;
import p3.AbstractC1226a;
import r0.AbstractC1270A;
import r0.C1277d;
import r0.C1278e;
import t2.EnumC1365a;
import t2.EnumC1366b;
import t2.EnumC1370f;
import v2.C1491i;

/* renamed from: w2.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1569I implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13587d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.Z f13588e;

    public /* synthetic */ C1569I(S.Z z4, int i4) {
        this.f13587d = i4;
        this.f13588e = z4;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        LocalDate now;
        String str;
        LocalTime localTime;
        e0.n nVar = e0.n.f9545a;
        int i4 = 2;
        int i5 = 6;
        Object obj4 = C0568m.f6589a;
        final int i6 = 1;
        final int i7 = 0;
        Z2.y yVar = Z2.y.f7513a;
        final S.Z z4 = this.f13588e;
        switch (this.f13587d) {
            case 0:
                C0576q c0576q = (C0576q) obj2;
                int intValue = ((Number) obj3).intValue();
                n3.i.f("$this$item", (androidx.compose.foundation.lazy.a) obj);
                if ((intValue & 17) != 16 || !c0576q.D()) {
                    if (((List) z4.getValue()).isEmpty()) {
                        c0576q.X(786517901);
                        e0.q k = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.c.f7870a, 0.0f, 32, 0.0f, 0.0f, 13);
                        C0030y a4 = AbstractC0028w.a(AbstractC0020n.f147c, e0.b.f9531q, c0576q, 48);
                        int i8 = c0576q.f6631P;
                        InterfaceC0563j0 m4 = c0576q.m();
                        e0.q d4 = e0.a.d(c0576q, k);
                        InterfaceC0104k.f1025b.getClass();
                        C0102i c0102i = C0103j.f1018b;
                        c0576q.b0();
                        if (c0576q.f6630O) {
                            c0576q.l(c0102i);
                        } else {
                            c0576q.k0();
                        }
                        C0550d.U(c0576q, a4, C0103j.f1022f);
                        C0550d.U(c0576q, m4, C0103j.f1021e);
                        C0101h c0101h = C0103j.g;
                        if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i8))) {
                            f.e.k(i8, c0576q, i8, c0101h);
                        }
                        C0550d.U(c0576q, d4, C0103j.f1020d);
                        C1278e x4 = AbstractC1226a.x();
                        e0.q m5 = androidx.compose.foundation.layout.c.m(nVar, 48);
                        S.S0 s02 = AbstractC0456u0.f5388a;
                        Z1.a(x4, null, m5, ((C0444s0) c0576q.k(s02)).f5311a, c0576q, 432, 0);
                        AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 12));
                        AbstractC0431p4.b(u0.c.M(R.string.assistant_empty, c0576q), null, ((C0444s0) c0576q.k(s02)).f5327s, 0L, null, null, null, 0L, null, new W0.i(3), 0L, 0, false, 0, 0, null, ((V4) c0576q.k(W4.f4642a)).f4620j, c0576q, 0, 0, 65018);
                        c0576q.q(true);
                        c0576q.q(false);
                        break;
                    } else {
                        c0576q.X(-113157648);
                        AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 4));
                        c0576q.q(false);
                        break;
                    }
                } else {
                    c0576q.R();
                    break;
                }
                break;
            case 1:
                C0576q c0576q2 = (C0576q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                n3.i.f("$this$OutlinedButton", (A.q0) obj);
                if ((intValue2 & 17) != 16 || !c0576q2.D()) {
                    Z1.a(AbstractC1226a.y(), null, null, 0L, c0576q2, 48, 12);
                    AbstractC0008e.a(c0576q2, androidx.compose.foundation.layout.c.m(nVar, 6));
                    String format = ((LocalDate) z4.getValue()).format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
                    n3.i.e("format(...)", format);
                    AbstractC0431p4.b(format, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q2, 0, 0, 131070);
                    break;
                } else {
                    c0576q2.R();
                    break;
                }
            case 2:
                C0576q c0576q3 = (C0576q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                n3.i.f("$this$OutlinedButton", (A.q0) obj);
                if ((intValue3 & 17) != 16 || !c0576q3.D()) {
                    String format2 = ((LocalTime) z4.getValue()).format(DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT));
                    n3.i.e("format(...)", format2);
                    AbstractC0431p4.b(format2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q3, 0, 0, 131070);
                    break;
                } else {
                    c0576q3.R();
                    break;
                }
                break;
            case 3:
                C0576q c0576q4 = (C0576q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                n3.i.f("$this$FlowRow", (A.W) obj);
                if ((intValue4 & 17) != 16 || !c0576q4.D()) {
                    for (Z2.i iVar : AbstractC0645n.f0(new Z2.i(EnumC1370f.f12264e, Integer.valueOf(R.string.repeat_none)), new Z2.i(EnumC1370f.f12265f, Integer.valueOf(R.string.repeat_daily)), new Z2.i(EnumC1370f.g, Integer.valueOf(R.string.repeat_weekly)), new Z2.i(EnumC1370f.f12266h, Integer.valueOf(R.string.repeat_monthly)), new Z2.i(EnumC1370f.f12267i, Integer.valueOf(R.string.repeat_yearly)))) {
                        final EnumC1370f enumC1370f = (EnumC1370f) iVar.f7492d;
                        int intValue5 = ((Number) iVar.f7493e).intValue();
                        boolean z5 = ((EnumC1370f) z4.getValue()) == enumC1370f;
                        c0576q4.X(876982019);
                        boolean f4 = c0576q4.f(z4) | c0576q4.f(enumC1370f);
                        Object M = c0576q4.M();
                        if (f4 || M == obj4) {
                            M = new InterfaceC1084a() { // from class: w2.a0
                                @Override // m3.InterfaceC1084a
                                public final Object b() {
                                    switch (i7) {
                                        case 0:
                                            z4.setValue(enumC1370f);
                                            break;
                                        default:
                                            z4.setValue(enumC1370f);
                                            break;
                                    }
                                    return Z2.y.f7513a;
                                }
                            };
                            c0576q4.h0(M);
                        }
                        InterfaceC1084a interfaceC1084a = (InterfaceC1084a) M;
                        c0576q4.q(false);
                        AbstractC0385i0.c(z5, interfaceC1084a, AbstractC0624f.b(842175327, new C1589b0(intValue5, i7), c0576q4), null, false, (enumC1370f == EnumC1370f.f12264e || ((EnumC1370f) z4.getValue()) != enumC1370f) ? null : AbstractC1598g.f13994y, null, null, null, null, null, null, c0576q4, Function.USE_VARARGS, 0, 4056);
                    }
                    break;
                } else {
                    c0576q4.R();
                    break;
                }
                break;
            case 4:
                C0576q c0576q5 = (C0576q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                n3.i.f("$this$FlowRow", (A.W) obj);
                if ((intValue6 & 17) != 16 || !c0576q5.D()) {
                    boolean z6 = ((EnumC1366b) z4.getValue()) == null;
                    c0576q5.X(-1893836741);
                    boolean f5 = c0576q5.f(z4);
                    Object M4 = c0576q5.M();
                    if (f5 || M4 == obj4) {
                        M4 = new C1612n(z4, 16);
                        c0576q5.h0(M4);
                    }
                    c0576q5.q(false);
                    AbstractC0385i0.c(z6, (InterfaceC1084a) M4, AbstractC1598g.N, null, false, null, null, null, null, null, null, null, c0576q5, Function.USE_VARARGS, 0, 4088);
                    for (EnumC1366b enumC1366b : AbstractC0645n.f0(EnumC1366b.f12244d, EnumC1366b.f12245e, EnumC1366b.f12246f, EnumC1366b.f12247h, EnumC1366b.g)) {
                        boolean z7 = ((EnumC1366b) z4.getValue()) == enumC1366b;
                        c0576q5.X(-2103735785);
                        boolean f6 = c0576q5.f(z4) | c0576q5.f(enumC1366b);
                        Object M5 = c0576q5.M();
                        if (f6 || M5 == obj4) {
                            M5 = new M3.k(enumC1366b, 12, z4);
                            c0576q5.h0(M5);
                        }
                        c0576q5.q(false);
                        AbstractC0385i0.c(z7, (InterfaceC1084a) M5, AbstractC0624f.b(-1719355623, new C1491i(4, enumC1366b), c0576q5), null, false, null, null, null, null, null, null, null, c0576q5, Function.USE_VARARGS, 0, 4088);
                    }
                    break;
                } else {
                    c0576q5.R();
                    break;
                }
            case 5:
                C0576q c0576q6 = (C0576q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                n3.i.f("$this$FlowRow", (A.W) obj);
                if ((intValue7 & 17) != 16 || !c0576q6.D()) {
                    for (Z2.i iVar2 : AbstractC0645n.f0(new Z2.i(EnumC1624t.f14096d, Integer.valueOf(R.string.filter_all)), new Z2.i(EnumC1624t.f14097e, Integer.valueOf(R.string.filter_today)), new Z2.i(EnumC1624t.f14098f, Integer.valueOf(R.string.filter_recurring)), new Z2.i(EnumC1624t.g, Integer.valueOf(R.string.mode_spoken)), new Z2.i(EnumC1624t.f14099h, Integer.valueOf(R.string.mode_call)), new Z2.i(EnumC1624t.f14100i, Integer.valueOf(R.string.mode_notification)))) {
                        EnumC1624t enumC1624t = (EnumC1624t) iVar2.f7492d;
                        int intValue8 = ((Number) iVar2.f7493e).intValue();
                        boolean z8 = ((EnumC1624t) z4.getValue()) == enumC1624t;
                        c0576q6.X(2123308610);
                        boolean f7 = c0576q6.f(z4) | c0576q6.f(enumC1624t);
                        Object M6 = c0576q6.M();
                        if (f7 || M6 == obj4) {
                            M6 = new M3.k(enumC1624t, 15, z4);
                            c0576q6.h0(M6);
                        }
                        c0576q6.q(false);
                        AbstractC0385i0.c(z8, (InterfaceC1084a) M6, AbstractC0624f.b(839415174, new C1589b0(intValue8, i4), c0576q6), null, false, null, null, null, null, null, null, null, c0576q6, Function.USE_VARARGS, 0, 4088);
                    }
                    break;
                } else {
                    c0576q6.R();
                    break;
                }
            case 6:
                C0576q c0576q7 = (C0576q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                n3.i.f("$this$FlowRow", (A.W) obj);
                if ((intValue9 & 17) != 16 || !c0576q7.D()) {
                    for (String str2 : AbstractC0645n.f0("hey ami", "salut ami", "يا صديقي")) {
                        c0576q7.X(98233740);
                        boolean f8 = c0576q7.f(z4) | c0576q7.f(str2);
                        Object M7 = c0576q7.M();
                        if (f8 || M7 == obj4) {
                            M7 = new M3.k(str2, 19, z4);
                            c0576q7.h0(M7);
                        }
                        c0576q7.q(false);
                        AbstractC0385i0.a((InterfaceC1084a) M7, AbstractC0624f.b(67910717, new v2.H(str2, 10), c0576q7), null, false, null, null, null, null, null, null, null, c0576q7, 48, 0);
                    }
                    break;
                } else {
                    c0576q7.R();
                    break;
                }
                break;
            case 7:
                C0576q c0576q8 = (C0576q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                n3.i.f("$this$OutlinedButton", (A.q0) obj);
                if ((intValue10 & 17) != 16 || !c0576q8.D()) {
                    C1278e c1278e = AbstractC1226a.f11617f;
                    if (c1278e == null) {
                        C1277d c1277d = new C1277d("Filled.CalendarMonth", false);
                        int i9 = AbstractC1270A.f11751a;
                        C1025Q c1025q = new C1025Q(C1048t.f10580b);
                        S.Q0 q0 = new S.Q0(1);
                        q0.h(19.0f, 4.0f);
                        q0.e(-1.0f);
                        q0.k(2.0f);
                        q0.e(-2.0f);
                        q0.l(2.0f);
                        q0.d(8.0f);
                        q0.k(2.0f);
                        q0.d(6.0f);
                        q0.l(2.0f);
                        q0.d(5.0f);
                        q0.b(3.89f, 4.0f, 3.01f, 4.9f, 3.01f, 6.0f);
                        q0.f(3.0f, 20.0f);
                        q0.c(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
                        q0.e(14.0f);
                        q0.c(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        q0.k(6.0f);
                        q0.b(21.0f, 4.9f, 20.1f, 4.0f, 19.0f, 4.0f);
                        q0.a();
                        q0.h(19.0f, 20.0f);
                        q0.d(5.0f);
                        q0.k(10.0f);
                        q0.e(14.0f);
                        q0.k(20.0f);
                        q0.a();
                        q0.h(9.0f, 14.0f);
                        q0.d(7.0f);
                        q0.l(-2.0f);
                        q0.e(2.0f);
                        q0.k(14.0f);
                        q0.a();
                        q0.h(13.0f, 14.0f);
                        q0.e(-2.0f);
                        q0.l(-2.0f);
                        q0.e(2.0f);
                        q0.k(14.0f);
                        q0.a();
                        q0.h(17.0f, 14.0f);
                        q0.e(-2.0f);
                        q0.l(-2.0f);
                        q0.e(2.0f);
                        q0.k(14.0f);
                        q0.a();
                        q0.h(9.0f, 18.0f);
                        q0.d(7.0f);
                        q0.l(-2.0f);
                        q0.e(2.0f);
                        q0.k(18.0f);
                        q0.a();
                        q0.h(13.0f, 18.0f);
                        q0.e(-2.0f);
                        q0.l(-2.0f);
                        q0.e(2.0f);
                        q0.k(18.0f);
                        q0.a();
                        q0.h(17.0f, 18.0f);
                        q0.e(-2.0f);
                        q0.l(-2.0f);
                        q0.e(2.0f);
                        q0.k(18.0f);
                        q0.a();
                        C1277d.a(c1277d, q0.f6533d, c1025q);
                        c1278e = c1277d.b();
                        AbstractC1226a.f11617f = c1278e;
                    }
                    Z1.a(c1278e, null, null, 0L, c0576q8, 48, 12);
                    AbstractC0008e.a(c0576q8, androidx.compose.foundation.layout.c.q(6));
                    LocalDateTime localDateTime = (LocalDateTime) z4.getValue();
                    if (localDateTime == null || (now = localDateTime.toLocalDate()) == null) {
                        now = LocalDate.now();
                    }
                    String format3 = now.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
                    n3.i.e("format(...)", format3);
                    AbstractC0431p4.b(format3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q8, 0, 0, 131070);
                    break;
                } else {
                    c0576q8.R();
                    break;
                }
                break;
            case 8:
                C0576q c0576q9 = (C0576q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                n3.i.f("$this$OutlinedButton", (A.q0) obj);
                if ((intValue11 & 17) != 16 || !c0576q9.D()) {
                    Z1.a(AbstractC1226a.y(), null, null, 0L, c0576q9, 48, 12);
                    AbstractC0008e.a(c0576q9, androidx.compose.foundation.layout.c.q(6));
                    LocalDateTime localDateTime2 = (LocalDateTime) z4.getValue();
                    if (localDateTime2 == null || (localTime = localDateTime2.toLocalTime()) == null || (str = localTime.format(DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT))) == null) {
                        str = "--:--";
                    }
                    AbstractC0431p4.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q9, 0, 0, 131070);
                    break;
                } else {
                    c0576q9.R();
                    break;
                }
            case 9:
                C0576q c0576q10 = (C0576q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                n3.i.f("$this$FilledTonalButton", (A.q0) obj);
                if ((intValue12 & 17) != 16 || !c0576q10.D()) {
                    Z1.a(u0.c.x(), null, null, 0L, c0576q10, 48, 12);
                    AbstractC0008e.a(c0576q10, androidx.compose.foundation.layout.c.q(8));
                    AbstractC0431p4.b(u0.c.M(((Boolean) z4.getValue()).booleanValue() ? R.string.phase_listening : R.string.memo_say_time, c0576q10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q10, 0, 0, 131070);
                    break;
                } else {
                    c0576q10.R();
                    break;
                }
            case 10:
                C0576q c0576q11 = (C0576q) obj2;
                int intValue13 = ((Number) obj3).intValue();
                n3.i.f("$this$FlowRow", (A.W) obj);
                if ((intValue13 & 17) != 16 || !c0576q11.D()) {
                    for (Z2.i iVar3 : AbstractC0645n.f0(new Z2.i(EnumC1370f.f12264e, Integer.valueOf(R.string.repeat_none)), new Z2.i(EnumC1370f.f12265f, Integer.valueOf(R.string.repeat_daily)), new Z2.i(EnumC1370f.g, Integer.valueOf(R.string.repeat_weekly)))) {
                        final EnumC1370f enumC1370f2 = (EnumC1370f) iVar3.f7492d;
                        int intValue14 = ((Number) iVar3.f7493e).intValue();
                        boolean z9 = ((EnumC1370f) z4.getValue()) == enumC1370f2;
                        c0576q11.X(540827444);
                        boolean f9 = c0576q11.f(enumC1370f2);
                        Object M8 = c0576q11.M();
                        if (f9 || M8 == obj4) {
                            M8 = new InterfaceC1084a() { // from class: w2.a0
                                @Override // m3.InterfaceC1084a
                                public final Object b() {
                                    switch (i6) {
                                        case 0:
                                            z4.setValue(enumC1370f2);
                                            break;
                                        default:
                                            z4.setValue(enumC1370f2);
                                            break;
                                    }
                                    return Z2.y.f7513a;
                                }
                            };
                            c0576q11.h0(M8);
                        }
                        c0576q11.q(false);
                        AbstractC0385i0.c(z9, (InterfaceC1084a) M8, AbstractC0624f.b(-329859504, new C1589b0(intValue14, 3), c0576q11), null, false, null, null, null, null, null, null, null, c0576q11, Function.USE_VARARGS, 0, 4088);
                    }
                    break;
                } else {
                    c0576q11.R();
                    break;
                }
                break;
            default:
                C0576q c0576q12 = (C0576q) obj2;
                int intValue15 = ((Number) obj3).intValue();
                n3.i.f("$this$FlowRow", (A.W) obj);
                if ((intValue15 & 17) != 16 || !c0576q12.D()) {
                    Iterator it = EnumC1365a.f12243i.iterator();
                    while (it.hasNext()) {
                        EnumC1365a enumC1365a = (EnumC1365a) it.next();
                        boolean z10 = ((EnumC1365a) z4.getValue()) == enumC1365a;
                        c0576q12.X(540839826);
                        boolean f10 = c0576q12.f(enumC1365a);
                        Object M9 = c0576q12.M();
                        if (f10 || M9 == obj4) {
                            M9 = new C1578S(enumC1365a, z4, 2);
                            c0576q12.h0(M9);
                        }
                        c0576q12.q(false);
                        AbstractC0385i0.c(z10, (InterfaceC1084a) M9, AbstractC0624f.b(466315438, new C1593d0(enumC1365a, 5), c0576q12), null, false, AbstractC0624f.b(-1245651253, new C1593d0(enumC1365a, i5), c0576q12), null, null, null, null, null, null, c0576q12, 196992, 0, 4056);
                    }
                    break;
                } else {
                    c0576q12.R();
                    break;
                }
                break;
        }
        return yVar;
    }
}
