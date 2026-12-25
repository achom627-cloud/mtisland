package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rr7 extends sr7 {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    public rr7(rr7 rr7Var, ys ysVar) {
        tr7 pr7Var;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = rr7Var.c;
        this.d = rr7Var.d;
        this.e = rr7Var.e;
        this.f = rr7Var.f;
        this.g = rr7Var.g;
        this.h = rr7Var.h;
        this.i = rr7Var.i;
        String str = rr7Var.k;
        this.k = str;
        if (str != null) {
            ysVar.put(str, this);
        }
        matrix.set(rr7Var.j);
        ArrayList arrayList = rr7Var.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof rr7) {
                this.b.add(new rr7((rr7) obj, ysVar));
            } else {
                if (obj instanceof qr7) {
                    qr7 qr7Var = (qr7) obj;
                    qr7 qr7Var2 = new qr7(qr7Var);
                    qr7Var2.e = 0.0f;
                    qr7Var2.g = 1.0f;
                    qr7Var2.h = 1.0f;
                    qr7Var2.i = 0.0f;
                    qr7Var2.j = 1.0f;
                    qr7Var2.k = 0.0f;
                    qr7Var2.l = Paint.Cap.BUTT;
                    qr7Var2.m = Paint.Join.MITER;
                    qr7Var2.n = 4.0f;
                    qr7Var2.d = qr7Var.d;
                    qr7Var2.e = qr7Var.e;
                    qr7Var2.g = qr7Var.g;
                    qr7Var2.f = qr7Var.f;
                    qr7Var2.c = qr7Var.c;
                    qr7Var2.h = qr7Var.h;
                    qr7Var2.i = qr7Var.i;
                    qr7Var2.j = qr7Var.j;
                    qr7Var2.k = qr7Var.k;
                    qr7Var2.l = qr7Var.l;
                    qr7Var2.m = qr7Var.m;
                    qr7Var2.n = qr7Var.n;
                    pr7Var = qr7Var2;
                } else {
                    if (!(obj instanceof pr7)) {
                        ev2.r("Unknown object in the tree!");
                        throw null;
                    }
                    pr7Var = new pr7((pr7) obj);
                }
                this.b.add(pr7Var);
                Object obj2 = pr7Var.b;
                if (obj2 != null) {
                    ysVar.put(obj2, pr7Var);
                }
            }
        }
    }

    @Override // defpackage.sr7
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((sr7) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // defpackage.sr7
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean zB = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return zB;
            }
            zB |= ((sr7) arrayList.get(i)).b(iArr);
            i++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    public rr7() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }
}
