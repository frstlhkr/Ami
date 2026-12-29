package r2;

import com.ami.assistant.delivery.SpeakService;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import m3.InterfaceC1088e;
import t2.EnumC1367c;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class G extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public p2.b f11905h;

    /* renamed from: i, reason: collision with root package name */
    public int f11906i;

    /* renamed from: j, reason: collision with root package name */
    public int f11907j;
    public int k;
    public /* synthetic */ Object l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ SpeakService f11908m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f11909n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f11910o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ EnumC1367c f11911p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(SpeakService speakService, String str, String str2, EnumC1367c enumC1367c, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f11908m = speakService;
        this.f11909n = str;
        this.f11910o = str2;
        this.f11911p = enumC1367c;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((G) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        G g = new G(this.f11908m, this.f11909n, this.f11910o, this.f11911p, interfaceC0829d);
        g.l = obj;
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0166 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01bb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x01d1 -> B:9:0x01d4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x01d6 -> B:9:0x01d4). Please report as a decompilation issue!!! */
    @Override // f3.AbstractC0862a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.G.q(java.lang.Object):java.lang.Object");
    }
}
