package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class go6 extends x80 {
    public th7 a;
    public long b = 9205357640488583168L;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x80
    public final void a(float f, long j, sf sfVar) {
        Paint paint = (Paint) sfVar.c;
        th7 th7Var = this.a;
        if (th7Var == null || !ht6.a(this.b, j)) {
            if (ht6.f(j)) {
                this.a = null;
                this.b = 9205357640488583168L;
                th7Var = null;
            } else {
                th7Var = this.a;
                if (th7Var == null) {
                    th7Var = new th7(0, (boolean) (0 == true ? 1 : 0));
                    this.a = th7Var;
                }
                th7Var.V = b(j);
                this.a = th7Var;
                this.b = j;
            }
        }
        long jA = g08.a.a(paint);
        long j2 = ef1.b;
        if (!ef1.d(jA, j2)) {
            sfVar.h(j2);
        }
        if (!oz3.d((Shader) sfVar.d, th7Var != null ? (Shader) th7Var.V : null)) {
            sfVar.k(th7Var != null ? (Shader) th7Var.V : null);
        }
        if (paint.getAlpha() / 255.0f == f) {
            return;
        }
        sfVar.f(f);
    }

    public abstract Shader b(long j);
}
