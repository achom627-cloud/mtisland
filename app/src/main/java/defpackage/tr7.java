package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tr7 extends sr7 {
    public ak5[] a;
    public String b;
    public int c;

    public tr7(tr7 tr7Var) {
        this.a = null;
        this.c = 0;
        this.b = tr7Var.b;
        ak5[] ak5VarArr = tr7Var.a;
        ak5[] ak5VarArr2 = new ak5[ak5VarArr.length];
        for (int i = 0; i < ak5VarArr.length; i++) {
            ak5VarArr2[i] = new ak5(ak5VarArr[i]);
        }
        this.a = ak5VarArr2;
    }

    public ak5[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(ak5[] ak5VarArr) {
        ak5[] ak5VarArr2 = this.a;
        if (ak5VarArr2 != null && ak5VarArr != null && ak5VarArr2.length == ak5VarArr.length) {
            int i = 0;
            while (true) {
                if (i >= ak5VarArr2.length) {
                    ak5[] ak5VarArr3 = this.a;
                    for (int i2 = 0; i2 < ak5VarArr.length; i2++) {
                        ak5VarArr3[i2].a = ak5VarArr[i2].a;
                        int i3 = 0;
                        while (true) {
                            float[] fArr = ak5VarArr[i2].b;
                            if (i3 < fArr.length) {
                                ak5VarArr3[i2].b[i3] = fArr[i3];
                                i3++;
                            }
                        }
                    }
                    return;
                }
                ak5 ak5Var = ak5VarArr2[i];
                char c = ak5Var.a;
                ak5 ak5Var2 = ak5VarArr[i];
                if (c != ak5Var2.a || ak5Var.b.length != ak5Var2.b.length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        ak5[] ak5VarArr4 = new ak5[ak5VarArr.length];
        for (int i4 = 0; i4 < ak5VarArr.length; i4++) {
            ak5VarArr4[i4] = new ak5(ak5VarArr[i4]);
        }
        this.a = ak5VarArr4;
    }

    public tr7() {
        this.a = null;
        this.c = 0;
    }
}
