package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.do4;
import defpackage.y3;
import defpackage.ys;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;
    public final Bundle U;

    static {
        ys ysVar = new ys(0);
        ysVar.put("android.media.metadata.TITLE", 1);
        ysVar.put("android.media.metadata.ARTIST", 1);
        ysVar.put("android.media.metadata.DURATION", 0);
        ysVar.put("android.media.metadata.ALBUM", 1);
        ysVar.put("android.media.metadata.AUTHOR", 1);
        ysVar.put("android.media.metadata.WRITER", 1);
        ysVar.put("android.media.metadata.COMPOSER", 1);
        ysVar.put("android.media.metadata.COMPILATION", 1);
        ysVar.put("android.media.metadata.DATE", 1);
        ysVar.put("android.media.metadata.YEAR", 0);
        ysVar.put("android.media.metadata.GENRE", 1);
        ysVar.put("android.media.metadata.TRACK_NUMBER", 0);
        ysVar.put("android.media.metadata.NUM_TRACKS", 0);
        ysVar.put("android.media.metadata.DISC_NUMBER", 0);
        ysVar.put("android.media.metadata.ALBUM_ARTIST", 1);
        ysVar.put("android.media.metadata.ART", 2);
        ysVar.put("android.media.metadata.ART_URI", 1);
        ysVar.put("android.media.metadata.ALBUM_ART", 2);
        ysVar.put("android.media.metadata.ALBUM_ART_URI", 1);
        ysVar.put("android.media.metadata.USER_RATING", 3);
        ysVar.put("android.media.metadata.RATING", 3);
        ysVar.put("android.media.metadata.DISPLAY_TITLE", 1);
        ysVar.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        ysVar.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        ysVar.put("android.media.metadata.DISPLAY_ICON", 2);
        ysVar.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        ysVar.put("android.media.metadata.MEDIA_ID", 1);
        ysVar.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        ysVar.put("android.media.metadata.MEDIA_URI", 1);
        ysVar.put("android.media.metadata.ADVERTISEMENT", 0);
        ysVar.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        CREATOR = new y3(13);
    }

    public MediaMetadataCompat(Parcel parcel) {
        this.U = parcel.readBundle(do4.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.U);
    }
}
