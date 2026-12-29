package v2;

import P1.AbstractC0509w;
import android.net.Uri;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import t2.EnumC1367c;
import y2.C1752s;
import y2.C1753t;
import y3.AbstractC1785z;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class l0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13203h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f13204i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q0 f13205j;
    public final /* synthetic */ Uri k;
    public final /* synthetic */ EnumC1367c l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f13206m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f13207n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(q0 q0Var, Uri uri, EnumC1367c enumC1367c, String str, String str2, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13205j = q0Var;
        this.k = uri;
        this.l = enumC1367c;
        this.f13206m = str;
        this.f13207n = str2;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((l0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        l0 l0Var = new l0(this.f13205j, this.k, this.l, this.f13206m, this.f13207n, interfaceC0829d);
        l0Var.f13204i = obj;
        return l0Var;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        Object t4;
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13203h;
        Z2.y yVar = Z2.y.f7513a;
        q0 q0Var = this.f13205j;
        try {
            if (i4 == 0) {
                AbstractC0509w.c0(obj);
                Uri uri = this.k;
                EnumC1367c enumC1367c = this.l;
                C1753t c4 = q0Var.f13233b.c();
                this.f13203h = 1;
                c4.getClass();
                Object A4 = AbstractC1785z.A(y3.F.f14718b, new C1752s(c4, uri, enumC1367c, null), this);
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
            q0Var.f(this.f13206m);
        }
        Throwable a4 = Z2.l.a(t4);
        if (a4 != null) {
            q0Var.f(this.f13207n + ": " + a4.getMessage());
        }
        B3.a0 a0Var = q0Var.l;
        a0Var.l(null, new Integer(((Number) a0Var.getValue()).intValue() + 1));
        return yVar;
    }
}
