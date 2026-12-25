package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zk1 extends kl0 {
    public final boolean c;

    public zk1(ts8 ts8Var, boolean z) {
        super(ts8Var);
        this.c = z;
    }

    @Override // defpackage.kl0
    public final void h(byte b) {
        if (this.c) {
            m(String.valueOf(b & 255));
            return;
        }
        String strValueOf = String.valueOf(b & 255);
        strValueOf.getClass();
        ((ts8) this.b).n(strValueOf);
    }

    @Override // defpackage.kl0
    public final void j(int i) {
        boolean z = this.c;
        String unsignedString = Integer.toUnsignedString(i);
        if (z) {
            m(unsignedString);
        } else {
            unsignedString.getClass();
            ((ts8) this.b).n(unsignedString);
        }
    }

    @Override // defpackage.kl0
    public final void k(long j) {
        boolean z = this.c;
        String unsignedString = Long.toUnsignedString(j);
        if (z) {
            m(unsignedString);
        } else {
            unsignedString.getClass();
            ((ts8) this.b).n(unsignedString);
        }
    }

    @Override // defpackage.kl0
    public final void l(short s) {
        if (this.c) {
            m(String.valueOf(s & 65535));
            return;
        }
        String strValueOf = String.valueOf(s & 65535);
        strValueOf.getClass();
        ((ts8) this.b).n(strValueOf);
    }
}
