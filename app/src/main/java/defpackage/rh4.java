package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rh4 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ int b;
    public final /* synthetic */ oy4 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ TextureView e;
    public final /* synthetic */ oy4 f;
    public final /* synthetic */ oy4 g;
    public final /* synthetic */ oy4 h;
    public final /* synthetic */ oy4 i;

    public rh4(Context context, int i, oy4 oy4Var, boolean z, TextureView textureView, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, oy4 oy4Var5) {
        this.a = context;
        this.b = i;
        this.c = oy4Var;
        this.d = z;
        this.e = textureView;
        this.f = oy4Var2;
        this.g = oy4Var3;
        this.h = oy4Var4;
        this.i = oy4Var5;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) throws IOException {
        surfaceTexture.getClass();
        final oy4 oy4Var = this.f;
        oy4 oy4Var2 = this.c;
        final oy4 oy4Var3 = this.g;
        qj7.c(oy4Var, oy4Var2, oy4Var3);
        Boolean bool = Boolean.FALSE;
        final oy4 oy4Var4 = this.h;
        oy4Var4.setValue(bool);
        Context context = this.a;
        Uri uri = Uri.parse("android.resource://" + context.getPackageName() + "/" + this.b);
        Surface surface = new Surface(surfaceTexture);
        oy4Var2.setValue(surface);
        final MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setDataSource(context, uri);
        mediaPlayer.setVolume(0.0f, 0.0f);
        mediaPlayer.setSurface(surface);
        boolean z = this.d;
        mediaPlayer.setLooping(z);
        mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: oh4
            @Override // android.media.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer2, int i3, int i4) {
                if (i3 != 3) {
                    return false;
                }
                oy4Var4.setValue(Boolean.TRUE);
                return false;
            }
        });
        final oy4 oy4Var5 = this.i;
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: ph4
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) {
                oy4Var3.setValue(Boolean.TRUE);
                oy4Var5.setValue(Boolean.FALSE);
                mediaPlayer.start();
            }
        });
        if (!z) {
            mediaPlayer.setOnCompletionListener(new h65(2, oy4Var5));
        }
        mediaPlayer.prepareAsync();
        if (!z) {
            this.e.setOnClickListener(new View.OnClickListener() { // from class: qh4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    oy4 oy4Var6 = oy4Var5;
                    MediaPlayer mediaPlayer2 = (MediaPlayer) oy4Var.getValue();
                    if (mediaPlayer2 != null) {
                        try {
                            mediaPlayer2.seekTo(0);
                            mediaPlayer2.start();
                            oy4Var6.setValue(Boolean.FALSE);
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
        }
        oy4Var.setValue(mediaPlayer);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        surfaceTexture.getClass();
        qj7.c(this.f, this.c, this.g);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        surfaceTexture.getClass();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        surfaceTexture.getClass();
    }
}
