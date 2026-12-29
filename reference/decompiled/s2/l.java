package s2;

import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class l extends AbstractC0864c {
    public r g;

    /* renamed from: h, reason: collision with root package name */
    public Object f12046h;

    /* renamed from: i, reason: collision with root package name */
    public Object f12047i;

    /* renamed from: j, reason: collision with root package name */
    public p2.e f12048j;
    public int k;
    public /* synthetic */ Object l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r f12049m;

    /* renamed from: n, reason: collision with root package name */
    public int f12050n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(r rVar, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f12049m = rVar;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.l = obj;
        this.f12050n |= Integer.MIN_VALUE;
        return this.f12049m.k(null, this);
    }
}
