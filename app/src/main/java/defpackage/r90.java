package defpackage;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface r90 extends ft6, WritableByteChannel {
    r90 f0(ic0 ic0Var);

    @Override // defpackage.ft6, java.io.Flushable
    void flush();

    r90 n0(String str);

    r90 write(byte[] bArr);

    r90 writeByte(int i);

    r90 writeInt(int i);

    r90 writeShort(int i);
}
