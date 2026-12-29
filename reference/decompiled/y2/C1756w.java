package y2;

import f3.AbstractC0864c;

/* renamed from: y2.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1756w extends AbstractC0864c {
    public /* synthetic */ Object g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1734A f14696h;

    /* renamed from: i, reason: collision with root package name */
    public int f14697i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1756w(C1734A c1734a, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f14696h = c1734a;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.g = obj;
        this.f14697i |= Integer.MIN_VALUE;
        return this.f14696h.b(null, 0, null, null, this);
    }
}
