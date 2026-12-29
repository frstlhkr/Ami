package s2;

import f3.AbstractC0864c;
import java.time.Instant;
import java.time.ZoneId;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class n extends AbstractC0864c {
    public r g;

    /* renamed from: h, reason: collision with root package name */
    public ZoneId f12057h;

    /* renamed from: i, reason: collision with root package name */
    public G3.a f12058i;

    /* renamed from: j, reason: collision with root package name */
    public Instant f12059j;
    public Iterator k;
    public p2.e l;

    /* renamed from: m, reason: collision with root package name */
    public p2.e f12060m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f12061n;

    /* renamed from: o, reason: collision with root package name */
    public int f12062o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f12063p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ r f12064q;

    /* renamed from: r, reason: collision with root package name */
    public int f12065r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(r rVar, AbstractC0864c abstractC0864c) {
        super(abstractC0864c);
        this.f12064q = rVar;
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        this.f12063p = obj;
        this.f12065r |= Integer.MIN_VALUE;
        return this.f12064q.n(null, false, this);
    }
}
