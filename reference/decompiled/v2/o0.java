package v2;

import P1.AbstractC0509w;
import com.sun.jna.Function;
import d3.InterfaceC0829d;
import f3.AbstractC0870i;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import m3.InterfaceC1088e;
import t2.C1369e;
import t2.EnumC1365a;
import t2.EnumC1367c;
import y3.InterfaceC1783x;

/* loaded from: classes.dex */
public final class o0 extends AbstractC0870i implements InterfaceC1088e {

    /* renamed from: h, reason: collision with root package name */
    public int f13220h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q0 f13221i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f13222j;
    public final /* synthetic */ EnumC1365a k;
    public final /* synthetic */ EnumC1367c l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(q0 q0Var, String str, EnumC1365a enumC1365a, EnumC1367c enumC1367c, InterfaceC0829d interfaceC0829d) {
        super(2, interfaceC0829d);
        this.f13221i = q0Var;
        this.f13222j = str;
        this.k = enumC1365a;
        this.l = enumC1367c;
    }

    @Override // m3.InterfaceC1088e
    public final Object g(Object obj, Object obj2) {
        return ((o0) l((InterfaceC0829d) obj2, (InterfaceC1783x) obj)).q(Z2.y.f7513a);
    }

    @Override // f3.AbstractC0862a
    public final InterfaceC0829d l(InterfaceC0829d interfaceC0829d, Object obj) {
        return new o0(this.f13221i, this.f13222j, this.k, this.l, interfaceC0829d);
    }

    @Override // f3.AbstractC0862a
    public final Object q(Object obj) {
        e3.a aVar = e3.a.f9717d;
        int i4 = this.f13220h;
        if (i4 == 0) {
            AbstractC0509w.c0(obj);
            Instant plusSeconds = Instant.now().plusSeconds(10L);
            ZoneId systemDefault = ZoneId.systemDefault();
            ZonedDateTime atZone = plusSeconds.atZone(systemDefault);
            s2.r b4 = this.f13221i.f13233b.b();
            String str = this.f13222j + " (" + (Instant.now().getEpochSecond() % 1000) + ")";
            LocalDate localDate = atZone.toLocalDate();
            n3.i.e("toLocalDate(...)", localDate);
            LocalTime localTime = atZone.toLocalTime();
            n3.i.e("toLocalTime(...)", localTime);
            n3.i.c(systemDefault);
            s2.c cVar = new s2.c(str, localDate, localTime, systemDefault, C1369e.f12257e, this.k, this.l, plusSeconds, null, Function.MAX_NARGS);
            this.f13220h = 1;
            DateTimeFormatter dateTimeFormatter = s2.r.f12082e;
            if (b4.e(cVar, false, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0509w.c0(obj);
        }
        return Z2.y.f7513a;
    }
}
