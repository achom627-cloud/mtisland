package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ma8 extends q28 {
    public final y1a[] i(e95 e95Var, vd8 vd8Var) {
        Parcel parcelD = d();
        int i = tq8.a;
        parcelD.writeStrongBinder(e95Var);
        parcelD.writeInt(1);
        vd8Var.writeToParcel(parcelD, 0);
        Parcel parcelE = e(parcelD, 1);
        y1a[] y1aVarArr = (y1a[]) parcelE.createTypedArray(y1a.CREATOR);
        parcelE.recycle();
        return y1aVarArr;
    }
}
