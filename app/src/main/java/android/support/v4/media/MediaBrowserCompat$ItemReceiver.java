package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import defpackage.do4;
import defpackage.l66;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
class MediaBrowserCompat$ItemReceiver extends l66 {
    @Override // defpackage.l66
    public final void a(int i, Bundle bundle) {
        if (bundle != null) {
            bundle = do4.j(bundle);
        }
        if (i != 0 || bundle == null || !bundle.containsKey("media_item")) {
            throw null;
        }
        Parcelable parcelable = bundle.getParcelable("media_item");
        if (parcelable != null && !(parcelable instanceof MediaBrowserCompat$MediaItem)) {
            throw null;
        }
        throw null;
    }
}
