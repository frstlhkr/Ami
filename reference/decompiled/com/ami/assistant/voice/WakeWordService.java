package com.ami.assistant.voice;

import B3.L;
import B3.a0;
import P1.AbstractC0509w;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.ToneGenerator;
import android.os.Build;
import android.os.PowerManager;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import androidx.lifecycle.AbstractServiceC0700y;
import androidx.lifecycle.U;
import com.ami.assistant.R;
import k1.AbstractC0982A;
import k1.w;
import k1.z;
import n3.i;
import n3.p;
import org.vosk.Recognizer;
import org.vosk.android.SpeechService;
import r2.C1304c;
import u2.f0;
import v3.n;
import y2.T;
import y2.V;
import y2.Y;
import y2.Z;
import y3.AbstractC1785z;
import y3.C1767g;
import y3.q0;

/* loaded from: classes.dex */
public final class WakeWordService extends AbstractServiceC0700y {

    /* renamed from: h, reason: collision with root package name */
    public static final a0 f9052h;

    /* renamed from: i, reason: collision with root package name */
    public static final a0 f9053i;

    /* renamed from: j, reason: collision with root package name */
    public static final a0 f9054j;
    public static final a0 k;
    public static final a0 l;

    /* renamed from: e, reason: collision with root package name */
    public q0 f9055e;

    /* renamed from: f, reason: collision with root package name */
    public PowerManager.WakeLock f9056f;
    public volatile SpeechService g;

    static {
        a0 c4 = L.c(T.f14615d);
        f9052h = c4;
        f9053i = c4;
        f9054j = L.c(null);
        k = L.c("");
        l = L.c(Boolean.FALSE);
    }

