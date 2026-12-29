package v2;

import android.net.Uri;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import q2.C1234a;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class i0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public C1234a f13186h;

    /* renamed from: i, reason: collision with root package name */
    public int f13187i;

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f13188j;
    public final /* synthetic */ q0 k;
    public final /* synthetic */ Uri l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f13189m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f13190n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(q0 q0Var, Uri uri, String str, String str2, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.k = q0Var;
        this.l = uri;
        this.f13189m = str;
        this.f13190n = str2;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((i0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        i0 i0Var = new i0(this.k, this.l, this.f13189m, this.f13190n, interfaceC0829d);
        i0Var.f13188j = obj;
        return i0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x009d  */
    @Override // f3.AbstractC0862a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.Object r12) {
        /*
            r11 = this;
            e3.a r0 = e3.a.f9717d
            int r1 = r11.f13187i
            Z2.y r2 = Z2.y.f7513a
            v2.q0 r3 = r11.k
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L29
            if (r1 == r5) goto L1f
            if (r1 != r4) goto L17
            P1.AbstractC0509w.c0(r12)     // Catch: java.lang.Throwable -> L14
            goto L85
        L14:
            r12 = move-exception
            goto L87
        L17:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1f:
            q2.a r1 = r11.f13186h
            java.lang.Object r5 = r11.f13188j
            android.net.Uri r5 = (android.net.Uri) r5
            P1.AbstractC0509w.c0(r12)     // Catch: java.lang.Throwable -> L14
            goto L63
        L29:
            P1.AbstractC0509w.c0(r12)
            java.lang.Object r12 = r11.f13188j
            y3.x r12 = (y3.InterfaceC1783x) r12
            android.net.Uri r12 = r11.l
            q2.a r1 = q2.C1234a.f11637a     // Catch: java.lang.Throwable -> L14
            n2.c r6 = r3.f13233b     // Catch: java.lang.Throwable -> L14
            p2.l r6 = r6.a()     // Catch: java.lang.Throwable -> L14
            r11.f13188j = r12     // Catch: java.lang.Throwable -> L14
            r11.f13186h = r1     // Catch: java.lang.Throwable -> L14
            r11.f13187i = r5     // Catch: java.lang.Throwable -> L14
            r6.getClass()     // Catch: java.lang.Throwable -> L14
            java.lang.String r5 = "SELECT * FROM reminders ORDER BY createdAt ASC"
            r7 = 0
            c2.r r5 = c2.r.a(r7, r5)     // Catch: java.lang.Throwable -> L14
            android.os.CancellationSignal r7 = new android.os.CancellationSignal     // Catch: java.lang.Throwable -> L14
            r7.<init>()     // Catch: java.lang.Throwable -> L14
            p2.i r8 = new p2.i     // Catch: java.lang.Throwable -> L14
            r9 = 5
            r8.<init>(r6, r5, r9)     // Catch: java.lang.Throwable -> L14
            java.lang.Object r5 = r6.f11561b     // Catch: java.lang.Throwable -> L14
            com.ami.assistant.data.AmiDatabase_Impl r5 = (com.ami.assistant.data.AmiDatabase_Impl) r5     // Catch: java.lang.Throwable -> L14
            java.lang.Object r5 = c2.g.a(r5, r7, r8, r11)     // Catch: java.lang.Throwable -> L14
            if (r5 != r0) goto L60
            return r0
        L60:
            r10 = r5
            r5 = r12
            r12 = r10
        L63:
            java.util.List r12 = (java.util.List) r12     // Catch: java.lang.Throwable -> L14
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L14
            r1.getClass()     // Catch: java.lang.Throwable -> L14
            java.lang.String r12 = q2.C1234a.b(r12, r6)     // Catch: java.lang.Throwable -> L14
            F3.d r1 = y3.F.f14718b     // Catch: java.lang.Throwable -> L14
            v2.h0 r6 = new v2.h0     // Catch: java.lang.Throwable -> L14
            r7 = 0
            r6.<init>(r5, r12, r7)     // Catch: java.lang.Throwable -> L14
            r11.f13188j = r7     // Catch: java.lang.Throwable -> L14
            r11.f13186h = r7     // Catch: java.lang.Throwable -> L14
            r11.f13187i = r4     // Catch: java.lang.Throwable -> L14
            java.lang.Object r12 = y3.AbstractC1785z.A(r1, r6, r11)     // Catch: java.lang.Throwable -> L14
            if (r12 != r0) goto L85
            return r0
        L85:
            r12 = r2
            goto L8b
        L87:
            Z2.k r12 = P1.AbstractC0509w.t(r12)
        L8b:
            boolean r0 = r12 instanceof Z2.k
            if (r0 != 0) goto L97
            r0 = r12
            Z2.y r0 = (Z2.y) r0
            java.lang.String r0 = r11.f13189m
            r3.f(r0)
        L97:
            java.lang.Throwable r12 = Z2.l.a(r12)
            if (r12 == 0) goto Lba
            java.lang.String r12 = r12.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r11.f13190n
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            r3.f(r12)
        Lba:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.i0.q(java.lang.Object):java.lang.Object");
    }
}
