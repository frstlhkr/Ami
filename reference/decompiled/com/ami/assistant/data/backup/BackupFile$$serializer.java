package com.ami.assistant.data.backup;

import H3.d;
import K3.B;
import K3.H;
import K3.InterfaceC0283w;
import K3.M;
import K3.O;
import K3.Z;
import M3.r;
import Z2.c;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import n3.i;

@c
/* loaded from: classes.dex */
public /* synthetic */ class BackupFile$$serializer implements InterfaceC0283w {
    public static final int $stable;
    public static final BackupFile$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        BackupFile$$serializer backupFile$$serializer = new BackupFile$$serializer();
        INSTANCE = backupFile$$serializer;
        $stable = 8;
        O o4 = new O("com.ami.assistant.data.backup.BackupFile", backupFile$$serializer, 4);
        o4.m("app", true);
        o4.m("format", true);
        o4.m("exportedAt", false);
        o4.m("reminders", false);
        descriptor = o4;
    }

    private BackupFile$$serializer() {
    }

    @Override // K3.InterfaceC0283w
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{Z.f2992a, B.f2950a, H.f2959a, BackupFile.f9021e[3]};
    }

    @Override // kotlinx.serialization.KSerializer
    public final BackupFile deserialize(Decoder decoder) {
        i.f("decoder", decoder);
        SerialDescriptor serialDescriptor = descriptor;
        J3.a a4 = decoder.a(serialDescriptor);
        KSerializer[] kSerializerArr = BackupFile.f9021e;
        int i4 = 0;
        int i5 = 0;
        String str = null;
        List list = null;
        long j2 = 0;
        boolean z4 = true;
        while (z4) {
            int r4 = a4.r(serialDescriptor);
            if (r4 == -1) {
                z4 = false;
            } else if (r4 == 0) {
                str = a4.m(serialDescriptor, 0);
                i4 |= 1;
            } else if (r4 == 1) {
                i5 = a4.o(serialDescriptor, 1);
                i4 |= 2;
            } else if (r4 == 2) {
                j2 = a4.w(serialDescriptor, 2);
                i4 |= 4;
            } else {
                if (r4 != 3) {
                    throw new d(r4);
                }
                list = (List) a4.j(serialDescriptor, 3, kSerializerArr[3], list);
                i4 |= 8;
            }
        }
        a4.z(serialDescriptor);
        return new BackupFile(i4, str, i5, j2, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, BackupFile backupFile) {
        i.f("encoder", encoder);
        i.f("value", backupFile);
        SerialDescriptor serialDescriptor = descriptor;
        r a4 = encoder.a(serialDescriptor);
        a aVar = BackupFile.Companion;
        boolean w4 = a4.w(serialDescriptor);
        String str = backupFile.f9022a;
        if (w4 || !i.a(str, "Ami")) {
            a4.u(serialDescriptor, 0, str);
        }
        boolean w5 = a4.w(serialDescriptor);
        int i4 = backupFile.f9023b;
        if (w5 || i4 != 1) {
            a4.r(1, i4, serialDescriptor);
        }
        a4.s(serialDescriptor, 2, backupFile.f9024c);
        a4.t(serialDescriptor, 3, BackupFile.f9021e[3], backupFile.f9025d);
        a4.v(serialDescriptor);
    }

    @Override // K3.InterfaceC0283w
    public KSerializer[] typeParametersSerializers() {
        return M.f2967b;
    }
}
