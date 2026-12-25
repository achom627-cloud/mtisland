package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fy4 implements s95 {
    public final /* synthetic */ int U;
    public int V;
    public int W;

    public /* synthetic */ fy4(int i, int i2, int i3) {
        this.U = i3;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.s95
    public int k(int i) {
        if (i >= 0 && i <= this.W) {
            fv9.f(i, this.V, i);
        }
        return i;
    }

    @Override // defpackage.s95
    public int l(int i) {
        if (i >= 0 && i <= this.V) {
            fv9.e(i, this.W, i);
        }
        return i;
    }

    public String toString() {
        switch (this.U) {
            case 0:
                StringBuilder sb = new StringBuilder("MutableRange(start=");
                sb.append(this.V);
                sb.append(", end=");
                return kq5.p(sb, this.W, ')');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ fy4(int i) {
        this.U = i;
    }
}
