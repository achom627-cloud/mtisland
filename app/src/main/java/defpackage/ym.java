package defpackage;

import android.text.SegmentFinder;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ym extends SegmentFinder {
    public final /* synthetic */ e26 a;

    public ym(e26 e26Var) {
        this.a = e26Var;
    }

    public final int nextEndBoundary(int i) {
        return this.a.g(i);
    }

    public final int nextStartBoundary(int i) {
        return this.a.p(i);
    }

    public final int previousEndBoundary(int i) {
        return this.a.q(i);
    }

    public final int previousStartBoundary(int i) {
        return this.a.f(i);
    }
}
