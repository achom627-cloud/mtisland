package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z27 extends m91 {
    public int V;
    public final /* synthetic */ String W;

    public z27(String str) {
        super(0);
        this.W = str;
    }

    @Override // defpackage.m91
    public final char a() {
        int i = this.V;
        this.V = i + 1;
        return this.W.charAt(i);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.V < this.W.length();
    }
}
