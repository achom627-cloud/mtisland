package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dq2 implements dj5, w00, f44 {
    public final String b;
    public final ti4 c;
    public final jf3 d;
    public final z00 e;
    public final hb1 f;
    public boolean h;
    public final Path a = new Path();
    public final oj g = new oj(1);

    public dq2(ti4 ti4Var, a10 a10Var, hb1 hb1Var) {
        this.b = hb1Var.a;
        this.c = ti4Var;
        z00 z00VarE = hb1Var.c.e();
        this.d = (jf3) z00VarE;
        z00 z00VarE2 = hb1Var.b.e();
        this.e = z00VarE2;
        this.f = hb1Var;
        a10Var.d(z00VarE);
        a10Var.d(z00VarE2);
        z00VarE.a(this);
        z00VarE2.a(this);
    }

    @Override // defpackage.w00
    public final void b() {
        this.h = false;
        this.c.invalidateSelf();
    }

    @Override // defpackage.wn1
    public final void c(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            wn1 wn1Var = (wn1) arrayList.get(i);
            if (wn1Var instanceof hj7) {
                hj7 hj7Var = (hj7) wn1Var;
                if (hj7Var.c == 1) {
                    this.g.a.add(hj7Var);
                    hj7Var.d(this);
                }
            }
            i++;
        }
    }

    @Override // defpackage.dj5
    public final Path e() {
        boolean z = this.h;
        Path path = this.a;
        if (z) {
            return path;
        }
        path.reset();
        hb1 hb1Var = this.f;
        if (hb1Var.e) {
            this.h = true;
            return path;
        }
        PointF pointF = (PointF) this.d.e();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = f2 * 0.55228f;
        path.reset();
        if (hb1Var.d) {
            float f5 = -f2;
            path.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            path.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            path.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            path.cubicTo(f10, f2, f, f9, f, 0.0f);
            path.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            path.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            path.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            path.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            path.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            path.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointF2 = (PointF) this.e.e();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.g.a(path);
        this.h = true;
        return path;
    }

    @Override // defpackage.e44
    public final void f(p00 p00Var, Object obj) {
        if (obj == bj4.f) {
            this.d.j(p00Var);
        } else if (obj == bj4.i) {
            this.e.j(p00Var);
        }
    }

    @Override // defpackage.wn1
    public final String getName() {
        return this.b;
    }

    @Override // defpackage.e44
    public final void h(d44 d44Var, int i, ArrayList arrayList, d44 d44Var2) {
        et4.g(d44Var, i, arrayList, d44Var2, this);
    }
}
