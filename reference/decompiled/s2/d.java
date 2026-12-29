package s2;

import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class d extends AbstractC0864c {
    public Object g;

    /* renamed from: h, reason: collision with root package name */
    public Object f12008h;

    /* renamed from: i, reason: collision with root package name */
    public p2.e f12009i;

    /* renamed from: j, reason: collision with root package name */
    public p2.e f12010j;
    public long k;
    public /* synthetic */ Object l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r f12011m;

    /* renamed from: n, reason: collision with root package name */
    public int f12012n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(r rVar, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f12011m = rVar;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.l = obj;
        this.f12012n |= Integer.MIN_VALUE;
        return this.f12011m.b(0L, this);
    }
}
