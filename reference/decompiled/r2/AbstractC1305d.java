package r2;

import A.AbstractC0008e;
import A.AbstractC0016j;
import A.AbstractC0020n;
import A.AbstractC0024s;
import A.AbstractC0028w;
import A.C0030y;
import A.C0031z;
import A.O;
import A.j0;
import A.n0;
import A.r0;
import B3.a0;
import C0.C0101h;
import C0.C0102i;
import C0.C0103j;
import C0.C0110q;
import C0.InterfaceC0104k;
import D0.AbstractC0197x0;
import P.AbstractC0382h3;
import P.AbstractC0431p4;
import P.AbstractC0456u0;
import P.AbstractC0463v1;
import P.B1;
import P.C0400k3;
import P.C0444s0;
import P.C0469w1;
import P.E2;
import P.G0;
import P.P0;
import P.P4;
import P.R4;
import P.S2;
import P.V4;
import P.W4;
import P1.AbstractC0509w;
import S.C0550d;
import S.C0551d0;
import S.C0557g0;
import S.C0568m;
import S.C0571n0;
import S.C0576q;
import S.C0589y;
import S.InterfaceC0563j0;
import S.R0;
import S.S0;
import S.T;
import S.Z;
import a0.AbstractC0624f;
import a0.C0619a;
import a3.AbstractC0643l;
import a3.AbstractC0645n;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.PowerManager;
import android.speech.tts.TextToSpeech;
import android.util.Size;
import android.util.SizeF;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC0697v;
import c0.C0797p;
import com.ami.assistant.R;
import com.ami.assistant.delivery.ReminderAlertActivity;
import com.ami.assistant.voice.WakeWordService;
import com.sun.jna.Function;
import d.C0817f;
import g3.C0898a;
import java.io.File;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import k3.AbstractC1008i;
import l0.AbstractC1018J;
import l0.C1048t;
import m3.InterfaceC1084a;
import m3.InterfaceC1086c;
import m3.InterfaceC1088e;
import p3.AbstractC1226a;
import r.AbstractC1239E;
import r.C1268y;
import r1.AbstractC1300a;
import r2.AbstractC1305d;
import s1.AbstractC1312a;
import s2.EnumC1317a;
import t.AbstractC1331N;
import t.C1323F;
import t.C1324G;
import t.C1329L;
import t.C1335c;
import t.C1336d;
import t.C1337e;
import t.C1339g;
import t.C1343k;
import t.C1344l;
import t.C1353u;
import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1367c;
import t2.EnumC1370f;
import u.B0;
import u.C1411x;
import u.p0;
import u.u0;
import u.y0;
import u2.C1433n;
import u2.C1434o;
import u2.P;
import u2.Y;
import u2.c0;
import v2.C1489g;
import v2.C1490h;
import v2.C1492j;
import v2.H;
import v2.S;
import v2.q0;
import w.C1508a;
import w.C1511d;
import w.C1513f;
import w.C1514g;
import w1.X;
import w2.AbstractC1590c;
import w2.AbstractC1604j;
import w2.C1569I;
import w2.C1570J;
import w2.C1583X;
import w2.C1601h0;
import w2.C1603i0;
import w2.C1606k;
import w2.C1607k0;
import w2.C1608l;
import w2.C1610m;
import w2.C1612n;
import w2.C1614o;
import w2.C1616p;
import w2.C1620r;
import w2.C1622s;
import w2.C1626u;
import w2.T0;
import w2.X0;
import w2.Y0;
import w2.Z0;
import w2.d1;
import x.C1678m;
import y2.C1734A;
import y2.C1753t;
import y2.InterfaceC1755v;
import y2.J;
import y2.M;
import y3.AbstractC1785z;
import y3.InterfaceC1783x;

