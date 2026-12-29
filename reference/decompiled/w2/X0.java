package w2;

import P1.AbstractC0509w;
import android.content.Context;
import d.C0817f;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import r2.AbstractC1305d;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class X0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f13736h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0817f f13737i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ y2.M f13738j;
    public final /* synthetic */ InterfaceC1783x k;
    public final /* synthetic */ String l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ S.Z f13739m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ S.Z f13740n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ S.Z f13741o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ S.Z f13742p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X0(Context context, C0817f c0817f, y2.M m4, InterfaceC1783x interfaceC1783x, String str, S.Z z4, S.Z z5, S.Z z6, S.Z z7, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13736h = context;
        this.f13737i = c0817f;
        this.f13738j = m4;
        this.k = interfaceC1783x;
        this.l = str;
        this.f13739m = z4;
        this.f13740n = z5;
        this.f13741o = z6;
        this.f13742p = z7;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        X0 x02 = (X0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj);
        Z2.y yVar = Z2.y.f7513a;
        x02.q(yVar);
        return yVar;
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new X0(this.f13736h, this.f13737i, this.f13738j, this.k, this.l, this.f13739m, this.f13740n, this.f13741o, this.f13742p, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        AbstractC0509w.c0(obj);
        if (O3.b.s(this.f13736h, "android.permission.RECORD_AUDIO") == 0) {
            AbstractC1305d.t(this.f13738j, this.k, this.l, this.f13739m, this.f13740n, this.f13741o, this.f13742p);
        } else {
            this.f13737i.W("android.permission.RECORD_AUDIO");
        }
        return Z2.y.f7513a;
    }
}
