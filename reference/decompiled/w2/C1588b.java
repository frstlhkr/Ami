package w2;

import A.AbstractC0008e;
import P.AbstractC0431p4;
import P.AbstractC0456u0;
import P.C0444s0;
import P.Z1;
import S.C0576q;
import a.AbstractC0618a;
import com.ami.assistant.R;
import com.sun.jna.Platform;
import com.sun.jna.win32.DLLCallback;
import l0.C1025Q;
import l0.C1048t;
import m3.InterfaceC1088e;
import p3.AbstractC1226a;
import r0.AbstractC1270A;
import r0.C1277d;
import r0.C1278e;

/* renamed from: w2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1588b implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13827d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1588b f13808e = new C1588b(0);

    /* renamed from: f, reason: collision with root package name */
    public static final C1588b f13809f = new C1588b(1);
    public static final C1588b g = new C1588b(2);

    /* renamed from: h, reason: collision with root package name */
    public static final C1588b f13810h = new C1588b(3);

    /* renamed from: i, reason: collision with root package name */
    public static final C1588b f13811i = new C1588b(4);

    /* renamed from: j, reason: collision with root package name */
    public static final C1588b f13812j = new C1588b(5);
    public static final C1588b k = new C1588b(6);
    public static final C1588b l = new C1588b(7);

    /* renamed from: m, reason: collision with root package name */
    public static final C1588b f13813m = new C1588b(8);

    /* renamed from: n, reason: collision with root package name */
    public static final C1588b f13814n = new C1588b(9);

    /* renamed from: o, reason: collision with root package name */
    public static final C1588b f13815o = new C1588b(10);

    /* renamed from: p, reason: collision with root package name */
    public static final C1588b f13816p = new C1588b(11);

    /* renamed from: q, reason: collision with root package name */
    public static final C1588b f13817q = new C1588b(12);

    /* renamed from: r, reason: collision with root package name */
    public static final C1588b f13818r = new C1588b(13);

    /* renamed from: s, reason: collision with root package name */
    public static final C1588b f13819s = new C1588b(14);

    /* renamed from: t, reason: collision with root package name */
    public static final C1588b f13820t = new C1588b(15);

    /* renamed from: u, reason: collision with root package name */
    public static final C1588b f13821u = new C1588b(16);

    /* renamed from: v, reason: collision with root package name */
    public static final C1588b f13822v = new C1588b(17);

    /* renamed from: w, reason: collision with root package name */
    public static final C1588b f13823w = new C1588b(18);

    /* renamed from: x, reason: collision with root package name */
    public static final C1588b f13824x = new C1588b(19);

    /* renamed from: y, reason: collision with root package name */
    public static final C1588b f13825y = new C1588b(20);

    /* renamed from: z, reason: collision with root package name */
    public static final C1588b f13826z = new C1588b(21);

    /* renamed from: A, reason: collision with root package name */
    public static final C1588b f13800A = new C1588b(22);

    /* renamed from: B, reason: collision with root package name */
    public static final C1588b f13801B = new C1588b(23);

    /* renamed from: C, reason: collision with root package name */
    public static final C1588b f13802C = new C1588b(24);

    /* renamed from: D, reason: collision with root package name */
    public static final C1588b f13803D = new C1588b(25);

    /* renamed from: E, reason: collision with root package name */
    public static final C1588b f13804E = new C1588b(26);

    /* renamed from: F, reason: collision with root package name */
    public static final C1588b f13805F = new C1588b(27);

    /* renamed from: G, reason: collision with root package name */
    public static final C1588b f13806G = new C1588b(28);

    /* renamed from: H, reason: collision with root package name */
    public static final C1588b f13807H = new C1588b(29);

    public /* synthetic */ C1588b(int i4) {
        this.f13827d = i4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C1278e c1278e;
        Z2.y yVar = Z2.y.f7513a;
        switch (this.f13827d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.delete_all_data, c0576q), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q, 0, 0, 131070);
                    break;
                } else {
                    c0576q.R();
                    break;
                }
                break;
            case 1:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q2.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.delete_all_confirm, c0576q2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q2, 0, 0, 131070);
                    break;
                } else {
                    c0576q2.R();
                    break;
                }
                break;
            case 2:
                C0576q c0576q3 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q3.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.home_setup_needed, c0576q3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q3, 0, 0, 131070);
                    break;
                } else {
                    c0576q3.R();
                    break;
                }
            case 3:
                C0576q c0576q4 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q4.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.background_listening, c0576q4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q4, 0, 0, 131070);
                    break;
                } else {
                    c0576q4.R();
                    break;
                }
            case 4:
                C0576q c0576q5 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q5.D()) {
                    Z1.a(AbstractC1226a.r(), null, null, 0L, c0576q5, 48, 12);
                    break;
                } else {
                    c0576q5.R();
                    break;
                }
            case 5:
                C0576q c0576q6 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q6.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.type_command_hint, c0576q6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q6, 0, 0, 131070);
                    break;
                } else {
                    c0576q6.R();
                    break;
                }
                break;
            case 6:
                C0576q c0576q7 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q7.D()) {
                    Z1.a(AbstractC0618a.R(), null, null, 0L, c0576q7, 48, 12);
                    break;
                } else {
                    c0576q7.R();
                    break;
                }
                break;
            case 7:
                C0576q c0576q8 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q8.D()) {
                    Z1.a(m1.d.B(), u0.c.M(R.string.send, c0576q8), null, 0L, c0576q8, 0, 12);
                    break;
                } else {
                    c0576q8.R();
                    break;
                }
            case 8:
                C0576q c0576q9 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q9.D()) {
                    Z1.a(m1.d.r(), u0.c.M(R.string.back, c0576q9), null, 0L, c0576q9, 0, 12);
                    break;
                } else {
                    c0576q9.R();
                    break;
                }
                break;
            case 9:
                C0576q c0576q10 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q10.D()) {
                    Z1.a(AbstractC0618a.R(), u0.c.M(R.string.type_command_hint, c0576q10), null, 0L, c0576q10, 0, 12);
                    break;
                } else {
                    c0576q10.R();
                    break;
                }
            case 10:
                C0576q c0576q11 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q11.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.home_setup_needed_desc, c0576q11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q11, 0, 0, 131070);
                    break;
                } else {
                    c0576q11.R();
                    break;
                }
            case Platform.NETBSD /* 11 */:
                C0576q c0576q12 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q12.D()) {
                    Z1.a(AbstractC1226a.x(), u0.c.M(R.string.use_google_voice, c0576q12), null, 0L, c0576q12, 0, 12);
                    break;
                } else {
                    c0576q12.R();
                    break;
                }
            case 12:
                C0576q c0576q13 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q13.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.type_command_hint, c0576q13), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q13, 0, 0, 131070);
                    break;
                } else {
                    c0576q13.R();
                    break;
                }
            case 13:
                C0576q c0576q14 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q14.D()) {
                    Z1.a(m1.d.B(), u0.c.M(R.string.send, c0576q14), null, 0L, c0576q14, 0, 12);
                    break;
                } else {
                    c0576q14.R();
                    break;
                }
            case 14:
                C0576q c0576q15 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q15.D()) {
                    Z1.a(m1.d.G(), null, null, 0L, c0576q15, 48, 12);
                    break;
                } else {
                    c0576q15.R();
                    break;
                }
                break;
            case AbstractC0008e.g /* 15 */:
                C0576q c0576q16 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q16.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.assistant_tip_title, c0576q16), null, 0L, 0L, null, Q0.k.f5941h, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q16, 196608, 0, 131038);
                    break;
                } else {
                    c0576q16.R();
                    break;
                }
                break;
            case DLLCallback.DLL_FPTRS /* 16 */:
                C0576q c0576q17 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q17.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.assistant_tip_text, c0576q17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q17, 0, 0, 131070);
                    break;
                } else {
                    c0576q17.R();
                    break;
                }
                break;
            case 17:
                C0576q c0576q18 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q18.D()) {
                    C1278e c1278e2 = u0.c.l;
                    if (c1278e2 != null) {
                        c1278e = c1278e2;
                    } else {
                        C1277d c1277d = new C1277d("Filled.TouchApp", false);
                        int i4 = AbstractC1270A.f11751a;
                        C1025Q c1025q = new C1025Q(C1048t.f10580b);
                        S.Q0 q0 = new S.Q0(1);
                        q0.h(9.0f, 11.24f);
                        q0.k(7.5f);
                        q0.b(9.0f, 6.12f, 10.12f, 5.0f, 11.5f, 5.0f);
                        q0.i(14.0f, 6.12f, 14.0f, 7.5f);
                        q0.l(3.74f);
                        q0.c(1.21f, -0.81f, 2.0f, -2.18f, 2.0f, -3.74f);
                        q0.b(16.0f, 5.01f, 13.99f, 3.0f, 11.5f, 3.0f);
                        q0.i(7.0f, 5.01f, 7.0f, 7.5f);
                        q0.b(7.0f, 9.06f, 7.79f, 10.43f, 9.0f, 11.24f);
                        q0.a();
                        q0.h(18.84f, 15.87f);
                        q0.g(-4.54f, -2.26f);
                        q0.c(-0.17f, -0.07f, -0.35f, -0.11f, -0.54f, -0.11f);
                        q0.d(13.0f);
                        q0.l(-6.0f);
                        q0.b(13.0f, 6.67f, 12.33f, 6.0f, 11.5f, 6.0f);
                        q0.i(10.0f, 6.67f, 10.0f, 7.5f);
                        q0.l(10.74f);
                        q0.c(-3.6f, -0.76f, -3.54f, -0.75f, -3.67f, -0.75f);
                        q0.c(-0.31f, 0.0f, -0.59f, 0.13f, -0.79f, 0.33f);
                        q0.g(-0.79f, 0.8f);
                        q0.g(4.94f, 4.94f);
                        q0.b(9.96f, 23.83f, 10.34f, 24.0f, 10.75f, 24.0f);
                        q0.e(6.79f);
                        q0.c(0.75f, 0.0f, 1.33f, -0.55f, 1.44f, -1.28f);
                        q0.g(0.75f, -5.27f);
                        q0.c(0.01f, -0.07f, 0.02f, -0.14f, 0.02f, -0.2f);
                        q0.b(19.75f, 16.63f, 19.37f, 16.09f, 18.84f, 15.87f);
                        q0.a();
                        C1277d.a(c1277d, q0.f6533d, c1025q);
                        C1278e b4 = c1277d.b();
                        u0.c.l = b4;
                        c1278e = b4;
                    }
                    Z1.a(c1278e, null, null, ((C0444s0) c0576q18.k(AbstractC0456u0.f5388a)).f5315d, c0576q18, 48, 4);
                    break;
                } else {
                    c0576q18.R();
                    break;
                }
                break;
            case 18:
                C0576q c0576q19 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q19.D()) {
                    Z1.a(AbstractC1226a.r(), null, null, 0L, c0576q19, 48, 12);
                    break;
                } else {
                    c0576q19.R();
                    break;
                }
            case 19:
                C0576q c0576q20 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q20.D()) {
                    C1278e c1278e3 = u0.c.f12600b;
                    if (c1278e3 == null) {
                        C1277d c1277d2 = new C1277d("Filled.Add", false);
                        int i5 = AbstractC1270A.f11751a;
                        C1025Q c1025q2 = new C1025Q(C1048t.f10580b);
                        S.Q0 q02 = new S.Q0(1);
                        q02.h(19.0f, 13.0f);
                        q02.e(-6.0f);
                        q02.l(6.0f);
                        q02.e(-2.0f);
                        q02.l(-6.0f);
                        q02.d(5.0f);
                        q02.l(-2.0f);
                        q02.e(6.0f);
                        q02.k(5.0f);
                        q02.e(2.0f);
                        q02.l(6.0f);
                        q02.e(6.0f);
                        q02.l(2.0f);
                        q02.a();
                        C1277d.a(c1277d2, q02.f6533d, c1025q2);
                        c1278e3 = c1277d2.b();
                        u0.c.f12600b = c1278e3;
                    }
                    Z1.a(c1278e3, null, null, 0L, c0576q20, 48, 12);
                    break;
                } else {
                    c0576q20.R();
                    break;
                }
            case 20:
                C0576q c0576q21 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q21.D()) {
                    C1278e c1278e4 = AbstractC0618a.l;
                    if (c1278e4 == null) {
                        C1277d c1277d3 = new C1277d("Filled.MoreVert", false);
                        int i6 = AbstractC1270A.f11751a;
                        C1025Q c1025q3 = new C1025Q(C1048t.f10580b);
                        S.Q0 q03 = new S.Q0(1);
                        q03.h(12.0f, 8.0f);
                        q03.c(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        q03.j(-0.9f, -2.0f, -2.0f, -2.0f);
                        q03.j(-2.0f, 0.9f, -2.0f, 2.0f);
                        q03.j(0.9f, 2.0f, 2.0f, 2.0f);
                        q03.a();
                        q03.h(12.0f, 10.0f);
                        q03.c(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        q03.j(0.9f, 2.0f, 2.0f, 2.0f);
                        q03.j(2.0f, -0.9f, 2.0f, -2.0f);
                        q03.j(-0.9f, -2.0f, -2.0f, -2.0f);
                        q03.a();
                        q03.h(12.0f, 16.0f);
                        q03.c(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        q03.j(0.9f, 2.0f, 2.0f, 2.0f);
                        q03.j(2.0f, -0.9f, 2.0f, -2.0f);
                        q03.j(-0.9f, -2.0f, -2.0f, -2.0f);
                        q03.a();
                        C1277d.a(c1277d3, q03.f6533d, c1025q3);
                        c1278e4 = c1277d3.b();
                        AbstractC0618a.l = c1278e4;
                    }
                    Z1.a(c1278e4, u0.c.M(R.string.more_actions, c0576q21), null, 0L, c0576q21, 0, 12);
                    break;
                } else {
                    c0576q21.R();
                    break;
                }
            case 21:
                C0576q c0576q22 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q22.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.edit, c0576q22), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q22, 0, 0, 131070);
                    break;
                } else {
                    c0576q22.R();
                    break;
                }
                break;
            case 22:
                C0576q c0576q23 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q23.D()) {
                    Z1.a(AbstractC0618a.O(), null, null, 0L, c0576q23, 48, 12);
                    break;
                } else {
                    c0576q23.R();
                    break;
                }
                break;
            case 23:
                C0576q c0576q24 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q24.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.action_done, c0576q24), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q24, 0, 0, 131070);
                    break;
                } else {
                    c0576q24.R();
                    break;
                }
                break;
            case 24:
                C0576q c0576q25 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q25.D()) {
                    Z1.a(AbstractC1226a.t(), null, null, 0L, c0576q25, 48, 12);
                    break;
                } else {
                    c0576q25.R();
                    break;
                }
            case 25:
                C0576q c0576q26 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q26.D()) {
                    Z1.a(m1.d.D(), null, null, 0L, c0576q26, 48, 12);
                    break;
                } else {
                    c0576q26.R();
                    break;
                }
            case 26:
                C0576q c0576q27 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q27.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.action_cancel_reminder, c0576q27), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q27, 0, 0, 131070);
                    break;
                } else {
                    c0576q27.R();
                    break;
                }
                break;
            case 27:
                C0576q c0576q28 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q28.D()) {
                    C1278e c1278e5 = m1.d.f10799f;
                    if (c1278e5 == null) {
                        C1277d c1277d4 = new C1277d("Filled.Cancel", false);
                        int i7 = AbstractC1270A.f11751a;
                        C1025Q c1025q4 = new C1025Q(C1048t.f10580b);
                        S.Q0 q04 = new S.Q0(1);
                        q04.h(12.0f, 2.0f);
                        q04.b(6.47f, 2.0f, 2.0f, 6.47f, 2.0f, 12.0f);
                        q04.j(4.47f, 10.0f, 10.0f, 10.0f);
                        q04.j(10.0f, -4.47f, 10.0f, -10.0f);
                        q04.i(17.53f, 2.0f, 12.0f, 2.0f);
                        q04.a();
                        q04.h(17.0f, 15.59f);
                        q04.f(15.59f, 17.0f);
                        q04.f(12.0f, 13.41f);
                        q04.f(8.41f, 17.0f);
                        q04.f(7.0f, 15.59f);
                        q04.f(10.59f, 12.0f);
                        q04.f(7.0f, 8.41f);
                        q04.f(8.41f, 7.0f);
                        q04.f(12.0f, 10.59f);
                        q04.f(15.59f, 7.0f);
                        q04.f(17.0f, 8.41f);
                        q04.f(13.41f, 12.0f);
                        q04.f(17.0f, 15.59f);
                        q04.a();
                        C1277d.a(c1277d4, q04.f6533d, c1025q4);
                        c1278e5 = c1277d4.b();
                        m1.d.f10799f = c1278e5;
                    }
                    Z1.a(c1278e5, null, null, 0L, c0576q28, 48, 12);
                    break;
                } else {
                    c0576q28.R();
                    break;
                }
            case 28:
                C0576q c0576q29 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q29.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.delete, c0576q29), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q29, 0, 0, 131070);
                    break;
                } else {
                    c0576q29.R();
                    break;
                }
            default:
                C0576q c0576q30 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q30.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.search, c0576q30), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q30, 0, 0, 131070);
                    break;
                } else {
                    c0576q30.R();
                    break;
                }
        }
        return yVar;
    }
}
