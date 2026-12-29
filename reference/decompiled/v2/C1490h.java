package v2;

import P.AbstractC0370f3;
import P.AbstractC0382h3;
import P.AbstractC0431p4;
import P.H2;
import S.C0568m;
import S.C0576q;
import a0.AbstractC0624f;
import a3.AbstractC0644m;
import a3.AbstractC0646o;
import android.content.Context;
import androidx.lifecycle.AbstractC0677a;
import com.ami.assistant.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import t2.EnumC1365a;
import w2.AbstractC1590c;
import w2.AbstractC1598g;
import w2.C1611m0;

/* renamed from: v2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1490h implements InterfaceC1088e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13179d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13180e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13181f;
    public final /* synthetic */ Object g;

    public /* synthetic */ C1490h(Object obj, Object obj2, Object obj3, int i4) {
        this.f13179d = i4;
        this.f13181f = obj;
        this.f13180e = obj2;
        this.g = obj3;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        String str;
        switch (this.f13179d) {
            case 0:
                C0576q c0576q = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q.D()) {
                    c0576q.R();
                } else {
                    List list = (List) this.f13181f;
                    ArrayList arrayList = new ArrayList(AbstractC0646o.i0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((r0) it.next()).f13243a);
                    }
                    String str2 = (String) this.f13180e;
                    if (AbstractC0644m.o0(arrayList, str2)) {
                        H2.a(null, 0L, 0L, 0.0f, null, AbstractC0624f.b(-461950511, new C1489g(list, str2, (X1.D) this.g, 0), c0576q), c0576q, 196608);
                    }
                }
                break;
            case 1:
                C0576q c0576q2 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q2.D()) {
                    c0576q2.R();
                } else {
                    c0576q2.X(-2051757766);
                    String str3 = (String) this.f13180e;
                    boolean f4 = c0576q2.f(str3);
                    Context context = (Context) this.f13181f;
                    boolean h4 = f4 | c0576q2.h(context);
                    Object M = c0576q2.M();
                    if (h4 || M == C0568m.f6589a) {
                        M = new a0(str3, context, (S.Z) this.g, 0);
                        c0576q2.h0(M);
                    }
                    c0576q2.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M, null, false, null, null, null, null, null, null, N.f13116a, c0576q2, 805306368, 510);
                }
                break;
            case 2:
                C0576q c0576q3 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q3.D()) {
                    c0576q3.R();
                } else {
                    c0576q3.X(1003646814);
                    q0 q0Var = (q0) this.f13181f;
                    boolean h5 = c0576q3.h(q0Var);
                    String str4 = (String) this.f13180e;
                    boolean f5 = h5 | c0576q3.f(str4);
                    Object M4 = c0576q3.M();
                    if (f5 || M4 == C0568m.f6589a) {
                        M4 = new a0((AbstractC0677a) q0Var, str4, this.g, 1);
                        c0576q3.h0(M4);
                    }
                    c0576q3.q(false);
                    AbstractC0382h3.i((InterfaceC1084a) M4, null, false, null, null, null, null, null, null, AbstractC1590c.f13841f, c0576q3, 805306368, 510);
                }
                break;
            case 3:
                C0576q c0576q4 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q4.D()) {
                    c0576q4.R();
                } else {
                    c0576q4.X(1396537972);
                    q0 q0Var2 = (q0) this.f13181f;
                    boolean h6 = c0576q4.h(q0Var2);
                    String str5 = (String) this.f13180e;
                    boolean f6 = h6 | c0576q4.f(str5);
                    Object M5 = c0576q4.M();
                    if (f6 || M5 == C0568m.f6589a) {
                        M5 = new a0((AbstractC0677a) q0Var2, str5, this.g, 2);
                        c0576q4.h0(M5);
                    }
                    c0576q4.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M5, null, false, null, null, null, null, null, null, AbstractC1590c.f13848p, c0576q4, 805306368, 510);
                }
                break;
            case 4:
                C0576q c0576q5 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q5.D()) {
                    c0576q5.R();
                } else {
                    c0576q5.X(13110366);
                    q0 q0Var3 = (q0) this.f13181f;
                    boolean h7 = c0576q5.h(q0Var3);
                    p2.e eVar = (p2.e) this.f13180e;
                    boolean f7 = h7 | c0576q5.f(eVar);
                    Object M6 = c0576q5.M();
                    if (f7 || M6 == C0568m.f6589a) {
                        M6 = new C1611m0(2, (S.Z) this.g, eVar, q0Var3);
                        c0576q5.h0(M6);
                    }
                    c0576q5.q(false);
                    AbstractC0382h3.k((InterfaceC1084a) M6, null, false, null, null, null, null, null, null, AbstractC1598g.f13990u, c0576q5, 805306368, 510);
                }
                break;
            case 5:
                C0576q c0576q6 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q6.D()) {
                    c0576q6.R();
                } else {
                    EnumC1365a enumC1365a = ((p2.b) this.f13181f).k;
                    EnumC1365a enumC1365a2 = (EnumC1365a) this.f13180e;
                    boolean z4 = enumC1365a == enumC1365a2;
                    c0576q6.X(1780250537);
                    q0 q0Var4 = (q0) this.g;
                    boolean h8 = c0576q6.h(q0Var4) | c0576q6.f(enumC1365a2);
                    Object M7 = c0576q6.M();
                    if (h8 || M7 == C0568m.f6589a) {
                        M7 = new M3.k(q0Var4, 16, enumC1365a2);
                        c0576q6.h0(M7);
                    }
                    c0576q6.q(false);
                    AbstractC0370f3.a(z4, (InterfaceC1084a) M7, null, false, null, null, c0576q6, 0);
                }
                break;
            default:
                C0576q c0576q7 = (C0576q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0576q7.D()) {
                    c0576q7.R();
                } else {
                    String name = ((y2.T) ((S.Z) this.f13181f).getValue()).name();
                    String str6 = (String) ((S.Z) this.f13180e).getValue();
                    String str7 = "";
                    if (str6 == null || (str = " — ".concat(str6)) == null) {
                        str = "";
                    }
                    c0576q7.X(1898803987);
                    S.Z z5 = (S.Z) this.g;
                    if (!v3.n.a0((String) z5.getValue())) {
                        str7 = "\n" + u0.c.M(R.string.last_heard, c0576q7) + ": “" + ((String) z5.getValue()) + "”";
                    }
                    c0576q7.q(false);
                    AbstractC0431p4.b(name + str + str7, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0576q7, 0, 0, 131070);
                }
                break;
        }
        return Z2.y.f7513a;
    }

    public C1490h(String str, Context context, S.Z z4) {
        this.f13179d = 1;
        this.f13180e = str;
        this.f13181f = context;
        this.g = z4;
    }
}
