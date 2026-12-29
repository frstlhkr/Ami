package y2;

import f3.AbstractC0864c;

/* renamed from: y2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1735a extends AbstractC0864c {
    public /* synthetic */ Object g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1740f f14641h;

    /* renamed from: i, reason: collision with root package name */
    public int f14642i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1735a(C1740f c1740f, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f14641h = c1740f;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.g = obj;
        this.f14642i |= Integer.MIN_VALUE;
        return this.f14641h.a(this);
    }
}
