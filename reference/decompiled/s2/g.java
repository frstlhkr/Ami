package s2;

import f3.AbstractC0864c;
import java.time.Instant;
import java.time.ZonedDateTime;

/* loaded from: classes.dex */
public final class g extends AbstractC0864c {
    public r g;

    /* renamed from: h, reason: collision with root package name */
    public Object f12021h;

    /* renamed from: i, reason: collision with root package name */
    public Object f12022i;

    /* renamed from: j, reason: collision with root package name */
    public Instant f12023j;
    public ZonedDateTime k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f12024m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f12025n;

    /* renamed from: o, reason: collision with root package name */
    public int f12026o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(r rVar, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f12025n = rVar;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.f12024m = obj;
        this.f12026o |= Integer.MIN_VALUE;
        return this.f12025n.e(null, false, this);
    }
}
