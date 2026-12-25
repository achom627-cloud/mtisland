package defpackage;

import android.os.BadParcelableException;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rt8 extends f28 {
    public final tr9 e;

    public rt8(tr9 tr9Var) {
        super("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback", 2);
        this.e = tr9Var;
    }

    @Override // defpackage.f28
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            return false;
        }
        int i2 = parcel.readInt();
        int i3 = tj8.a;
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(kq5.n("Parcel data not fully consumed, unread size: ", iDataAvail));
        }
        this.e.a(Integer.valueOf(i2));
        return true;
    }
}
