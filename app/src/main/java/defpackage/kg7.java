package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kg7 extends h {
    public static final Parcelable.Creator<kg7> CREATOR = new ii5(2);
    public int W;
    public boolean X;

    public kg7(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.W = parcel.readInt();
        this.X = parcel.readInt() != 0;
    }

    @Override // defpackage.h, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.W);
        parcel.writeInt(this.X ? 1 : 0);
    }
}
