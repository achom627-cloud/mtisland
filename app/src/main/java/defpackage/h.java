package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h implements Parcelable {
    public final Parcelable U;
    public static final g V = new g();
    public static final Parcelable.Creator<h> CREATOR = new ii5(1);

    public h(Parcelable parcelable) {
        if (parcelable != null) {
            this.U = parcelable == V ? null : parcelable;
        } else {
            ev2.o("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.U, i);
    }

    public h() {
        this.U = null;
    }

    public h(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.U = parcelable == null ? V : parcelable;
    }
}
