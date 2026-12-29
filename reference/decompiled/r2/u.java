package r2;

import A.AbstractC0008e;
import A.AbstractC0020n;
import A.AbstractC0028w;
import A.C0030y;
import A.C0031z;
import A.T;
import A.n0;
import A.p0;
import C0.C0101h;
import C0.C0102i;
import C0.C0103j;
import C0.InterfaceC0104k;
import P.AbstractC0395j4;
import P.AbstractC0431p4;
import P.V4;
import P.W4;
import S.C0550d;
import S.C0568m;
import S.C0576q;
import S.InterfaceC0563j0;
import S.Q0;
import S.S0;
import S.Z;
import a.AbstractC0618a;
import a0.AbstractC0624f;
import androidx.compose.foundation.layout.FillElement;
import androidx.lifecycle.U;
import com.ami.assistant.R;
import com.ami.assistant.delivery.ReminderCallActivity;
import com.sun.jna.Function;
import l0.AbstractC1018J;
import l0.C1025Q;
import l0.C1048t;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import r0.AbstractC1270A;
import r0.C1277d;
import r0.C1278e;
import y3.AbstractC1785z;
import y3.q0;

/* loaded from: classes.dex */
public final class u implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11963d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ReminderCallActivity f11964e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Z f11965f;

    public /* synthetic */ u(ReminderCallActivity reminderCallActivity, Z z4, int i4) {
        this.f11963d = i4;
        this.f11964e = reminderCallActivity;
        this.f11965f = z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        e0.q a4;
        boolean z4;
        Z2.y yVar = Z2.y.f7513a;
        Z z5 = this.f11965f;
        final ReminderCallActivity reminderCallActivity = this.f11964e;
        int i4 = 0;
        switch (this.f11963d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q.D()) {
                    e0.n nVar = e0.n.f9545a;
                    float f4 = 24;
                    e0.q g = androidx.compose.foundation.layout.a.g(e0.a.b(androidx.compose.foundation.layout.c.f7871b, new T(3, 4)), f4);
                    C0030y a5 = AbstractC0028w.a(AbstractC0020n.f147c, e0.b.f9531q, c0576q, 48);
                    int i5 = c0576q.f6631P;
                    InterfaceC0563j0 m4 = c0576q.m();
                    e0.q d4 = e0.a.d(c0576q, g);
                    InterfaceC0104k.f1025b.getClass();
                    C0102i c0102i = C0103j.f1018b;
                    c0576q.b0();
                    if (c0576q.f6630O) {
                        c0576q.l(c0102i);
                    } else {
                        c0576q.k0();
                    }
                    C0101h c0101h = C0103j.f1022f;
                    C0550d.U(c0576q, a5, c0101h);
                    C0101h c0101h2 = C0103j.f1021e;
                    C0550d.U(c0576q, m4, c0101h2);
                    C0101h c0101h3 = C0103j.g;
                    if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i5))) {
                        f.e.k(i5, c0576q, i5, c0101h3);
                    }
                    C0101h c0101h4 = C0103j.f1020d;
                    C0550d.U(c0576q, d4, c0101h4);
                    AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 48));
                    int i6 = ReminderCallActivity.f9039I;
                    String M = u0.c.M(reminderCallActivity.x() ? R.string.call_in_progress : R.string.call_incoming_title, c0576q);
                    long j2 = C1048t.f10581c;
                    S0 s02 = W4.f4642a;
                    AbstractC0431p4.b(M, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(s02)).g, c0576q, Function.USE_VARARGS, 0, 65530);
                    AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 8));
                    AbstractC0431p4.b(u0.c.M(R.string.call_not_real, c0576q), null, AbstractC1018J.d(4289912795L), 0L, null, null, null, 0L, null, new W0.i(3), 0L, 0, false, 0, 0, null, ((V4) c0576q.k(s02)).k, c0576q, Function.USE_VARARGS, 0, 65018);
                    AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 40));
                    F.a(!reminderCallActivity.x() || ((Boolean) reminderCallActivity.f9041D.getValue()).booleanValue(), 140, c0576q, 48, 0);
                    AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, f4));
                    String str = (String) z5.getValue();
                    if (str == null) {
                        str = "";
                    }
                    AbstractC0431p4.b(str, null, j2, 0L, null, null, null, 0L, null, new W0.i(3), 0L, 0, false, 0, 0, null, ((V4) c0576q.k(s02)).f4617f, c0576q, Function.USE_VARARGS, 0, 65018);
                    c0576q.X(1455679133);
                    if (reminderCallActivity.x()) {
                        AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 16));
                        AbstractC0431p4.b(reminderCallActivity.f9044G, null, AbstractC1018J.d(4292932337L), 0L, null, null, null, 0L, null, new W0.i(3), 0L, 0, false, 0, 0, null, null, c0576q, Function.USE_VARARGS, 0, 130554);
                    }
                    c0576q.q(false);
                    a4 = C0031z.f209a.a(true);
                    AbstractC0008e.a(c0576q, a4);
                    boolean x4 = reminderCallActivity.x();
                    e0.h hVar = e0.b.f9527m;
                    S.T t4 = C0568m.f6589a;
                    if (x4) {
                        c0576q.X(-2117645072);
                        FillElement fillElement = androidx.compose.foundation.layout.c.f7870a;
                        p0 b4 = n0.b(AbstractC0020n.f150f, hVar, c0576q, 6);
                        int i7 = c0576q.f6631P;
                        InterfaceC0563j0 m5 = c0576q.m();
                        e0.q d5 = e0.a.d(c0576q, fillElement);
                        c0576q.b0();
                        if (c0576q.f6630O) {
                            c0576q.l(c0102i);
                        } else {
                            c0576q.k0();
                        }
                        C0550d.U(c0576q, b4, c0101h);
                        C0550d.U(c0576q, m5, c0101h2);
                        if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i7))) {
                            f.e.k(i7, c0576q, i7, c0101h3);
                        }
                        C0550d.U(c0576q, d5, c0101h4);
                        String M4 = u0.c.M(R.string.action_repeat, c0576q);
                        long d6 = AbstractC1018J.d(4283723386L);
                        C1278e A4 = m1.d.A();
                        c0576q.X(-904818108);
                        boolean h4 = c0576q.h(reminderCallActivity);
                        Object M5 = c0576q.M();
                        if (h4 || M5 == t4) {
                            final int i8 = 3;
                            M5 = new InterfaceC1084a() { // from class: r2.t
                                @Override // m3.InterfaceC1084a
                                public final Object b() {
                                    Z2.y yVar2 = Z2.y.f7513a;
                                    ReminderCallActivity reminderCallActivity2 = reminderCallActivity;
                                    switch (i8) {
                                        case 0:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DISMISS");
                                            break;
                                        case 1:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.SNOOZE");
                                            break;
                                        case 2:
                                            int i9 = ReminderCallActivity.f9039I;
                                            reminderCallActivity2.w();
                                            break;
                                        case 3:
                                            int i10 = ReminderCallActivity.f9039I;
                                            q0 q0Var = reminderCallActivity2.f9042E;
                                            if (q0Var != null) {
                                                q0Var.a(null);
                                            }
                                            reminderCallActivity2.f9042E = AbstractC1785z.s(U.i(reminderCallActivity2), null, null, new w(reminderCallActivity2, null), 3);
                                            break;
                                        case 4:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.SNOOZE");
                                            break;
                                        case 5:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DONE");
                                            break;
                                        default:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DISMISS");
                                            break;
                                    }
                                    return yVar2;
                                }
                            };
                            c0576q.h0(M5);
                        }
                        c0576q.q(false);
                        F.c(M4, d6, A4, (InterfaceC1084a) M5, c0576q, 48);
                        String M6 = u0.c.M(R.string.action_snooze, c0576q);
                        long d7 = AbstractC1018J.d(4283723386L);
                        C1278e D4 = m1.d.D();
                        c0576q.X(-904813719);
                        boolean h5 = c0576q.h(reminderCallActivity);
                        Object M7 = c0576q.M();
                        if (h5 || M7 == t4) {
                            final int i9 = 4;
                            M7 = new InterfaceC1084a() { // from class: r2.t
                                @Override // m3.InterfaceC1084a
                                public final Object b() {
                                    Z2.y yVar2 = Z2.y.f7513a;
                                    ReminderCallActivity reminderCallActivity2 = reminderCallActivity;
                                    switch (i9) {
                                        case 0:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DISMISS");
                                            break;
                                        case 1:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.SNOOZE");
                                            break;
                                        case 2:
                                            int i92 = ReminderCallActivity.f9039I;
                                            reminderCallActivity2.w();
                                            break;
                                        case 3:
                                            int i10 = ReminderCallActivity.f9039I;
                                            q0 q0Var = reminderCallActivity2.f9042E;
                                            if (q0Var != null) {
                                                q0Var.a(null);
                                            }
                                            reminderCallActivity2.f9042E = AbstractC1785z.s(U.i(reminderCallActivity2), null, null, new w(reminderCallActivity2, null), 3);
                                            break;
                                        case 4:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.SNOOZE");
                                            break;
                                        case 5:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DONE");
                                            break;
                                        default:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DISMISS");
                                            break;
                                    }
                                    return yVar2;
                                }
                            };
                            c0576q.h0(M7);
                        }
                        c0576q.q(false);
                        F.c(M6, d7, D4, (InterfaceC1084a) M7, c0576q, 48);
                        String M8 = u0.c.M(R.string.action_done, c0576q);
                        long j4 = x2.b.f14503a;
                        C1278e p4 = u0.c.p();
                        c0576q.X(-904808537);
                        boolean h6 = c0576q.h(reminderCallActivity);
                        Object M9 = c0576q.M();
                        if (h6 || M9 == t4) {
                            final int i10 = 5;
                            M9 = new InterfaceC1084a() { // from class: r2.t
                                @Override // m3.InterfaceC1084a
                                public final Object b() {
                                    Z2.y yVar2 = Z2.y.f7513a;
                                    ReminderCallActivity reminderCallActivity2 = reminderCallActivity;
                                    switch (i10) {
                                        case 0:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DISMISS");
                                            break;
                                        case 1:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.SNOOZE");
                                            break;
                                        case 2:
                                            int i92 = ReminderCallActivity.f9039I;
                                            reminderCallActivity2.w();
                                            break;
                                        case 3:
                                            int i102 = ReminderCallActivity.f9039I;
                                            q0 q0Var = reminderCallActivity2.f9042E;
                                            if (q0Var != null) {
                                                q0Var.a(null);
                                            }
                                            reminderCallActivity2.f9042E = AbstractC1785z.s(U.i(reminderCallActivity2), null, null, new w(reminderCallActivity2, null), 3);
                                            break;
                                        case 4:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.SNOOZE");
                                            break;
                                        case 5:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DONE");
                                            break;
                                        default:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DISMISS");
                                            break;
                                    }
                                    return yVar2;
                                }
                            };
                            c0576q.h0(M9);
                        }
                        c0576q.q(false);
                        F.c(M8, j4, p4, (InterfaceC1084a) M9, c0576q, 48);
                        c0576q.q(true);
                        AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, f4));
                        String M10 = u0.c.M(R.string.action_end_call, c0576q);
                        long j5 = x2.b.f14504b;
                        C1278e o4 = u0.c.o();
                        c0576q.X(1455733707);
                        boolean h7 = c0576q.h(reminderCallActivity);
                        Object M11 = c0576q.M();
                        if (h7 || M11 == t4) {
                            final int i11 = 6;
                            M11 = new InterfaceC1084a() { // from class: r2.t
                                @Override // m3.InterfaceC1084a
                                public final Object b() {
                                    Z2.y yVar2 = Z2.y.f7513a;
                                    ReminderCallActivity reminderCallActivity2 = reminderCallActivity;
                                    switch (i11) {
                                        case 0:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DISMISS");
                                            break;
                                        case 1:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.SNOOZE");
                                            break;
                                        case 2:
                                            int i92 = ReminderCallActivity.f9039I;
                                            reminderCallActivity2.w();
                                            break;
                                        case 3:
                                            int i102 = ReminderCallActivity.f9039I;
                                            q0 q0Var = reminderCallActivity2.f9042E;
                                            if (q0Var != null) {
                                                q0Var.a(null);
                                            }
                                            reminderCallActivity2.f9042E = AbstractC1785z.s(U.i(reminderCallActivity2), null, null, new w(reminderCallActivity2, null), 3);
                                            break;
                                        case 4:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.SNOOZE");
                                            break;
                                        case 5:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DONE");
                                            break;
                                        default:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DISMISS");
                                            break;
                                    }
                                    return yVar2;
                                }
                            };
                            c0576q.h0(M11);
                        }
                        c0576q.q(false);
                        F.c(M10, j5, o4, (InterfaceC1084a) M11, c0576q, 48);
                        c0576q.q(false);
                    } else {
                        c0576q.X(-2118288756);
                        FillElement fillElement2 = androidx.compose.foundation.layout.c.f7870a;
                        p0 b5 = n0.b(AbstractC0020n.f150f, hVar, c0576q, 6);
                        int i12 = c0576q.f6631P;
                        InterfaceC0563j0 m6 = c0576q.m();
                        e0.q d8 = e0.a.d(c0576q, fillElement2);
                        c0576q.b0();
                        if (c0576q.f6630O) {
                            c0576q.l(c0102i);
                        } else {
                            c0576q.k0();
                        }
                        C0550d.U(c0576q, b5, c0101h);
                        C0550d.U(c0576q, m6, c0101h2);
                        if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i12))) {
                            f.e.k(i12, c0576q, i12, c0101h3);
                        }
                        C0550d.U(c0576q, d8, c0101h4);
                        String M12 = u0.c.M(R.string.action_decline, c0576q);
                        long j6 = x2.b.f14504b;
                        C1278e o5 = u0.c.o();
                        c0576q.X(-904838870);
                        boolean h8 = c0576q.h(reminderCallActivity);
                        Object M13 = c0576q.M();
                        if (h8 || M13 == t4) {
                            z4 = false;
                            final Object[] objArr = 0 == true ? 1 : 0;
                            M13 = new InterfaceC1084a() { // from class: r2.t
                                @Override // m3.InterfaceC1084a
                                public final Object b() {
                                    Z2.y yVar2 = Z2.y.f7513a;
                                    ReminderCallActivity reminderCallActivity2 = reminderCallActivity;
                                    switch (objArr) {
                                        case 0:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DISMISS");
                                            break;
                                        case 1:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.SNOOZE");
                                            break;
                                        case 2:
                                            int i92 = ReminderCallActivity.f9039I;
                                            reminderCallActivity2.w();
                                            break;
                                        case 3:
                                            int i102 = ReminderCallActivity.f9039I;
                                            q0 q0Var = reminderCallActivity2.f9042E;
                                            if (q0Var != null) {
                                                q0Var.a(null);
                                            }
                                            reminderCallActivity2.f9042E = AbstractC1785z.s(U.i(reminderCallActivity2), null, null, new w(reminderCallActivity2, null), 3);
                                            break;
                                        case 4:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.SNOOZE");
                                            break;
                                        case 5:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DONE");
                                            break;
                                        default:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DISMISS");
                                            break;
                                    }
                                    return yVar2;
                                }
                            };
                            c0576q.h0(M13);
                        } else {
                            z4 = false;
                        }
                        c0576q.q(z4);
                        F.c(M12, j6, o5, (InterfaceC1084a) M13, c0576q, 48);
                        String M14 = u0.c.M(R.string.action_snooze, c0576q);
                        long d9 = AbstractC1018J.d(4283723386L);
                        C1278e D5 = m1.d.D();
                        c0576q.X(-904833303);
                        boolean h9 = c0576q.h(reminderCallActivity);
                        Object M15 = c0576q.M();
                        if (h9 || M15 == t4) {
                            final int i13 = 1;
                            M15 = new InterfaceC1084a() { // from class: r2.t
                                @Override // m3.InterfaceC1084a
                                public final Object b() {
                                    Z2.y yVar2 = Z2.y.f7513a;
                                    ReminderCallActivity reminderCallActivity2 = reminderCallActivity;
                                    switch (i13) {
                                        case 0:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DISMISS");
                                            break;
                                        case 1:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.SNOOZE");
                                            break;
                                        case 2:
                                            int i92 = ReminderCallActivity.f9039I;
                                            reminderCallActivity2.w();
                                            break;
                                        case 3:
                                            int i102 = ReminderCallActivity.f9039I;
                                            q0 q0Var = reminderCallActivity2.f9042E;
                                            if (q0Var != null) {
                                                q0Var.a(null);
                                            }
                                            reminderCallActivity2.f9042E = AbstractC1785z.s(U.i(reminderCallActivity2), null, null, new w(reminderCallActivity2, null), 3);
                                            break;
                                        case 4:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.SNOOZE");
                                            break;
                                        case 5:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DONE");
                                            break;
                                        default:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DISMISS");
                                            break;
                                    }
                                    return yVar2;
                                }
                            };
                            c0576q.h0(M15);
                        }
                        c0576q.q(false);
                        F.c(M14, d9, D5, (InterfaceC1084a) M15, c0576q, 48);
                        String M16 = u0.c.M(R.string.action_answer_call, c0576q);
                        long j7 = x2.b.f14503a;
                        C1278e c1278e = AbstractC0618a.g;
                        if (c1278e == null) {
                            C1277d c1277d = new C1277d("Filled.Call", false);
                            int i14 = AbstractC1270A.f11751a;
                            C1025Q c1025q = new C1025Q(C1048t.f10580b);
                            Q0 q0 = new Q0(1);
                            q0.h(20.01f, 15.38f);
                            q0.c(-1.23f, 0.0f, -2.42f, -0.2f, -3.53f, -0.56f);
                            q0.c(-0.35f, -0.12f, -0.74f, -0.03f, -1.01f, 0.24f);
                            q0.g(-1.57f, 1.97f);
                            q0.c(-2.83f, -1.35f, -5.48f, -3.9f, -6.89f, -6.83f);
                            q0.g(1.95f, -1.66f);
                            q0.c(0.27f, -0.28f, 0.35f, -0.67f, 0.24f, -1.02f);
                            q0.c(-0.37f, -1.11f, -0.56f, -2.3f, -0.56f, -3.53f);
                            q0.c(0.0f, -0.54f, -0.45f, -0.99f, -0.99f, -0.99f);
                            q0.d(4.19f);
                            q0.b(3.65f, 3.0f, 3.0f, 3.24f, 3.0f, 3.99f);
                            q0.b(3.0f, 13.28f, 10.73f, 21.0f, 20.01f, 21.0f);
                            q0.c(0.71f, 0.0f, 0.99f, -0.63f, 0.99f, -1.18f);
                            q0.l(-3.45f);
                            q0.c(0.0f, -0.54f, -0.45f, -0.99f, -0.99f, -0.99f);
                            q0.a();
                            C1277d.a(c1277d, q0.f6533d, c1025q);
                            c1278e = c1277d.b();
                            AbstractC0618a.g = c1278e;
                        }
                        C1278e c1278e2 = c1278e;
                        c0576q.X(-904827963);
                        boolean h10 = c0576q.h(reminderCallActivity);
                        Object M17 = c0576q.M();
                        if (h10 || M17 == t4) {
                            final int i15 = 2;
                            M17 = new InterfaceC1084a() { // from class: r2.t
                                @Override // m3.InterfaceC1084a
                                public final Object b() {
                                    Z2.y yVar2 = Z2.y.f7513a;
                                    ReminderCallActivity reminderCallActivity2 = reminderCallActivity;
                                    switch (i15) {
                                        case 0:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DISMISS");
                                            break;
                                        case 1:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.SNOOZE");
                                            break;
                                        case 2:
                                            int i92 = ReminderCallActivity.f9039I;
                                            reminderCallActivity2.w();
                                            break;
                                        case 3:
                                            int i102 = ReminderCallActivity.f9039I;
                                            q0 q0Var = reminderCallActivity2.f9042E;
                                            if (q0Var != null) {
                                                q0Var.a(null);
                                            }
                                            reminderCallActivity2.f9042E = AbstractC1785z.s(U.i(reminderCallActivity2), null, null, new w(reminderCallActivity2, null), 3);
                                            break;
                                        case 4:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.SNOOZE");
                                            break;
                                        case 5:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DONE");
                                            break;
                                        default:
                                            ReminderCallActivity.v(reminderCallActivity2, "com.ami.assistant.action.DISMISS");
                                            break;
                                    }
                                    return yVar2;
                                }
                            };
                            c0576q.h0(M17);
                        }
                        c0576q.q(false);
                        F.c(M16, j7, c1278e2, (InterfaceC1084a) M17, c0576q, 48);
                        c0576q.q(true);
                        c0576q.q(false);
                    }
                    AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 32));
                    c0576q.q(true);
                    break;
                } else {
                    c0576q.R();
                    break;
                }
                break;
            default:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q2.D()) {
                    AbstractC0395j4.a(androidx.compose.foundation.layout.c.f7871b, null, AbstractC1018J.d(4279114265L), 0L, 0.0f, 0.0f, null, AbstractC0624f.b(866232004, new u(reminderCallActivity, z5, i4), c0576q2), c0576q2, 12583302, 122);
                    break;
                } else {
                    c0576q2.R();
                    break;
                }
        }
        return yVar;
    }
}
