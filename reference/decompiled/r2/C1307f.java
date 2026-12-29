package r2;

import G1.C0225y;
import d3.InterfaceC0829d;
import f3.AbstractC0864c;

/* renamed from: r2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1307f extends AbstractC0864c {
    public /* synthetic */ Object g;

    /* renamed from: h, reason: collision with root package name */
    public int f11924h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0225y f11925i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1307f(C0225y c0225y, InterfaceC0829d interfaceC0829d) {
        super(interfaceC0829d);
        this.f11925i = c0225y;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.g = obj;
        this.f11924h |= Integer.MIN_VALUE;
        return this.f11925i.k(null, this);
    }
}
