package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bm implements qz6 {
    public final oj7 U;
    public final ji5 V;
    public hm W;
    public long X;
    public long Y;
    public boolean Z;

    public bm(oj7 oj7Var, Object obj, hm hmVar, long j, long j2, boolean z) {
        hm hmVarB;
        this.U = oj7Var;
        this.V = a5a.k(obj);
        if (hmVar != null) {
            hmVarB = w2a.b(hmVar);
        } else {
            hmVarB = (hm) oj7Var.a.n(obj);
            hmVarB.d();
        }
        this.W = hmVarB;
        this.X = j;
        this.Y = j2;
        this.Z = z;
    }

    public final Object b() {
        return this.U.b.n(this.W);
    }

    @Override // defpackage.qz6
    public final Object getValue() {
        return this.V.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.V.getValue() + ", velocity=" + b() + ", isRunning=" + this.Z + ", lastFrameTimeNanos=" + this.X + ", finishedTimeNanos=" + this.Y + ")";
    }

    public /* synthetic */ bm(oj7 oj7Var, Object obj, hm hmVar, int i) {
        this(oj7Var, obj, (i & 4) != 0 ? null : hmVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
