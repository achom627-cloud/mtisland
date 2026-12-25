package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class op2 {
    public final /* synthetic */ int a = 1;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;

    public op2(nm nmVar, long j) {
        String str = nmVar.V;
        vp vpVar = new vp();
        vpVar.d = str;
        vpVar.b = -1;
        vpVar.c = -1;
        this.f = vpVar;
        this.b = ad7.f(j);
        this.c = ad7.e(j);
        this.d = -1;
        this.e = -1;
        int iF = ad7.f(j);
        int iE = ad7.e(j);
        if (iF < 0 || iF > str.length()) {
            ev2.j(hi0.i(iF, str.length(), "start (", ") offset is outside of text region "));
            throw null;
        }
        if (iE < 0 || iE > str.length()) {
            ev2.j(hi0.i(iE, str.length(), "end (", ") offset is outside of text region "));
            throw null;
        }
        if (iF <= iE) {
            return;
        }
        ev2.o(hi0.i(iF, iE, "Do not set reversed range: ", " > "));
        throw null;
    }

    public void a(int i, int i2) {
        long jA = faa.a(i, i2);
        ((vp) this.f).o(i, i2, "");
        long jC = lr9.c(faa.a(this.b, this.c), jA);
        h(ad7.f(jC));
        g(ad7.e(jC));
        int i3 = this.d;
        if (i3 != -1) {
            long jC2 = lr9.c(faa.a(i3, this.e), jA);
            if (ad7.c(jC2)) {
                this.d = -1;
                this.e = -1;
            } else {
                this.d = ad7.f(jC2);
                this.e = ad7.e(jC2);
            }
        }
    }

    public char b(int i) {
        vp vpVar = (vp) this.f;
        vz vzVar = (vz) vpVar.e;
        if (vzVar == null) {
            return ((String) vpVar.d).charAt(i);
        }
        if (i < vpVar.b) {
            return ((String) vpVar.d).charAt(i);
        }
        int iB = vzVar.b - vzVar.b();
        int i2 = vpVar.b;
        if (i >= iB + i2) {
            return ((String) vpVar.d).charAt(i - ((iB - vpVar.c) + i2));
        }
        int i3 = i - i2;
        int i4 = vzVar.c;
        char[] cArr = (char[]) vzVar.e;
        return i3 < i4 ? cArr[i3] : cArr[(i3 - i4) + vzVar.d];
    }

    public ad7 c() {
        int i = this.d;
        if (i != -1) {
            return new ad7(faa.a(i, this.e));
        }
        return null;
    }

    public void d(int i, int i2, String str) {
        vp vpVar = (vp) this.f;
        if (i < 0 || i > vpVar.c()) {
            ev2.j(hi0.i(i, vpVar.c(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > vpVar.c()) {
            ev2.j(hi0.i(i2, vpVar.c(), "end (", ") offset is outside of text region "));
            return;
        }
        if (i > i2) {
            ev2.o(hi0.i(i, i2, "Do not set reversed range: ", " > "));
            return;
        }
        vpVar.o(i, i2, str);
        h(str.length() + i);
        g(str.length() + i);
        this.d = -1;
        this.e = -1;
    }

    public void e(int i, int i2) {
        vp vpVar = (vp) this.f;
        if (i < 0 || i > vpVar.c()) {
            ev2.j(hi0.i(i, vpVar.c(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > vpVar.c()) {
            ev2.j(hi0.i(i2, vpVar.c(), "end (", ") offset is outside of text region "));
        } else if (i >= i2) {
            ev2.o(hi0.i(i, i2, "Do not set reversed or empty range: ", " > "));
        } else {
            this.d = i;
            this.e = i2;
        }
    }

    public void f(int i, int i2) {
        vp vpVar = (vp) this.f;
        if (i < 0 || i > vpVar.c()) {
            ev2.j(hi0.i(i, vpVar.c(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > vpVar.c()) {
            ev2.j(hi0.i(i2, vpVar.c(), "end (", ") offset is outside of text region "));
        } else if (i > i2) {
            ev2.o(hi0.i(i, i2, "Do not set reversed range: ", " > "));
        } else {
            h(i);
            g(i2);
        }
    }

    public void g(int i) {
        if (!(i >= 0)) {
            wv3.a("Cannot set selectionEnd to a negative value: " + i);
        }
        this.c = i;
    }

    public void h(int i) {
        if (!(i >= 0)) {
            wv3.a("Cannot set selectionStart to a negative value: " + i);
        }
        this.b = i;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return ((vp) this.f).toString();
            default:
                return super.toString();
        }
    }

    public op2(aj0 aj0Var) {
        aj0Var.getClass();
        this.f = aj0Var;
        this.b = Math.max(4, Runtime.getRuntime().availableProcessors() - 2);
        this.c = 4;
        this.d = -3;
        this.e = -1;
    }
}
