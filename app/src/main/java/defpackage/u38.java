package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u38 implements g36 {
    public final /* synthetic */ int U;
    public final /* synthetic */ cn V;

    public /* synthetic */ u38(v38 v38Var, cn cnVar, int i) {
        this.U = i;
        this.V = cnVar;
    }

    @Override // defpackage.g36
    public final void accept(Object obj, Object obj2) {
        int i = this.U;
        cn cnVar = this.V;
        b48 b48Var = (b48) obj;
        p87 p87Var = (p87) obj2;
        switch (i) {
            case 0:
                x38 x38Var = new x38(p87Var, 0);
                k38 k38Var = (k38) b48Var.p();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(k38Var.f);
                int i2 = a38.a;
                parcelObtain.writeStrongBinder(x38Var);
                a38.c(parcelObtain, cnVar);
                k38Var.a(parcelObtain, 1);
                break;
            default:
                x38 x38Var2 = new x38(p87Var, 1);
                k38 k38Var2 = (k38) b48Var.p();
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(k38Var2.f);
                int i3 = a38.a;
                parcelObtain2.writeStrongBinder(x38Var2);
                a38.c(parcelObtain2, cnVar);
                parcelObtain2.writeStrongBinder(null);
                k38Var2.a(parcelObtain2, 2);
                break;
        }
    }
}