/* renamed from: r2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1305d implements X {
    public static void A(String str, Object obj) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void B(int i4) {
        if (2 > i4 || i4 >= 37) {
            StringBuilder h4 = f.e.h(i4, "radix ", " was not in valid range ");
            h4.append(new s3.d(2, 36, 1));
            throw new IllegalArgumentException(h4.toString());
        }
    }

    public static Integer C(int i4, String str) {
        n3.i.f("unitRaw", str);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        n3.i.e("toLowerCase(...)", lowerCase);
        if (v3.u.P(lowerCase, "day") || v3.u.P(lowerCase, "jour") || v3.n.S(lowerCase, "يوم", false) || v3.n.S(lowerCase, "ايام", false) || v3.n.S(lowerCase, "أيام", false)) {
            return Integer.valueOf(i4);
        }
        if (v3.u.P(lowerCase, "week") || v3.u.P(lowerCase, "semaine") || v3.n.S(lowerCase, "سبوع", false) || v3.n.S(lowerCase, "سابيع", false)) {
            return Integer.valueOf(i4 * 7);
        }
        return null;
    }

    public static final boolean D(char c4, char c5, boolean z4) {
        if (c4 == c5) {
            return true;
        }
        if (!z4) {
            return false;
        }
        char upperCase = Character.toUpperCase(c4);
        char upperCase2 = Character.toUpperCase(c5);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static final boolean E(int i4, int i5) {
        return i4 == i5;
    }

    public static C1678m F(C0576q c0576q) {
        float f4 = AbstractC1331N.f12137a;
        X0.b bVar = (X0.b) c0576q.k(AbstractC0197x0.f1710f);
        boolean c4 = c0576q.c(bVar.c());
        Object M = c0576q.M();
        Object obj = C0568m.f6589a;
        if (c4 || M == obj) {
            M = new C1411x(new U.g(bVar));
            c0576q.h0(M);
        }
        C1411x c1411x = (C1411x) M;
        boolean f5 = c0576q.f(c1411x);
        Object M4 = c0576q.M();
        if (f5 || M4 == obj) {
            M4 = new C1678m(c1411x);
            c0576q.h0(M4);
        }
        return (C1678m) M4;
    }

    public static Intent G(Context context, long j2, String str, EnumC1367c enumC1367c, boolean z4) {
        n3.i.f("context", context);
        n3.i.f("message", str);
        n3.i.f("lang", enumC1367c);
        Intent putExtra = new Intent(context, (Class<?>) ReminderAlertActivity.class).addFlags(268697600).putExtra("id", j2).putExtra("msg", str).putExtra("lang", enumC1367c.f12255d).putExtra("speak", z4);
        n3.i.e("putExtra(...)", putExtra);
        return putExtra;
    }

    public static boolean H(char c4) {
        return Character.isWhitespace(c4) || Character.isSpaceChar(c4);
    }

    public static Long I(double d4, String str) {
        n3.i.f("unitRaw", str);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        n3.i.e("toLowerCase(...)", lowerCase);
        if (v3.u.P(lowerCase, "min") || v3.n.S(lowerCase, "دقي", false) || v3.n.S(lowerCase, "دقا", false) || lowerCase.equals("د")) {
            return Long.valueOf(Math.round(d4));
        }
        if (v3.u.P(lowerCase, "h") || v3.u.P(lowerCase, "heure") || v3.n.S(lowerCase, "ساع", false) || v3.n.S(lowerCase, "سوايع", false)) {
            return Long.valueOf(Math.round(d4 * 60));
        }
        return null;
    }

    public static final String J(long j2) {
        return String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2 / 60000), Long.valueOf((j2 / 1000) % 60)}, 2));
    }

    public static C1369e K(int i4, String str) {
        n3.i.f("unitRaw", str);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        n3.i.e("toLowerCase(...)", lowerCase);
        return new C1369e((v3.u.P(lowerCase, "day") || v3.u.P(lowerCase, "jour") || v3.n.S(lowerCase, "يوم", false) || v3.n.S(lowerCase, "ايام", false) || v3.n.S(lowerCase, "أيام", false)) ? EnumC1370f.f12265f : (v3.u.P(lowerCase, "week") || v3.u.P(lowerCase, "semaine") || v3.n.S(lowerCase, "سبوع", false) || v3.n.S(lowerCase, "سابيع", false)) ? EnumC1370f.g : (v3.u.P(lowerCase, "month") || v3.u.P(lowerCase, "mois") || v3.n.S(lowerCase, "شهر", false) || v3.n.S(lowerCase, "شهور", false)) ? EnumC1370f.f12266h : EnumC1370f.f12267i, i4 < 1 ? 1 : i4, 0, 0, 12);
    }

    public static final void L(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void M(String str) {
        throw new IllegalStateException(str);
    }

    public static final void N(String str) {
        throw new IllegalStateException(str);
    }

    public static final C1353u O(C1323F c1323f, C1324G c1324g) {
        return new C1353u(c1323f, c1324g, 0.0f, new C1329L(true, C1337e.f12163f));
    }

    public static final void d(B1 b12, e0.q qVar, InterfaceC1086c interfaceC1086c, e0.d dVar, String str, InterfaceC1086c interfaceC1086c2, C0619a c0619a, C0576q c0576q, int i4) {
        int i5;
        e0.d dVar2;
        InterfaceC1086c interfaceC1086c3;
        c0576q.Z(2132720749);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? c0576q.f(b12) : c0576q.h(b12) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0576q.f(qVar) ? 32 : 16;
        }
        if ((i4 & Function.USE_VARARGS) == 0) {
            i5 |= c0576q.h(interfaceC1086c) ? Function.MAX_NARGS : 128;
        }
        int i6 = i5 | 3072;
        if ((i4 & 24576) == 0) {
            i6 |= c0576q.f(str) ? 16384 : 8192;
        }
        int i7 = i6 | 196608;
        if ((1572864 & i4) == 0) {
            i7 |= c0576q.h(c0619a) ? 1048576 : 524288;
        }
        if ((599187 & i7) == 599186 && c0576q.D()) {
            c0576q.R();
            dVar2 = dVar;
            interfaceC1086c3 = interfaceC1086c2;
        } else {
            dVar2 = e0.b.f9521d;
            C1335c c1335c = C1335c.f12146f;
            u0 d4 = y0.d(b12, str, c0576q, (i7 & 14) | ((i7 >> 9) & 112));
            int i8 = i7 & 8176;
            int i9 = i7 >> 3;
            e(d4, qVar, interfaceC1086c, dVar2, c1335c, c0619a, c0576q, i8 | (57344 & i9) | (i9 & 458752));
            interfaceC1086c3 = c1335c;
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new G0(b12, qVar, interfaceC1086c, dVar2, str, interfaceC1086c3, c0619a, i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    public static final void e(u0 u0Var, e0.q qVar, InterfaceC1086c interfaceC1086c, e0.d dVar, InterfaceC1086c interfaceC1086c2, C0619a c0619a, C0576q c0576q, int i4) {
        int i5;
        C1344l c1344l;
        C1268y c1268y;
        C0797p c0797p;
        Object obj;
        C1344l c1344l2;
        ?? r13;
        int i6;
        c0576q.Z(-114689412);
        if ((i4 & 6) == 0) {
            i5 = (c0576q.f(u0Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0576q.f(qVar) ? 32 : 16;
        }
        if ((i4 & Function.USE_VARARGS) == 0) {
            i5 |= c0576q.h(interfaceC1086c) ? Function.MAX_NARGS : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0576q.f(dVar) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0576q.h(interfaceC1086c2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c0576q.h(c0619a) ? 131072 : 65536;
        }
        if ((74899 & i5) == 74898 && c0576q.D()) {
            c0576q.R();
        } else {
            int i7 = i5 & 14;
            boolean z4 = i7 == 4;
            Object M = c0576q.M();
            Object obj2 = C0568m.f6589a;
            if (z4 || M == obj2) {
                M = new C1344l(u0Var, dVar);
                c0576q.h0(M);
            }
            C1344l c1344l3 = (C1344l) M;
            boolean z5 = i7 == 4;
            Object M4 = c0576q.M();
            Object obj3 = M4;
            if (z5 || M4 == obj2) {
                Object[] objArr = {u0Var.f12556a.a()};
                C0797p c0797p2 = new C0797p();
                c0797p2.addAll(AbstractC0643l.m0(objArr));
                c0576q.h0(c0797p2);
                obj3 = c0797p2;
            }
            C0797p c0797p3 = (C0797p) obj3;
            boolean z6 = i7 == 4;
            Object M5 = c0576q.M();
            if (z6 || M5 == obj2) {
                long[] jArr = AbstractC1239E.f11651a;
                M5 = new C1268y();
                c0576q.h0(M5);
            }
            C1268y c1268y2 = (C1268y) M5;
            boolean contains = c0797p3.contains(u0Var.f12556a.a());
            T1.b bVar = u0Var.f12556a;
            if (!contains) {
                c0797p3.clear();
                c0797p3.add(bVar.a());
            }
            Object a4 = bVar.a();
            C0557g0 c0557g0 = u0Var.f12559d;
            if (n3.i.a(a4, c0557g0.getValue())) {
                if (c0797p3.size() != 1 || !n3.i.a(c0797p3.get(0), bVar.a())) {
                    c0797p3.clear();
                    c0797p3.add(bVar.a());
                }
                if (c1268y2.f11740e != 1 || c1268y2.b(bVar.a())) {
                    c1268y2.a();
                }
                c1344l3.f12176b = dVar;
            }
            if (n3.i.a(bVar.a(), c0557g0.getValue()) || c0797p3.contains(c0557g0.getValue())) {
                c1344l = c1344l3;
            } else {
                ListIterator listIterator = c0797p3.listIterator();
                int i8 = 0;
                while (true) {
                    C0110q c0110q = (C0110q) listIterator;
                    ListIterator listIterator2 = listIterator;
                    if (!c0110q.hasNext()) {
                        c1344l = c1344l3;
                        i6 = -1;
                        i8 = -1;
                        break;
                    }
                    Object j2 = interfaceC1086c2.j(c0110q.next());
                    c1344l = c1344l3;
                    if (n3.i.a(j2, interfaceC1086c2.j(c0557g0.getValue()))) {
                        i6 = -1;
                        break;
                    } else {
                        i8++;
                        c1344l3 = c1344l;
                        listIterator = listIterator2;
                    }
                }
                if (i8 == i6) {
                    c0797p3.add(c0557g0.getValue());
                } else {
                    c0797p3.set(i8, c0557g0.getValue());
                }
            }
            if (c1268y2.b(c0557g0.getValue()) && c1268y2.b(bVar.a())) {
                c0576q.X(915535767);
                c0576q.q(false);
                c1268y = c1268y2;
                c0797p = c0797p3;
                obj = obj2;
                r13 = 0;
                c1344l2 = c1344l;
            } else {
                boolean z7 = false;
                c0576q.X(912931457);
                c1268y2.a();
                int size = c0797p3.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = c0797p3.get(i9);
                    C1268y c1268y3 = c1268y2;
                    C0797p c0797p4 = c0797p3;
                    C1344l c1344l4 = c1344l;
                    c1268y3.i(obj4, AbstractC0624f.b(885640742, new C1336d(u0Var, obj4, interfaceC1086c, c1344l4, c0797p4, c0619a), c0576q));
                    i9++;
                    c1268y2 = c1268y3;
                    obj2 = obj2;
                    z7 = z7;
                    c0797p3 = c0797p4;
                    c1344l = c1344l4;
                }
                c1268y = c1268y2;
                c0797p = c0797p3;
                obj = obj2;
                boolean z8 = z7;
                c1344l2 = c1344l;
                c0576q.q(z8);
                r13 = z8;
            }
            C1344l c1344l5 = c1344l2;
            boolean f4 = c0576q.f(u0Var.f()) | c0576q.f(c1344l5);
            Object M6 = c0576q.M();
            if (f4 || M6 == obj) {
                M6 = (C1353u) interfaceC1086c.j(c1344l5);
                c0576q.h0(M6);
            }
            C1353u c1353u = (C1353u) M6;
            c1344l5.getClass();
            boolean f5 = c0576q.f(c1344l5);
            Object M7 = c0576q.M();
            if (f5 || M7 == obj) {
                M7 = C0550d.M(Boolean.FALSE, T.f6538i);
                c0576q.h0(M7);
            }
            Z z9 = (Z) M7;
            Z Q3 = C0550d.Q(c1353u.f12200d, c0576q);
            u0 u0Var2 = c1344l5.f12175a;
            if (n3.i.a(u0Var2.f12556a.a(), u0Var2.f12559d.getValue())) {
                z9.setValue(Boolean.FALSE);
            } else if (Q3.getValue() != null) {
                z9.setValue(Boolean.TRUE);
            }
            boolean booleanValue = ((Boolean) z9.getValue()).booleanValue();
            e0.q qVar2 = e0.n.f9545a;
            if (booleanValue) {
                c0576q.X(249037309);
                p0 a5 = y0.a(c1344l5.f12175a, B0.f12285h, null, c0576q, 0, 2);
                boolean f6 = c0576q.f(a5);
                Object M8 = c0576q.M();
                if (f6 || M8 == obj) {
                    C1329L c1329l = (C1329L) Q3.getValue();
                    if (c1329l == null || c1329l.f12133a) {
                        qVar2 = O3.l.q(qVar2);
                    }
                    M8 = qVar2.h(new C1343k(c1344l5, a5, Q3));
                    c0576q.h0(M8);
                }
                qVar2 = (e0.q) M8;
                c0576q.q(r13);
            } else {
                c0576q.X(249353726);
                c0576q.q(r13);
            }
            e0.q h4 = qVar.h(qVar2);
            Object M9 = c0576q.M();
            if (M9 == obj) {
                M9 = new C1339g(c1344l5);
                c0576q.h0(M9);
            }
            C1339g c1339g = (C1339g) M9;
            int i10 = c0576q.f6631P;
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
            C0550d.U(c0576q, c1339g, C0103j.f1022f);
            C0550d.U(c0576q, m4, C0103j.f1021e);
            C0101h c0101h = C0103j.g;
            if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i10))) {
                f.e.k(i10, c0576q, i10, c0101h);
            }
            C0550d.U(c0576q, d4, C0103j.f1020d);
            c0576q.X(-1491001814);
            int size2 = c0797p.size();
            int i11 = r13;
            while (i11 < size2) {
                C0797p c0797p5 = c0797p;
                Object obj5 = c0797p5.get(i11);
                c0576q.V(1908315325, interfaceC1086c2.j(obj5));
                InterfaceC1088e interfaceC1088e = (InterfaceC1088e) c1268y.e(obj5);
                if (interfaceC1088e == null) {
                    c0576q.X(-971711888);
                } else {
                    c0576q.X(1908317105);
                    interfaceC1088e.g(c0576q, Integer.valueOf((int) r13));
                }
                c0576q.q(r13);
                c0576q.q(r13);
                i11++;
                c0797p = c0797p5;
            }
            c0576q.q(r13);
            c0576q.q(true);
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new C0400k3(u0Var, qVar, interfaceC1086c, dVar, interfaceC1086c2, c0619a, i4);
        }
    }

    public static final void f(e0.q qVar, InterfaceC1086c interfaceC1086c, C0576q c0576q, int i4) {
        int i5;
        c0576q.Z(-932836462);
        if ((i4 & 6) == 0) {
            i5 = (c0576q.f(qVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0576q.h(interfaceC1086c) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0576q.D()) {
            c0576q.R();
        } else {
            AbstractC0008e.a(c0576q, androidx.compose.ui.draw.a.a(qVar, interfaceC1086c));
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new A0.X(i4, 12, qVar, interfaceC1086c);
        }
    }

    public static final void g(w.m mVar, InterfaceC1084a interfaceC1084a, e0.q qVar, A.y0 y0Var, C0576q c0576q, int i4) {
        int i5;
        e0.q qVar2;
        c0576q.Z(645832757);
        if ((i4 & 6) == 0) {
            i5 = (c0576q.f(mVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0576q.h(interfaceC1084a) ? 32 : 16;
        }
        int i6 = i5 | Function.USE_VARARGS;
        if ((i4 & 3072) == 0) {
            i6 |= c0576q.h(y0Var) ? 2048 : 1024;
        }
        if ((i6 & 1171) == 1170 && c0576q.D()) {
            c0576q.R();
            qVar2 = qVar;
        } else {
            e0.n nVar = e0.n.f9545a;
            w.l lVar = (w.l) mVar.f13344a.getValue();
            if (!(lVar instanceof w.k)) {
                C0571n0 u4 = c0576q.u();
                if (u4 != null) {
                    u4.f6600d = new C1508a(mVar, interfaceC1084a, nVar, y0Var, i4, 0);
                    return;
                }
                return;
            }
            boolean f4 = c0576q.f(lVar);
            Object M = c0576q.M();
            if (f4 || M == C0568m.f6589a) {
                M = new C1514g(O3.b.X(((w.k) lVar).f13343a));
                c0576q.h0(M);
            }
            w.n.c((C1514g) M, interfaceC1084a, nVar, y0Var, c0576q, i6 & 8176);
            qVar2 = nVar;
        }
        C0571n0 u5 = c0576q.u();
        if (u5 != null) {
            u5.f6600d = new C1508a(mVar, interfaceC1084a, qVar2, y0Var, i4, 1);
        }
    }

    public static final void h(w.m mVar, InterfaceC1084a interfaceC1084a, A.y0 y0Var, e0.q qVar, boolean z4, C0619a c0619a, C0576q c0576q, int i4) {
        int i5;
        e0.q qVar2;
        c0576q.Z(-84584070);
        if ((i4 & 6) == 0) {
            i5 = (c0576q.f(mVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0576q.h(interfaceC1084a) ? 32 : 16;
        }
        if ((i4 & Function.USE_VARARGS) == 0) {
            i5 |= c0576q.h(y0Var) ? Function.MAX_NARGS : 128;
        }
        int i6 = i5 | 3072;
        if ((i4 & 24576) == 0) {
            i6 |= c0576q.g(z4) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i6 |= c0576q.h(c0619a) ? 131072 : 65536;
        }
        if ((74899 & i6) == 74898 && c0576q.D()) {
            c0576q.R();
            qVar2 = qVar;
        } else {
            e0.n nVar = e0.n.f9545a;
            e0.q a4 = z4 ? w0.u.a(nVar, C1513f.f13328a, new C1511d(mVar, null)) : nVar;
            A0.G e4 = AbstractC0024s.e(e0.b.f9521d, true);
            int i7 = c0576q.f6631P;
            InterfaceC0563j0 m4 = c0576q.m();
            e0.q d4 = e0.a.d(c0576q, a4);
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
            if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i7))) {
                f.e.k(i7, c0576q, i7, c0101h);
            }
            C0550d.U(c0576q, d4, C0103j.f1020d);
            c0619a.g(c0576q, Integer.valueOf((i6 >> 15) & 14));
            g(mVar, interfaceC1084a, null, y0Var, c0576q, (i6 & 126) | ((i6 << 3) & 7168));
            c0576q.q(true);
            qVar2 = nVar;
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new E2(mVar, interfaceC1084a, y0Var, qVar2, z4, c0619a, i4);
        }
    }

    public static final void i(q0 q0Var, InterfaceC1084a interfaceC1084a, C0576q c0576q, int i4) {
        boolean z4;
        boolean z5;
        boolean z6;
        Z z7;
        boolean z8;
        int i5;
        String str;
        String str2;
        C0576q c0576q2;
        boolean canUseFullScreenIntent;
        boolean canScheduleExactAlarms;
        n3.i.f("onBack", interfaceC1084a);
        c0576q.Z(1283517282);
        int i6 = (i4 & 6) == 0 ? (c0576q.h(q0Var) ? 4 : 2) | i4 : i4;
        if ((i4 & 48) == 0) {
            i6 |= c0576q.h(interfaceC1084a) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0576q.D()) {
            c0576q.R();
        } else {
            Context context = (Context) c0576q.k(AndroidCompositionLocals_androidKt.f8000b);
            Z o4 = AbstractC0509w.o(q0Var.f13235d, c0576q);
            Z o5 = AbstractC0509w.o(WakeWordService.f9053i, c0576q);
            Z o6 = AbstractC0509w.o(WakeWordService.f9054j, c0576q);
            c0576q.X(-579269274);
            Object M = c0576q.M();
            Object obj = C0568m.f6589a;
            if (M == obj) {
                M = C0550d.L(0);
                c0576q.h0(M);
            }
            C0551d0 c0551d0 = (C0551d0) M;
            c0576q.q(false);
            c0576q.X(-579267536);
            Object M4 = c0576q.M();
            if (M4 == obj) {
                M4 = C0550d.M(null, T.f6538i);
                c0576q.h0(M4);
            }
            Z z9 = (Z) M4;
            c0576q.q(false);
            Object g = ((InterfaceC0697v) c0576q.k(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).g();
            c0576q.X(-579262298);
            boolean h4 = c0576q.h(g);
            Object M5 = c0576q.M();
            if (h4 || M5 == obj) {
                M5 = new C1492j(g, 2, c0551d0);
                c0576q.h0(M5);
            }
            c0576q.q(false);
            C0550d.d(g, (InterfaceC1086c) M5, c0576q);
            Z2.y yVar = Z2.y.f7513a;
            c0576q.X(-579255437);
            boolean h5 = c0576q.h(context);
            Object M6 = c0576q.M();
            if (h5 || M6 == obj) {
                M6 = new C1614o(context, z9, null);
                c0576q.h0(M6);
            }
            c0576q.q(false);
            C0550d.e(c0576q, yVar, (InterfaceC1088e) M6);
            P1.F f4 = new P1.F(4, false);
            c0576q.X(-579250702);
            Object M7 = c0576q.M();
            if (M7 == obj) {
                M7 = new I3.g(4, c0551d0);
                c0576q.h0(M7);
            }
            c0576q.q(false);
            C0817f N = P1.x.N(f4, (InterfaceC1086c) M7, c0576q, 48);
            Object intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context.getPackageName()));
            String M8 = u0.c.M(R.string.alarms_rearmed, c0576q);
            if (c0551d0.g() < 0) {
                throw new IllegalStateException("Check failed.");
            }
            boolean z10 = O3.b.s(context, "android.permission.RECORD_AUDIO") == 0;
            int i7 = Build.VERSION.SDK_INT;
            boolean z11 = (i7 < 33 || O3.b.s(context, "android.permission.POST_NOTIFICATIONS") == 0) && k1.r.a(new k1.w(context).f10375b);
            c0576q.X(-579226352);
            Object M9 = c0576q.M();
            if (M9 == obj) {
                M9 = new o2.c(context);
                c0576q.h0(M9);
            }
            o2.c cVar = (o2.c) M9;
            boolean z12 = z10;
            c0576q.q(false);
            if (i7 >= 31) {
                canScheduleExactAlarms = cVar.f11450b.canScheduleExactAlarms();
                z4 = canScheduleExactAlarms;
            } else {
                cVar.getClass();
                z4 = true;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (i7 >= 34) {
                canUseFullScreenIntent = notificationManager.canUseFullScreenIntent();
                z5 = canUseFullScreenIntent;
            } else {
                z5 = true;
            }
            boolean isIgnoringBatteryOptimizations = ((PowerManager) context.getSystemService(PowerManager.class)).isIgnoringBatteryOptimizations(context.getPackageName());
            List list = (List) o4.getValue();
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                int i8 = 0;
                while (it.hasNext()) {
                    Iterator it2 = it;
                    boolean z13 = isIgnoringBatteryOptimizations;
                    long j2 = ((p2.e) it.next()).f11530a;
                    Z z14 = z9;
                    EnumC1317a enumC1317a = EnumC1317a.f11994d;
                    boolean z15 = z5;
                    if (PendingIntent.getBroadcast(cVar.f11449a, o2.c.c(j2, enumC1317a), cVar.b(j2, enumC1317a, 0L), 603979776) != null && (i8 = i8 + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                    it = it2;
                    isIgnoringBatteryOptimizations = z13;
                    z9 = z14;
                    z5 = z15;
                }
                z6 = isIgnoringBatteryOptimizations;
                z7 = z9;
                z8 = z5;
                i5 = i8;
            } else {
                z6 = isIgnoringBatteryOptimizations;
                z7 = z9;
                z8 = z5;
                i5 = 0;
            }
            c0576q.X(-579211129);
            Object M10 = c0576q.M();
            if (M10 == obj) {
                M10 = new C1734A(context);
                c0576q.h0(M10);
            }
            C1734A c1734a = (C1734A) M10;
            c0576q.q(false);
            e0.q G4 = F.G(androidx.compose.foundation.layout.c.f7871b, F.A(c0576q));
            C0030y a4 = AbstractC0028w.a(AbstractC0020n.f147c, e0.b.f9530p, c0576q, 0);
            int i9 = c0576q.f6631P;
            InterfaceC0563j0 m4 = c0576q.m();
            e0.q d4 = e0.a.d(c0576q, G4);
            InterfaceC0104k.f1025b.getClass();
            InterfaceC1084a interfaceC1084a2 = C0103j.f1018b;
            c0576q.b0();
            int i10 = i5;
            if (c0576q.f6630O) {
                c0576q.l(interfaceC1084a2);
            } else {
                c0576q.k0();
            }
            C0550d.U(c0576q, a4, C0103j.f1022f);
            C0550d.U(c0576q, m4, C0103j.f1021e);
            C0101h c0101h = C0103j.g;
            if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i9))) {
                f.e.k(i9, c0576q, i9, c0101h);
            }
            C0550d.U(c0576q, d4, C0103j.f1020d);
            boolean z16 = z4;
            boolean z17 = z6;
            Z z18 = z7;
            boolean z19 = z8;
            F.b(u0.c.M(R.string.settings_diagnostics, c0576q), interfaceC1084a, null, c0576q, i6 & 112, 4);
            F.k(u0.c.M(R.string.diag_permissions, c0576q), c0576q, 0);
            boolean z20 = z11;
            F.m(u0.c.M(R.string.diag_mic, c0576q), u0.c.M(z12 ? R.string.granted : R.string.diag_mic_missing, c0576q), z12 ? S.f13121d : S.f13122e, AbstractC0624f.b(-703057038, new C1620r(3, N, z12), c0576q), c0576q, 3072, 0);
            F.m(u0.c.M(R.string.diag_notifications, c0576q), u0.c.M(z20 ? R.string.granted : R.string.diag_notifications_missing, c0576q), z20 ? S.f13121d : S.f13123f, AbstractC0624f.b(-807674085, new C1616p(z20, context, N), c0576q), c0576q, 3072, 0);
            F.m(u0.c.M(R.string.diag_exact, c0576q), u0.c.M(z16 ? R.string.diag_exact_ok : R.string.diag_exact_missing, c0576q), z16 ? S.f13121d : S.f13122e, AbstractC0624f.b(-1669978246, new C1620r(0, context, z16), c0576q), c0576q, 3072, 0);
            F.m(u0.c.M(R.string.diag_fullscreen, c0576q), u0.c.M(z19 ? R.string.granted : R.string.diag_fullscreen_missing, c0576q), z19 ? S.f13121d : S.f13122e, AbstractC0624f.b(1762684889, new C1620r(1, context, z19), c0576q), c0576q, 3072, 0);
            F.m(u0.c.M(R.string.diag_battery, c0576q), u0.c.M(z17 ? R.string.diag_battery_ok : R.string.diag_battery_restricted, c0576q), z17 ? S.f13121d : S.f13122e, AbstractC0624f.b(900380728, new C1620r(2, context, z17), c0576q), c0576q, 3072, 0);
            F.k(u0.c.M(R.string.diag_speech, c0576q), c0576q, 0);
            c0576q.X(-1853898685);
            C0898a c0898a = EnumC1367c.f12254j;
            c0898a.getClass();
            Z2.p pVar = new Z2.p(4, c0898a);
            while (pVar.hasNext()) {
                EnumC1367c enumC1367c = (EnumC1367c) pVar.next();
                boolean c4 = O3.b.H(context).c().c(enumC1367c);
                String upperCase = enumC1367c.f12255d.toUpperCase(Locale.ROOT);
                n3.i.e("toUpperCase(...)", upperCase);
                String N4 = u0.c.N(R.string.diag_model_for, new Object[]{upperCase}, c0576q);
                String b4 = O3.b.H(context).c().b(enumC1367c);
                c0576q.X(-1853893927);
                if (b4 == null) {
                    b4 = u0.c.M(R.string.model_not_installed, c0576q);
                }
                c0576q.q(false);
                F.m(N4, b4, c4 ? S.f13121d : S.f13122e, null, c0576q, 0, 8);
            }
            c0576q.q(false);
            F.m(u0.c.M(R.string.diag_system_recognizer, c0576q), u0.c.M(c1734a.e() ? R.string.diag_system_ondevice : c1734a.d() ? R.string.diag_system_maybe_online : R.string.diag_system_none, c0576q), c1734a.e() ? S.f13121d : S.f13122e, null, c0576q, 0, 8);
            J e4 = O3.b.H(context).e();
            String M11 = u0.c.M(R.string.diag_tts, c0576q);
            Boolean bool = (Boolean) z18.getValue();
            c0576q.X(-1853875444);
            if (bool == null) {
                str = "…";
            } else if (bool.equals(Boolean.TRUE)) {
                TextToSpeech textToSpeech = e4.f14576b;
                str = textToSpeech != null ? textToSpeech.getDefaultEngine() : null;
                if (str == null) {
                    str = "OK";
                }
            } else {
                if (!bool.equals(Boolean.FALSE)) {
                    throw new D3.z();
                }
                str = e4.f14579e;
                if (str == null) {
                    str = u0.c.M(R.string.tts_unavailable, c0576q);
                }
            }
            c0576q.q(false);
            Boolean bool2 = (Boolean) z18.getValue();
            Boolean bool3 = Boolean.TRUE;
            F.m(M11, str, n3.i.a(bool2, bool3) ? S.f13121d : S.f13123f, null, c0576q, 0, 8);
            c0576q.X(-1853868081);
            if (n3.i.a((Boolean) z18.getValue(), bool3)) {
                EnumC1367c.f12254j.getClass();
                for (Z2.p pVar2 = new Z2.p(4, r6); pVar2.hasNext(); pVar2 = pVar2) {
                    EnumC1367c enumC1367c2 = (EnumC1367c) pVar2.next();
                    y2.B c5 = e4.c(enumC1367c2);
                    String upperCase2 = enumC1367c2.f12255d.toUpperCase(Locale.ROOT);
                    n3.i.e("toUpperCase(...)", upperCase2);
                    String N5 = u0.c.N(R.string.diag_tts_lang, new Object[]{upperCase2}, c0576q);
                    int ordinal = c5.ordinal();
                    F.m(N5, u0.c.M(ordinal != 0 ? ordinal != 1 ? R.string.tts_status_unsupported : R.string.tts_status_missing : R.string.tts_status_ok, c0576q), c5 == y2.B.f14546d ? S.f13121d : S.f13122e, null, c0576q, 0, 8);
                }
            }
            c0576q.q(false);
            String M12 = u0.c.M(R.string.background_listening, c0576q);
            String name = ((y2.T) o5.getValue()).name();
            String str3 = (String) o6.getValue();
            if (str3 == null || (str2 = " — ".concat(str3)) == null) {
                str2 = "";
            }
            F.m(M12, AbstractC0016j.k(name, str2), ((String) o6.getValue()) == null ? S.f13121d : S.f13122e, null, c0576q, 0, 8);
            F.k(u0.c.M(R.string.diag_alarms, c0576q), c0576q, 0);
            F.m(u0.c.M(R.string.diag_alarms_scheduled, c0576q), u0.c.N(R.string.diag_alarms_count, new Object[]{Integer.valueOf(i10), Integer.valueOf(((List) o4.getValue()).size())}, c0576q), i10 == ((List) o4.getValue()).size() ? S.f13121d : S.f13122e, AbstractC0624f.b(1746131380, new C1490h(q0Var, M8, c0551d0, 2), c0576q), c0576q, 3072, 0);
            File file = new File(context.getFilesDir(), "last_crash.txt");
            if (!file.exists()) {
                file = null;
            }
            String X3 = file != null ? AbstractC1008i.X(file) : null;
            if (X3 == null) {
                File file2 = new File(context.getFilesDir(), "last_error.txt");
                if (!file2.exists()) {
                    file2 = null;
                }
                X3 = file2 != null ? AbstractC1008i.X(file2) : null;
            }
            c0576q.X(-1853827525);
            if (X3 != null) {
                F.k(u0.c.M(R.string.crash_title, c0576q), c0576q, 0);
                c0576q2 = c0576q;
                AbstractC0382h3.c(androidx.compose.foundation.layout.a.g(androidx.compose.foundation.layout.c.f7870a, 16), null, null, null, null, AbstractC0624f.b(390246120, new C1489g(X3, context, c0551d0), c0576q), c0576q, 196614, 30);
            } else {
                c0576q2 = c0576q;
            }
            c0576q2.q(false);
            F.k(u0.c.M(R.string.diag_device, c0576q2), c0576q2, 0);
            String str4 = Build.MANUFACTURER + " " + Build.MODEL + " · Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")";
            e0.n nVar = e0.n.f9545a;
            float f5 = 16;
            AbstractC0431p4.b(str4, androidx.compose.foundation.layout.a.h(nVar, f5, 4), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q, 48, 0, 131068);
            FillElement fillElement = androidx.compose.foundation.layout.c.f7870a;
            AbstractC0382h3.c(androidx.compose.foundation.layout.a.g(fillElement, f5), null, null, null, null, AbstractC1590c.f13843i, c0576q, 196614, 30);
            c0576q2.X(-1853786856);
            boolean h6 = c0576q2.h(context) | c0576q2.h(intent);
            Object M13 = c0576q.M();
            if (h6 || M13 == obj) {
                M13 = new M3.k(intent, 3, context);
                c0576q2.h0(M13);
            }
            c0576q2.q(false);
            AbstractC0382h3.k((InterfaceC1084a) M13, androidx.compose.foundation.layout.a.i(nVar, 8, 0.0f, 2), false, null, null, null, null, null, null, AbstractC1590c.f13844j, c0576q, 805306416, 508);
            F.k(u0.c.M(R.string.diag_limitations, c0576q2), c0576q2, 0);
            AbstractC0382h3.c(androidx.compose.foundation.layout.a.g(fillElement, f5), null, null, null, null, AbstractC1590c.k, c0576q, 196614, 30);
            AbstractC0008e.a(c0576q2, androidx.compose.foundation.layout.c.e(nVar, 24));
            c0576q2.q(true);
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new C1606k(q0Var, interfaceC1084a, i4, 0);
        }
    }

    public static final void j(Context context, Intent intent) {
        Object t4;
        try {
            context.startActivity(intent.addFlags(268435456));
            t4 = Z2.y.f7513a;
        } catch (Throwable th) {
            t4 = AbstractC0509w.t(th);
        }
        if (Z2.l.a(t4) != null) {
            context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
        }
    }

    public static final void k(q0 q0Var, InterfaceC1084a interfaceC1084a, C0576q c0576q, int i4) {
        int i5;
        int i6;
        int i7;
        int i8 = 0;
        int i9 = 1;
        n3.i.f("onBack", interfaceC1084a);
        c0576q.Z(-413741818);
        if ((i4 & 6) == 0) {
            i5 = (c0576q.h(q0Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0576q.h(interfaceC1084a) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0576q.D()) {
            c0576q.R();
            i7 = 1;
            i6 = i4;
        } else {
            Object obj = (Context) c0576q.k(AndroidCompositionLocals_androidKt.f8000b);
            c0576q.X(-1589938877);
            Object M = c0576q.M();
            Object obj2 = C0568m.f6589a;
            if (M == obj2) {
                M = C0550d.M(Boolean.FALSE, T.f6538i);
                c0576q.h0(M);
            }
            Z z4 = (Z) M;
            c0576q.q(false);
            Object M4 = u0.c.M(R.string.export_done, c0576q);
            Object M5 = u0.c.M(R.string.export_failed, c0576q);
            Object M6 = u0.c.M(R.string.import_failed, c0576q);
            String M7 = u0.c.M(R.string.all_data_deleted, c0576q);
            P1.F f4 = new P1.F(i9);
            c0576q.X(-1589926353);
            boolean h4 = c0576q.h(q0Var) | c0576q.f(M4) | c0576q.f(M5);
            Object M8 = c0576q.M();
            if (h4 || M8 == obj2) {
                M8 = new C1608l(q0Var, M4, M5, i8);
                c0576q.h0(M8);
            }
            c0576q.q(false);
            C0817f N = P1.x.N(f4, (InterfaceC1086c) M8, c0576q, 0);
            P1.F f5 = new P1.F(2);
            c0576q.X(-1589920612);
            boolean h5 = c0576q.h(q0Var) | c0576q.h(obj) | c0576q.f(M6);
            Object M9 = c0576q.M();
            if (h5 || M9 == obj2) {
                M9 = new C1608l(q0Var, M6, obj, 1);
                c0576q.h0(M9);
            }
            c0576q.q(false);
            C0817f N4 = P1.x.N(f5, (InterfaceC1086c) M9, c0576q, 0);
            e0.n nVar = e0.n.f9545a;
            e0.q G4 = F.G(androidx.compose.foundation.layout.c.f7871b, F.A(c0576q));
            C0030y a4 = AbstractC0028w.a(AbstractC0020n.f147c, e0.b.f9530p, c0576q, 0);
            int i10 = c0576q.f6631P;
            InterfaceC0563j0 m4 = c0576q.m();
            e0.q d4 = e0.a.d(c0576q, G4);
            InterfaceC0104k.f1025b.getClass();
            InterfaceC1084a interfaceC1084a2 = C0103j.f1018b;
            c0576q.b0();
            if (c0576q.f6630O) {
                c0576q.l(interfaceC1084a2);
            } else {
                c0576q.k0();
            }
            C0550d.U(c0576q, a4, C0103j.f1022f);
            C0550d.U(c0576q, m4, C0103j.f1021e);
            C0101h c0101h = C0103j.g;
            if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i10))) {
                f.e.k(i10, c0576q, i10, c0101h);
            }
            C0550d.U(c0576q, d4, C0103j.f1020d);
            F.b(u0.c.M(R.string.settings_privacy, c0576q), interfaceC1084a, null, c0576q, i5 & 112, 4);
            FillElement fillElement = androidx.compose.foundation.layout.c.f7870a;
            float f6 = 16;
            AbstractC0382h3.c(androidx.compose.foundation.layout.a.g(fillElement, f6), null, null, null, null, AbstractC1590c.l, c0576q, 196614, 30);
            int i11 = 0;
            F.k(u0.c.M(R.string.backup, c0576q), c0576q, 0);
            c0576q.X(1396496879);
            boolean h6 = c0576q.h(N);
            Object M10 = c0576q.M();
            if (h6 || M10 == obj2) {
                M10 = new C1610m(N, i11);
                c0576q.h0(M10);
            }
            c0576q.q(false);
            AbstractC0382h3.b((InterfaceC1084a) M10, androidx.compose.foundation.layout.a.i(fillElement, f6, 0.0f, 2), false, null, null, null, null, null, null, AbstractC1590c.f13845m, c0576q, 805306416, 508);
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 8));
            c0576q.X(1396504128);
            boolean h7 = c0576q.h(N4);
            Object M11 = c0576q.M();
            if (h7 || M11 == obj2) {
                M11 = new C1610m(N4, 1);
                c0576q.h0(M11);
            }
            c0576q.q(false);
            AbstractC0382h3.i((InterfaceC1084a) M11, androidx.compose.foundation.layout.a.i(fillElement, f6, 0.0f, 2), false, null, null, null, null, null, null, AbstractC1590c.f13846n, c0576q, 805306416, 508);
            int i12 = 0;
            F.k(u0.c.M(R.string.delete_data, c0576q), c0576q, 0);
            j0 j0Var = P.E.f4018a;
            P.D a5 = P.E.a(((C0444s0) c0576q.k(AbstractC0456u0.f5388a)).f5331w, 0L, c0576q, 14);
            e0.q i13 = androidx.compose.foundation.layout.a.i(fillElement, f6, 0.0f, 2);
            c0576q.X(1396514328);
            Object M12 = c0576q.M();
            if (M12 == obj2) {
                M12 = new C1612n(z4, i12);
                c0576q.h0(M12);
            }
            c0576q.q(false);
            i6 = i4;
            AbstractC0382h3.b((InterfaceC1084a) M12, i13, false, null, a5, null, null, null, null, AbstractC1590c.f13847o, c0576q, 805306422, 492);
            AbstractC0431p4.b(u0.c.M(R.string.delete_all_data_desc, c0576q), androidx.compose.foundation.layout.a.g(nVar, f6), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(W4.f4642a)).l, c0576q, 48, 0, 65532);
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 24));
            i7 = 1;
            c0576q.q(true);
            if (((Boolean) z4.getValue()).booleanValue()) {
                c0576q.X(-1589869094);
                Object M13 = c0576q.M();
                if (M13 == obj2) {
                    M13 = new C1612n(z4, i7);
                    c0576q.h0(M13);
                }
                c0576q.q(false);
                AbstractC0382h3.a((InterfaceC1084a) M13, AbstractC0624f.b(-1249792045, new C1490h(q0Var, M7, z4, 3), c0576q), null, AbstractC0624f.b(149161557, new C1622s(z4, 0), c0576q), null, AbstractC1590c.f13850r, AbstractC1590c.f13851s, null, 0L, 0L, 0L, 0L, 0.0f, null, c0576q, 1772598, 0, 16276);
            }
        }
        C0571n0 u4 = c0576q.u();
        if (u4 != null) {
            u4.f6600d = new C1606k(q0Var, interfaceC1084a, i6, i7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v83, types: [java.lang.Object, java.time.ZonedDateTime] */
    public static final void l(final q0 q0Var, final InterfaceC1084a interfaceC1084a, C0576q c0576q, int i4) {
        int i5;
        Z z4;
        Z z5;
        Z z6;
        e0.q b4;
        e0.q b5;
        float f4;
        EnumC1367c enumC1367c;
        final Z z7;
        EnumC1367c enumC1367c2;
        T t4;
        e0.n nVar;
        Z z8;
        C0576q c0576q2;
        Z z9;
        T t5;
        int i6;
        boolean z10;
        LocalTime withMinute;
        Z z11;
        LocalDate now;
        Z z12;
        e0.q a4;
        e0.q a5;
        n3.i.f("onDone", interfaceC1084a);
        c0576q.Z(-812489544);
        if ((i4 & 6) == 0) {
            i5 = i4 | (c0576q.h(q0Var) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0576q.h(interfaceC1084a) ? 32 : 16;
        }
        int i7 = i5;
        if ((i7 & 19) == 18 && c0576q.D()) {
            c0576q.R();
        } else {
            final Context context = (Context) c0576q.k(AndroidCompositionLocals_androidKt.f8000b);
            Object M = c0576q.M();
            T t6 = C0568m.f6589a;
            if (M == t6) {
                C0589y c0589y = new C0589y(C0550d.z(c0576q));
                c0576q.h0(c0589y);
                M = c0589y;
            }
            final D3.e eVar = ((C0589y) M).f6716d;
            final Z o4 = AbstractC0509w.o(q0Var.f13234c, c0576q);
            final EnumC1367c F4 = F.F(c0576q);
            c0576q.X(-275224865);
            Object M4 = c0576q.M();
            if (M4 == t6) {
                Context applicationContext = context.getApplicationContext();
                n3.i.e("getApplicationContext(...)", applicationContext);
                M4 = new M(applicationContext);
                c0576q.h0(M4);
            }
            final M m4 = (M) M4;
            c0576q.t();
            Z o5 = AbstractC0509w.o(m4.d(), c0576q);
            Z o6 = AbstractC0509w.o(m4.c(), c0576q);
            Z o7 = AbstractC0509w.o(m4.b(), c0576q);
            c0576q.X(-275215923);
            Object M5 = c0576q.M();
            if (M5 == t6) {
                M5 = C0550d.M(null, T.f6538i);
                c0576q.h0(M5);
            }
            Z z13 = (Z) M5;
            c0576q.t();
            c0576q.X(-275213945);
            Object M6 = c0576q.M();
            if (M6 == t6) {
                M6 = C0550d.M(Boolean.FALSE, T.f6538i);
                c0576q.h0(M6);
            }
            final Z z14 = (Z) M6;
            c0576q.t();
            c0576q.X(-275212281);
            Object M7 = c0576q.M();
            if (M7 == t6) {
                M7 = C0550d.M(Boolean.FALSE, T.f6538i);
                c0576q.h0(M7);
            }
            Z z15 = (Z) M7;
            c0576q.t();
            c0576q.X(-275210609);
            Object M8 = c0576q.M();
            if (M8 == t6) {
                M8 = C0550d.M(null, T.f6538i);
                c0576q.h0(M8);
            }
            final Z z16 = (Z) M8;
            c0576q.t();
            c0576q.X(-275208650);
            Object M9 = c0576q.M();
            if (M9 == t6) {
                M9 = C0550d.M(null, T.f6538i);
                c0576q.h0(M9);
            }
            final Z z17 = (Z) M9;
            c0576q.t();
            c0576q.X(-275206347);
            Object M10 = c0576q.M();
            if (M10 == t6) {
                M10 = C0550d.M(EnumC1370f.f12264e, T.f6538i);
                c0576q.h0(M10);
            }
            final Z z18 = (Z) M10;
            c0576q.t();
            c0576q.X(-275204139);
            Object M11 = c0576q.M();
            if (M11 == t6) {
                M11 = C0550d.M(null, T.f6538i);
                c0576q.h0(M11);
            }
            final Z z19 = (Z) M11;
            c0576q.t();
            c0576q.X(-275202044);
            Object M12 = c0576q.M();
            if (M12 == t6) {
                M12 = C0550d.M("", T.f6538i);
                c0576q.h0(M12);
            }
            Z z20 = (Z) M12;
            c0576q.t();
            c0576q.X(-275200409);
            Object M13 = c0576q.M();
            if (M13 == t6) {
                M13 = C0550d.M(Boolean.FALSE, T.f6538i);
                c0576q.h0(M13);
            }
            Z z21 = (Z) M13;
            c0576q.t();
            c0576q.X(-275198649);
            Object M14 = c0576q.M();
            if (M14 == t6) {
                M14 = C0550d.M(Boolean.FALSE, T.f6538i);
                c0576q.h0(M14);
            }
            Z z22 = (Z) M14;
            c0576q.t();
            c0576q.X(-275196889);
            Object M15 = c0576q.M();
            if (M15 == t6) {
                M15 = C0550d.M(Boolean.FALSE, T.f6538i);
                c0576q.h0(M15);
            }
            Z z23 = (Z) M15;
            c0576q.t();
            c0576q.X(-275194873);
            Object M16 = c0576q.M();
            if (M16 == t6) {
                M16 = C0550d.M(Boolean.FALSE, T.f6538i);
                c0576q.h0(M16);
            }
            final Z z24 = (Z) M16;
            c0576q.t();
            final String M17 = u0.c.M(R.string.voice_memo_label, c0576q);
            final String M18 = u0.c.M(R.string.memo_error_mic, c0576q);
            final String M19 = u0.c.M(R.string.memo_error_short, c0576q);
            final String M20 = u0.c.M(R.string.error_past, c0576q);
            final String M21 = u0.c.M(R.string.memo_error_time, c0576q);
            final String M22 = u0.c.M(R.string.memo_saved, c0576q);
            final String M23 = u0.c.M(R.string.memo_say_time, c0576q);
            P1.F f5 = new P1.F(4);
            c0576q.X(-275159595);
            boolean h4 = c0576q.h(m4) | c0576q.h(eVar) | c0576q.f(o4) | c0576q.f(M18);
            Object M24 = c0576q.M();
            if (h4 || M24 == t6) {
                M24 = new T0(z16, z13, o4, z14, M18, m4, eVar);
                c0576q.h0(M24);
            }
            c0576q.t();
            C0817f N = P1.x.N(f5, (InterfaceC1086c) M24, c0576q, 0);
            P1.F f6 = new P1.F(5);
            c0576q.X(-275129401);
            boolean f7 = c0576q.f(o4) | c0576q.f(F4) | c0576q.f(M21);
            Object M25 = c0576q.M();
            if (f7 || M25 == t6) {
                M25 = new T0(F4, M21, o4, z17, z18, z19, z16);
                c0576q.h0(M25);
            }
            c0576q.t();
            final C0817f N4 = P1.x.N(f6, (InterfaceC1086c) M25, c0576q, 0);
            Z2.y yVar = Z2.y.f7513a;
            c0576q.X(-275089580);
            boolean h5 = c0576q.h(context) | c0576q.h(m4) | c0576q.h(eVar) | c0576q.f(o4) | c0576q.f(M18) | c0576q.h(N);
            Object M26 = c0576q.M();
            if (h5 || M26 == t6) {
                M26 = new X0(context, N, m4, eVar, M18, z16, z13, o4, z14, null);
                c0576q.h0(M26);
            }
            c0576q.t();
            C0550d.e(c0576q, yVar, (InterfaceC1088e) M26);
            p2.b bVar = (p2.b) o4.getValue();
            EnumC1365a enumC1365a = bVar != null ? bVar.k : null;
            c0576q.X(-275080605);
            boolean f8 = c0576q.f(o4);
            Object M27 = c0576q.M();
            if (f8 || M27 == t6) {
                M27 = new Y0(z19, o4, null);
                c0576q.h0(M27);
            }
            c0576q.t();
            C0550d.e(c0576q, enumC1365a, (InterfaceC1088e) M27);
            Boolean bool = (Boolean) o7.getValue();
            bool.getClass();
            c0576q.X(-275077578);
            boolean f9 = c0576q.f(o7) | c0576q.h(m4) | c0576q.f(M19);
            Object M28 = c0576q.M();
            if (f9 || M28 == t6) {
                M28 = new Z0(o7, z14, m4, M19, z16, z13, null);
                c0576q.h0(M28);
            }
            c0576q.t();
            C0550d.e(c0576q, bool, (InterfaceC1088e) M28);
            c0576q.X(-275074951);
            boolean h6 = c0576q.h(m4);
            Object M29 = c0576q.M();
            if (h6 || M29 == t6) {
                z4 = z15;
                z5 = z13;
                M29 = new C1608l(m4, z4, z5, 4);
                c0576q.h0(M29);
            } else {
                z4 = z15;
                z5 = z13;
            }
            c0576q.t();
            C0550d.d(yVar, (InterfaceC1086c) M29, c0576q);
            c0576q.X(-275065398);
            File file = (File) z5.getValue();
            e0.h hVar = e0.b.f9527m;
            e0.n nVar2 = e0.n.f9545a;
            if (file == null) {
                e0.q a6 = androidx.compose.foundation.a.a(androidx.compose.foundation.layout.c.c(nVar2), x2.b.b(c0576q));
                A0.G e4 = AbstractC0024s.e(e0.b.f9521d, false);
                int G4 = C0550d.G(c0576q);
                InterfaceC0563j0 z25 = c0576q.z();
                e0.q d4 = e0.a.d(c0576q, a6);
                InterfaceC0104k.f1025b.getClass();
                C0102i a7 = C0103j.a();
                c0576q.b0();
                if (c0576q.C()) {
                    c0576q.l(a7);
                } else {
                    c0576q.k0();
                }
                C0550d.U(c0576q, e4, C0103j.c());
                C0550d.U(c0576q, z25, C0103j.e());
                C0101h b6 = C0103j.b();
                if (c0576q.C() || !n3.i.a(c0576q.M(), Integer.valueOf(G4))) {
                    f.e.k(G4, c0576q, G4, b6);
                }
                C0550d.U(c0576q, d4, C0103j.d());
                float f10 = 24;
                e0.q g = androidx.compose.foundation.layout.a.g(e0.a.b(androidx.compose.foundation.layout.c.c(nVar2), new A.T(3, 4)), f10);
                C0030y a8 = AbstractC0028w.a(AbstractC0020n.f147c, e0.b.f9531q, c0576q, 48);
                int G5 = C0550d.G(c0576q);
                InterfaceC0563j0 z26 = c0576q.z();
                e0.q d5 = e0.a.d(c0576q, g);
                C0102i a9 = C0103j.a();
                c0576q.b0();
                if (c0576q.C()) {
                    c0576q.l(a9);
                } else {
                    c0576q.k0();
                }
                C0550d.U(c0576q, a8, C0103j.c());
                C0550d.U(c0576q, z26, C0103j.e());
                C0101h b7 = C0103j.b();
                if (c0576q.C() || !n3.i.a(c0576q.M(), Integer.valueOf(G5))) {
                    f.e.k(G5, c0576q, G5, b7);
                }
                C0550d.U(c0576q, d5, C0103j.d());
                e0.q d6 = androidx.compose.foundation.layout.c.d(nVar2);
                A.p0 b8 = n0.b(AbstractC0020n.f145a, hVar, c0576q, 0);
                int G6 = C0550d.G(c0576q);
                InterfaceC0563j0 z27 = c0576q.z();
                e0.q d7 = e0.a.d(c0576q, d6);
                C0102i a10 = C0103j.a();
                c0576q.b0();
                if (c0576q.C()) {
                    c0576q.l(a10);
                } else {
                    c0576q.k0();
                }
                C0550d.U(c0576q, b8, C0103j.c());
                C0550d.U(c0576q, z27, C0103j.e());
                C0101h b9 = C0103j.b();
                if (c0576q.C() || !n3.i.a(c0576q.M(), Integer.valueOf(G6))) {
                    f.e.k(G6, c0576q, G6, b9);
                }
                C0550d.U(c0576q, d7, C0103j.d());
                c0576q.X(540597345);
                boolean h7 = c0576q.h(m4) | ((i7 & 112) == 32);
                Object M30 = c0576q.M();
                if (h7 || M30 == t6) {
                    M30 = new M3.k(m4, 20, interfaceC1084a);
                    c0576q.h0(M30);
                }
                c0576q.t();
                final Z z28 = z5;
                AbstractC0382h3.h((InterfaceC1084a) M30, null, false, null, null, AbstractC1604j.f14029a, c0576q, 196608, 30);
                c0576q.s();
                a4 = C0031z.f209a.a(true);
                AbstractC0008e.a(c0576q, a4);
                String M31 = u0.c.M(s(z14) ? R.string.memo_recording_title : R.string.memo_ready_title, c0576q);
                S0 s02 = W4.f4642a;
                L0.J j2 = ((V4) c0576q.k(s02)).f4617f;
                int i8 = C1048t.f10585h;
                AbstractC0431p4.b(M31, null, AbstractC1018J.u(), 0L, null, null, null, 0L, null, new W0.i(3), 0L, 0, false, 0, 0, null, j2, c0576q, Function.USE_VARARGS, 0, 65018);
                AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar2, 6));
                AbstractC0431p4.b(u0.c.M(R.string.memo_recording_hint, c0576q), null, C1048t.b(AbstractC1018J.u(), 0.85f), 0L, null, null, null, 0L, null, new W0.i(3), 0L, 0, false, 0, 0, null, ((V4) c0576q.k(s02)).f4620j, c0576q, Function.USE_VARARGS, 0, 65018);
                AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar2, f10));
                c0576q.X(901134267);
                boolean h8 = c0576q.h(m4) | c0576q.f(M19) | c0576q.h(eVar) | c0576q.f(o4) | c0576q.f(M18);
                Object M32 = c0576q.M();
                if (h8 || M32 == t6) {
                    M32 = new InterfaceC1084a() { // from class: w2.W0
                        @Override // m3.InterfaceC1084a
                        public final Object b() {
                            S.Z z29 = S.Z.this;
                            boolean booleanValue = ((Boolean) z29.getValue()).booleanValue();
                            y2.M m5 = m4;
                            S.Z z30 = z28;
                            S.Z z31 = z16;
                            if (booleanValue) {
                                AbstractC1305d.u(m5, M19, z29, z31, z30);
                            } else {
                                AbstractC1305d.t(m5, eVar, M18, z31, z30, o4, z29);
                            }
                            return Z2.y.f7513a;
                        }
                    };
                    c0576q.h0(M32);
                }
                InterfaceC1084a interfaceC1084a2 = (InterfaceC1084a) M32;
                c0576q.t();
                p.i(interfaceC1084a2, u0.c.M(s(z14) ? R.string.stop : R.string.memo_start, c0576q), 140, s(z14), ((Number) o5.getValue()).floatValue(), s(z14) ? AbstractC1226a.z() : u0.c.x(), 0L, 0L, 0L, c0576q, Function.USE_VARARGS, 448);
                AbstractC0431p4.b(J(p(o6)), null, AbstractC1018J.u(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(s02)).a(), c0576q, Function.USE_VARARGS, 0, 65530);
                float f11 = 12;
                AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar2, f11));
                p.j(((Number) o5.getValue()).floatValue(), s(z14), AbstractC1018J.u(), androidx.compose.foundation.layout.a.i(androidx.compose.foundation.layout.c.e(androidx.compose.foundation.layout.c.d(nVar2), 48), f10, 0.0f, 2), c0576q, 3456);
                String str = (String) z16.getValue();
                c0576q.X(901154572);
                if (str != null) {
                    AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar2, f11));
                    AbstractC0431p4.b(str, null, AbstractC1018J.d(4294957780L), 0L, null, null, null, 0L, null, new W0.i(3), 0L, 0, false, 0, 0, null, null, c0576q, Function.USE_VARARGS, 0, 130554);
                }
                c0576q.t();
                a5 = C0031z.f209a.a(true);
                AbstractC0008e.a(c0576q, a5);
                c0576q.X(901160587);
                if (s(z14)) {
                    j0 j0Var = P.E.f4018a;
                    P.D a11 = P.E.a(AbstractC1018J.u(), ((C0444s0) c0576q.k(AbstractC0456u0.f5388a)).f5311a, c0576q, 12);
                    e0.q e5 = androidx.compose.foundation.layout.c.e(androidx.compose.foundation.layout.c.d(nVar2), 56);
                    c0576q.X(901162326);
                    boolean h9 = c0576q.h(m4) | c0576q.f(M19);
                    Object M33 = c0576q.M();
                    if (h9 || M33 == t6) {
                        M33 = new C1570J(m4, M19, z14, z16, z28);
                        c0576q.h0(M33);
                    }
                    c0576q.t();
                    AbstractC0382h3.b((InterfaceC1084a) M33, e5, false, null, a11, null, null, null, null, AbstractC1604j.f14030b, c0576q, 805306416, 492);
                    p2.b bVar2 = (p2.b) o4.getValue();
                    if (bVar2 != null && bVar2.c()) {
                        AbstractC0431p4.b(u0.c.M(R.string.memo_autostop_hint, c0576q), androidx.compose.foundation.layout.a.k(nVar2, 0.0f, 8, 0.0f, 0.0f, 13), C1048t.b(AbstractC1018J.u(), 0.75f), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(s02)).b(), c0576q, 432, 0, 65528);
                    }
                }
                c0576q.t();
                c0576q.s();
                c0576q.s();
                c0576q.t();
                C0571n0 u4 = c0576q.u();
                if (u4 != null) {
                    u4.f(new C1606k(q0Var, interfaceC1084a, i4, 6));
                    return;
                }
                return;
            }
            Z z29 = z5;
            c0576q.t();
            final File file2 = (File) z29.getValue();
            n3.i.c(file2);
            c0576q.X(-274975877);
            boolean f12 = c0576q.f(file2);
            Object M34 = c0576q.M();
            if (f12 || M34 == t6) {
                String absolutePath = file2.getAbsolutePath();
                n3.i.e("getAbsolutePath(...)", absolutePath);
                M34 = Long.valueOf(AbstractC1300a.A(absolutePath));
                c0576q.h0(M34);
            }
            long longValue = ((Number) M34).longValue();
            c0576q.t();
            float f13 = 18;
            e0.q g4 = androidx.compose.foundation.layout.a.g(F.G(androidx.compose.foundation.layout.c.c(nVar2), F.A(c0576q)), f13);
            C0030y a12 = AbstractC0028w.a(AbstractC0020n.f147c, e0.b.f9530p, c0576q, 0);
            int G7 = C0550d.G(c0576q);
            InterfaceC0563j0 z30 = c0576q.z();
            e0.q d8 = e0.a.d(c0576q, g4);
            InterfaceC0104k.f1025b.getClass();
            final Z z31 = z4;
            C0102i a13 = C0103j.a();
            c0576q.b0();
            if (c0576q.C()) {
                c0576q.l(a13);
            } else {
                c0576q.k0();
            }
            C0550d.U(c0576q, a12, C0103j.c());
            C0550d.U(c0576q, z30, C0103j.e());
            C0101h b10 = C0103j.b();
            if (c0576q.C() || !n3.i.a(c0576q.M(), Integer.valueOf(G7))) {
                f.e.k(G7, c0576q, G7, b10);
            }
            C0550d.U(c0576q, d8, C0103j.d());
            A.p0 b11 = n0.b(AbstractC0020n.f145a, e0.b.f9528n, c0576q, 48);
            int G8 = C0550d.G(c0576q);
            InterfaceC0563j0 z32 = c0576q.z();
            e0.q d9 = e0.a.d(c0576q, nVar2);
            C0102i a14 = C0103j.a();
            c0576q.b0();
            if (c0576q.C()) {
                c0576q.l(a14);
            } else {
                c0576q.k0();
            }
            C0550d.U(c0576q, b11, C0103j.c());
            C0550d.U(c0576q, z32, C0103j.e());
            C0101h b12 = C0103j.b();
            if (c0576q.C() || !n3.i.a(c0576q.M(), Integer.valueOf(G8))) {
                f.e.k(G8, c0576q, G8, b12);
            }
            C0550d.U(c0576q, d9, C0103j.d());
            AbstractC0382h3.h(interfaceC1084a, null, false, null, null, AbstractC1604j.f14031c, c0576q, ((i7 >> 3) & 14) | 196608, 30);
            AbstractC0431p4.b(u0.c.M(R.string.voice_memo_label, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0382h3.r(c0576q).g, c0576q, 0, 0, 65534);
            c0576q.s();
            AbstractC0382h3.c(androidx.compose.foundation.layout.c.d(nVar2), null, AbstractC0382h3.l(AbstractC0382h3.p(c0576q).f5318h, c0576q), null, null, AbstractC0624f.b(-848888672, new d1(eVar, file2, m4, o4, M18, z21, longValue, z16, z29, z14), c0576q), c0576q, 196614, 26);
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar2, 20));
            AbstractC0431p4.b(u0.c.M(R.string.memo_when_title, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0382h3.r(c0576q).f4617f, c0576q, 0, 0, 65534);
            float f14 = 10;
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar2, f14));
            LocalDateTime withNano = LocalDateTime.now().withSecond(0).withNano(0);
            LocalDateTime atTime = withNano.toLocalDate().atTime(20, 0);
            if (!atTime.isAfter(withNano)) {
                atTime = atTime.plusDays(1L);
            }
            float f15 = 8;
            O.a(null, AbstractC0020n.g(f15), null, 0, 0, null, AbstractC0624f.b(2144756115, new C1489g(AbstractC0645n.f0(P1.x.U(u0.c.M(R.string.quick_10min, c0576q), withNano.plusMinutes(10L)), P1.x.U(u0.c.M(R.string.quick_30min, c0576q), withNano.plusMinutes(30L)), P1.x.U(u0.c.M(R.string.quick_1h, c0576q), withNano.plusHours(1L)), P1.x.U(u0.c.M(R.string.quick_tonight, c0576q), atTime), P1.x.U(u0.c.M(R.string.quick_tomorrow, c0576q), withNano.toLocalDate().plusDays(1L).atTime(8, 0))), z17, z16, 5), c0576q), c0576q, 1572912, 61);
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar2, f14));
            A.p0 b13 = n0.b(AbstractC0020n.g(f15), hVar, c0576q, 6);
            int G9 = C0550d.G(c0576q);
            InterfaceC0563j0 z33 = c0576q.z();
            e0.q d10 = e0.a.d(c0576q, nVar2);
            C0102i a15 = C0103j.a();
            c0576q.b0();
            if (c0576q.C()) {
                c0576q.l(a15);
            } else {
                c0576q.k0();
            }
            C0550d.U(c0576q, b13, C0103j.c());
            C0550d.U(c0576q, z33, C0103j.e());
            C0101h b14 = C0103j.b();
            if (c0576q.C() || !n3.i.a(c0576q.M(), Integer.valueOf(G9))) {
                f.e.k(G9, c0576q, G9, b14);
            }
            C0550d.U(c0576q, d10, C0103j.d());
            r0 r0Var = r0.f169a;
            c0576q.X(901285046);
            Object M35 = c0576q.M();
            if (M35 == t6) {
                z6 = z22;
                M35 = new C1612n(z6, 23);
                c0576q.h0(M35);
            } else {
                z6 = z22;
            }
            c0576q.t();
            b4 = r0Var.b(nVar2, true);
            Z z34 = z6;
            AbstractC0382h3.i((InterfaceC1084a) M35, b4, false, null, null, null, null, null, null, AbstractC0624f.b(-1688533189, new C1569I(z17, 7), c0576q), c0576q, 805306374, 508);
            c0576q.X(901294902);
            Object M36 = c0576q.M();
            if (M36 == t6) {
                M36 = new C1612n(z23, 24);
                c0576q.h0(M36);
            }
            c0576q.t();
            b5 = r0Var.b(nVar2, true);
            AbstractC0382h3.i((InterfaceC1084a) M36, b5, false, null, null, null, null, null, null, AbstractC0624f.b(-379818510, new C1569I(z17, 8), c0576q), c0576q, 805306374, 508);
            c0576q.s();
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar2, f15));
            boolean z35 = !((Boolean) z24.getValue()).booleanValue();
            e0.q d11 = androidx.compose.foundation.layout.c.d(nVar2);
            c0576q.X(755026353);
            boolean f16 = c0576q.f(o4) | c0576q.h(context) | c0576q.f(M23) | c0576q.h(N4) | c0576q.f(M21) | c0576q.h(eVar) | c0576q.f(F4);
            Object M37 = c0576q.M();
            if (f16 || M37 == t6) {
                M37 = new InterfaceC1084a() { // from class: w2.U0
                    @Override // m3.InterfaceC1084a
                    public final Object b() {
                        String str2;
                        C0817f c0817f = N4;
                        S.Z z36 = o4;
                        p2.b bVar3 = (p2.b) z36.getValue();
                        if (bVar3 != null) {
                            Context context2 = context;
                            C1753t c4 = O3.b.H(context2).c();
                            p2.d dVar = bVar3.f11500d;
                            EnumC1367c enumC1367c3 = bVar3.f11498b;
                            InterfaceC1755v A4 = r2.p.A(context2, c4, dVar, enumC1367c3);
                            String str3 = M21;
                            S.Z z37 = z16;
                            if (A4 == null) {
                                Intent putExtra = new Intent("android.speech.action.RECOGNIZE_SPEECH").putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
                                int ordinal = enumC1367c3.ordinal();
                                if (ordinal == 0) {
                                    str2 = "en-US";
                                } else if (ordinal == 1) {
                                    str2 = "fr-FR";
                                } else {
                                    if (ordinal != 2) {
                                        throw new D3.z();
                                    }
                                    str2 = "ar";
                                }
                                Intent putExtra2 = putExtra.putExtra("android.speech.extra.LANGUAGE", str2).putExtra("android.speech.extra.PROMPT", M23);
                                n3.i.e("putExtra(...)", putExtra2);
                                try {
                                    c0817f.W(putExtra2);
                                } catch (ActivityNotFoundException unused) {
                                    z37.setValue(str3);
                                }
                            } else {
                                AbstractC1785z.s(eVar, null, null, new e1(A4, bVar3, str3, z24, F4, z36, z17, z18, z19, z37, null), 3);
                            }
                        }
                        return Z2.y.f7513a;
                    }
                };
                c0576q.h0(M37);
            }
            c0576q.t();
            AbstractC0382h3.f((InterfaceC1084a) M37, d11, z35, null, null, null, null, null, null, AbstractC0624f.b(-1207935360, new C1569I(z24, 9), c0576q), c0576q, 805306416, 504);
            LocalDateTime localDateTime = (LocalDateTime) z17.getValue();
            c0576q.X(755035907);
            if (localDateTime == null) {
                f4 = f14;
                enumC1367c = F4;
            } else {
                f4 = f14;
                AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar2, f4));
                ?? atZone = localDateTime.atZone(ZoneId.systemDefault());
                n3.i.e("atZone(...)", atZone);
                C1369e c1369e = new C1369e(n(z18), 0, 0, 0, 14);
                ZonedDateTime now2 = ZonedDateTime.now();
                n3.i.e("now(...)", now2);
                enumC1367c = F4;
                AbstractC0431p4.b(AbstractC1300a.P(atZone, c1369e, enumC1367c, now2), null, AbstractC0382h3.p(c0576q).f5311a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0382h3.r(c0576q).f4618h, c0576q, 0, 0, 65530);
            }
            c0576q.t();
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar2, f13));
            AbstractC0431p4.b(u0.c.M(R.string.repeat, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0382h3.r(c0576q).f4619i, c0576q, 0, 0, 65534);
            O.a(null, AbstractC0020n.g(f15), null, 0, 0, null, AbstractC0624f.b(-346668662, new C1569I(z18, 10), c0576q), c0576q, 1572912, 61);
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar2, f4));
            AbstractC0431p4.b(u0.c.M(R.string.delivery_mode, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0382h3.r(c0576q).f4619i, c0576q, 0, 0, 65534);
            O.a(null, AbstractC0020n.g(f15), null, 0, 0, null, AbstractC0624f.b(2134505931, new C1569I(z19, 11), c0576q), c0576q, 1572912, 61);
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar2, f4));
            String o8 = o(z20);
            e0.q d12 = androidx.compose.foundation.layout.c.d(nVar2);
            c0576q.X(755080722);
            Object M38 = c0576q.M();
            if (M38 == t6) {
                z7 = z20;
                M38 = new C1626u(z7, 6);
                c0576q.h0(M38);
            } else {
                z7 = z20;
            }
            c0576q.t();
            S2.b(o8, (InterfaceC1086c) M38, d12, false, false, null, AbstractC1604j.f14033e, AbstractC0624f.b(-356213273, new H(M17, 11), c0576q), null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, null, c0576q, 14156208, 12582912, 0, 8257336);
            String str2 = (String) z16.getValue();
            c0576q.X(755087420);
            if (str2 != null) {
                AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar2, f15));
                AbstractC0431p4.b(str2, null, AbstractC0382h3.p(c0576q).f5331w, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q, 0, 0, 131066);
            }
            c0576q.t();
            AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar2, 16));
            boolean z36 = ((LocalDateTime) z17.getValue()) != null;
            e0.q e6 = androidx.compose.foundation.layout.c.e(androidx.compose.foundation.layout.c.d(nVar2), 56);
            c0576q.X(755094995);
            boolean h10 = c0576q.h(eVar) | c0576q.h(q0Var) | c0576q.h(file2) | c0576q.f(M17) | c0576q.f(o4) | c0576q.f(enumC1367c) | c0576q.f(M22) | ((i7 & 112) == 32) | c0576q.f(M20);
            Object M39 = c0576q.M();
            if (h10 || M39 == t6) {
                final EnumC1367c enumC1367c3 = enumC1367c;
                enumC1367c2 = enumC1367c;
                t4 = t6;
                nVar = nVar2;
                z8 = z17;
                InterfaceC1084a interfaceC1084a3 = new InterfaceC1084a() { // from class: w2.V0
                    @Override // m3.InterfaceC1084a
                    public final Object b() {
                        LocalDateTime localDateTime2 = (LocalDateTime) z17.getValue();
                        if (localDateTime2 != null) {
                            AbstractC1785z.s(InterfaceC1783x.this, null, null, new a1(localDateTime2, q0Var, file2, enumC1367c3, M22, interfaceC1084a, M20, z18, z7, M17, z19, o4, z31, z16, null), 3);
                        }
                        return Z2.y.f7513a;
                    }
                };
                c0576q2 = c0576q;
                c0576q2.h0(interfaceC1084a3);
                M39 = interfaceC1084a3;
            } else {
                enumC1367c2 = enumC1367c;
                t4 = t6;
                nVar = nVar2;
                z8 = z17;
                c0576q2 = c0576q;
            }
            c0576q.t();
            AbstractC0382h3.b((InterfaceC1084a) M39, e6, z36, null, null, null, null, null, null, AbstractC1604j.f14034f, c0576q, 805306416, 504);
            AbstractC0008e.a(c0576q2, androidx.compose.foundation.layout.c.e(nVar, 24));
            c0576q.s();
            c0576q2.X(-274748102);
            if (q(z34)) {
                LocalDateTime localDateTime2 = (LocalDateTime) z8.getValue();
                if (localDateTime2 == null || (now = localDateTime2.toLocalDate()) == null) {
                    now = LocalDate.now();
                }
                C0469w1 o9 = AbstractC0463v1.o(Long.valueOf(now.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()), c0576q2);
                c0576q2.X(-274740359);
                Object M40 = c0576q.M();
                t5 = t4;
                if (M40 == t5) {
                    z12 = z34;
                    M40 = new C1612n(z12, 25);
                    c0576q2.h0(M40);
                } else {
                    z12 = z34;
                }
                c0576q.t();
                z9 = z8;
                i6 = 1;
                P0.a((InterfaceC1084a) M40, AbstractC0624f.b(448942876, new C1601h0(o9, z9, z12, i6), c0576q2), null, AbstractC0624f.b(292962334, new C1622s(z12, 11), c0576q2), null, 0.0f, null, null, AbstractC0624f.b(-2077190093, new C1603i0(o9, i6), c0576q2), c0576q, 100666422);
            } else {
                z9 = z8;
                t5 = t4;
                i6 = 1;
            }
            c0576q.t();
            if (r(z23)) {
                LocalDateTime localDateTime3 = (LocalDateTime) z9.getValue();
                if (localDateTime3 == null || (withMinute = localDateTime3.toLocalTime()) == null) {
                    z10 = false;
                    withMinute = LocalTime.now().plusHours(1L).withMinute(0);
                } else {
                    z10 = false;
                }
                int hour = withMinute.getHour();
                int minute = withMinute.getMinute();
                boolean z37 = z10;
                if (enumC1367c2 != EnumC1367c.f12251f) {
                    z37 = i6;
                }
                R4 t7 = P4.t(hour, minute, c0576q2, z37);
                c0576q2.X(-274712455);
                Object M41 = c0576q.M();
                if (M41 == t5) {
                    z11 = z23;
                    M41 = new C1612n(z11, 26);
                    c0576q2.h0(M41);
                } else {
                    z11 = z23;
                }
                c0576q.t();
                AbstractC0382h3.a((InterfaceC1084a) M41, AbstractC0624f.b(-549387005, new C1607k0(t7, z9, z11, i6), c0576q2), null, AbstractC0624f.b(-131498303, new C1622s(z11, 12), c0576q2), null, null, AbstractC0624f.b(-1652148898, new C1583X(t7, i6), c0576q2), null, 0L, 0L, 0L, 0L, 0.0f, null, c0576q, 1575990, 0, 16308);
            }
        }
        C0571n0 u5 = c0576q.u();
        if (u5 != null) {
            u5.f(new C1606k(q0Var, interfaceC1084a, i4, 7));
        }
    }

    /* JADX WARN: Type inference failed for: r8v4, types: [java.time.ZonedDateTime] */
    public static final void m(EnumC1367c enumC1367c, String str, Z z4, Z z5, Z z6, Z z7, Z z8, String str2) {
        EnumC1367c enumC1367c2;
        if (str2 == null || v3.n.a0(str2)) {
            return;
        }
        p2.b bVar = (p2.b) z4.getValue();
        EnumC1367c enumC1367c3 = (bVar == null || (enumC1367c2 = bVar.f11498b) == null) ? enumC1367c : enumC1367c2;
        v3.l lVar = C1434o.f12783a;
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        n3.i.e("toLowerCase(...)", lowerCase);
        C1433n d4 = C1434o.d(str2, C1434o.b(lowerCase, enumC1367c3));
        ZonedDateTime now = ZonedDateTime.now();
        n3.i.e("now(...)", now);
        p2.b bVar2 = (p2.b) z4.getValue();
        Y a4 = c0.a(d4.f12777a, d4.f12778b, enumC1367c3, now, bVar2 != null ? bVar2.d() : new P(null, null, null, null), null);
        if (!(a4 instanceof u2.X)) {
            z8.setValue(str + " (“" + str2 + "”)");
            return;
        }
        z5.setValue(((u2.X) a4).f12706a.withZoneSameInstant(ZoneId.systemDefault()).toLocalDateTime());
        C1369e c1369e = d4.f12778b;
        if (c1369e.b()) {
            z6.setValue(c1369e.f12259a);
        }
        EnumC1365a enumC1365a = d4.f12779c;
        if (enumC1365a != null) {
            z7.setValue(enumC1365a);
        }
        z8.setValue(null);
    }

    public static final EnumC1370f n(Z z4) {
        return (EnumC1370f) z4.getValue();
    }

    public static final String o(Z z4) {
        return (String) z4.getValue();
    }

    public static final long p(Z z4) {
        return ((Number) z4.getValue()).longValue();
    }

    public static final boolean q(Z z4) {
        return ((Boolean) z4.getValue()).booleanValue();
    }

    public static final boolean r(Z z4) {
        return ((Boolean) z4.getValue()).booleanValue();
    }

    public static final boolean s(Z z4) {
        return ((Boolean) z4.getValue()).booleanValue();
    }

    public static final void t(M m4, InterfaceC1783x interfaceC1783x, String str, Z z4, Z z5, R0 r02, Z z6) {
        z4.setValue(null);
        File file = (File) z5.getValue();
        if (file != null) {
            file.delete();
        }
        z5.setValue(null);
        a0 a0Var = WakeWordService.l;
        Boolean bool = Boolean.TRUE;
        a0Var.getClass();
        a0Var.l(null, bool);
        try {
            p2.b bVar = (p2.b) r02.getValue();
            m4.e(interfaceC1783x, bVar != null ? bVar.f11495I : true);
            z6.setValue(bool);
        } catch (Exception unused) {
            a0 a0Var2 = WakeWordService.l;
            Boolean bool2 = Boolean.FALSE;
            a0Var2.getClass();
            a0Var2.l(null, bool2);
            z4.setValue(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void u(y2.M r7, java.lang.String r8, S.Z r9, S.Z r10, S.Z r11) {
        /*
            y3.q0 r0 = r7.f14592d
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            r7.f14592d = r1
            android.media.MediaRecorder r0 = r7.f14590b
            if (r0 != 0) goto L10
        Le:
            r2 = r1
            goto L5d
        L10:
            r7.f14590b = r1
            java.io.File r2 = r7.f14591c
            r0.stop()     // Catch: java.lang.Throwable -> L1a
            Z2.y r3 = Z2.y.f7513a     // Catch: java.lang.Throwable -> L1a
            goto L1f
        L1a:
            r3 = move-exception
            Z2.k r3 = P1.AbstractC0509w.t(r3)
        L1f:
            boolean r3 = r3 instanceof Z2.k
            r0.release()     // Catch: java.lang.Throwable -> L25
            goto L29
        L25:
            r0 = move-exception
            P1.AbstractC0509w.t(r0)
        L29:
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            B3.a0 r4 = r7.f14594f
            r4.getClass()
            r4.l(r1, r0)
            if (r3 != 0) goto L57
            if (r2 == 0) goto L57
            boolean r0 = r2.exists()
            if (r0 == 0) goto L57
            long r3 = r2.length()
            r5 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 < 0) goto L57
            long r3 = java.lang.System.currentTimeMillis()
            long r5 = r7.f14593e
            long r3 = r3 - r5
            r5 = 600(0x258, double:2.964E-321)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 >= 0) goto L5d
        L57:
            if (r2 == 0) goto Le
            r2.delete()
            goto Le
        L5d:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r9.setValue(r7)
            B3.a0 r9 = com.ami.assistant.voice.WakeWordService.l
            r9.getClass()
            r9.l(r1, r7)
            if (r2 != 0) goto L70
            r10.setValue(r8)
            goto L73
        L70:
            r11.setValue(r2)
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.AbstractC1305d.u(y2.M, java.lang.String, S.Z, S.Z, S.Z):void");
    }

    public static final void v(int i4, String str) {
        if (str.charAt(i4) == '-') {
            return;
        }
        throw new IllegalArgumentException(("Expected '-' (hyphen) at index 8, but was " + str.charAt(i4)).toString());
    }

    public static final void w(long j2, byte[] bArr, int i4, int i5) {
        int i6 = (i5 * 2) + i4;
        for (int i7 = 0; i7 < i5; i7++) {
            int i8 = v3.d.f13292a[(int) (255 & j2)];
            bArr[i6 - 1] = (byte) i8;
            i6 -= 2;
            bArr[i6] = (byte) (i8 >> 8);
            j2 >>= 8;
        }
    }

    public static final Bundle x(Z2.i... iVarArr) {
        Bundle bundle = new Bundle(iVarArr.length);
        for (Z2.i iVar : iVarArr) {
            String str = (String) iVar.f7492d;
            Object obj = iVar.f7493e;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                n3.i.c(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                AbstractC1312a.a(bundle, str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                AbstractC1312a.b(bundle, str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static void y(String str, boolean z4) {
        if (!z4) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void z(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
    }

    @Override // w1.X
    public void b() {
    }

    @Override // w1.X
    public void c() {
    }
}
