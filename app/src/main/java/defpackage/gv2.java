package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gv2 extends zq1 {
    public static final /* synthetic */ int Z = 0;
    public long W;
    public boolean X;
    public rs Y;

    public abstract void shutdown();

    @Override // defpackage.zq1
    public final zq1 u0(int i) {
        gaa.a(i);
        return this;
    }

    public final void v0(boolean z) {
        long j = this.W - (z ? 4294967296L : 1L);
        this.W = j;
        if (j <= 0 && this.X) {
            shutdown();
        }
    }

    public final void w0(we2 we2Var) {
        rs rsVar = this.Y;
        if (rsVar == null) {
            rsVar = new rs();
            this.Y = rsVar;
        }
        rsVar.addLast(we2Var);
    }

    public final void x0(boolean z) {
        this.W = (z ? 4294967296L : 1L) + this.W;
        if (z) {
            return;
        }
        this.X = true;
    }

    public abstract long y0();

    public final boolean z0() {
        rs rsVar = this.Y;
        if (rsVar == null) {
            return false;
        }
        we2 we2Var = (we2) (rsVar.isEmpty() ? null : rsVar.removeFirst());
        if (we2Var == null) {
            return false;
        }
        we2Var.run();
        return true;
    }
}
