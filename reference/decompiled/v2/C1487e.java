package v2;

import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1084a;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* renamed from: v2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1487e extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f13162h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X1.D f13163i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1084a f13164j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1487e(String str, X1.D d4, InterfaceC1084a interfaceC1084a, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13162h = str;
        this.f13163i = d4;
        this.f13164j = interfaceC1084a;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        C1487e c1487e = (C1487e) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj);
        Z2.y yVar = Z2.y.f7513a;
        c1487e.q(yVar);
        return yVar;
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new C1487e(this.f13162h, this.f13163i, this.f13164j, interfaceC0829d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (r4.equals("reminders") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        if (r4.equals("history") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        if (r4.equals("home") != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if (r4.equals("settings") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x004b, code lost:
    
        r1.l(r4, new u2.N(5));
     */
    @Override // f3.AbstractC0862a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.Object r4) {
        /*
            r3 = this;
            e3.a r0 = e3.a.f9717d
            P1.AbstractC0509w.c0(r4)
            java.lang.String r4 = r3.f13162h
            if (r4 == 0) goto L63
            int r0 = r4.hashCode()
            X1.D r1 = r3.f13163i
            switch(r0) {
                case 3208415: goto L43;
                case 112386354: goto L2e;
                case 926934164: goto L25;
                case 1103187521: goto L1c;
                case 1434631203: goto L13;
                default: goto L12;
            }
        L12:
            goto L55
        L13:
            java.lang.String r0 = "settings"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L4b
            goto L55
        L1c:
            java.lang.String r0 = "reminders"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L4b
            goto L55
        L25:
            java.lang.String r0 = "history"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L4b
            goto L55
        L2e:
            java.lang.String r0 = "voice"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L37
            goto L55
        L37:
            u2.N r4 = new u2.N
            r0 = 6
            r4.<init>(r0)
            java.lang.String r0 = "settings/voice"
            r1.l(r0, r4)
            goto L5e
        L43:
            java.lang.String r0 = "home"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L55
        L4b:
            u2.N r0 = new u2.N
            r2 = 5
            r0.<init>(r2)
            r1.l(r4, r0)
            goto L5e
        L55:
            u2.N r0 = new u2.N
            r2 = 7
            r0.<init>(r2)
            r1.l(r4, r0)
        L5e:
            m3.a r4 = r3.f13164j
            r4.b()
        L63:
            Z2.y r4 = Z2.y.f7513a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.C1487e.q(java.lang.Object):java.lang.Object");
    }
}
