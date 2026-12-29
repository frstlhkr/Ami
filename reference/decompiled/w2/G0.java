package w2;

import P1.AbstractC0509w;
import android.content.Context;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import t2.EnumC1367c;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class G0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13577h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f13578i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f13579j;
    public final /* synthetic */ EnumC1367c k;
    public final /* synthetic */ p2.b l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(Context context, String str, EnumC1367c enumC1367c, p2.b bVar, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13578i = context;
        this.f13579j = str;
        this.k = enumC1367c;
        this.l = bVar;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((G0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new G0(this.f13578i, this.f13579j, this.k, this.l, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13577h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            y2.J e4 = O3.b.H(this.f13578i).e();
            p2.b bVar = this.l;
            EnumC1367c enumC1367c = this.k;
            String e5 = bVar.e(enumC1367c);
            this.f13577h = 1;
            if (e4.d(this.f13579j, enumC1367c, e5, bVar.f11505j, bVar.f11507n, bVar.f11508o, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        return Z2.y.f7513a;
    }
}
