package n2;

import Z2.y;
import com.ami.assistant.AmiApp;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.util.Iterator;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* renamed from: n2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1113a extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public Iterator f11019h;

    /* renamed from: i, reason: collision with root package name */
    public int f11020i;

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f11021j;
    public final /* synthetic */ AmiApp k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1113a(AmiApp amiApp, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.k = amiApp;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((C1113a) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        C1113a c1113a = new C1113a(this.k, interfaceC0829d);
        c1113a.f11021j = obj;
        return c1113a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0052 A[Catch: all -> 0x0016, TRY_LEAVE, TryCatch #0 {all -> 0x0016, blocks: (B:7:0x0012, B:9:0x004c, B:11:0x0052, B:24:0x0024, B:25:0x0044, B:27:0x0031), top: B:2:0x0006 }] */
    @Override // f3.AbstractC0862a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.Object r6) {
        /*
            r5 = this;
            e3.a r0 = e3.a.f9717d
            int r1 = r5.f11020i
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            java.util.Iterator r1 = r5.f11019h
            java.lang.Object r3 = r5.f11021j
            com.ami.assistant.AmiApp r3 = (com.ami.assistant.AmiApp) r3
            P1.AbstractC0509w.c0(r6)     // Catch: java.lang.Throwable -> L16
            goto L4c
        L16:
            r6 = move-exception
            goto L67
        L18:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L20:
            java.lang.Object r1 = r5.f11021j
            com.ami.assistant.AmiApp r1 = (com.ami.assistant.AmiApp) r1
            P1.AbstractC0509w.c0(r6)     // Catch: java.lang.Throwable -> L16
            goto L44
        L28:
            P1.AbstractC0509w.c0(r6)
            java.lang.Object r6 = r5.f11021j
            y3.x r6 = (y3.InterfaceC1783x) r6
            com.ami.assistant.AmiApp r1 = r5.k
            n2.c r6 = r1.a()     // Catch: java.lang.Throwable -> L16
            s2.r r6 = r6.b()     // Catch: java.lang.Throwable -> L16
            r5.f11021j = r1     // Catch: java.lang.Throwable -> L16
            r5.f11020i = r3     // Catch: java.lang.Throwable -> L16
            java.lang.Object r6 = r6.o(r5)     // Catch: java.lang.Throwable -> L16
            if (r6 != r0) goto L44
            return r0
        L44:
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Throwable -> L16
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L16
            r3 = r1
            r1 = r6
        L4c:
            boolean r6 = r1.hasNext()     // Catch: java.lang.Throwable -> L16
            if (r6 == 0) goto L6a
            java.lang.Object r6 = r1.next()     // Catch: java.lang.Throwable -> L16
            s2.b r6 = (s2.b) r6     // Catch: java.lang.Throwable -> L16
            r2.c r4 = r2.C1304c.f11920a     // Catch: java.lang.Throwable -> L16
            r5.f11021j = r3     // Catch: java.lang.Throwable -> L16
            r5.f11019h = r1     // Catch: java.lang.Throwable -> L16
            r5.f11020i = r2     // Catch: java.lang.Throwable -> L16
            java.lang.Object r6 = r4.c(r3, r6, r5)     // Catch: java.lang.Throwable -> L16
            if (r6 != r0) goto L4c
            return r0
        L67:
            P1.AbstractC0509w.t(r6)
        L6a:
            Z2.y r6 = Z2.y.f7513a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.C1113a.q(java.lang.Object):java.lang.Object");
    }
}
