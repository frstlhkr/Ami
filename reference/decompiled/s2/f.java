package s2;

import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class f extends AbstractC0864c {
    public Object g;

    /* renamed from: h, reason: collision with root package name */
    public Object f12016h;

    /* renamed from: i, reason: collision with root package name */
    public p2.e f12017i;

    /* renamed from: j, reason: collision with root package name */
    public p2.e f12018j;
    public long k;
    public /* synthetic */ Object l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r f12019m;

    /* renamed from: n, reason: collision with root package name */
    public int f12020n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(r rVar, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f12019m = rVar;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.l = obj;
        this.f12020n |= Integer.MIN_VALUE;
        return this.f12019m.d(0L, this);
    }
}
