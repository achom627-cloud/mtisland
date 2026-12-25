package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rs3 implements ts3 {
    public final /* synthetic */ int U = 0;
    public final ByteBuffer V;
    public final int W;

    public rs3(int i, ByteBuffer byteBuffer) {
        this.W = i;
        this.V = byteBuffer;
    }

    @Override // defpackage.ts3
    public final ByteBuffer d() {
        switch (this.U) {
            case 0:
                break;
        }
        return this.V;
    }

    @Override // defpackage.ts3
    public final int q() {
        switch (this.U) {
            case 0:
                break;
        }
        return this.W;
    }

    @Override // defpackage.ts3
    public final int r() {
        switch (this.U) {
            case 0:
                return 1;
            default:
                return 2;
        }
    }

    public rs3(ByteBuffer byteBuffer, int i) {
        this.V = byteBuffer;
        this.W = i;
    }
}
