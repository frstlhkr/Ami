package w2;

import A.AbstractC0008e;
import A.AbstractC0020n;
import A.AbstractC0028w;
import A.C0030y;
import A.C0031z;
import C0.C0101h;
import C0.C0102i;
import C0.C0103j;
import C0.InterfaceC0104k;
import P.AbstractC0431p4;
import P.AbstractC0456u0;
import P.C0444s0;
import P.V4;
import P.W4;
import P.Z1;
import S.C0550d;
import S.C0576q;
import S.InterfaceC0563j0;
import com.ami.assistant.R;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import l0.C1025Q;
import l0.C1048t;
import m3.InterfaceC1089f;
import p3.AbstractC1226a;
import r0.AbstractC1270A;
import r0.C1277d;
import r0.C1278e;

/* renamed from: w2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1596f implements InterfaceC1089f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13942d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1596f f13923e = new C1596f(0);

    /* renamed from: f, reason: collision with root package name */
    public static final C1596f f13924f = new C1596f(1);
    public static final C1596f g = new C1596f(2);

    /* renamed from: h, reason: collision with root package name */
    public static final C1596f f13925h = new C1596f(3);

    /* renamed from: i, reason: collision with root package name */
    public static final C1596f f13926i = new C1596f(4);

    /* renamed from: j, reason: collision with root package name */
    public static final C1596f f13927j = new C1596f(5);
    public static final C1596f k = new C1596f(6);
    public static final C1596f l = new C1596f(7);

    /* renamed from: m, reason: collision with root package name */
    public static final C1596f f13928m = new C1596f(8);

    /* renamed from: n, reason: collision with root package name */
    public static final C1596f f13929n = new C1596f(9);

    /* renamed from: o, reason: collision with root package name */
    public static final C1596f f13930o = new C1596f(10);

    /* renamed from: p, reason: collision with root package name */
    public static final C1596f f13931p = new C1596f(11);

    /* renamed from: q, reason: collision with root package name */
    public static final C1596f f13932q = new C1596f(12);

    /* renamed from: r, reason: collision with root package name */
    public static final C1596f f13933r = new C1596f(13);

    /* renamed from: s, reason: collision with root package name */
    public static final C1596f f13934s = new C1596f(14);

    /* renamed from: t, reason: collision with root package name */
    public static final C1596f f13935t = new C1596f(15);

    /* renamed from: u, reason: collision with root package name */
    public static final C1596f f13936u = new C1596f(16);

    /* renamed from: v, reason: collision with root package name */
    public static final C1596f f13937v = new C1596f(17);

    /* renamed from: w, reason: collision with root package name */
    public static final C1596f f13938w = new C1596f(18);

    /* renamed from: x, reason: collision with root package name */
    public static final C1596f f13939x = new C1596f(19);

    /* renamed from: y, reason: collision with root package name */
    public static final C1596f f13940y = new C1596f(20);

    /* renamed from: z, reason: collision with root package name */
    public static final C1596f f13941z = new C1596f(21);

    /* renamed from: A, reason: collision with root package name */
    public static final C1596f f13915A = new C1596f(22);

    /* renamed from: B, reason: collision with root package name */
    public static final C1596f f13916B = new C1596f(23);

    /* renamed from: C, reason: collision with root package name */
    public static final C1596f f13917C = new C1596f(24);

    /* renamed from: D, reason: collision with root package name */
    public static final C1596f f13918D = new C1596f(25);

    /* renamed from: E, reason: collision with root package name */
    public static final C1596f f13919E = new C1596f(26);

    /* renamed from: F, reason: collision with root package name */
    public static final C1596f f13920F = new C1596f(27);

    /* renamed from: G, reason: collision with root package name */
    public static final C1596f f13921G = new C1596f(28);

    /* renamed from: H, reason: collision with root package name */
    public static final C1596f f13922H = new C1596f(29);

    public /* synthetic */ C1596f(int i4) {
        this.f13942d = i4;
    }

    @Override // m3.InterfaceC1089f
    public final Object f(Object obj, Object obj2, Object obj3) {
        C1278e c1278e;
        e0.n nVar = e0.n.f9545a;
        Z2.y yVar = Z2.y.f7513a;
        switch (this.f13942d) {
            case 0:
                C0576q c0576q = (C0576q) obj2;
                int intValue = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue & 17) != 16 || !c0576q.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.cancel, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q, 0, 0, 131070);
                    break;
                } else {
                    c0576q.R();
                    break;
                }
            case 1:
                C0576q c0576q2 = (C0576q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue2 & 17) != 16 || !c0576q2.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.ok, c0576q2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q2, 0, 0, 131070);
                    break;
                } else {
                    c0576q2.R();
                    break;
                }
            case 2:
                C0576q c0576q3 = (C0576q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue3 & 17) != 16 || !c0576q3.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.cancel, c0576q3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q3, 0, 0, 131070);
                    break;
                } else {
                    c0576q3.R();
                    break;
                }
                break;
            case 3:
                C0576q c0576q4 = (C0576q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue4 & 17) != 16 || !c0576q4.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.delete, c0576q4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q4, 0, 0, 131070);
                    break;
                } else {
                    c0576q4.R();
                    break;
                }
                break;
            case 4:
                C0576q c0576q5 = (C0576q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue5 & 17) != 16 || !c0576q5.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.cancel, c0576q5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q5, 0, 0, 131070);
                    break;
                } else {
                    c0576q5.R();
                    break;
                }
            case 5:
                C0576q c0576q6 = (C0576q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                n3.i.f("$this$item", (androidx.compose.foundation.lazy.a) obj);
                if ((intValue6 & 17) != 16 || !c0576q6.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.needs_attention, c0576q6), androidx.compose.foundation.layout.a.h(nVar, 16, 8), ((C0444s0) c0576q6.k(AbstractC0456u0.f5388a)).f5317f, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q6.k(W4.f4642a)).f4619i, c0576q6, 48, 0, 65528);
                    break;
                } else {
                    c0576q6.R();
                    break;
                }
                break;
            case 6:
                C0576q c0576q7 = (C0576q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                n3.i.f("$this$item", (androidx.compose.foundation.lazy.a) obj);
                if ((intValue7 & 17) != 16 || !c0576q7.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.history_empty, c0576q7), androidx.compose.foundation.layout.a.g(androidx.compose.foundation.layout.c.f7870a, 48), 0L, 0L, null, null, null, 0L, null, new W0.i(3), 0L, 0, false, 0, 0, null, null, c0576q7, 48, 0, 130556);
                    break;
                } else {
                    c0576q7.R();
                    break;
                }
            case 7:
                C0576q c0576q8 = (C0576q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue8 & 17) != 16 || !c0576q8.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.delete, c0576q8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q8, 0, 0, 131070);
                    break;
                } else {
                    c0576q8.R();
                    break;
                }
            case 8:
                C0576q c0576q9 = (C0576q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue9 & 17) != 16 || !c0576q9.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.cancel, c0576q9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q9, 0, 0, 131070);
                    break;
                } else {
                    c0576q9.R();
                    break;
                }
            case 9:
                C0576q c0576q10 = (C0576q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                n3.i.f("$this$Button", (A.q0) obj);
                if ((intValue10 & 17) != 16 || !c0576q10.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.action_done, c0576q10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q10, 0, 0, 131070);
                    break;
                } else {
                    c0576q10.R();
                    break;
                }
                break;
            case 10:
                C0576q c0576q11 = (C0576q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                n3.i.f("$this$OutlinedButton", (A.q0) obj);
                if ((intValue11 & 17) != 16 || !c0576q11.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.action_snooze, c0576q11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q11, 0, 0, 131070);
                    break;
                } else {
                    c0576q11.R();
                    break;
                }
            case Platform.NETBSD /* 11 */:
                C0576q c0576q12 = (C0576q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                n3.i.f("$this$item", (androidx.compose.foundation.lazy.a) obj);
                if ((intValue12 & 17) != 16 || !c0576q12.D()) {
                    e0.q g4 = androidx.compose.foundation.layout.a.g(androidx.compose.foundation.layout.c.f7870a, 48);
                    C0030y a4 = AbstractC0028w.a(AbstractC0020n.f147c, e0.b.f9531q, c0576q12, 48);
                    int i4 = c0576q12.f6631P;
                    InterfaceC0563j0 m4 = c0576q12.m();
                    e0.q d4 = e0.a.d(c0576q12, g4);
                    InterfaceC0104k.f1025b.getClass();
                    C0102i c0102i = C0103j.f1018b;
                    c0576q12.b0();
                    if (c0576q12.f6630O) {
                        c0576q12.l(c0102i);
                    } else {
                        c0576q12.k0();
                    }
                    C0550d.U(c0576q12, a4, C0103j.f1022f);
                    C0550d.U(c0576q12, m4, C0103j.f1021e);
                    C0101h c0101h = C0103j.g;
                    if (c0576q12.f6630O || !n3.i.a(c0576q12.M(), Integer.valueOf(i4))) {
                        f.e.k(i4, c0576q12, i4, c0101h);
                    }
                    C0550d.U(c0576q12, d4, C0103j.f1020d);
                    C1278e c1278e2 = AbstractC1226a.f11619i;
                    if (c1278e2 != null) {
                        c1278e = c1278e2;
                    } else {
                        C1277d c1277d = new C1277d("Filled.EventBusy", false);
                        int i5 = AbstractC1270A.f11751a;
                        C1025Q c1025q = new C1025Q(C1048t.f10580b);
                        S.Q0 q0 = new S.Q0(1);
                        q0.h(9.31f, 17.0f);
                        q0.g(2.44f, -2.44f);
                        q0.f(14.19f, 17.0f);
                        q0.g(1.06f, -1.06f);
                        q0.g(-2.44f, -2.44f);
                        q0.g(2.44f, -2.44f);
                        q0.f(14.19f, 10.0f);
                        q0.g(-2.44f, 2.44f);
                        q0.f(9.31f, 10.0f);
                        q0.g(-1.06f, 1.06f);
                        q0.g(2.44f, 2.44f);
                        q0.g(-2.44f, 2.44f);
                        q0.f(9.31f, 17.0f);
                        q0.a();
                        q0.h(19.0f, 3.0f);
                        q0.e(-1.0f);
                        q0.f(18.0f, 1.0f);
                        q0.e(-2.0f);
                        q0.l(2.0f);
                        q0.f(8.0f, 3.0f);
                        q0.f(8.0f, 1.0f);
                        q0.f(6.0f, 1.0f);
                        q0.l(2.0f);
                        q0.f(5.0f, 3.0f);
                        q0.c(-1.11f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                        q0.f(3.0f, 19.0f);
                        q0.c(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
                        q0.e(14.0f);
                        q0.c(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        q0.f(21.0f, 5.0f);
                        q0.c(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        q0.a();
                        q0.h(19.0f, 19.0f);
                        q0.f(5.0f, 19.0f);
                        q0.f(5.0f, 8.0f);
                        q0.e(14.0f);
                        q0.l(11.0f);
                        q0.a();
                        C1277d.a(c1277d, q0.f6533d, c1025q);
                        C1278e b4 = c1277d.b();
                        AbstractC1226a.f11619i = b4;
                        c1278e = b4;
                    }
                    Z1.a(c1278e, null, androidx.compose.foundation.layout.c.m(nVar, 56), ((C0444s0) c0576q12.k(AbstractC0456u0.f5388a)).f5327s, c0576q12, 432, 0);
                    AbstractC0008e.a(c0576q12, androidx.compose.foundation.layout.c.e(nVar, 8));
                    AbstractC0431p4.b(u0.c.M(R.string.no_upcoming, c0576q12), null, 0L, 0L, null, null, null, 0L, null, new W0.i(3), 0L, 0, false, 0, 0, null, null, c0576q12, 0, 0, 130558);
                    c0576q12.q(true);
                    break;
                } else {
                    c0576q12.R();
                    break;
                }
                break;
            case 12:
                C0576q c0576q13 = (C0576q) obj2;
                int intValue13 = ((Number) obj3).intValue();
                n3.i.f("$this$item", (androidx.compose.foundation.lazy.a) obj);
                if ((intValue13 & 17) != 16 || !c0576q13.D()) {
                    AbstractC0008e.a(c0576q13, androidx.compose.foundation.layout.c.e(nVar, 96));
                    break;
                } else {
                    c0576q13.R();
                    break;
                }
                break;
            case 13:
                C0576q c0576q14 = (C0576q) obj2;
                int intValue14 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue14 & 17) != 16 || !c0576q14.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.cancel, c0576q14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q14, 0, 0, 131070);
                    break;
                } else {
                    c0576q14.R();
                    break;
                }
                break;
            case 14:
                C0576q c0576q15 = (C0576q) obj2;
                int intValue15 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue15 & 17) != 16 || !c0576q15.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.import_zip, c0576q15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q15, 0, 0, 131070);
                    break;
                } else {
                    c0576q15.R();
                    break;
                }
            case AbstractC0008e.g /* 15 */:
                C0576q c0576q16 = (C0576q) obj2;
                int intValue16 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue16 & 17) != 16 || !c0576q16.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.delete, c0576q16), null, ((C0444s0) c0576q16.k(AbstractC0456u0.f5388a)).f5331w, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q16, 0, 0, 131066);
                    break;
                } else {
                    c0576q16.R();
                    break;
                }
            case DLLCallback.DLL_FPTRS /* 16 */:
                C0576q c0576q17 = (C0576q) obj2;
                int intValue17 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue17 & 17) != 16 || !c0576q17.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.test_voice, c0576q17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q17, 0, 0, 131070);
                    break;
                } else {
                    c0576q17.R();
                    break;
                }
            case 17:
                C0576q c0576q18 = (C0576q) obj2;
                int intValue18 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue18 & 17) != 16 || !c0576q18.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.install_voice_data, c0576q18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q18, 0, 0, 131070);
                    break;
                } else {
                    c0576q18.R();
                    break;
                }
                break;
            case 18:
                C0576q c0576q19 = (C0576q) obj2;
                int intValue19 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue19 & 17) != 16 || !c0576q19.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.download, c0576q19), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q19, 0, 0, 131070);
                    break;
                } else {
                    c0576q19.R();
                    break;
                }
            case 19:
                C0576q c0576q20 = (C0576q) obj2;
                int intValue20 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue20 & 17) != 16 || !c0576q20.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.cancel, c0576q20), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q20, 0, 0, 131070);
                    break;
                } else {
                    c0576q20.R();
                    break;
                }
            case 20:
                C0576q c0576q21 = (C0576q) obj2;
                int intValue21 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue21 & 17) != 16 || !c0576q21.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.test, c0576q21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q21, 0, 0, 131070);
                    break;
                } else {
                    c0576q21.R();
                    break;
                }
                break;
            case 21:
                C0576q c0576q22 = (C0576q) obj2;
                int intValue22 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue22 & 17) != 16 || !c0576q22.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.preview, c0576q22), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q22, 0, 0, 131070);
                    break;
                } else {
                    c0576q22.R();
                    break;
                }
            case 22:
                C0576q c0576q23 = (C0576q) obj2;
                int intValue23 = ((Number) obj3).intValue();
                n3.i.f("$this$Card", (C0031z) obj);
                if ((intValue23 & 17) != 16 || !c0576q23.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.call_mode_explain, c0576q23), androidx.compose.foundation.layout.a.g(nVar, 16), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q23.k(W4.f4642a)).k, c0576q23, 48, 0, 65532);
                    break;
                } else {
                    c0576q23.R();
                    break;
                }
            case 23:
                C0576q c0576q24 = (C0576q) obj2;
                int intValue24 = ((Number) obj3).intValue();
                n3.i.f("$this$Button", (A.q0) obj);
                if ((intValue24 & 17) != 16 || !c0576q24.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.save, c0576q24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q24, 0, 0, 131070);
                    break;
                } else {
                    c0576q24.R();
                    break;
                }
                break;
            case 24:
                C0576q c0576q25 = (C0576q) obj2;
                int intValue25 = ((Number) obj3).intValue();
                n3.i.f("$this$OutlinedButton", (A.q0) obj);
                if ((intValue25 & 17) != 16 || !c0576q25.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.record_phrase, c0576q25), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q25, 0, 0, 131070);
                    break;
                } else {
                    c0576q25.R();
                    break;
                }
            case 25:
                C0576q c0576q26 = (C0576q) obj2;
                int intValue26 = ((Number) obj3).intValue();
                n3.i.f("$this$OutlinedButton", (A.q0) obj);
                if ((intValue26 & 17) != 16 || !c0576q26.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.test_phrase, c0576q26), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q26, 0, 0, 131070);
                    break;
                } else {
                    c0576q26.R();
                    break;
                }
            case 26:
                C0576q c0576q27 = (C0576q) obj2;
                int intValue27 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue27 & 17) != 16 || !c0576q27.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.get_offline_model, c0576q27), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q27, 0, 0, 131070);
                    break;
                } else {
                    c0576q27.R();
                    break;
                }
                break;
            case 27:
                C0576q c0576q28 = (C0576q) obj2;
                int intValue28 = ((Number) obj3).intValue();
                n3.i.f("$this$Card", (C0031z) obj);
                if ((intValue28 & 17) != 16 || !c0576q28.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.wake_limitations, c0576q28), androidx.compose.foundation.layout.a.g(nVar, 16), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q28.k(W4.f4642a)).k, c0576q28, 48, 0, 65532);
                    break;
                } else {
                    c0576q28.R();
                    break;
                }
                break;
            case 28:
                C0576q c0576q29 = (C0576q) obj2;
                int intValue29 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue29 & 17) != 16 || !c0576q29.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.battery_guidance, c0576q29), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q29, 0, 0, 131070);
                    break;
                } else {
                    c0576q29.R();
                    break;
                }
            default:
                C0576q c0576q30 = (C0576q) obj2;
                int intValue30 = ((Number) obj3).intValue();
                n3.i.f("$this$TextButton", (A.q0) obj);
                if ((intValue30 & 17) != 16 || !c0576q30.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.cancel, c0576q30), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q30, 0, 0, 131070);
                    break;
                } else {
                    c0576q30.R();
                    break;
                }
        }
        return yVar;
    }
}
