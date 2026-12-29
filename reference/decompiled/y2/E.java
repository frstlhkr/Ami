package y2;

import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class E extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f14554h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f14555i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ J f14556j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(J j2, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f14556j = j2;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((E) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        E e4 = new E(this.f14556j, interfaceC0829d);
        e4.f14555i = obj;
        return e4;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:14|(4:17|(2:19|(2:21|(1:23)(2:25|26))(2:27|28))|29|(1:31))|32|33|34|(1:36)|38|29|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        if (((java.lang.Boolean) y3.AbstractC1785z.y(r1)).booleanValue() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007b, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
    
        P1.AbstractC0509w.t(r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad A[RETURN] */
    @Override // f3.AbstractC0862a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.Object r9) {
        /*
            r8 = this;
            e3.a r0 = e3.a.f9717d
            int r1 = r8.f14554h
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            P1.AbstractC0509w.c0(r9)
            goto Lae
        Le:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L16:
            P1.AbstractC0509w.c0(r9)
            java.lang.Object r9 = r8.f14555i
            y3.x r9 = (y3.InterfaceC1783x) r9
            n3.t r9 = new n3.t
            r9.<init>()
            y2.J r1 = r8.f14556j
            y3.l r3 = r1.f14577c
            r9.f11053d = r3
            android.speech.tts.TextToSpeech r1 = r1.f14576b
            r4 = 0
            if (r1 == 0) goto L65
            if (r3 == 0) goto L65
            y3.j0 r3 = (y3.j0) r3
            java.lang.Object r1 = r3.P()
            boolean r1 = r1 instanceof y3.V
            if (r1 != 0) goto L9e
            java.lang.Object r1 = r9.f11053d
            y3.l r1 = (y3.InterfaceC1772l) r1
            y3.m r1 = (y3.C1773m) r1
            java.lang.Object r1 = r1.P()
            boolean r3 = r1 instanceof y3.V
            if (r3 != 0) goto L5d
            boolean r3 = r1 instanceof y3.C1775o
            if (r3 != 0) goto L58
            java.lang.Object r1 = y3.AbstractC1785z.y(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L9e
            goto L65
        L58:
            y3.o r1 = (y3.C1775o) r1
            java.lang.Throwable r9 = r1.f14773a
            throw r9
        L5d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "This job has not completed yet"
            r9.<init>(r0)
            throw r9
        L65:
            y3.m r1 = new y3.m
            r1.<init>(r2)
            r1.S(r4)
            r9.f11053d = r1
            y2.J r3 = r8.f14556j
            r3.f14577c = r1
            android.speech.tts.TextToSpeech r1 = r3.f14576b     // Catch: java.lang.Throwable -> L7b
            if (r1 == 0) goto L7f
            r1.shutdown()     // Catch: java.lang.Throwable -> L7b
            goto L7f
        L7b:
            r1 = move-exception
            P1.AbstractC0509w.t(r1)
        L7f:
            y2.J r1 = r8.f14556j
            android.speech.tts.TextToSpeech r3 = new android.speech.tts.TextToSpeech
            y2.J r5 = r8.f14556j
            com.ami.assistant.AmiApp r5 = r5.f14575a
            android.content.Context r5 = r5.getApplicationContext()
            y2.J r6 = r8.f14556j
            y2.C r7 = new y2.C
            r7.<init>()
            r3.<init>(r5, r7)
            y2.J r5 = r8.f14556j
            y2.F r5 = r5.f14580f
            r3.setOnUtteranceProgressListener(r5)
            r1.f14576b = r3
        L9e:
            y2.D r1 = new y2.D
            r1.<init>(r9, r4)
            r8.f14554h = r2
            r2 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r9 = y3.AbstractC1785z.B(r2, r1, r8)
            if (r9 != r0) goto Lae
            return r0
        Lae:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            if (r9 == 0) goto Lb7
            boolean r9 = r9.booleanValue()
            goto Lbe
        Lb7:
            y2.J r9 = r8.f14556j
            java.lang.String r0 = "TextToSpeech init timeout"
            r9.f14579e = r0
            r9 = 0
        Lbe:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: y2.E.q(java.lang.Object):java.lang.Object");
    }
}
