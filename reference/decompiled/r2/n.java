package r2;

import A.AbstractC0008e;
import A.AbstractC0020n;
import A.AbstractC0028w;
import A.C0006d;
import A.C0017k;
import A.C0030y;
import A.T;
import A.n0;
import A.p0;
import A.r0;
import C0.C0101h;
import C0.C0102i;
import C0.C0103j;
import C0.InterfaceC0104k;
import P.AbstractC0382h3;
import P.AbstractC0395j4;
import P.AbstractC0431p4;
import P.AbstractC0456u0;
import P.C0444s0;
import P.V4;
import P.W4;
import S.C0550d;
import S.C0568m;
import S.C0576q;
import S.InterfaceC0563j0;
import S.S0;
import S.Z;
import a0.AbstractC0624f;
import a3.AbstractC0644m;
import a3.AbstractC0645n;
import androidx.compose.foundation.layout.FillElement;
import com.ami.assistant.R;
import com.ami.assistant.delivery.ReminderAlertActivity;
import java.util.Iterator;
import java.util.LinkedHashSet;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import t2.EnumC1367c;

/* loaded from: classes.dex */
public final class n implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ReminderAlertActivity f11945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f11946f;
    public final /* synthetic */ Z g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f11947h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Z f11948i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ EnumC1367c f11949j;

    public /* synthetic */ n(ReminderAlertActivity reminderAlertActivity, long j2, Z z4, String str, Z z5, EnumC1367c enumC1367c, int i4) {
        this.f11944d = i4;
        this.f11945e = reminderAlertActivity;
        this.f11946f = j2;
        this.g = z4;
        this.f11947h = str;
        this.f11948i = z5;
        this.f11949j = enumC1367c;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        boolean z4;
        Object obj3;
        boolean z5;
        Object obj4;
        Z2.y yVar = Z2.y.f7513a;
        switch (this.f11944d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c0576q.D()) {
                    e0.n nVar = e0.n.f9545a;
                    float f4 = 24;
                    e0.q g = androidx.compose.foundation.layout.a.g(e0.a.b(androidx.compose.foundation.layout.c.f7871b, new T(3, 4)), f4);
                    C0030y a4 = AbstractC0028w.a(AbstractC0020n.f149e, e0.b.f9531q, c0576q, 54);
                    int i4 = c0576q.f6631P;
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
                    C0550d.U(c0576q, a4, c0101h);
                    C0101h c0101h2 = C0103j.f1021e;
                    C0550d.U(c0576q, m4, c0101h2);
                    C0101h c0101h3 = C0103j.g;
                    if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i4))) {
                        f.e.k(i4, c0576q, i4, c0101h3);
                    }
                    C0101h c0101h4 = C0103j.f1020d;
                    C0550d.U(c0576q, d4, c0101h4);
                    F.a(true, 0, c0576q, 6, 2);
                    AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, f4));
                    String M = u0.c.M(R.string.alert_title, c0576q);
                    S0 s02 = W4.f4642a;
                    AbstractC0431p4.b(M, null, ((C0444s0) c0576q.k(AbstractC0456u0.f5388a)).f5311a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((V4) c0576q.k(s02)).f4618h, c0576q, 0, 0, 65530);
                    float f5 = 8;
                    AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, f5));
                    String str = (String) this.g.getValue();
                    if (str == null) {
                        str = "";
                    }
                    AbstractC0431p4.b(str, null, 0L, 0L, null, null, null, 0L, null, new W0.i(3), 0L, 0, false, 0, 0, null, ((V4) c0576q.k(s02)).f4616e, c0576q, 0, 0, 65022);
                    AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 16));
                    FillElement fillElement = androidx.compose.foundation.layout.c.f7870a;
                    String str2 = this.f11947h;
                    AbstractC0382h3.c(fillElement, null, null, null, null, AbstractC0624f.b(98717704, new k(str2, 0), c0576q), c0576q, 196614, 30);
                    AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, 32));
                    c0576q.X(672994314);
                    final ReminderAlertActivity reminderAlertActivity = this.f11945e;
                    boolean f6 = c0576q.f(reminderAlertActivity);
                    final long j2 = this.f11946f;
                    boolean e4 = f6 | c0576q.e(j2);
                    Object M4 = c0576q.M();
                    S.T t4 = C0568m.f6589a;
                    if (e4 || M4 == t4) {
                        z4 = false;
                        final boolean z6 = false ? 1 : 0;
                        InterfaceC1084a interfaceC1084a = new InterfaceC1084a() { // from class: r2.h
                            @Override // m3.InterfaceC1084a
                            public final Object b() {
                                switch (z6) {
                                    case 0:
                                        ReminderAlertActivity.v(reminderAlertActivity, "com.ami.assistant.action.DONE", j2, 0);
                                        break;
                                    default:
                                        ReminderAlertActivity.v(reminderAlertActivity, "com.ami.assistant.action.CANCEL", j2, 0);
                                        break;
                                }
                                return Z2.y.f7513a;
                            }
                        };
                        c0576q.h0(interfaceC1084a);
                        obj3 = interfaceC1084a;
                    } else {
                        z4 = false;
                        obj3 = M4;
                    }
                    c0576q.q(z4);
                    AbstractC0382h3.b((InterfaceC1084a) obj3, androidx.compose.foundation.layout.c.e(fillElement, 56), false, null, null, null, null, null, null, AbstractC1303b.f11916a, c0576q, 805306416, 508);
                    float f7 = 12;
                    AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar, f7));
                    p2.b bVar = (p2.b) this.f11948i.getValue();
                    int i5 = bVar != null ? bVar.f11506m : 10;
                    C0017k c0017k = new C0017k(f5);
                    e0.h hVar = e0.b.f9527m;
                    p0 b4 = n0.b(c0017k, hVar, c0576q, 6);
                    int i6 = c0576q.f6631P;
                    InterfaceC0563j0 m5 = c0576q.m();
                    e0.q d5 = e0.a.d(c0576q, fillElement);
                    c0576q.b0();
                    e0.n nVar2 = nVar;
                    if (c0576q.f6630O) {
                        c0576q.l(c0102i);
                    } else {
                        c0576q.k0();
                    }
                    C0550d.U(c0576q, b4, c0101h);
                    C0550d.U(c0576q, m5, c0101h2);
                    if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i6))) {
                        f.e.k(i6, c0576q, i6, c0101h3);
                    }
                    C0550d.U(c0576q, d5, c0101h4);
                    r0 r0Var = r0.f169a;
                    c0576q.X(-229988223);
                    Iterator it = AbstractC0644m.J0(new LinkedHashSet(AbstractC0645n.f0(Integer.valueOf(i5), 30, 60))).iterator();
                    while (it.hasNext()) {
                        final int intValue = ((Number) it.next()).intValue();
                        c0576q.X(-563087318);
                        boolean f8 = c0576q.f(reminderAlertActivity) | c0576q.e(j2) | c0576q.d(intValue);
                        Object M5 = c0576q.M();
                        if (f8 || M5 == t4) {
                            M5 = new InterfaceC1084a() { // from class: r2.i
                                @Override // m3.InterfaceC1084a
                                public final Object b() {
                                    ReminderAlertActivity.v(ReminderAlertActivity.this, "com.ami.assistant.action.SNOOZE", j2, intValue);
                                    return Z2.y.f7513a;
                                }
                            };
                            c0576q.h0(M5);
                        }
                        c0576q.q(false);
                        e0.n nVar3 = nVar2;
                        AbstractC0382h3.f((InterfaceC1084a) M5, r0Var.b(nVar3, true), false, null, null, null, null, null, null, AbstractC0624f.b(1362826412, new l(intValue), c0576q), c0576q, 805306368, 508);
                        nVar2 = nVar3;
                    }
                    e0.n nVar4 = nVar2;
                    c0576q.q(false);
                    c0576q.q(true);
                    AbstractC0008e.a(c0576q, androidx.compose.foundation.layout.c.e(nVar4, f7));
                    C0006d c0006d = AbstractC0020n.f145a;
                    C0017k c0017k2 = new C0017k(f5);
                    FillElement fillElement2 = androidx.compose.foundation.layout.c.f7870a;
                    p0 b5 = n0.b(c0017k2, hVar, c0576q, 6);
                    int i7 = c0576q.f6631P;
                    InterfaceC0563j0 m6 = c0576q.m();
                    e0.q d6 = e0.a.d(c0576q, fillElement2);
                    InterfaceC0104k.f1025b.getClass();
                    C0102i c0102i2 = C0103j.f1018b;
                    c0576q.b0();
                    if (c0576q.f6630O) {
                        c0576q.l(c0102i2);
                    } else {
                        c0576q.k0();
                    }
                    C0550d.U(c0576q, b5, C0103j.f1022f);
                    C0550d.U(c0576q, m6, C0103j.f1021e);
                    C0101h c0101h5 = C0103j.g;
                    if (c0576q.f6630O || !n3.i.a(c0576q.M(), Integer.valueOf(i7))) {
                        f.e.k(i7, c0576q, i7, c0101h5);
                    }
                    C0550d.U(c0576q, d6, C0103j.f1020d);
                    c0576q.X(-229968794);
                    boolean f9 = c0576q.f(reminderAlertActivity);
                    Object M6 = c0576q.M();
                    Object obj5 = M6;
                    if (f9 || M6 == t4) {
                        I3.f fVar = new I3.f(2, reminderAlertActivity);
                        c0576q.h0(fVar);
                        obj5 = fVar;
                    }
                    c0576q.q(false);
                    AbstractC0382h3.i((InterfaceC1084a) obj5, r0Var.b(nVar4, true), false, null, null, null, null, null, null, AbstractC1303b.f11917b, c0576q, 805306368, 508);
                    c0576q.X(-229957067);
                    boolean f10 = c0576q.f(reminderAlertActivity) | c0576q.e(j2) | c0576q.f(str2);
                    EnumC1367c enumC1367c = this.f11949j;
                    boolean f11 = f10 | c0576q.f(enumC1367c);
                    Object M7 = c0576q.M();
                    Object obj6 = M7;
                    if (f11 || M7 == t4) {
                        j jVar = new j(reminderAlertActivity, j2, str2, enumC1367c, 0);
                        c0576q.h0(jVar);
                        obj6 = jVar;
                    }
                    c0576q.q(false);
                    AbstractC0382h3.i((InterfaceC1084a) obj6, r0Var.b(nVar4, true), false, null, null, null, null, null, null, AbstractC1303b.f11918c, c0576q, 805306368, 508);
                    c0576q.X(-229939221);
                    boolean f12 = c0576q.f(reminderAlertActivity) | c0576q.e(j2);
                    Object M8 = c0576q.M();
                    if (f12 || M8 == t4) {
                        z5 = true;
                        final boolean z7 = true ? 1 : 0;
                        InterfaceC1084a interfaceC1084a2 = new InterfaceC1084a() { // from class: r2.h
                            @Override // m3.InterfaceC1084a
                            public final Object b() {
                                switch (z7) {
                                    case 0:
                                        ReminderAlertActivity.v(reminderAlertActivity, "com.ami.assistant.action.DONE", j2, 0);
                                        break;
                                    default:
                                        ReminderAlertActivity.v(reminderAlertActivity, "com.ami.assistant.action.CANCEL", j2, 0);
                                        break;
                                }
                                return Z2.y.f7513a;
                            }
                        };
                        c0576q.h0(interfaceC1084a2);
                        obj4 = interfaceC1084a2;
                    } else {
                        z5 = true;
                        obj4 = M8;
                    }
                    c0576q.q(false);
                    AbstractC0382h3.i((InterfaceC1084a) obj4, r0Var.b(nVar4, z5), false, null, null, null, null, null, null, AbstractC1303b.f11919d, c0576q, 805306368, 508);
                    c0576q.q(true);
                    c0576q.q(true);
                    break;
                } else {
                    c0576q.R();
                    break;
                }
                break;
            default:
                C0576q c0576q2 = (C0576q) obj;
                if ((3 & ((Number) obj2).intValue()) != 2 || !c0576q2.D()) {
                    AbstractC0395j4.a(androidx.compose.foundation.layout.c.f7871b, null, ((C0444s0) c0576q2.k(AbstractC0456u0.f5388a)).f5322n, 0L, 0.0f, 0.0f, null, AbstractC0624f.b(2056088304, new n(this.f11945e, this.f11946f, this.g, this.f11947h, this.f11948i, this.f11949j, 0), c0576q2), c0576q2, 12582918, 122);
                    break;
                } else {
                    c0576q2.R();
                    break;
                }
        }
        return yVar;
    }
}
