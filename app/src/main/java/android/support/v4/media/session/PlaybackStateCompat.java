package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.do4;
import defpackage.j33;
import defpackage.y3;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new y3(22);
    public final int U;
    public final long V;
    public final long W;
    public final float X;
    public final long Y;
    public final int Z;
    public final CharSequence a0;
    public final long b0;
    public final ArrayList c0;
    public final long d0;
    public final Bundle e0;

    /* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
    @Deprecated
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new b();
        public final String U;
        public final CharSequence V;
        public final int W;
        public final Bundle X;

        public CustomAction(Parcel parcel) {
            this.U = parcel.readString();
            this.V = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.W = parcel.readInt();
            this.X = parcel.readBundle(do4.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.V) + ", mIcon=" + this.W + ", mExtras=" + this.X;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.U);
            TextUtils.writeToParcel(this.V, parcel, i);
            parcel.writeInt(this.W);
            parcel.writeBundle(this.X);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.U = parcel.readInt();
        this.V = parcel.readLong();
        this.X = parcel.readFloat();
        this.b0 = parcel.readLong();
        this.W = parcel.readLong();
        this.Y = parcel.readLong();
        this.a0 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.c0 = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.d0 = parcel.readLong();
        this.e0 = parcel.readBundle(do4.class.getClassLoader());
        this.Z = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.U);
        sb.append(", position=");
        sb.append(this.V);
        sb.append(", buffered position=");
        sb.append(this.W);
        sb.append(", speed=");
        sb.append(this.X);
        sb.append(", updated=");
        sb.append(this.b0);
        sb.append(", actions=");
        sb.append(this.Y);
        sb.append(", error code=");
        sb.append(this.Z);
        sb.append(", error message=");
        sb.append(this.a0);
        sb.append(", custom actions=");
        sb.append(this.c0);
        sb.append(", active item id=");
        return j33.p(sb, this.d0, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.U);
        parcel.writeLong(this.V);
        parcel.writeFloat(this.X);
        parcel.writeLong(this.b0);
        parcel.writeLong(this.W);
        parcel.writeLong(this.Y);
        TextUtils.writeToParcel(this.a0, parcel, i);
        parcel.writeTypedList(this.c0);
        parcel.writeLong(this.d0);
        parcel.writeBundle(this.e0);
        parcel.writeInt(this.Z);
    }
}
