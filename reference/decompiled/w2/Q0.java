package w2;

import A.AbstractC0016j;
import P1.AbstractC0509w;
import a3.AbstractC0644m;
import android.content.Context;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import r1.AbstractC1300a;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class Q0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13660h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f13661i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f13662j;
    public final /* synthetic */ p2.b k;
    public final /* synthetic */ S.Z l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ S.Z f13663m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ S.Z f13664n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q0(String str, Context context, p2.b bVar, S.Z z4, S.Z z5, S.Z z6, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13661i = str;
        this.f13662j = context;
        this.k = bVar;
        this.l = z4;
        this.f13663m = z5;
        this.f13664n = z6;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((Q0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new Q0(this.f13661i, this.f13662j, this.k, this.l, this.f13663m, this.f13664n, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        String str;
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13660h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            this.f13660h = 1;
            obj = AbstractC1300a.h(this.f13662j, this.k, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        String str2 = (String) obj;
        if (str2 != null && !v3.n.a0(str2)) {
            u2.f0 f0Var = u2.f0.f12757a;
            this.l.setValue(AbstractC0644m.w0(AbstractC0644m.G0(4, u2.f0.e(str2)), " ", null, null, null, 62));
        }
        if (str2 == null || (str = AbstractC0016j.t("“", str2, "”")) == null) {
            str = this.f13661i;
        }
        this.f13663m.setValue(str);
        this.f13664n.setValue(Boolean.FALSE);
        return Z2.y.f7513a;
    }
}
