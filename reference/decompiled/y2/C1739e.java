package y2;

import f3.AbstractC0864c;

/* renamed from: y2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1739e extends AbstractC0864c {
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f14660h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C1740f f14661i;

    /* renamed from: j, reason: collision with root package name */
    public int f14662j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1739e(C1740f c1740f, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f14661i = c1740f;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.f14660h = obj;
        this.f14662j |= Integer.MIN_VALUE;
        return this.f14661i.e(0, this);
    }
}
