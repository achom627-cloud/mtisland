package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jb8 extends q28 implements cd8 {
    public final ma8 i(e95 e95Var, d98 d98Var) {
        ma8 ma8Var;
        Parcel parcelD = d();
        int i = tq8.a;
        parcelD.writeStrongBinder(e95Var);
        parcelD.writeInt(1);
        d98Var.writeToParcel(parcelD, 0);
        Parcel parcelE = e(parcelD, 1);
        IBinder strongBinder = parcelE.readStrongBinder();
        if (strongBinder == null) {
            ma8Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            ma8Var = iInterfaceQueryLocalInterface instanceof ma8 ? (ma8) iInterfaceQueryLocalInterface : new ma8(strongBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", 2);
        }
        parcelE.recycle();
        return ma8Var;
    }
}
