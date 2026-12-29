package r2;

import f3.AbstractC0864c;

/* loaded from: classes.dex */
public final class z extends AbstractC0864c {
    public p2.e g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f11979h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C1304c f11980i;

    /* renamed from: j, reason: collision with root package name */
    public int f11981j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(C1304c c1304c, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f11980i = c1304c;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.f11979h = obj;
        this.f11981j |= Integer.MIN_VALUE;
        return this.f11980i.e(null, null, this);
    }
}
