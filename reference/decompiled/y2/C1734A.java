package y2;

import P1.AbstractC0509w;
import android.content.Context;
import android.os.Build;
import android.speech.SpeechRecognizer;

/* renamed from: y2.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1734A implements InterfaceC1755v {

    /* renamed from: a, reason: collision with root package name */
    public final Context f14544a;

    /* renamed from: b, reason: collision with root package name */
    public SpeechRecognizer f14545b;

    public C1734A(Context context) {
        n3.i.f("context", context);
        this.f14544a = context;
    }

    @Override // y2.InterfaceC1755v
    public final boolean a() {
        return e();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // y2.InterfaceC1755v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(t2.EnumC1367c r9, int r10, m3.InterfaceC1086c r11, m3.InterfaceC1086c r12, f3.AbstractC0864c r13) {
        /*
            r8 = this;
            boolean r10 = r13 instanceof y2.C1756w
            if (r10 == 0) goto L13
            r10 = r13
            y2.w r10 = (y2.C1756w) r10
            int r0 = r10.f14697i
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r10.f14697i = r0
            goto L18
        L13:
            y2.w r10 = new y2.w
            r10.<init>(r8, r13)
        L18:
            java.lang.Object r13 = r10.g
            e3.a r0 = e3.a.f9717d
            int r1 = r10.f14697i
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            P1.AbstractC0509w.c0(r13)     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            goto L4e
        L27:
            r9 = move-exception
            goto L51
        L29:
            r9 = move-exception
            goto L7d
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            P1.AbstractC0509w.c0(r13)
            r10.f14697i = r2     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            F3.e r13 = y3.F.f14717a     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            z3.e r13 = D3.n.f1764a     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            y2.z r7 = new y2.z     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            r6 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r12
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            java.lang.Object r13 = y3.AbstractC1785z.A(r13, r7, r10)     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            if (r13 != r0) goto L4e
            return r0
        L4e:
            y2.o r13 = (y2.InterfaceC1749o) r13     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            goto L7c
        L51:
            y2.k r13 = new y2.k
            java.lang.Class r10 = r9.getClass()
            java.lang.String r10 = r10.getSimpleName()
            java.lang.String r9 = r9.getMessage()
            if (r9 != 0) goto L63
            java.lang.String r9 = ""
        L63:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Android recognizer failed: "
            r11.<init>(r12)
            r11.append(r10)
            java.lang.String r10 = " "
            r11.append(r10)
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            r13.<init>(r9)
        L7c:
            return r13
        L7d:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: y2.C1734A.b(t2.c, int, m3.c, m3.c, f3.c):java.lang.Object");
    }

    @Override // y2.InterfaceC1755v
    public final String c() {
        return e() ? "Android on-device recognizer" : "Android speech recognizer";
    }

    @Override // y2.InterfaceC1755v
    public final void cancel() {
        try {
            SpeechRecognizer speechRecognizer = this.f14545b;
            if (speechRecognizer != null) {
                speechRecognizer.stopListening();
            }
        } catch (Throwable th) {
            AbstractC0509w.t(th);
        }
    }

    public final boolean d() {
        return e() || SpeechRecognizer.isRecognitionAvailable(this.f14544a);
    }

    public final boolean e() {
        Object t4;
        boolean isOnDeviceRecognitionAvailable;
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                isOnDeviceRecognitionAvailable = SpeechRecognizer.isOnDeviceRecognitionAvailable(this.f14544a);
                t4 = Boolean.valueOf(isOnDeviceRecognitionAvailable);
            } catch (Throwable th) {
                t4 = AbstractC0509w.t(th);
            }
            Object obj = Boolean.FALSE;
            if (t4 instanceof Z2.k) {
                t4 = obj;
            }
            if (((Boolean) t4).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
