package w2;

import P.AbstractC0382h3;
import P.AbstractC0431p4;
import P.AbstractC0456u0;
import P.C0444s0;
import P.Z1;
import S.C0568m;
import S.C0576q;
import a.AbstractC0618a;
import com.ami.assistant.R;
import com.sun.jna.Platform;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import p3.AbstractC1226a;
import r0.C1278e;

/* renamed from: w2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1622s implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.Z f14089e;

    public /* synthetic */ C1622s(S.Z z4, int i4) {
        this.f14088d = i4;
        this.f14089e = z4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        long j2;
        switch (this.f14088d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
                    c0576q.R();
                } else {
                    c0576q.X(1396542745);
                    Object M = c0576q.M();
                    if (M == C0568m.f6589a) {
                        M = new C1612n(this.f14089e, 2);
                        c0576q.h0(M);
                    }
                    c0576q.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M, null, false, null, null, null, null, null, null, AbstractC1590c.f13849q, c0576q, 805306374, 510);
                }
                break;
            case 1:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    C1278e v4 = m1.d.v();
                    if (((y2.T) this.f14089e.getValue()) == y2.T.f14617f) {
                        c0576q2.X(1730355458);
                        j2 = ((C0444s0) c0576q2.k(AbstractC0456u0.f5388a)).f5311a;
                    } else {
                        c0576q2.X(1730356715);
                        j2 = ((C0444s0) c0576q2.k(AbstractC0456u0.f5388a)).f5327s;
                    }
                    c0576q2.q(false);
                    Z1.a(v4, null, null, j2, c0576q2, 48, 4);
                }
                break;
            case 2:
                C0576q c0576q3 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q3.D()) {
                    c0576q3.R();
                } else {
                    c0576q3.X(562701262);
                    Object M4 = c0576q3.M();
                    if (M4 == C0568m.f6589a) {
                        M4 = new C1612n(this.f14089e, 12);
                        c0576q3.h0(M4);
                    }
                    c0576q3.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M4, null, false, null, null, null, null, null, null, AbstractC1598g.f13963G, c0576q3, 805306374, 510);
                }
                break;
            case 3:
                C0576q c0576q4 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q4.D()) {
                    c0576q4.R();
                } else {
                    c0576q4.X(562718547);
                    Object M5 = c0576q4.M();
                    if (M5 == C0568m.f6589a) {
                        M5 = new C1612n(this.f14089e, 13);
                        c0576q4.h0(M5);
                    }
                    c0576q4.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M5, null, false, null, null, null, null, null, null, AbstractC1598g.f13965I, c0576q4, 805306374, 510);
                }
                break;
            case 4:
                C0576q c0576q5 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q5.D()) {
                    c0576q5.R();
                } else {
                    AbstractC0431p4.b((String) this.f14089e.getValue(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q5, 0, 0, 131070);
                }
                break;
            case 5:
                C0576q c0576q6 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q6.D()) {
                    c0576q6.R();
                } else {
                    c0576q6.X(562684270);
                    Object M6 = c0576q6.M();
                    if (M6 == C0568m.f6589a) {
                        M6 = new C1612n(this.f14089e, 14);
                        c0576q6.h0(M6);
                    }
                    c0576q6.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M6, null, false, null, null, null, null, null, null, AbstractC1598g.f13961E, c0576q6, 805306374, 510);
                }
                break;
            case 6:
                C0576q c0576q7 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q7.D()) {
                    c0576q7.R();
                } else {
                    c0576q7.X(-1893857248);
                    Object M7 = c0576q7.M();
                    if (M7 == C0568m.f6589a) {
                        M7 = new C1612n(this.f14089e, 15);
                        c0576q7.h0(M7);
                    }
                    c0576q7.q(false);
                    AbstractC0382h3.h((InterfaceC1084a) M7, null, false, null, null, AbstractC1598g.f13967K, c0576q7, 196614, 30);
                }
                break;
            case 7:
                C0576q c0576q8 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q8.D()) {
                    c0576q8.R();
                } else {
                    c0576q8.X(-1702647196);
                    Object M8 = c0576q8.M();
                    if (M8 == C0568m.f6589a) {
                        M8 = new C1612n(this.f14089e, 17);
                        c0576q8.h0(M8);
                    }
                    c0576q8.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M8, null, false, null, null, null, null, null, null, AbstractC1598g.f13971Q, c0576q8, 805306374, 510);
                }
                break;
            case 8:
                C0576q c0576q9 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q9.D()) {
                    c0576q9.R();
                } else {
                    c0576q9.X(13114829);
                    Object M9 = c0576q9.M();
                    if (M9 == C0568m.f6589a) {
                        M9 = new C1612n(this.f14089e, 20);
                        c0576q9.h0(M9);
                    }
                    c0576q9.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M9, null, false, null, null, null, null, null, null, AbstractC1598g.f13991v, c0576q9, 805306374, 510);
                }
                break;
            case 9:
                C0576q c0576q10 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q10.D()) {
                    c0576q10.R();
                } else {
                    Z1.a(((Boolean) this.f14089e.getValue()).booleanValue() ? AbstractC1226a.z() : AbstractC0618a.T(), u0.c.M(R.string.action_play, c0576q10), null, 0L, c0576q10, 0, 12);
                }
                break;
            case 10:
                C0576q c0576q11 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q11.D()) {
                    c0576q11.R();
                } else {
                    c0576q11.X(457796614);
                    Object M10 = c0576q11.M();
                    if (M10 == C0568m.f6589a) {
                        M10 = new C1612n(this.f14089e, 22);
                        c0576q11.h0(M10);
                    }
                    c0576q11.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M10, null, false, null, null, null, null, null, null, AbstractC1600h.f14011p, c0576q11, 805306374, 510);
                }
                break;
            case Platform.NETBSD /* 11 */:
                C0576q c0576q12 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q12.D()) {
                    c0576q12.R();
                } else {
                    c0576q12.X(755162616);
                    Object M11 = c0576q12.M();
                    if (M11 == C0568m.f6589a) {
                        M11 = new C1612n(this.f14089e, 27);
                        c0576q12.h0(M11);
                    }
                    c0576q12.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M11, null, false, null, null, null, null, null, null, AbstractC1604j.f14035h, c0576q12, 805306374, 510);
                }
                break;
            case 12:
                C0576q c0576q13 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q13.D()) {
                    c0576q13.R();
                } else {
                    c0576q13.X(755190424);
                    Object M12 = c0576q13.M();
                    if (M12 == C0568m.f6589a) {
                        M12 = new C1612n(this.f14089e, 28);
                        c0576q13.h0(M12);
                    }
                    c0576q13.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M12, null, false, null, null, null, null, null, null, AbstractC1604j.f14037j, c0576q13, 805306374, 510);
                }
                break;
            default:
                C0576q c0576q14 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q14.D()) {
                    c0576q14.R();
                } else {
                    Z1.a(((Boolean) this.f14089e.getValue()).booleanValue() ? AbstractC1226a.z() : AbstractC0618a.T(), u0.c.M(R.string.action_play, c0576q14), null, ((C0444s0) c0576q14.k(AbstractC0456u0.f5388a)).g, c0576q14, 0, 4);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
