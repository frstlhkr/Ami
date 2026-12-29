package r2;

import A.AbstractC0008e;
import A.AbstractC0020n;
import A.AbstractC0024s;
import A.AbstractC0028w;
import A.C0006d;
import A.C0017k;
import A.C0030y;
import A.O;
import B3.a0;
import C0.C0101h;
import C0.C0102i;
import C0.C0103j;
import C0.InterfaceC0104k;
import P.AbstractC0382h3;
import P.AbstractC0387i2;
import P.AbstractC0431p4;
import P.AbstractC0456u0;
import P.C0444s0;
import P.U1;
import P.V4;
import P.W4;
import P1.AbstractC0509w;
import S.C0550d;
import S.C0568m;
import S.C0571n0;
import S.C0576q;
import S.InterfaceC0563j0;
import S.Q0;
import S.Z;
import a.AbstractC0618a;
import a0.AbstractC0624f;
import a0.C0619a;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.ami.assistant.R;
import com.ami.assistant.voice.WakeWordService;
import com.sun.jna.Function;
import j.AbstractActivityC0940h;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import k0.AbstractC0981a;
import l0.C1025Q;
import l0.C1048t;
import l1.AbstractC1057c;
import m3.InterfaceC1084a;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;
import p3.AbstractC1226a;
import r0.AbstractC1270A;
import r0.C1277d;
import r0.C1278e;
import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1366b;
import t2.EnumC1367c;
import u2.S;
import u2.U;
import v.u0;
import v.z0;
import v2.C1479C;
import v2.C1489g;
import v2.C1490h;
import v2.H;
import v2.L;
import v2.q0;
import w2.AbstractC1598g;
import w2.C1579T;
import w2.C1612n;
import w2.C1617p0;
import w2.C1619q0;
import w2.C1622s;
import y2.T;

/* loaded from: classes.dex */
public abstract class F {
    public static final z0 A(C0576q c0576q) {
        Object[] objArr = new Object[0];
        J.u uVar = z0.f13049i;
        boolean d4 = c0576q.d(0);
        Object M = c0576q.M();
        if (d4 || M == C0568m.f6589a) {
            M = new u0(0);
            c0576q.h0(M);
        }
        return (z0) O3.b.V(objArr, uVar, null, (InterfaceC1084a) M, c0576q, 0, 4);
    }

    public static final v3.l B(String str) {
        n3.i.f("p", str);
        v3.l lVar = new v3.l("(?i)".concat(str));
        Set set = S.f12690a;
        String pattern = lVar.f13309d.pattern();
        n3.i.e("pattern(...)", pattern);
        Set set2 = S.f12690a;
        n3.i.e("seen", set2);
        set2.add(pattern);
        return lVar;
    }

    public static final long C(long j2, float f4) {
        return O3.b.c(Math.max(0.0f, AbstractC0981a.b(j2) - f4), Math.max(0.0f, AbstractC0981a.c(j2) - f4));
    }

    public static final U D(p2.e eVar) {
        n3.i.f("<this>", eVar);
        ZonedDateTime atZone = Instant.ofEpochMilli(eVar.f11532c).atZone(eVar.g());
        n3.i.e("atZone(...)", atZone);
        return new U(eVar.f11530a, eVar.f11531b, atZone, eVar.e(), eVar.c());
    }

    public static void E(Context context) {
        n3.i.f("context", context);
        try {
            AbstractC1057c.b(context, new Intent(context, (Class<?>) WakeWordService.class));
        } catch (Exception e4) {
            WakeWordService.f9054j.j(e4.getMessage());
            a0 a0Var = WakeWordService.f9052h;
            T t4 = T.f14620j;
            a0Var.getClass();
            a0Var.l(null, t4);
        }
    }

    public static final EnumC1367c F(C0576q c0576q) {
        c0576q.X(-1848010004);
        androidx.lifecycle.S s4 = EnumC1367c.f12250e;
        String language = ((Configuration) c0576q.k(AndroidCompositionLocals_androidKt.f7999a)).getLocales().get(0).getLanguage();
        s4.getClass();
        EnumC1367c f4 = androidx.lifecycle.S.f(language);
        c0576q.q(false);
        return f4;
    }

