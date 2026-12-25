package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rj2 implements lr3 {
    public final Drawable a;

    public rj2(Drawable drawable) {
        this.a = drawable;
    }

    @Override // defpackage.lr3
    public final int b() {
        return ar7.a(this.a);
    }

    @Override // defpackage.lr3
    public final int c() {
        return ar7.b(this.a);
    }

    @Override // defpackage.lr3
    public final boolean d() {
        return false;
    }

    @Override // defpackage.lr3
    public final void e(Canvas canvas) {
        this.a.draw(canvas);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rj2) && oz3.d(this.a, ((rj2) obj).a);
    }

    @Override // defpackage.lr3
    public final long f() {
        Drawable drawable = this.a;
        long jB = ((long) ar7.b(drawable)) * 4 * ((long) ar7.a(drawable));
        if (jB < 0) {
            return 0L;
        }
        return jB;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DrawableImage(drawable=" + this.a + ", shareable=false)";
    }
}
