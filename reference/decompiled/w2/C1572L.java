package w2;

import java.util.List;
import m3.InterfaceC1086c;

/* renamed from: w2.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1572L extends n3.j implements InterfaceC1086c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f13620e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f13621f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1572L(int i4, List list) {
        super(1);
        this.f13620e = i4;
        this.f13621f = list;
    }

    @Override // m3.InterfaceC1086c
    public final Object j(Object obj) {
        switch (this.f13620e) {
            case 0:
                this.f13621f.get(((Number) obj).intValue());
                break;
            default:
                this.f13621f.get(((Number) obj).intValue());
                break;
        }
        return null;
    }
}