    public static e0.q G(e0.q qVar, z0 z0Var) {
        return e0.a.b(qVar, new androidx.compose.foundation.e(z0Var, false, null, true));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final boolean r27, int r28, S.C0576q r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.F.a(boolean, int, S.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(final java.lang.String r14, m3.InterfaceC1084a r15, m3.InterfaceC1088e r16, S.C0576q r17, final int r18, final int r19) {
        /*
            r1 = r14
            r0 = r17
            r11 = r18
            java.lang.String r2 = "title"
            n3.i.f(r2, r14)
            r2 = -667025853(0xffffffffd83dfe43, float:-8.3559897E14)
            r0.Z(r2)
            r2 = r11 & 6
            if (r2 != 0) goto L1f
            boolean r2 = r0.f(r14)
            if (r2 == 0) goto L1c
            r2 = 4
            goto L1d
        L1c:
            r2 = 2
        L1d:
            r2 = r2 | r11
            goto L20
        L1f:
            r2 = r11
        L20:
            r3 = r19 & 2
            if (r3 == 0) goto L28
            r2 = r2 | 48
        L26:
            r4 = r15
            goto L39
        L28:
            r4 = r11 & 48
            if (r4 != 0) goto L26
            r4 = r15
            boolean r5 = r0.h(r15)
            if (r5 == 0) goto L36
            r5 = 32
            goto L38
        L36:
            r5 = 16
        L38:
            r2 = r2 | r5
        L39:
            r5 = r19 & 4
            if (r5 == 0) goto L42
            r2 = r2 | 384(0x180, float:5.38E-43)
        L3f:
            r6 = r16
            goto L54
        L42:
            r6 = r11 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L3f
            r6 = r16
            boolean r7 = r0.h(r6)
            if (r7 == 0) goto L51
            r7 = 256(0x100, float:3.59E-43)
            goto L53
        L51:
            r7 = 128(0x80, float:1.794E-43)
        L53:
            r2 = r2 | r7
        L54:
            r2 = r2 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r2 != r7) goto L67
            boolean r2 = r17.D()
            if (r2 != 0) goto L61
            goto L67
        L61:
            r17.R()
            r2 = r4
            r3 = r6
            goto La8
        L67:
            if (r3 == 0) goto L6c
            r2 = 0
            r12 = r2
            goto L6d
        L6c:
            r12 = r4
        L6d:
            if (r5 == 0) goto L73
            a0.a r2 = v2.L.f13110a
            r13 = r2
            goto L74
        L73:
            r13 = r6
        L74:
            v2.H r2 = new v2.H
            r3 = 0
            r2.<init>(r14, r3)
            r3 = 711919615(0x2a6f07ff, float:2.1230238E-13)
            a0.a r2 = a0.AbstractC0624f.b(r3, r2, r0)
            v2.i r3 = new v2.i
            r4 = 1
            r3.<init>(r4, r12)
            r4 = 379276477(0x169b4cbd, float:2.509003E-25)
            a0.a r4 = a0.AbstractC0624f.b(r4, r3, r0)
            v2.I r3 = new v2.I
            r5 = 0
            r3.<init>(r5, r13)
            r5 = 1694753396(0x6503e274, float:3.892546E22)
            a0.a r5 = a0.AbstractC0624f.b(r5, r3, r0)
            r7 = 0
            r8 = 0
            r3 = 0
            r6 = 0
            r10 = 3462(0xd86, float:4.851E-42)
            r9 = r17
            P.B.b(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r2 = r12
            r3 = r13
        La8:
            S.n0 r6 = r17.u()
            if (r6 == 0) goto Lbb
            v2.B r7 = new v2.B
            r0 = r7
            r1 = r14
            r4 = r18
            r5 = r19
            r0.<init>()
            r6.f6600d = r7
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.F.b(java.lang.String, m3.a, m3.e, S.q, int, int):void");
    }

    public static final void c(final String str, final long j2, final C1278e c1278e, final InterfaceC1084a interfaceC1084a, C0576q c0576q, final int i4) {
        int i5;
        c0576q.Z(1793256601);
        if ((i4 & 6) == 0) {
            i5 = (c0576q.f(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0576q.e(j2) ? 32 : 16;
        }
        if ((i4 & Function.USE_VARARGS) == 0) {
            i5 |= c0576q.f(c1278e) ? Function.MAX_NARGS : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0576q.h(interfaceC1084a) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && c0576q.D()) {
            c0576q.R();
        } else {
            e0.g gVar = e0.b.f9531q;
            e0.n nVar = e0.n.f9545a;
            C0030y a4 = AbstractC0028w.a(AbstractC0020n.f147c, gVar, c0576q, 48);
            int i6 = c0576q.f6631P;
            InterfaceC0563j0 m4 = c0576q.m();
            e0.q d4 = e0.a.d(c0576q, nVar);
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
            if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i6))) {
                f.e.k(i6, c0576q, i6, c0101h);
            }
            C0550d.U(c0576q, d4, C0103j.f1020d);
            long j4 = C1048t.f10581c;
            G.d dVar = G.e.f1940a;
            c0576q.X(-177747335);
            int i7 = i5 & 14;
            boolean z4 = i7 == 4;
            Object M = c0576q.M();
            if (z4 || M == C0568m.f6589a) {
                M = new B(str, 0);
                c0576q.h0(M);
            }
            c0576q.q(false);
            U1.c(interfaceC1084a, J0.m.b(nVar, false, (InterfaceC1086c) M), dVar, j2, j4, null, null, AbstractC0624f.b(648803398, new E(c1278e, 0), c0576q), c0576q, ((i5 >> 9) & 14) | 12607488 | ((i5 << 6) & 7168));
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 8));
            AbstractC0431p4.b(str, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(W4.f4642a)).f4621m, c0576q, i7 | Function.USE_VARARGS, 0, 65530);
            c0576q.q(true);
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new InterfaceC1088e() { // from class: r2.C
                @Override // m3.InterfaceC1088e
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    F.c(str, j2, c1278e, interfaceC1084a, (C0576q) obj, C0550d.Y(i4 | 1));
                    return Z2.y.f7513a;
                }
            };
        }
    }

    public static final void d(List list, Object obj, InterfaceC1086c interfaceC1086c, e0.q qVar, C0576q c0576q, int i4) {
        int i5;
        e0.q qVar2;
        n3.i.f("onSelect", interfaceC1086c);
        c0576q.Z(1137895802);
        if ((i4 & 6) == 0) {
            i5 = (c0576q.h(list) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= (i4 & 64) == 0 ? c0576q.f(obj) : c0576q.h(obj) ? 32 : 16;
        }
        if ((i4 & Function.USE_VARARGS) == 0) {
            i5 |= c0576q.h(interfaceC1086c) ? Function.MAX_NARGS : 128;
        }
        if (((i5 | 3072) & 1171) == 1170 && c0576q.D()) {
            c0576q.R();
            qVar2 = qVar;
        } else {
            e0.n nVar = e0.n.f9545a;
            e0.q i6 = androidx.compose.foundation.layout.a.i(nVar, 16, 0.0f, 2);
            C0006d c0006d = AbstractC0020n.f145a;
            O.a(i6, new C0017k(8), null, 0, 0, null, AbstractC0624f.b(-110894027, new C1489g(list, obj, interfaceC1086c, 1), c0576q), c0576q, 1572912, 60);
            qVar2 = nVar;
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new C1479C(list, obj, interfaceC1086c, qVar2, i4, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0a7f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0ae7  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0b72  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0c18  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0c04  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0abd  */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(final v2.q0 r89, final long r90, final m3.InterfaceC1084a r92, S.C0576q r93, final int r94) {
        /*
            Method dump skipped, instructions count: 3234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.F.e(v2.q0, long, m3.a, S.q, int):void");
    }

    public static final void f(q0 q0Var, C0576q c0576q, int i4) {
        Z z4;
        Object t4;
        c0576q.Z(-816604676);
        if ((((i4 & 6) == 0 ? (c0576q.h(q0Var) ? 4 : 2) | i4 : i4) & 3) == 2 && c0576q.D()) {
            c0576q.R();
        } else {
            Z o4 = AbstractC0509w.o(q0Var.f13237f, c0576q);
            Object[] objArr = new Object[0];
            c0576q.X(-1742414621);
            Object M = c0576q.M();
            Object obj = C0568m.f6589a;
            if (M == obj) {
                M = new L3.n(11);
                c0576q.h0(M);
            }
            c0576q.q(false);
            Z z5 = (Z) O3.b.V(objArr, null, null, (InterfaceC1084a) M, c0576q, 3072, 6);
            Object[] objArr2 = new Object[0];
            c0576q.X(-1742412714);
            Object M4 = c0576q.M();
            if (M4 == obj) {
                M4 = new L3.n(14);
                c0576q.h0(M4);
            }
            c0576q.q(false);
            Z z6 = (Z) O3.b.V(objArr2, null, null, (InterfaceC1084a) M4, c0576q, 3072, 6);
            c0576q.X(-1742410609);
            Object M5 = c0576q.M();
            if (M5 == obj) {
                M5 = C0550d.M(Boolean.FALSE, S.T.f6538i);
                c0576q.h0(M5);
            }
            Z z7 = (Z) M5;
            c0576q.q(false);
            List list = (List) o4.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                p2.c cVar = (p2.c) obj2;
                if (v3.n.a0((String) z5.getValue()) || v3.n.S(cVar.f11522c, (String) z5.getValue(), true)) {
                    if (((EnumC1366b) z6.getValue()) != null) {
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
                        if (((EnumC1366b) t4) == ((EnumC1366b) z6.getValue())) {
                        }
                    }
                    arrayList.add(obj2);
                }
            }
            FillElement fillElement = androidx.compose.foundation.layout.c.f7871b;
            c0576q.X(-1742402294);
            boolean f4 = c0576q.f(z5) | c0576q.f(z6) | c0576q.h(arrayList);
            Object M6 = c0576q.M();
            if (f4 || M6 == obj) {
                M6 = new C1579T(arrayList, z5, z7, z6);
                c0576q.h0(M6);
            }
            c0576q.q(false);
            AbstractC0618a.C(fillElement, null, null, false, null, null, null, false, (InterfaceC1086c) M6, c0576q, 6, 254);
            if (((Boolean) z7.getValue()).booleanValue()) {
                c0576q.X(-1742348315);
                Object M7 = c0576q.M();
                if (M7 == obj) {
                    z4 = z7;
                    M7 = new C1612n(z4, 11);
                    c0576q.h0(M7);
                } else {
                    z4 = z7;
                }
                c0576q.q(false);
                AbstractC0382h3.a((InterfaceC1084a) M7, AbstractC0624f.b(-250967991, new v(q0Var, 8, z4), c0576q), null, AbstractC0624f.b(610865611, new C1622s(z4, 7), c0576q), null, AbstractC1598g.f13972R, null, null, 0L, 0L, 0L, 0L, 0.0f, null, c0576q, 199734, 0, 16340);
            }
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new v2.G(q0Var, i4, 1);
        }
    }

    public static final void g(String str, String str2, C1278e c1278e, InterfaceC1084a interfaceC1084a, C0576q c0576q, int i4) {
        int i5;
        n3.i.f("title", str);
        n3.i.f("onClick", interfaceC1084a);
        c0576q.Z(1855443155);
        if ((i4 & 6) == 0) {
            i5 = (c0576q.f(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0576q.f(str2) ? 32 : 16;
        }
        if ((i4 & Function.USE_VARARGS) == 0) {
            i5 |= c0576q.f(c1278e) ? Function.MAX_NARGS : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0576q.h(interfaceC1084a) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && c0576q.D()) {
            c0576q.R();
        } else {
            c0576q.X(1500989687);
            C0619a b4 = str2 == null ? null : AbstractC0624f.b(-775522247, new H(str2, 2), c0576q);
            c0576q.q(false);
            AbstractC0387i2.a(AbstractC0624f.b(1409221937, new H(str, 3), c0576q), androidx.compose.foundation.a.e(e0.n.f9545a, false, null, null, interfaceC1084a, 7), null, b4, AbstractC0624f.b(-1885503947, new E(c1278e, 1), c0576q), L.f13112c, null, 0.0f, 0.0f, c0576q, 221190, 452);
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new C1479C(str, str2, c1278e, interfaceC1084a, i4, 0);
        }
    }

    public static final void h(final p2.e eVar, final EnumC1367c enumC1367c, final ZonedDateTime zonedDateTime, final int i4, final q0 q0Var, final InterfaceC1086c interfaceC1086c, C0576q c0576q, final int i5) {
        int i6;
        Z z4;
        c0576q.Z(1440665195);
        if ((i5 & 6) == 0) {
            i6 = (c0576q.f(eVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0576q.f(enumC1367c) ? 32 : 16;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0576q.d(i4) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= c0576q.h(q0Var) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= c0576q.h(interfaceC1086c) ? 131072 : 65536;
        }
        int i7 = i6;
        if ((74771 & i7) == 74770 && c0576q.D()) {
            c0576q.R();
        } else {
            c0576q.X(-140035721);
            Object M = c0576q.M();
            S.T t4 = C0568m.f6589a;
            S.T t5 = S.T.f6538i;
            if (M == t4) {
                M = C0550d.M(Boolean.FALSE, t5);
                c0576q.h0(M);
            }
            Z z5 = (Z) M;
            c0576q.q(false);
            c0576q.X(-140033801);
            Object M4 = c0576q.M();
            if (M4 == t4) {
                M4 = C0550d.M(Boolean.FALSE, t5);
                c0576q.h0(M4);
            }
            Z z6 = (Z) M4;
            c0576q.q(false);
            e0.q h4 = androidx.compose.foundation.layout.a.h(e0.n.f9545a, 16, 5);
            A0.G e4 = AbstractC0024s.e(e0.b.f9521d, false);
            int i8 = c0576q.f6631P;
            InterfaceC0563j0 m4 = c0576q.m();
            e0.q d4 = e0.a.d(c0576q, h4);
            InterfaceC0104k.f1025b.getClass();
            C0102i c0102i = C0103j.f1018b;
            c0576q.b0();
            if (c0576q.f6630O) {
                c0576q.l(c0102i);
            } else {
                c0576q.k0();
            }
            C0550d.U(c0576q, e4, C0103j.f1022f);
            C0550d.U(c0576q, m4, C0103j.f1021e);
            C0101h c0101h = C0103j.g;
            if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i8))) {
                f.e.k(i8, c0576q, i8, c0101h);
            }
            C0550d.U(c0576q, d4, C0103j.f1020d);
            c0576q.X(13061316);
            int i9 = i7 & 14;
            boolean z7 = ((458752 & i7) == 131072) | (i9 == 4);
            Object M5 = c0576q.M();
            if (z7 || M5 == t4) {
                M5 = new M3.k(interfaceC1086c, 10, eVar);
                c0576q.h0(M5);
            }
            c0576q.q(false);
            i(eVar, enumC1367c, (InterfaceC1084a) M5, AbstractC0624f.b(1163044523, new C1617p0(i4, z5, z6, interfaceC1086c, eVar, q0Var), c0576q), c0576q, i9 | 3072 | (i7 & 112), 0);
            c0576q.q(true);
            if (((Boolean) z6.getValue()).booleanValue()) {
                c0576q.X(-139986482);
                Object M6 = c0576q.M();
                if (M6 == t4) {
                    z4 = z6;
                    M6 = new C1612n(z4, 10);
                    c0576q.h0(M6);
                } else {
                    z4 = z6;
                }
                c0576q.q(false);
                AbstractC0382h3.a((InterfaceC1084a) M6, AbstractC0624f.b(1773968062, new C1490h(q0Var, eVar, z4, 4), c0576q), null, AbstractC0624f.b(49359740, new C1622s(z4, 8), c0576q), null, AbstractC1598g.f13992w, AbstractC0624f.b(1757414553, new C1619q0(eVar, 0), c0576q), null, 0L, 0L, 0L, 0L, 0.0f, null, c0576q, 1772598, 0, 16276);
            }
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new InterfaceC1088e() { // from class: w2.U
                @Override // m3.InterfaceC1088e
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    r2.F.h(p2.e.this, enumC1367c, zonedDateTime, i4, q0Var, interfaceC1086c, (C0576q) obj, C0550d.Y(i5 | 1));
                    return Z2.y.f7513a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(p2.e r24, t2.EnumC1367c r25, m3.InterfaceC1084a r26, m3.InterfaceC1088e r27, S.C0576q r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.F.i(p2.e, t2.c, m3.a, m3.e, S.q, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x012d, code lost:
    
        if (r4.c() == t2.EnumC1365a.g) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0131, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013f, code lost:
    
        if (r4.c() == t2.EnumC1365a.f12241f) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0149, code lost:
    
        if (r4.c() == t2.EnumC1365a.f12240e) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(final v2.q0 r26, final m3.InterfaceC1086c r27, S.C0576q r28, int r29) {
        /*
            Method dump skipped, instructions count: 755
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.F.j(v2.q0, m3.c, S.q, int):void");
    }

    public static final void k(String str, C0576q c0576q, int i4) {
        int i5;
        n3.i.f("text", str);
        c0576q.Z(-740086107);
        if ((i4 & 6) == 0) {
            i5 = (c0576q.f(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0576q.D()) {
            c0576q.R();
        } else {
            float f4 = 16;
            AbstractC0431p4.b(str, androidx.compose.foundation.layout.a.j(e0.n.f9545a, f4, 20, f4, 4), ((C0444s0) c0576q.k(AbstractC0456u0.f5388a)).f5311a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(W4.f4642a)).f4619i, c0576q, i5 & 14, 0, 65528);
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new v2.G(str, i4, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(final java.lang.String r20, final java.lang.String r21, final boolean r22, boolean r23, final m3.InterfaceC1086c r24, S.C0576q r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.F.l(java.lang.String, java.lang.String, boolean, boolean, m3.c, S.q, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m(java.lang.String r19, java.lang.String r20, v2.S r21, m3.InterfaceC1088e r22, S.C0576q r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.F.m(java.lang.String, java.lang.String, v2.S, m3.e, S.q, int, int):void");
    }

    public static final void n(Z z4, boolean z5) {
        z4.setValue(Boolean.valueOf(z5));
    }

    public static final void o(AbstractActivityC0940h abstractActivityC0940h) {
        if (Build.VERSION.SDK_INT >= 27) {
            abstractActivityC0940h.setShowWhenLocked(true);
            abstractActivityC0940h.setTurnScreenOn(true);
        } else {
            abstractActivityC0940h.getWindow().addFlags(2621440);
        }
        abstractActivityC0940h.getWindow().addFlags(128);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0021, code lost:
    
        if (r5 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0015, code lost:
    
        r2 = r2 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0012, code lost:
    
        if (r5 == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int p(int r2, int r3, int r4, boolean r5) {
        /*
            r0 = 0
            if (r3 < r4) goto L9
            if (r5 == 0) goto L6
            goto L26
        L6:
            int r0 = r4 - r3
            goto L26
        L9:
            if (r5 != 0) goto Le
            if (r3 > r2) goto L18
            goto L12
        Le:
            int r1 = r4 - r3
            if (r1 <= r2) goto L18
        L12:
            if (r5 == 0) goto L15
            goto L16
        L15:
            int r2 = r2 - r3
        L16:
            r0 = r2
            goto L26
        L18:
            if (r5 == 0) goto L1d
            if (r3 > r2) goto L24
            goto L21
        L1d:
            int r1 = r4 - r3
            if (r1 <= r2) goto L24
        L21:
            if (r5 != 0) goto L15
            goto L16
        L24:
            if (r5 != 0) goto L6
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.F.p(int, int, int, boolean):int");
    }

    public static void q(StringBuilder sb, Object obj, InterfaceC1086c interfaceC1086c) {
        if (interfaceC1086c != null) {
            sb.append((CharSequence) interfaceC1086c.j(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    public static ZonedDateTime r(LocalDate localDate, LocalTime localTime, ZoneId zoneId) {
        n3.i.f("date", localDate);
        n3.i.f("time", localTime);
        n3.i.f("zone", zoneId);
        ZonedDateTime of = ZonedDateTime.of(localDate, localTime, zoneId);
        n3.i.e("of(...)", of);
        return of;
    }

    public static final double s(double d4, w3.c cVar, w3.c cVar2) {
        n3.i.f("targetUnit", cVar2);
        long convert = cVar2.f14164d.convert(1L, cVar.f14164d);
        return convert > 0 ? d4 * convert : d4 / r8.convert(1L, r9);
    }

    public static final String t(EnumC1365a enumC1365a, C0576q c0576q) {
        int i4;
        n3.i.f("m", enumC1365a);
        c0576q.X(1344889474);
        int ordinal = enumC1365a.ordinal();
        if (ordinal == 0) {
            i4 = R.string.mode_spoken_desc;
        } else if (ordinal == 1) {
            i4 = R.string.mode_call_desc;
        } else {
            if (ordinal != 2) {
                throw new D3.z();
            }
            i4 = R.string.mode_notification_desc;
        }
        String M = u0.c.M(i4, c0576q);
        c0576q.q(false);
        return M;
    }

    public static final C1278e u(EnumC1365a enumC1365a) {
        n3.i.f("m", enumC1365a);
        int ordinal = enumC1365a.ordinal();
        if (ordinal == 0) {
            return AbstractC1226a.x();
        }
        if (ordinal != 1) {
            if (ordinal != 2) {
                throw new D3.z();
            }
            C1278e c1278e = AbstractC1226a.l;
            if (c1278e != null) {
                return c1278e;
            }
            C1277d c1277d = new C1277d("Filled.Notifications", false);
            int i4 = AbstractC1270A.f11751a;
            C1025Q c1025q = new C1025Q(C1048t.f10580b);
            Q0 q0 = new Q0(1);
            q0.h(12.0f, 22.0f);
            q0.c(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
            q0.e(-4.0f);
            q0.c(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
            q0.a();
            q0.h(18.0f, 16.0f);
            q0.l(-5.0f);
            q0.c(0.0f, -3.07f, -1.64f, -5.64f, -4.5f, -6.32f);
            q0.f(13.5f, 4.0f);
            q0.c(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
            q0.j(-1.5f, 0.67f, -1.5f, 1.5f);
            q0.l(0.68f);
            q0.b(7.63f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
            q0.l(5.0f);
            q0.g(-2.0f, 2.0f);
            q0.l(1.0f);
            q0.e(16.0f);
            q0.l(-1.0f);
            q0.g(-2.0f, -2.0f);
            q0.a();
            C1277d.a(c1277d, q0.f6533d, c1025q);
            C1278e b4 = c1277d.b();
            AbstractC1226a.l = b4;
            return b4;
        }
        C1278e c1278e2 = u0.c.f12606i;
        if (c1278e2 != null) {
            return c1278e2;
        }
        C1277d c1277d2 = new C1277d("Filled.PhoneInTalk", false);
        int i5 = AbstractC1270A.f11751a;
        C1025Q c1025q2 = new C1025Q(C1048t.f10580b);
        Q0 q02 = new Q0(1);
        q02.h(20.0f, 15.5f);
        q02.c(-1.25f, 0.0f, -2.45f, -0.2f, -3.57f, -0.57f);
        q02.c(-0.35f, -0.11f, -0.74f, -0.03f, -1.02f, 0.24f);
        q02.g(-2.2f, 2.2f);
        q02.c(-2.83f, -1.44f, -5.15f, -3.75f, -6.59f, -6.59f);
        q02.g(2.2f, -2.21f);
        q02.c(0.28f, -0.26f, 0.36f, -0.65f, 0.25f, -1.0f);
        q02.b(8.7f, 6.45f, 8.5f, 5.25f, 8.5f, 4.0f);
        q02.c(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        q02.f(4.0f, 3.0f);
        q02.c(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        q02.c(0.0f, 9.39f, 7.61f, 17.0f, 17.0f, 17.0f);
        q02.c(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        q02.l(-3.5f);
        q02.c(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        q02.a();
        q02.h(19.0f, 12.0f);
        q02.e(2.0f);
        q02.c(0.0f, -4.97f, -4.03f, -9.0f, -9.0f, -9.0f);
        q02.l(2.0f);
        q02.c(3.87f, 0.0f, 7.0f, 3.13f, 7.0f, 7.0f);
        q02.a();
        q02.h(15.0f, 12.0f);
        q02.e(2.0f);
        q02.c(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        q02.l(2.0f);
        q02.c(1.66f, 0.0f, 3.0f, 1.34f, 3.0f, 3.0f);
        q02.a();
        C1277d.a(c1277d2, q02.f6533d, c1025q2);
        C1278e b5 = c1277d2.b();
        u0.c.f12606i = b5;
        return b5;
    }

    public static final String v(EnumC1365a enumC1365a, C0576q c0576q) {
        int i4;
        n3.i.f("m", enumC1365a);
        c0576q.X(1059261434);
        int ordinal = enumC1365a.ordinal();
        if (ordinal == 0) {
            i4 = R.string.mode_spoken;
        } else if (ordinal == 1) {
            i4 = R.string.mode_call;
        } else {
            if (ordinal != 2) {
                throw new D3.z();
            }
            i4 = R.string.mode_notification;
        }
        String M = u0.c.M(i4, c0576q);
        c0576q.q(false);
        return M;
    }

    public static ZonedDateTime w(C1369e c1369e, LocalDate localDate, LocalTime localTime, ZoneId zoneId, Instant instant) {
        n3.i.f("rule", c1369e);
        n3.i.f("anchorDate", localDate);
        n3.i.f("time", localTime);
        n3.i.f("zone", zoneId);
        n3.i.f("from", instant);
        Instant minusMillis = instant.minusMillis(1L);
        n3.i.e("minusMillis(...)", minusMillis);
        return y(c1369e, localDate, localTime, zoneId, minusMillis);
    }

    public static int x(int i4) {
        if (i4 == 1) {
            return 0;
        }
        if (i4 == 2) {
            return 1;
        }
        if (i4 == 4) {
            return 2;
        }
        if (i4 == 8) {
            return 3;
        }
        if (i4 == 16) {
            return 4;
        }
        if (i4 == 32) {
            return 5;
        }
        if (i4 == 64) {
            return 6;
        }
        if (i4 == 128) {
            return 7;
        }
        if (i4 == 256) {
            return 8;
        }
        throw new IllegalArgumentException(f.e.e(i4, "type needs to be >= FIRST and <= LAST, type="));
    }

    public static ZonedDateTime y(C1369e c1369e, LocalDate localDate, LocalTime localTime, ZoneId zoneId, Instant instant) {
        n3.i.f("rule", c1369e);
        n3.i.f("anchorDate", localDate);
        n3.i.f("time", localTime);
        n3.i.f("zone", zoneId);
        int i4 = c1369e.f12260b;
        if (i4 < 1) {
            i4 = 1;
        }
        LocalDate localDate2 = instant.atZone(zoneId).toLocalDate();
        int ordinal = c1369e.f12259a.ordinal();
        if (ordinal != 0) {
            int i5 = 0;
            if (ordinal == 1) {
                LocalDate minusDays = localDate2.minusDays(1L);
                n3.i.e("minusDays(...)", minusDays);
                long j2 = i4;
                long between = ChronoUnit.DAYS.between(localDate, (LocalDate) AbstractC0509w.P(localDate, minusDays)) / j2;
                while (i5 < 1000) {
                    LocalDate plusDays = localDate.plusDays(between * j2);
                    n3.i.c(plusDays);
                    ZonedDateTime r4 = r(plusDays, localTime, zoneId);
                    if (r4.toInstant().isAfter(instant)) {
                        return r4;
                    }
                    between++;
                    i5++;
                }
            } else if (ordinal == 2) {
                Set a4 = c1369e.a();
                if (a4.isEmpty()) {
                    a4 = AbstractC0509w.b0(localDate.getDayOfWeek());
                }
                Set set = a4;
                LocalDate with = localDate.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
                LocalDate minusDays2 = localDate2.minusDays(1L);
                n3.i.e("minusDays(...)", minusDays2);
                Object P4 = AbstractC0509w.P(localDate, minusDays2);
                int i6 = (i4 * 21) + 14;
                while (i5 < i6) {
                    LocalDate localDate3 = (LocalDate) P4;
                    long between2 = ChronoUnit.WEEKS.between(with, localDate3.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)));
                    if (set.contains(localDate3.getDayOfWeek()) && between2 % i4 == 0) {
                        n3.i.e("element", P4);
                        ZonedDateTime r5 = r((LocalDate) P4, localTime, zoneId);
                        if (r5.toInstant().isAfter(instant)) {
                            return r5;
                        }
                    }
                    P4 = localDate3.plusDays(1L);
                    i5++;
                }
            } else if (ordinal == 3) {
                int i7 = c1369e.f12262d;
                if (1 > i7 || i7 >= 32) {
                    i7 = localDate.getDayOfMonth();
                }
                YearMonth from = YearMonth.from(localDate);
                n3.i.c(from);
                YearMonth minusMonths = YearMonth.from(localDate2).minusMonths(1L);
                n3.i.e("minusMonths(...)", minusMonths);
                long j4 = i4;
                long between3 = ChronoUnit.MONTHS.between(from, (YearMonth) AbstractC0509w.P(from, minusMonths)) / j4;
                while (i5 < 400) {
                    YearMonth plusMonths = from.plusMonths(between3 * j4);
                    int lengthOfMonth = plusMonths.lengthOfMonth();
                    if (i7 <= lengthOfMonth) {
                        lengthOfMonth = i7;
                    }
                    LocalDate atDay = plusMonths.atDay(lengthOfMonth);
                    n3.i.c(atDay);
                    ZonedDateTime r6 = r(atDay, localTime, zoneId);
                    if (!atDay.isBefore(localDate) && r6.toInstant().isAfter(instant)) {
                        return r6;
                    }
                    between3++;
                    i5++;
                }
            } else {
                if (ordinal != 4) {
                    throw new D3.z();
                }
                long j5 = i4;
                long max = Math.max(0L, ((localDate2.getYear() - localDate.getYear()) - 1) / j5);
                while (i5 < 200) {
                    YearMonth of = YearMonth.of((int) ((max * j5) + localDate.getYear()), localDate.getMonth());
                    int dayOfMonth = localDate.getDayOfMonth();
                    int lengthOfMonth2 = of.lengthOfMonth();
                    if (dayOfMonth > lengthOfMonth2) {
                        dayOfMonth = lengthOfMonth2;
                    }
                    LocalDate atDay2 = of.atDay(dayOfMonth);
                    n3.i.c(atDay2);
                    ZonedDateTime r7 = r(atDay2, localTime, zoneId);
                    if (r7.toInstant().isAfter(instant)) {
                        return r7;
                    }
                    max++;
                    i5++;
                }
            }
        } else {
            ZonedDateTime r8 = r(localDate, localTime, zoneId);
            if (r8.toInstant().isAfter(instant)) {
                return r8;
            }
        }
        return null;
    }

    public static final String z(EnumC1366b enumC1366b, C0576q c0576q) {
        int i4;
        n3.i.f("o", enumC1366b);
        c0576q.X(-1218240888);
        switch (enumC1366b.ordinal()) {
            case 0:
                i4 = R.string.outcome_delivered;
                break;
            case 1:
                i4 = R.string.outcome_done;
                break;
            case 2:
                i4 = R.string.outcome_snoozed;
                break;
            case 3:
                i4 = R.string.outcome_cancelled;
                break;
            case 4:
                i4 = R.string.outcome_missed;
                break;
            case 5:
                i4 = R.string.outcome_deleted;
                break;
            case 6:
                i4 = R.string.outcome_rescheduled;
                break;
            default:
                throw new D3.z();
        }
        String M = u0.c.M(i4, c0576q);
        c0576q.q(false);
        return M;
    }
}
