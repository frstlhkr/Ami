package w2;

import A.AbstractC0008e;
import P.AbstractC0431p4;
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

/* renamed from: w2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1594e implements InterfaceC1088e {

    /* renamed from: e, reason: collision with root package name */
    public static final C1594e f13884e = new C1594e(0);

    /* renamed from: f, reason: collision with root package name */
    public static final C1594e f13885f = new C1594e(1);
    public static final C1594e g = new C1594e(2);

    /* renamed from: h, reason: collision with root package name */
    public static final C1594e f13886h = new C1594e(3);

    /* renamed from: i, reason: collision with root package name */
    public static final C1594e f13887i = new C1594e(4);

    /* renamed from: j, reason: collision with root package name */
    public static final C1594e f13888j = new C1594e(5);
    public static final C1594e k = new C1594e(6);
    public static final C1594e l = new C1594e(7);

    /* renamed from: m, reason: collision with root package name */
    public static final C1594e f13889m = new C1594e(8);

    /* renamed from: n, reason: collision with root package name */
    public static final C1594e f13890n = new C1594e(9);

    /* renamed from: o, reason: collision with root package name */
    public static final C1594e f13891o = new C1594e(10);

    /* renamed from: p, reason: collision with root package name */
    public static final C1594e f13892p = new C1594e(11);

    /* renamed from: q, reason: collision with root package name */
    public static final C1594e f13893q = new C1594e(12);

    /* renamed from: r, reason: collision with root package name */
    public static final C1594e f13894r = new C1594e(13);

    /* renamed from: s, reason: collision with root package name */
    public static final C1594e f13895s = new C1594e(14);

    /* renamed from: t, reason: collision with root package name */
    public static final C1594e f13896t = new C1594e(15);

    /* renamed from: u, reason: collision with root package name */
    public static final C1594e f13897u = new C1594e(16);

    /* renamed from: v, reason: collision with root package name */
    public static final C1594e f13898v = new C1594e(17);

    /* renamed from: w, reason: collision with root package name */
    public static final C1594e f13899w = new C1594e(18);

    /* renamed from: x, reason: collision with root package name */
    public static final C1594e f13900x = new C1594e(19);

    /* renamed from: y, reason: collision with root package name */
    public static final C1594e f13901y = new C1594e(20);

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13902d;

    public /* synthetic */ C1594e(int i4) {
        this.f13902d = i4;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C1278e b4;
        C1278e b5;
        int i4;
        Z2.y yVar = Z2.y.f7513a;
        switch (this.f13902d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q.D()) {
                    C1278e c1278e = AbstractC1226a.f11618h;
                    if (c1278e != null) {
                        b4 = c1278e;
                    } else {
                        C1277d c1277d = new C1277d("Filled.Delete", false);
                        int i5 = AbstractC1270A.f11751a;
                        C1025Q c1025q = new C1025Q(C1048t.f10580b);
                        S.Q0 q0 = new S.Q0(1);
                        q0.h(6.0f, 19.0f);
                        q0.c(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        q0.e(8.0f);
                        q0.c(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        q0.k(7.0f);
                        q0.d(6.0f);
                        q0.l(12.0f);
                        q0.a();
                        q0.h(19.0f, 4.0f);
                        q0.e(-3.5f);
                        q0.g(-1.0f, -1.0f);
                        q0.e(-5.0f);
                        q0.g(-1.0f, 1.0f);
                        q0.d(5.0f);
                        q0.l(2.0f);
                        q0.e(14.0f);
                        q0.k(4.0f);
                        q0.a();
                        C1277d.a(c1277d, q0.f6533d, c1025q);
                        b4 = c1277d.b();
                        AbstractC1226a.f11618h = b4;
                    }
                    Z1.a(b4, null, null, 0L, c0576q, 48, 12);
                    break;
                } else {
                    c0576q.R();
                    break;
                }
                break;
            case 1:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q2.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.delete_confirm_title, c0576q2), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q2, 0, 0, 131070);
                    break;
                } else {
                    c0576q2.R();
                    break;
                }
                break;
            case 2:
                C0576q c0576q3 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q3.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.reminder_text, c0576q3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q3, 0, 0, 131070);
                    break;
                } else {
                    c0576q3.R();
                    break;
                }
                break;
            case 3:
                C0576q c0576q4 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q4.D()) {
                    Z1.a(AbstractC0618a.U(), null, null, 0L, c0576q4, 48, 12);
                    break;
                } else {
                    c0576q4.R();
                    break;
                }
                break;
            case 4:
                C0576q c0576q5 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q5.D()) {
                    Z1.a(u0.c.z(), null, null, 0L, c0576q5, 48, 12);
                    break;
                } else {
                    c0576q5.R();
                    break;
                }
            case 5:
                C0576q c0576q6 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q6.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.delete_confirm_title, c0576q6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q6, 0, 0, 131070);
                    break;
                } else {
                    c0576q6.R();
                    break;
                }
                break;
            case 6:
                C0576q c0576q7 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q7.D()) {
                    C1278e c1278e2 = u0.c.f12603e;
                    if (c1278e2 != null) {
                        i4 = R.string.clear_history;
                        b5 = c1278e2;
                    } else {
                        C1277d c1277d2 = new C1277d("Filled.DeleteSweep", false);
                        int i6 = AbstractC1270A.f11751a;
                        C1025Q c1025q2 = new C1025Q(C1048t.f10580b);
                        S.Q0 q02 = new S.Q0(1);
                        q02.h(15.0f, 16.0f);
                        q02.e(4.0f);
                        q02.l(2.0f);
                        q02.e(-4.0f);
                        q02.a();
                        q02.h(15.0f, 8.0f);
                        q02.e(7.0f);
                        q02.l(2.0f);
                        q02.e(-7.0f);
                        q02.a();
                        q02.h(15.0f, 12.0f);
                        q02.e(6.0f);
                        q02.l(2.0f);
                        q02.e(-6.0f);
                        q02.a();
                        q02.h(3.0f, 18.0f);
                        q02.c(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        q02.e(6.0f);
                        q02.c(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        q02.f(13.0f, 8.0f);
                        q02.f(3.0f, 8.0f);
                        q02.l(10.0f);
                        q02.a();
                        q02.h(14.0f, 5.0f);
                        q02.e(-3.0f);
                        q02.g(-1.0f, -1.0f);
                        q02.f(6.0f, 4.0f);
                        q02.f(5.0f, 5.0f);
                        q02.f(2.0f, 5.0f);
                        q02.l(2.0f);
                        q02.e(12.0f);
                        q02.a();
                        C1277d.a(c1277d2, q02.f6533d, c1025q2);
                        b5 = c1277d2.b();
                        u0.c.f12603e = b5;
                        i4 = R.string.clear_history;
                    }
                    Z1.a(b5, u0.c.M(i4, c0576q7), null, 0L, c0576q7, 0, 12);
                    break;
                } else {
                    c0576q7.R();
                    break;
                }
                break;
            case 7:
                C0576q c0576q8 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q8.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.search, c0576q8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q8, 0, 0, 131070);
                    break;
                } else {
                    c0576q8.R();
                    break;
                }
                break;
            case 8:
                C0576q c0576q9 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q9.D()) {
                    Z1.a(u0.c.z(), null, null, 0L, c0576q9, 48, 12);
                    break;
                } else {
                    c0576q9.R();
                    break;
                }
                break;
            case 9:
                C0576q c0576q10 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q10.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.filter_all, c0576q10), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q10, 0, 0, 131070);
                    break;
                } else {
                    c0576q10.R();
                    break;
                }
            case 10:
                C0576q c0576q11 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q11.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.clear_history, c0576q11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q11, 0, 0, 131070);
                    break;
                } else {
                    c0576q11.R();
                    break;
                }
            case Platform.NETBSD /* 11 */:
                C0576q c0576q12 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q12.D()) {
                    Z1.a(m1.d.x(), null, null, 0L, c0576q12, 48, 12);
                    break;
                } else {
                    c0576q12.R();
                    break;
                }
                break;
            case 12:
                C0576q c0576q13 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q13.D()) {
                    AbstractC0431p4.b("HH:mm", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q13, 6, 0, 131070);
                    break;
                } else {
                    c0576q13.R();
                    break;
                }
            case 13:
                C0576q c0576q14 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q14.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.download_consent_title, c0576q14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q14, 0, 0, 131070);
                    break;
                } else {
                    c0576q14.R();
                    break;
                }
            case 14:
                C0576q c0576q15 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q15.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.custom_template, c0576q15), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q15, 0, 0, 131070);
                    break;
                } else {
                    c0576q15.R();
                    break;
                }
            case AbstractC0008e.g /* 15 */:
                C0576q c0576q16 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q16.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.activation_phrase_hint, c0576q16), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q16, 0, 0, 131070);
                    break;
                } else {
                    c0576q16.R();
                    break;
                }
            case DLLCallback.DLL_FPTRS /* 16 */:
                C0576q c0576q17 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q17.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.custom_template_hint, c0576q17), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q17, 0, 0, 131070);
                    break;
                } else {
                    c0576q17.R();
                    break;
                }
            case 17:
                C0576q c0576q18 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q18.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.wake_status, c0576q18), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q18, 0, 0, 131070);
                    break;
                } else {
                    c0576q18.R();
                    break;
                }
            case 18:
                C0576q c0576q19 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q19.D()) {
                    Z1.a(m1.d.r(), u0.c.M(R.string.back, c0576q19), null, C1048t.f10581c, c0576q19, 3072, 4);
                    break;
                } else {
                    c0576q19.R();
                    break;
                }
            case 19:
                C0576q c0576q20 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q20.D()) {
                    Z1.a(m1.d.r(), u0.c.M(R.string.back, c0576q20), null, 0L, c0576q20, 0, 12);
                    break;
                } else {
                    c0576q20.R();
                    break;
                }
            default:
                C0576q c0576q21 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q21.D()) {
                    AbstractC0431p4.b(u0.c.M(R.string.memo_label_optional, c0576q21), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q21, 0, 0, 131070);
                    break;
                } else {
                    c0576q21.R();
                    break;
                }
                break;
        }
        return yVar;
    }
}
