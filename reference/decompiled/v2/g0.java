package v2;

import P1.AbstractC0509w;
import a3.AbstractC0628B;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import m3.InterfaceC1088e;
import y2.C1751q;
import y2.C1753t;
import y3.AbstractC1785z;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class g0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13176h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f13177i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q0 f13178j;
    public final /* synthetic */ C1751q k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(q0 q0Var, C1751q c1751q, String str, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13178j = q0Var;
        this.k = c1751q;
        this.l = str;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((g0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        g0 g0Var = new g0(this.f13178j, this.k, this.l, interfaceC0829d);
        g0Var.f13177i = obj;
        return g0Var;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        Object t4;
        Map map;
        Map map2;
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13176h;
        Z2.y yVar = Z2.y.f7513a;
        C1751q c1751q = this.k;
        String str = c1751q.f14679b;
        q0 q0Var = this.f13178j;
        try {
            if (i4 == 0) {
                AbstractC0509w.c0(obj);
                B3.a0 a0Var = q0Var.f13239i;
                Map map3 = (Map) a0Var.getValue();
                P p4 = new P(0.0f);
                n3.i.f("<this>", map3);
                if (map3.isEmpty()) {
                    map2 = Collections.singletonMap(str, p4);
                    n3.i.e("singletonMap(...)", map2);
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(map3);
                    linkedHashMap.put(str, p4);
                    map2 = linkedHashMap;
                }
                a0Var.getClass();
                a0Var.l(null, map2);
                C1753t c4 = q0Var.f13233b.c();
                C1492j c1492j = new C1492j(q0Var, 1, c1751q);
                this.f13176h = 1;
                c4.getClass();
                Object A4 = AbstractC1785z.A(y3.F.f14718b, new y2.r(c4, c1751q, c1492j, null), this);
                if (A4 != aVar) {
                    A4 = yVar;
                }
                if (A4 == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0509w.c0(obj);
            }
            t4 = yVar;
        } catch (Throwable th) {
            t4 = AbstractC0509w.t(th);
        }
        if (!(t4 instanceof Z2.k)) {
            B3.a0 a0Var2 = q0Var.f13239i;
            Map map4 = (Map) a0Var2.getValue();
            n3.i.f("<this>", map4);
            Map n02 = AbstractC0628B.n0(map4);
            n02.remove(str);
            int size = n02.size();
            if (size == 0) {
                n02 = a3.w.f7630d;
            } else if (size == 1) {
                n02 = AbstractC0628B.o0(n02);
            }
            a0Var2.getClass();
            a0Var2.l(null, n02);
        }
        Throwable a4 = Z2.l.a(t4);
        if (a4 != null) {
            B3.a0 a0Var3 = q0Var.f13239i;
            Map map5 = (Map) a0Var3.getValue();
            String message = a4.getMessage();
            if (message == null) {
                message = this.l;
            }
            O o4 = new O(message);
            n3.i.f("<this>", map5);
            if (map5.isEmpty()) {
                Map singletonMap = Collections.singletonMap(str, o4);
                n3.i.e("singletonMap(...)", singletonMap);
                map = singletonMap;
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(map5);
                linkedHashMap2.put(str, o4);
                map = linkedHashMap2;
            }
            a0Var3.getClass();
            a0Var3.l(null, map);
        }
        B3.a0 a0Var4 = q0Var.l;
        a0Var4.l(null, new Integer(((Number) a0Var4.getValue()).intValue() + 1));
        return yVar;
    }
}
