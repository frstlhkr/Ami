package s2;

import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class m extends AbstractC0864c {
    public Object g;

    /* renamed from: h, reason: collision with root package name */
    public Object f12051h;

    /* renamed from: i, reason: collision with root package name */
    public Object f12052i;

    /* renamed from: j, reason: collision with root package name */
    public p2.e f12053j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f12054m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f12055n;

    /* renamed from: o, reason: collision with root package name */
    public int f12056o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f12055n = rVar;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.f12054m = obj;
        this.f12056o |= Integer.MIN_VALUE;
        return this.f12055n.m(0L, null, 0L, this);
    }
}
