package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cw3 {
    public final /* synthetic */ int a;
    public final gl3 b;
    public final gl3 c;
    public final gl3 d;
    public final gl3 e;
    public final Serializable f;

    /* JADX WARN: Multi-variable type inference failed */
    public cw3(cw3[] cw3VarArr) {
        final int i = 0;
        this.a = 0;
        this.f = cw3VarArr;
        int length = cw3VarArr.length;
        final gl3[] gl3VarArr = new gl3[length];
        for (int i2 = 0; i2 < length; i2++) {
            gl3VarArr[i2] = ((cw3[]) this.f)[i2].b();
        }
        final int i3 = 1;
        this.b = new gl3(1, new n93() { // from class: bt7
            @Override // defpackage.n93
            public final Object k(Object obj, Object obj2) {
                float fA;
                int i4 = i3;
                gl3[] gl3VarArr2 = gl3VarArr;
                sl5 sl5Var = (sl5) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (i4) {
                    case 0:
                        fA = bz9.a(sl5Var, false, gl3VarArr2, fFloatValue);
                        break;
                    default:
                        fA = bz9.a(sl5Var, true, gl3VarArr2, fFloatValue);
                        break;
                }
                return Float.valueOf(fA);
            }
        });
        int length2 = ((cw3[]) this.f).length;
        final gl3[] gl3VarArr2 = new gl3[length2];
        for (int i4 = 0; i4 < length2; i4++) {
            gl3VarArr2[i4] = ((cw3[]) this.f)[i4].d();
        }
        this.c = new gl3(0, new n93() { // from class: fl3
            @Override // defpackage.n93
            public final Object k(Object obj, Object obj2) {
                float fA;
                int i5 = i3;
                gl3[] gl3VarArr3 = gl3VarArr2;
                sl5 sl5Var = (sl5) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (i5) {
                    case 0:
                        fA = bz9.a(sl5Var, false, gl3VarArr3, fFloatValue);
                        break;
                    default:
                        fA = bz9.a(sl5Var, true, gl3VarArr3, fFloatValue);
                        break;
                }
                return Float.valueOf(fA);
            }
        });
        int length3 = ((cw3[]) this.f).length;
        final gl3[] gl3VarArr3 = new gl3[length3];
        for (int i5 = 0; i5 < length3; i5++) {
            gl3VarArr3[i5] = ((cw3[]) this.f)[i5].c();
        }
        this.d = new gl3(1, new n93() { // from class: bt7
            @Override // defpackage.n93
            public final Object k(Object obj, Object obj2) {
                float fA;
                int i6 = i;
                gl3[] gl3VarArr4 = gl3VarArr3;
                sl5 sl5Var = (sl5) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (i6) {
                    case 0:
                        fA = bz9.a(sl5Var, false, gl3VarArr4, fFloatValue);
                        break;
                    default:
                        fA = bz9.a(sl5Var, true, gl3VarArr4, fFloatValue);
                        break;
                }
                return Float.valueOf(fA);
            }
        });
        int length4 = ((cw3[]) this.f).length;
        final gl3[] gl3VarArr4 = new gl3[length4];
        for (int i6 = 0; i6 < length4; i6++) {
            gl3VarArr4[i6] = ((cw3[]) this.f)[i6].a();
        }
        this.e = new gl3(0, new n93() { // from class: fl3
            @Override // defpackage.n93
            public final Object k(Object obj, Object obj2) {
                float fA;
                int i7 = i;
                gl3[] gl3VarArr5 = gl3VarArr4;
                sl5 sl5Var = (sl5) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                switch (i7) {
                    case 0:
                        fA = bz9.a(sl5Var, false, gl3VarArr5, fFloatValue);
                        break;
                    default:
                        fA = bz9.a(sl5Var, true, gl3VarArr5, fFloatValue);
                        break;
                }
                return Float.valueOf(fA);
            }
        });
    }

    public final gl3 a() {
        int i = this.a;
        return this.e;
    }

    public final gl3 b() {
        int i = this.a;
        return this.b;
    }

    public final gl3 c() {
        int i = this.a;
        return this.d;
    }

    public final gl3 d() {
        int i = this.a;
        return this.c;
    }

    public final String toString() {
        int i = this.a;
        Object obj = this.f;
        switch (i) {
            case 0:
                return bt.D((cw3[]) obj, "innermostOf(", ")", null, 57);
            default:
                return kq5.o("RectRulers(", (String) obj, ")");
        }
    }

    public cw3(String str) {
        this.a = 1;
        this.f = str;
        this.b = new gl3(1, null);
        this.c = new gl3(0, null);
        this.d = new gl3(1, null);
        this.e = new gl3(0, null);
    }
}
