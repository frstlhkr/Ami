package w2;

import P1.AbstractC0509w;
import android.content.Context;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import r1.AbstractC1300a;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class R0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13665h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f13666i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f13667j;
    public final /* synthetic */ String k;
    public final /* synthetic */ Context l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p2.b f13668m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ S.Z f13669n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ S.Z f13670o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ S.Z f13671p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(String str, String str2, String str3, Context context, p2.b bVar, S.Z z4, S.Z z5, S.Z z6, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13666i = str;
        this.f13667j = str2;
        this.k = str3;
        this.l = context;
        this.f13668m = bVar;
        this.f13669n = z4;
        this.f13670o = z5;
        this.f13671p = z6;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((R0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new R0(this.f13666i, this.f13667j, this.k, this.l, this.f13668m, this.f13669n, this.f13670o, this.f13671p, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        String str;
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13665h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            this.f13665h = 1;
            obj = AbstractC1300a.h(this.l, this.f13668m, this);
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
        if (str2 == null || v3.n.a0(str2)) {
            str = this.f13666i;
        } else {
            u2.f0 f0Var = u2.f0.f12757a;
            if (u2.f0.a((String) this.f13669n.getValue(), str2)) {
                str = this.f13667j + " (“" + str2 + "”)";
            } else {
                str = this.k + " (“" + str2 + "”)";
            }
        }
        this.f13670o.setValue(str);
        this.f13671p.setValue(Boolean.FALSE);
        return Z2.y.f7513a;
    }
}
