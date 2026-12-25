package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o91 extends m91 {
    public final int V;
    public final int W;
    public boolean X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o91(char c, char c2, int i) {
        super(0);
        boolean z = false;
        this.V = i;
        this.W = c2;
        if (i <= 0 ? c >= c2 : c <= c2) {
            z = true;
        }
        this.X = z;
        this.Y = z ? c : c2;
    }

    @Override // defpackage.m91
    public final char a() {
        int i = this.Y;
        if (i != this.W) {
            this.Y = this.V + i;
        } else {
            if (!this.X) {
                e83.b();
                return (char) 0;
            }
            this.X = false;
        }
        return (char) i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.X;
    }
}
