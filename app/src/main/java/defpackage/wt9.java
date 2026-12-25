package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wt9 extends q28 {
    public final wp3 i(e95 e95Var, String str, int i, e95 e95Var2) {
        Parcel parcelD = d();
        rq8.b(parcelD, e95Var);
        parcelD.writeString(str);
        parcelD.writeInt(i);
        rq8.b(parcelD, e95Var2);
        Parcel parcelB = b(parcelD, 2);
        wp3 wp3VarH = e95.h(parcelB.readStrongBinder());
        parcelB.recycle();
        return wp3VarH;
    }

    public final wp3 j(e95 e95Var, String str, int i, e95 e95Var2) {
        Parcel parcelD = d();
        rq8.b(parcelD, e95Var);
        parcelD.writeString(str);
        parcelD.writeInt(i);
        rq8.b(parcelD, e95Var2);
        Parcel parcelB = b(parcelD, 3);
        wp3 wp3VarH = e95.h(parcelB.readStrongBinder());
        parcelB.recycle();
        return wp3VarH;
    }
}