    public static final void a(String str, q0 q0Var, WakeWordService wakeWordService, SpeechService speechService, Recognizer recognizer, p pVar, C1767g c1767g, String str2) {
        if (n.a0(str2)) {
            return;
        }
        a0 a0Var = k;
        a0Var.getClass();
        a0Var.l(null, str2);
        f0 f0Var = f0.f12757a;
        if (f0.a(str, str2)) {
            q0Var.a(null);
            try {
                speechService.stop();
                speechService.shutdown();
            } catch (Throwable th) {
                AbstractC0509w.t(th);
            }
            try {
                recognizer.close();
            } catch (Throwable th2) {
                AbstractC0509w.t(th2);
            }
            wakeWordService.g = null;
            if (pVar.f11049d) {
                return;
            }
            pVar.f11049d = true;
            if (c1767g.x()) {
                c1767g.s(Boolean.TRUE);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:39|(1:41)(4:92|(2:93|(2:95|(1:98)(1:97))(2:103|104))|99|(1:101)(1:102))|42|(4:45|(5:47|(4:50|(2:52|53)(1:55)|54|48)|56|57|58)(1:60)|59|43)|61|62|(3:86|87|(6:89|65|66|67|68|(1:82)(3:70|71|(2:73|(1:80)(3:75|76|(1:79)(6:78|12|13|14|15|(0))))(4:81|14|15|(0)))))|64|65|66|67|68|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x02d7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x02d8, code lost:
    
        r2 = r14;
        r12 = r15;
        r4.close();
        com.ami.assistant.voice.WakeWordService.f9054j.j(r0.getMessage());
        r2.s(java.lang.Boolean.FALSE);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v18, types: [p2.b, t2.c] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v5, types: [d3.d, java.lang.Object, p2.b, t2.c] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0161 -> B:15:0x00a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x034d -> B:12:0x0044). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0355 -> B:14:0x0351). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(com.ami.assistant.voice.WakeWordService r23, android.app.PendingIntent r24, f3.AbstractC0864c r25) {
        /*
            Method dump skipped, instructions count: 876
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ami.assistant.voice.WakeWordService.d(com.ami.assistant.voice.WakeWordService, android.app.PendingIntent, f3.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0255 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x01fb -> B:12:0x0203). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(t2.EnumC1367c r21, f3.AbstractC0864c r22) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ami.assistant.voice.WakeWordService.e(t2.c, f3.c):java.lang.Object");
    }

    public final void f(boolean z4) {
        if (z4) {
            try {
                ToneGenerator toneGenerator = new ToneGenerator(5, 80);
                toneGenerator.startTone(25, 180);
                AbstractC1785z.s(U.i(this), null, null, new V(toneGenerator, null), 3);
            } catch (Throwable th) {
                AbstractC0509w.t(th);
            }
        }
        try {
            Vibrator vibrator = (Vibrator) getSystemService(Vibrator.class);
            if (vibrator != null) {
                vibrator.vibrate(VibrationEffect.createOneShot(60L, -1));
            }
        } catch (Throwable th2) {
            AbstractC0509w.t(th2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0081 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(java.lang.String r10, t2.EnumC1367c r11, f3.AbstractC0864c r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof y2.d0
            if (r0 == 0) goto L14
            r0 = r12
            y2.d0 r0 = (y2.d0) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.l = r1
        L12:
            r8 = r0
            goto L1a
        L14:
            y2.d0 r0 = new y2.d0
            r0.<init>(r9, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r8.f14659j
            e3.a r0 = e3.a.f9717d
            int r1 = r8.l
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3f
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            P1.AbstractC0509w.c0(r12)
            goto L82
        L2c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L34:
            t2.c r11 = r8.f14658i
            java.lang.String r10 = r8.f14657h
            com.ami.assistant.voice.WakeWordService r1 = r8.g
            P1.AbstractC0509w.c0(r12)
        L3d:
            r3 = r11
            goto L5d
        L3f:
            P1.AbstractC0509w.c0(r12)
            n2.c r12 = O3.b.H(r9)
            p2.p r12 = r12.d()
            r8.g = r9
            r8.f14657h = r10
            r8.f14658i = r11
            r8.l = r3
            B3.p r12 = r12.f11606b
            java.lang.Object r12 = B3.L.k(r12, r8)
            if (r12 != r0) goto L5b
            return r0
        L5b:
            r1 = r9
            goto L3d
        L5d:
            p2.b r12 = (p2.b) r12
            n2.c r11 = O3.b.H(r1)
            y2.J r1 = r11.e()
            java.lang.String r4 = r12.e(r3)
            p2.r r7 = p2.r.f11611f
            r11 = 0
            r8.g = r11
            r8.f14657h = r11
            r8.f14658i = r11
            r8.l = r2
            float r5 = r12.f11505j
            float r6 = r12.f11507n
            r2 = r10
            java.lang.Enum r10 = r1.d(r2, r3, r4, r5, r6, r7, r8)
            if (r10 != r0) goto L82
            return r0
        L82:
            Z2.y r10 = Z2.y.f7513a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ami.assistant.voice.WakeWordService.h(java.lang.String, t2.c, f3.c):java.lang.Object");
    }

    public final void i(String str, PendingIntent pendingIntent) {
        if (C1304c.a(this)) {
            try {
                new w(this).a(9001, C1304c.d(this, str, pendingIntent));
            } catch (SecurityException unused) {
            }
        }
    }

    @Override // androidx.lifecycle.AbstractServiceC0700y, android.app.Service
    public final void onDestroy() {
        q0 q0Var = this.f9055e;
        if (q0Var != null) {
            q0Var.a(null);
        }
        try {
            SpeechService speechService = this.g;
            if (speechService != null) {
                speechService.stop();
            }
            SpeechService speechService2 = this.g;
            if (speechService2 != null) {
                speechService2.shutdown();
            }
        } catch (Throwable th) {
            AbstractC0509w.t(th);
        }
        PowerManager.WakeLock wakeLock = this.f9056f;
        if (wakeLock != null && wakeLock.isHeld()) {
            wakeLock.release();
        }
        a0 a0Var = f9052h;
        T t4 = T.f14615d;
        a0Var.getClass();
        a0Var.l(null, t4);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i4, int i5) {
        a0 a0Var = f9054j;
        a0 a0Var2 = f9052h;
        super.onStartCommand(intent, i4, i5);
        if (i.a(intent != null ? intent.getAction() : null, "com.ami.assistant.action.STOP_WAKE")) {
            AbstractC1785z.s(U.i(this), null, null, new Y(this, null), 3);
            stopSelf();
            return 2;
        }
        PendingIntent service = PendingIntent.getService(this, 1, new Intent(this, (Class<?>) WakeWordService.class).setAction("com.ami.assistant.action.STOP_WAKE"), 67108864);
        try {
            String string = getString(R.string.listening_starting);
            i.e("getString(...)", string);
            i.c(service);
            Notification d4 = C1304c.d(this, string, service);
            int i6 = Build.VERSION.SDK_INT;
            int i7 = i6 >= 30 ? 128 : 0;
            if (i6 >= 34) {
                AbstractC0982A.a(this, 9001, d4, i7);
            } else if (i6 >= 29) {
                z.a(this, 9001, d4, i7);
            } else {
                startForeground(9001, d4);
            }
            q0 q0Var = this.f9055e;
            if (q0Var == null || !q0Var.c()) {
                T t4 = T.f14616e;
                a0Var2.getClass();
                a0Var2.l(null, t4);
                a0Var.j(null);
                PowerManager.WakeLock wakeLock = this.f9056f;
                if (wakeLock == null || !wakeLock.isHeld()) {
                    PowerManager.WakeLock newWakeLock = ((PowerManager) getSystemService(PowerManager.class)).newWakeLock(1, "Ami:WakeWord");
                    newWakeLock.setReferenceCounted(false);
                    newWakeLock.acquire();
                    this.f9056f = newWakeLock;
                }
                this.f9055e = AbstractC1785z.s(U.i(this), null, null, new Z(this, service, null), 3);
            }
            return 1;
        } catch (Exception e4) {
            Log.w("AmiWake", "Cannot start microphone foreground service", e4);
            a0Var.j(getString(R.string.wake_error_background_start));
            T t5 = T.f14620j;
            a0Var2.getClass();
            a0Var2.l(null, t5);
            stopSelf();
            return 2;
        }
    }
}
