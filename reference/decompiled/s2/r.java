package s2;

import P1.AbstractC0509w;
import Z2.y;
import com.ami.assistant.data.AmiDatabase_Impl;
import f3.AbstractC0864c;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import m3.InterfaceC1084a;
import r2.F;
import t2.C1369e;
import t2.EnumC1366b;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: e, reason: collision with root package name */
    public static final DateTimeFormatter f12082e = DateTimeFormatter.ofPattern("HH:mm");

    /* renamed from: a, reason: collision with root package name */
    public final U.g f12083a;

    /* renamed from: b, reason: collision with root package name */
    public final o2.c f12084b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1084a f12085c;

    /* renamed from: d, reason: collision with root package name */
    public final G3.d f12086d;

    public r(U.g gVar, o2.c cVar) {
        L3.n nVar = new L3.n(5);
        n3.i.f("scheduler", cVar);
        this.f12083a = gVar;
        this.f12084b = cVar;
        this.f12085c = nVar;
        this.f12086d = G3.e.a();
    }

    public final p2.e a(p2.e eVar, Instant instant) {
        long epochMilli = instant.toEpochMilli();
        if (!eVar.h()) {
            return p2.e.a(eVar, 0L, null, 0L, null, null, null, null, 0, 0, 0, null, "FIRED", epochMilli, null, Long.valueOf(epochMilli), null, 0, 1929215);
        }
        Instant ofEpochMilli = Instant.ofEpochMilli(eVar.f11532c);
        n3.i.e("ofEpochMilli(...)", ofEpochMilli);
        Instant instant2 = (Instant) AbstractC0509w.P(instant, ofEpochMilli);
        C1369e e4 = eVar.e();
        LocalDate b4 = eVar.b();
        LocalTime parse = LocalTime.parse(eVar.f11534e);
        n3.i.e("parse(...)", parse);
        ZonedDateTime y4 = F.y(e4, b4, parse, eVar.g(), instant2);
        if (y4 == null) {
            return p2.e.a(eVar, 0L, null, 0L, null, null, null, null, 0, 0, 0, null, "FIRED", epochMilli, null, Long.valueOf(epochMilli), null, 0, 1929215);
        }
        this.f12084b.d(eVar.f11530a, EnumC1317a.f11994d, y4.toInstant().toEpochMilli());
        return p2.e.a(eVar, 0L, null, y4.toInstant().toEpochMilli(), null, null, null, null, 0, 0, 0, null, null, epochMilli, null, Long.valueOf(epochMilli), null, 0, 1933307);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x012d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b8 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:15:0x003b, B:39:0x006d, B:40:0x00b1, B:43:0x00b8, B:48:0x0097), top: B:8:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x007f  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r36, f3.AbstractC0864c r38) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.r.b(long, f3.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9, types: [G3.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(f3.AbstractC0864c r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof s2.e
            if (r0 == 0) goto L13
            r0 = r11
            s2.e r0 = (s2.e) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            s2.e r0 = new s2.e
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f12014i
            e3.a r1 = e3.a.f9717d
            int r2 = r0.k
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L49
            if (r2 == r5) goto L41
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            P1.AbstractC0509w.c0(r11)
            goto La3
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L37:
            G3.a r2 = r0.f12013h
            s2.r r4 = r0.g
            P1.AbstractC0509w.c0(r11)     // Catch: java.lang.Throwable -> L3f
            goto L8a
        L3f:
            r11 = move-exception
            goto La4
        L41:
            G3.a r2 = r0.f12013h
            s2.r r5 = r0.g
            P1.AbstractC0509w.c0(r11)
            goto L5d
        L49:
            P1.AbstractC0509w.c0(r11)
            r0.g = r10
            G3.d r11 = r10.f12086d
            r0.f12013h = r11
            r0.k = r5
            java.lang.Object r2 = r11.c(r6, r0)
            if (r2 != r1) goto L5b
            return r1
        L5b:
            r5 = r10
            r2 = r11
        L5d:
            U.g r11 = r5.f12083a     // Catch: java.lang.Throwable -> L3f
            r0.g = r5     // Catch: java.lang.Throwable -> L3f
            r0.f12013h = r2     // Catch: java.lang.Throwable -> L3f
            r0.k = r4     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r11 = r11.f6942e     // Catch: java.lang.Throwable -> L3f
            p2.l r11 = (p2.l) r11     // Catch: java.lang.Throwable -> L3f
            r11.getClass()     // Catch: java.lang.Throwable -> L3f
            java.lang.String r4 = "SELECT * FROM reminders WHERE status = 'ACTIVE' ORDER BY createdAt DESC, id DESC LIMIT 1"
            r7 = 0
            c2.r r4 = c2.r.a(r7, r4)     // Catch: java.lang.Throwable -> L3f
            android.os.CancellationSignal r7 = new android.os.CancellationSignal     // Catch: java.lang.Throwable -> L3f
            r7.<init>()     // Catch: java.lang.Throwable -> L3f
            p2.i r8 = new p2.i     // Catch: java.lang.Throwable -> L3f
            r9 = 6
            r8.<init>(r11, r4, r9)     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r11 = r11.f11561b     // Catch: java.lang.Throwable -> L3f
            com.ami.assistant.data.AmiDatabase_Impl r11 = (com.ami.assistant.data.AmiDatabase_Impl) r11     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r11 = c2.g.a(r11, r7, r8, r0)     // Catch: java.lang.Throwable -> L3f
            if (r11 != r1) goto L89
            return r1
        L89:
            r4 = r5
        L8a:
            p2.e r11 = (p2.e) r11     // Catch: java.lang.Throwable -> L3f
            G3.d r2 = (G3.d) r2
            r2.e(r6)
            if (r11 != 0) goto L94
            return r6
        L94:
            r0.g = r6
            r0.f12013h = r6
            r0.k = r3
            long r2 = r11.f11530a
            java.lang.Object r11 = r4.b(r2, r0)
            if (r11 != r1) goto La3
            return r1
        La3:
            return r11
        La4:
            G3.d r2 = (G3.d) r2
            r2.e(r6)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.r.c(f3.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x015a A[Catch: all -> 0x015f, TryCatch #1 {all -> 0x015f, blocks: (B:26:0x0154, B:28:0x015a, B:29:0x0164, B:34:0x0162), top: B:25:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0177 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0162 A[Catch: all -> 0x015f, TryCatch #1 {all -> 0x015f, blocks: (B:26:0x0154, B:28:0x015a, B:29:0x0164, B:34:0x0162), top: B:25:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b8 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:15:0x003b, B:43:0x006d, B:44:0x00b1, B:47:0x00b8, B:49:0x00be, B:51:0x00cd, B:53:0x00d5, B:54:0x013a, B:58:0x0102, B:60:0x0097), top: B:8:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x007f  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(long r36, f3.AbstractC0864c r38) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.r.d(long, f3.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x005f: MOVE (r4 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:80:0x005f */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0102 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #1 {all -> 0x003e, blocks: (B:13:0x0038, B:15:0x01cc, B:25:0x00fe, B:27:0x0102, B:31:0x0111, B:33:0x0119, B:35:0x012f, B:36:0x0136, B:39:0x014d, B:40:0x0153, B:42:0x0165, B:45:0x0171, B:50:0x0132), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012f A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:13:0x0038, B:15:0x01cc, B:25:0x00fe, B:27:0x0102, B:31:0x0111, B:33:0x0119, B:35:0x012f, B:36:0x0136, B:39:0x014d, B:40:0x0153, B:42:0x0165, B:45:0x0171, B:50:0x0132), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x014d A[Catch: all -> 0x003e, TRY_ENTER, TryCatch #1 {all -> 0x003e, blocks: (B:13:0x0038, B:15:0x01cc, B:25:0x00fe, B:27:0x0102, B:31:0x0111, B:33:0x0119, B:35:0x012f, B:36:0x0136, B:39:0x014d, B:40:0x0153, B:42:0x0165, B:45:0x0171, B:50:0x0132), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0132 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:13:0x0038, B:15:0x01cc, B:25:0x00fe, B:27:0x0102, B:31:0x0111, B:33:0x0119, B:35:0x012f, B:36:0x0136, B:39:0x014d, B:40:0x0153, B:42:0x0165, B:45:0x0171, B:50:0x0132), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3 A[Catch: all -> 0x005e, TRY_ENTER, TryCatch #0 {all -> 0x005e, blocks: (B:22:0x0057, B:52:0x0093, B:55:0x00a3, B:56:0x00bb, B:58:0x00c1, B:61:0x00cd, B:64:0x00d8, B:66:0x00dc, B:71:0x00ae, B:73:0x00b4, B:74:0x00b8), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00dc A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #0 {all -> 0x005e, blocks: (B:22:0x0057, B:52:0x0093, B:55:0x00a3, B:56:0x00bb, B:58:0x00c1, B:61:0x00cd, B:64:0x00d8, B:66:0x00dc, B:71:0x00ae, B:73:0x00b4, B:74:0x00b8), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ae A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:22:0x0057, B:52:0x0093, B:55:0x00a3, B:56:0x00bb, B:58:0x00c1, B:61:0x00cd, B:64:0x00d8, B:66:0x00dc, B:71:0x00ae, B:73:0x00b4, B:74:0x00b8), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(s2.c r36, boolean r37, f3.AbstractC0864c r38) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.r.e(s2.c, boolean, f3.c):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(10:5|6|7|8|(1:(3:(1:(1:(4:14|15|16|17)(2:19|20))(7:21|22|23|24|(4:26|(2:31|32)|28|(1:30))|16|17))(9:41|42|43|44|45|46|47|(1:49)|(1:51)(4:52|(0)|16|17))|39|40)(1:62))(2:72|(1:74)(1:75))|63|64|65|66|(1:68)(6:69|45|46|47|(0)|(0)(0))))|77|6|7|8|(0)(0)|63|64|65|66|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x010f, code lost:
    
        r13 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0111, code lost:
    
        r12 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x003a, code lost:
    
        r13 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e0 A[Catch: all -> 0x003a, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x003a, blocks: (B:15:0x0035, B:26:0x00e0, B:28:0x00f1, B:35:0x00ee, B:32:0x00e4), top: B:8:0x0027, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x007b  */
    /* JADX WARN: Type inference failed for: r12v0, types: [long] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v28, types: [G3.a] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r1v10, types: [G3.a] */
    /* JADX WARN: Type inference failed for: r1v11, types: [G3.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(long r12, f3.AbstractC0864c r14) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.r.f(long, f3.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #3 {all -> 0x004e, blocks: (B:26:0x0049, B:27:0x0107, B:35:0x0058, B:36:0x00aa, B:37:0x00b0, B:39:0x00b6, B:47:0x00dc, B:51:0x00e0, B:42:0x00d2), top: B:7:0x0025, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0105 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [G3.a] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [G3.a] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(f3.AbstractC0864c r15) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.r.g(f3.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00fa A[Catch: all -> 0x006a, TryCatch #1 {all -> 0x006a, blocks: (B:16:0x01a9, B:27:0x0065, B:28:0x00f4, B:30:0x00fa, B:31:0x010a, B:33:0x0114, B:34:0x0118, B:36:0x011e, B:38:0x0128, B:39:0x012f, B:44:0x00c5), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010a A[Catch: all -> 0x006a, TryCatch #1 {all -> 0x006a, blocks: (B:16:0x01a9, B:27:0x0065, B:28:0x00f4, B:30:0x00fa, B:31:0x010a, B:33:0x0114, B:34:0x0118, B:36:0x011e, B:38:0x0128, B:39:0x012f, B:44:0x00c5), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(long r42, java.lang.String r44, java.time.LocalDate r45, java.time.LocalTime r46, java.time.ZoneId r47, t2.C1369e r48, t2.EnumC1365a r49, f3.AbstractC0864c r50) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.r.h(long, java.lang.String, java.time.LocalDate, java.time.LocalTime, java.time.ZoneId, t2.e, t2.a, f3.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.lang.String r9, long r10, f3.AbstractC0864c r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof s2.k
            if (r0 == 0) goto L13
            r0 = r12
            s2.k r0 = (s2.k) r0
            int r1 = r0.f12045j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12045j = r1
            goto L18
        L13:
            s2.k r0 = new s2.k
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.f12043h
            e3.a r1 = e3.a.f9717d
            int r2 = r0.f12045j
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.lang.String r9 = r0.g
            P1.AbstractC0509w.c0(r12)
            goto L6e
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            P1.AbstractC0509w.c0(r12)
            java.lang.String r9 = u2.a0.a(r9)
            r4 = 60000(0xea60, double:2.9644E-319)
            long r6 = r10 - r4
            long r10 = r10 + r4
            r0.g = r9
            r0.f12045j = r3
            U.g r12 = r8.f12083a
            java.lang.Object r12 = r12.f6942e
            p2.l r12 = (p2.l) r12
            r12.getClass()
            java.lang.String r2 = "SELECT * FROM reminders WHERE status = 'ACTIVE' AND triggerAt BETWEEN ? AND ?"
            r4 = 2
            c2.r r2 = c2.r.a(r4, r2)
            r2.j(r3, r6)
            r2.j(r4, r10)
            android.os.CancellationSignal r10 = new android.os.CancellationSignal
            r10.<init>()
            p2.i r11 = new p2.i
            r3 = 7
            r11.<init>(r12, r2, r3)
            java.lang.Object r12 = r12.f11561b
            com.ami.assistant.data.AmiDatabase_Impl r12 = (com.ami.assistant.data.AmiDatabase_Impl) r12
            java.lang.Object r12 = c2.g.a(r12, r10, r11, r0)
            if (r12 != r1) goto L6e
            return r1
        L6e:
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r10 = r12.iterator()
        L74:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L90
            java.lang.Object r11 = r10.next()
            r12 = r11
            p2.e r12 = (p2.e) r12
            v3.l r0 = u2.a0.f12716a
            java.lang.String r12 = r12.f11531b
            java.lang.String r12 = u2.a0.a(r12)
            boolean r12 = n3.i.a(r12, r9)
            if (r12 == 0) goto L74
            goto L91
        L90:
            r11 = 0
        L91:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.r.i(java.lang.String, long, f3.c):java.lang.Object");
    }

    public final Object j(p2.e eVar, EnumC1366b enumC1366b, long j2, AbstractC0864c abstractC0864c) {
        p2.c cVar = new p2.c(0L, eVar.f11530a, eVar.f11531b, j2, l().toEpochMilli(), enumC1366b.name(), eVar.l);
        p2.l lVar = (p2.l) this.f12083a.f6942e;
        lVar.getClass();
        Object b4 = c2.g.b((AmiDatabase_Impl) lVar.f11561b, new p2.f(lVar, cVar, 2), abstractC0864c);
        e3.a aVar = e3.a.f9717d;
        y yVar = y.f7513a;
        if (b4 != aVar) {
            b4 = yVar;
        }
        return b4 == aVar ? b4 : yVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(4:(2:3|(9:5|6|7|(1:(1:(1:(7:12|13|14|15|16|17|(2:19|(2:21|(1:23)(3:25|26|(8:28|29|(1:31)|14|15|16|17|(3:35|36|37)(0))(4:33|16|17|(0)(0))))(8:34|29|(0)|14|15|16|17|(0)(0)))(0))(2:43|44))(6:45|46|47|48|26|(0)(0)))(1:52))(2:55|(1:57)(1:58))|53|54|16|17|(0)(0)))|16|17|(0)(0))|60|6|7|(0)(0)|53|54|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0045, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a8 A[Catch: all -> 0x00dd, TryCatch #2 {all -> 0x00dd, blocks: (B:17:0x00a2, B:19:0x00a8, B:21:0x00b6, B:35:0x0138), top: B:16:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0134 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0138 A[Catch: all -> 0x00dd, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00dd, blocks: (B:17:0x00a2, B:19:0x00a8, B:21:0x00b6, B:35:0x0138), top: B:16:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0132 -> B:14:0x003d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00d9 -> B:16:0x00a2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(java.util.ArrayList r37, f3.AbstractC0864c r38) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.r.k(java.util.ArrayList, f3.c):java.lang.Object");
    }

    public final Instant l() {
        return (Instant) this.f12085c.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0212 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0193 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fb A[Catch: all -> 0x0099, TryCatch #2 {all -> 0x0099, blocks: (B:54:0x0095, B:55:0x00f5, B:58:0x00fb, B:61:0x0105, B:65:0x0119, B:67:0x011d, B:70:0x012c, B:75:0x01ae, B:76:0x01b3, B:77:0x01b4, B:79:0x01c0, B:80:0x01d2, B:85:0x00d6), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ef A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r0v8, types: [p2.l] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2, types: [f3.c, s2.m] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [G3.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [U.g] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(long r63, s2.EnumC1317a r65, long r66, f3.AbstractC0864c r68) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.r.m(long, s2.a, long, f3.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0188, code lost:
    
        r0 = r7;
        r7 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c2 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003e, B:15:0x0177, B:17:0x00bc, B:19:0x00c2, B:21:0x00cd, B:24:0x00dd, B:27:0x00e7, B:28:0x0115, B:30:0x0120, B:32:0x0126, B:33:0x0131, B:37:0x012d, B:38:0x0106, B:41:0x018e, B:48:0x0059, B:49:0x00b2, B:53:0x008e), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e A[Catch: all -> 0x0044, TRY_ENTER, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003e, B:15:0x0177, B:17:0x00bc, B:19:0x00c2, B:21:0x00cd, B:24:0x00dd, B:27:0x00e7, B:28:0x0115, B:30:0x0120, B:32:0x0126, B:33:0x0131, B:37:0x012d, B:38:0x0106, B:41:0x018e, B:48:0x0059, B:49:0x00b2, B:53:0x008e), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0174 -> B:15:0x0177). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(java.time.ZoneId r39, boolean r40, f3.AbstractC0864c r41) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.r.n(java.time.ZoneId, boolean, f3.c):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(3:(1:(1:(1:(8:14|15|16|17|18|19|20|(2:72|73)(7:22|(3:24|25|(3:63|64|(1:66)(5:67|32|33|34|(2:36|(1:38)(3:40|41|(1:43)(6:44|17|18|19|20|(0)(0))))(10:51|52|53|54|55|56|18|19|20|(0)(0))))(4:27|28|29|30))(1:71)|31|32|33|34|(0)(0)))(2:77|78))(6:79|80|81|82|41|(0)(0)))(8:86|87|88|89|32|33|34|(0)(0)))(9:90|91|92|93|94|95|19|20|(0)(0))|49|50)(1:99))(2:104|(1:106)(1:107))|100|(1:102)(6:103|94|95|19|20|(0)(0))))|109|6|7|(0)(0)|100|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0050, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00e8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00fe A[Catch: all -> 0x019a, TryCatch #5 {all -> 0x019a, blocks: (B:20:0x00f8, B:22:0x00fe, B:24:0x0108, B:28:0x0171), top: B:19:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01b5 A[Catch: all -> 0x008b, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x008b, blocks: (B:36:0x01b5, B:88:0x0085), top: B:87:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0205 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Type inference failed for: r10v10, types: [G3.a] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v11, types: [G3.a] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v3, types: [G3.a] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r4v15, types: [G3.a] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10, types: [G3.a] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26, types: [G3.a] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0206 -> B:17:0x020f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x022f -> B:18:0x0212). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(f3.AbstractC0864c r43) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.r.o(f3.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01ed A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cf A[Catch: all -> 0x0079, TRY_LEAVE, TryCatch #2 {all -> 0x0079, blocks: (B:45:0x0075, B:46:0x00c7, B:49:0x00cf, B:52:0x00e3, B:55:0x00fe, B:57:0x0195, B:62:0x013c, B:65:0x0147, B:67:0x00a9), top: B:8:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x008e  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(long r37, java.time.ZonedDateTime r39, f3.AbstractC0864c r40) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.r.p(long, java.time.ZonedDateTime, f3.c):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(3:(1:(1:(6:13|14|15|16|17|18)(2:24|25))(6:26|27|28|29|30|(1:32)(4:33|16|17|18)))(9:40|41|42|43|44|(2:47|(5:52|53|(1:55)(1:60)|56|(1:58)(3:59|30|(0)(0)))(1:51))|46|17|18)|22|23)(1:64))(2:70|(1:72)(1:73))|65|66|(1:68)(6:69|44|(0)|46|17|18)))|74|6|7|(0)(0)|65|66|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00dd, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00de, code lost:
    
        r3 = r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0192 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ca A[Catch: all -> 0x00dd, TryCatch #3 {all -> 0x00dd, blocks: (B:30:0x0180, B:44:0x00c3, B:47:0x00ca, B:49:0x00d4, B:52:0x00e1, B:55:0x00ff, B:56:0x016a, B:60:0x0135, B:66:0x00aa), top: B:65:0x00aa }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(long r40, int r42, f3.AbstractC0864c r43) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s2.r.q(long, int, f3.c):java.lang.Object");
    }
}
