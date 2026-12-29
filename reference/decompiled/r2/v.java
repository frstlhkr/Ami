package r2;

import A.AbstractC0008e;
import A.AbstractC0020n;
import A.AbstractC0028w;
import A.C0030y;
import A.n0;
import A.p0;
import C0.C0101h;
import C0.C0102i;
import C0.C0103j;
import C0.InterfaceC0104k;
import P.AbstractC0370f3;
import P.AbstractC0382h3;
import P.AbstractC0431p4;
import S.C0550d;
import S.C0568m;
import S.C0576q;
import S.InterfaceC0563j0;
import S.Z;
import a0.AbstractC0624f;
import android.content.Context;
import com.ami.assistant.R;
import com.ami.assistant.delivery.ReminderCallActivity;
import com.ami.assistant.voice.WakeWordService;
import com.sun.jna.Function;
import java.time.DayOfWeek;
import java.time.format.TextStyle;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import t2.EnumC1365a;
import t2.EnumC1367c;
import v2.C1507z;
import v2.N;
import v2.q0;
import w2.AbstractC1592d;
import w2.AbstractC1598g;
import w2.C1578S;
import y2.T;

/* loaded from: classes.dex */
public final class v implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11967e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f11968f;

    public /* synthetic */ v(Object obj, int i4, Object obj2) {
        this.f11966d = i4;
        this.f11967e = obj;
        this.f11968f = obj2;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        p2.s sVar;
        String M;
        String str;
        switch (this.f11966d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                int intValue = ((Number) obj2).intValue() & 3;
                Z2.y yVar = Z2.y.f7513a;
                if (intValue != 2 || !c0576q.D()) {
                    ReminderCallActivity reminderCallActivity = (ReminderCallActivity) this.f11967e;
                    Z u4 = C0550d.u(O3.b.H(reminderCallActivity).d().f11606b, null, null, c0576q, 48, 2);
                    Z u5 = C0550d.u((C1308g) this.f11968f, null, null, c0576q, 48, 2);
                    c0576q.X(464332361);
                    boolean h4 = c0576q.h(reminderCallActivity);
                    Object M4 = c0576q.M();
                    if (h4 || M4 == C0568m.f6589a) {
                        M4 = new s(reminderCallActivity, null);
                        c0576q.h0(M4);
                    }
                    c0576q.q(false);
                    C0550d.e(c0576q, yVar, (InterfaceC1088e) M4);
                    p2.b bVar = (p2.b) u4.getValue();
                    if (bVar == null || (sVar = bVar.f11519z) == null) {
                        sVar = p2.s.f11612d;
                    }
                    x2.b.a(sVar, false, AbstractC0624f.b(-691548097, new u(reminderCallActivity, u5, 1), c0576q), c0576q, Function.USE_VARARGS, 2);
                    break;
                } else {
                    c0576q.R();
                    break;
                }
                break;
            case 1:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    e0.n nVar = e0.n.f9545a;
                    C0030y a4 = AbstractC0028w.a(AbstractC0020n.f147c, e0.b.f9530p, c0576q2, 0);
                    int i4 = c0576q2.f6631P;
                    InterfaceC0563j0 m4 = c0576q2.m();
                    e0.q d4 = e0.a.d(c0576q2, nVar);
                    InterfaceC0104k.f1025b.getClass();
                    C0102i c0102i = C0103j.f1018b;
                    c0576q2.b0();
                    if (c0576q2.f6630O) {
                        c0576q2.l(c0102i);
                    } else {
                        c0576q2.k0();
                    }
                    C0101h c0101h = C0103j.f1022f;
                    C0550d.U(c0576q2, a4, c0101h);
                    C0101h c0101h2 = C0103j.f1021e;
                    C0550d.U(c0576q2, m4, c0101h2);
                    C0101h c0101h3 = C0103j.g;
                    if (c0576q2.f6630O || !n3.i.a(c0576q2.M(), Integer.valueOf(i4))) {
                        f.e.k(i4, c0576q2, i4, c0101h3);
                    }
                    C0101h c0101h4 = C0103j.f1020d;
                    C0550d.U(c0576q2, d4, c0101h4);
                    AbstractC0431p4.b((String) this.f11967e, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q2, 0, 0, 131070);
                    c0576q2.X(-871117786);
                    InterfaceC1088e interfaceC1088e = (InterfaceC1088e) this.f11968f;
                    if (interfaceC1088e != null) {
                        AbstractC0008e.a(c0576q2, androidx.compose.foundation.layout.c.m(nVar, 4));
                        p0 b4 = n0.b(AbstractC0020n.f145a, e0.b.f9528n, c0576q2, 48);
                        int i5 = c0576q2.f6631P;
                        InterfaceC0563j0 m5 = c0576q2.m();
                        e0.q d5 = e0.a.d(c0576q2, nVar);
                        c0576q2.b0();
                        if (c0576q2.f6630O) {
                            c0576q2.l(c0102i);
                        } else {
                            c0576q2.k0();
                        }
                        C0550d.U(c0576q2, b4, c0101h);
                        C0550d.U(c0576q2, m5, c0101h2);
                        if (c0576q2.f6630O || !n3.i.a(c0576q2.M(), Integer.valueOf(i5))) {
                            f.e.k(i5, c0576q2, i5, c0101h3);
                        }
                        C0550d.U(c0576q2, d5, c0101h4);
                        interfaceC1088e.g(c0576q2, 0);
                        c0576q2.q(true);
                    }
                    c0576q2.q(false);
                    c0576q2.q(true);
                }
                break;
            case 2:
                C0576q c0576q3 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q3.D()) {
                    c0576q3.R();
                } else {
                    c0576q3.X(-2051741117);
                    Context context = (Context) this.f11967e;
                    boolean h5 = c0576q3.h(context);
                    Object M5 = c0576q3.M();
                    if (h5 || M5 == C0568m.f6589a) {
                        M5 = new v2.Z(context, (Z) this.f11968f, 1);
                        c0576q3.h0(M5);
                    }
                    c0576q3.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M5, null, false, null, null, null, null, null, null, N.f13117b, c0576q3, 805306368, 510);
                }
                break;
            case 3:
                C0576q c0576q4 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q4.D()) {
                    c0576q4.R();
                } else {
                    c0576q4.X(-787381897);
                    C1507z c1507z = (C1507z) this.f11967e;
                    boolean h6 = c0576q4.h(c1507z);
                    Z z4 = (Z) this.f11968f;
                    boolean f4 = h6 | c0576q4.f(z4);
                    Object M6 = c0576q4.M();
                    if (f4 || M6 == C0568m.f6589a) {
                        M6 = new M3.k(c1507z, 8, z4);
                        c0576q4.h0(M6);
                    }
                    c0576q4.q(false);
                    AbstractC0382h3.h((InterfaceC1084a) M6, null, false, null, null, AbstractC1592d.f13874v, c0576q4, 196608, 30);
                }
                break;
            case 4:
                C0576q c0576q5 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q5.D()) {
                    c0576q5.R();
                } else {
                    c0576q5.X(-2120028127);
                    Z z5 = (Z) this.f11967e;
                    boolean f5 = c0576q5.f(z5);
                    InterfaceC1088e interfaceC1088e2 = (InterfaceC1088e) this.f11968f;
                    boolean f6 = f5 | c0576q5.f(interfaceC1088e2);
                    Object M7 = c0576q5.M();
                    if (f6 || M7 == C0568m.f6589a) {
                        M7 = new M3.k(interfaceC1088e2, 9, z5);
                        c0576q5.h0(M7);
                    }
                    c0576q5.q(false);
                    AbstractC0382h3.h((InterfaceC1084a) M7, null, false, null, null, AbstractC1592d.f13868p, c0576q5, 196608, 30);
                }
                break;
            case 5:
                C0576q c0576q6 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q6.D()) {
                    c0576q6.R();
                } else {
                    int ordinal = ((T) ((Z) this.f11968f).getValue()).ordinal();
                    if (ordinal == 0) {
                        c0576q6.X(1730373052);
                        M = u0.c.M(R.string.wake_off, c0576q6);
                        c0576q6.q(false);
                    } else if (ordinal == 2) {
                        c0576q6.X(1730365531);
                        p2.b bVar2 = (p2.b) this.f11967e;
                        if (bVar2 == null || (str = bVar2.f11501e) == null) {
                            str = "";
                        }
                        M = u0.c.N(R.string.wake_waiting, new Object[]{str}, c0576q6);
                        c0576q6.q(false);
                    } else if (ordinal != 6) {
                        c0576q6.X(1730375293);
                        M = u0.c.M(R.string.wake_busy, c0576q6);
                        c0576q6.q(false);
                    } else {
                        c0576q6.X(2101835325);
                        M = (String) WakeWordService.f9054j.getValue();
                        if (M == null) {
                            M = u0.c.M(R.string.status_problem, c0576q6);
                        }
                        c0576q6.q(false);
                    }
                    AbstractC0431p4.b(M, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q6, 0, 0, 131070);
                }
                break;
            case 6:
                C0576q c0576q7 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q7.D()) {
                    c0576q7.R();
                } else {
                    String displayName = ((DayOfWeek) this.f11967e).getDisplayName(TextStyle.SHORT, ((EnumC1367c) this.f11968f).a());
                    n3.i.e("getDisplayName(...)", displayName);
                    AbstractC0431p4.b(displayName, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q7, 0, 0, 131070);
                }
                break;
            case 7:
                C0576q c0576q8 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q8.D()) {
                    c0576q8.R();
                } else {
                    Z z6 = (Z) this.f11968f;
                    EnumC1365a enumC1365a = (EnumC1365a) z6.getValue();
                    EnumC1365a enumC1365a2 = (EnumC1365a) this.f11967e;
                    boolean z7 = enumC1365a == enumC1365a2;
                    c0576q8.X(214134918);
                    boolean f7 = c0576q8.f(z6) | c0576q8.f(enumC1365a2);
                    Object M8 = c0576q8.M();
                    if (f7 || M8 == C0568m.f6589a) {
                        M8 = new C1578S(enumC1365a2, z6, 1);
                        c0576q8.h0(M8);
                    }
                    c0576q8.q(false);
                    AbstractC0370f3.a(z7, (InterfaceC1084a) M8, null, false, null, null, c0576q8, 0);
                }
                break;
            default:
                C0576q c0576q9 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q9.D()) {
                    c0576q9.R();
                } else {
                    c0576q9.X(-1702651689);
                    q0 q0Var = (q0) this.f11967e;
                    boolean h7 = c0576q9.h(q0Var);
                    Object M9 = c0576q9.M();
                    if (h7 || M9 == C0568m.f6589a) {
                        M9 = new M3.k(q0Var, 13, (Z) this.f11968f);
                        c0576q9.h0(M9);
                    }
                    c0576q9.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M9, null, false, null, null, null, null, null, null, AbstractC1598g.f13970P, c0576q9, 805306368, 510);
                }
                break;
        }
        return Z2.y.f7513a;
    }
}
