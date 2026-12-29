package o2;

import Z2.y;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.util.Iterator;
import m3.InterfaceC1088e;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class f extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public Object f11459h;

    /* renamed from: i, reason: collision with root package name */
    public Iterator f11460i;

    /* renamed from: j, reason: collision with root package name */
    public int f11461j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Context l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f11462m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Intent f11463n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ BroadcastReceiver.PendingResult f11464o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, String str, Intent intent, BroadcastReceiver.PendingResult pendingResult, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.l = context;
        this.f11462m = str;
        this.f11463n = intent;
        this.f11464o = pendingResult;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((f) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        f fVar = new f(this.l, this.f11462m, this.f11463n, this.f11464o, interfaceC0829d);
        fVar.k = obj;
        return fVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x009b, code lost:
    
        if (r7 == null) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00de A[Catch: all -> 0x0028, Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:9:0x0023, B:11:0x00d8, B:13:0x00de, B:20:0x00f5, B:22:0x00f9, B:24:0x0101, B:26:0x0109, B:34:0x003a, B:35:0x00cf, B:37:0x0047, B:39:0x00bb, B:44:0x0054, B:45:0x0076, B:47:0x0080, B:56:0x0094, B:59:0x0099, B:50:0x00a1, B:49:0x009d, B:63:0x0090, B:65:0x005f), top: B:2:0x000f, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f9 A[Catch: all -> 0x0028, Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:9:0x0023, B:11:0x00d8, B:13:0x00de, B:20:0x00f5, B:22:0x00f9, B:24:0x0101, B:26:0x0109, B:34:0x003a, B:35:0x00cf, B:37:0x0047, B:39:0x00bb, B:44:0x0054, B:45:0x0076, B:47:0x0080, B:56:0x0094, B:59:0x0099, B:50:0x00a1, B:49:0x009d, B:63:0x0090, B:65:0x005f), top: B:2:0x000f, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cc  */
    @Override // f3.AbstractC0862a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.f.q(java.lang.Object):java.lang.Object");
    }
}
