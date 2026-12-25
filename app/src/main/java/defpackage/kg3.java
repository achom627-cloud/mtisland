package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kg3 extends pg3 {
    public final int b;
    public final boolean c;

    public kg3(int i, boolean z) {
        super("GRAPH_ERROR");
        this.b = i;
        this.c = z;
    }

    @Override // defpackage.pg3
    public final String toString() {
        return this.a + "(cameraError=" + ((Object) ph0.a(this.b)) + ", willAttemptRetry=" + this.c + ')';
    }
}
