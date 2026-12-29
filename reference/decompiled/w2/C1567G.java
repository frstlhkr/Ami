package w2;

import P1.AbstractC0509w;
import android.content.Context;
import d.C0817f;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import v2.C1505x;
import v2.C1507z;
import y3.AbstractC1785z;
import y3.InterfaceC1783x;

/* renamed from: w2.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1567G extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f13572h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C1507z f13573i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f13574j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ Context l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ S.Z f13575m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0817f f13576n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1567G(C1507z c1507z, String str, boolean z4, Context context, S.Z z5, C0817f c0817f, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13573i = c1507z;
        this.f13574j = str;
        this.k = z4;
        this.l = context;
        this.f13575m = z5;
        this.f13576n = c0817f;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C1567G c1567g = (C1567G) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj);
        Z2.y yVar = Z2.y.f7513a;
        c1567g.q(yVar);
        return yVar;
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        C1567G c1567g = new C1567G(this.f13573i, this.f13574j, this.k, this.l, this.f13575m, this.f13576n, interfaceC0829d);
        c1567g.f13572h = obj;
        return c1567g;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        InterfaceC1783x interfaceC1783x = (InterfaceC1783x) this.f13572h;
        C1507z c1507z = this.f13573i;
        AbstractC1785z.s(androidx.lifecycle.U.k(c1507z), null, null, new C1505x(c1507z, null), 3);
        Context context = this.l;
        AbstractC1785z.s(interfaceC1783x, null, null, new C1566F(context, null), 3);
        S.Z z4 = this.f13575m;
        if (!((Boolean) z4.getValue()).booleanValue()) {
            z4.setValue(Boolean.TRUE);
            String str = this.f13574j;
            if (!v3.n.a0(str)) {
                c1507z.i(str);
            } else if (this.k) {
                if (O3.b.s(context, "android.permission.RECORD_AUDIO") == 0) {
                    c1507z.g();
                } else {
                    this.f13576n.W("android.permission.RECORD_AUDIO");
                }
            }
        }
        return Z2.y.f7513a;
    }
}
