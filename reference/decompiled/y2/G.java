package y2;

import f3.AbstractC0864c;
import t2.EnumC1367c;

/* loaded from: classes.dex */
public final class G extends AbstractC0864c {
    public Object g;

    /* renamed from: h, reason: collision with root package name */
    public Object f14558h;

    /* renamed from: i, reason: collision with root package name */
    public EnumC1367c f14559i;

    /* renamed from: j, reason: collision with root package name */
    public String f14560j;
    public p2.r k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f14561m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f14562n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ J f14563o;

    /* renamed from: p, reason: collision with root package name */
    public int f14564p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(J j2, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f14563o = j2;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.f14562n = obj;
        this.f14564p |= Integer.MIN_VALUE;
        return this.f14563o.d(null, null, null, 0.0f, 0.0f, null, this);
    }
}
