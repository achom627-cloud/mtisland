package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.util.LruCache;
import android.view.Surface;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j72 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ String a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j72(String str, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = str;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((j72) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            default:
                return ((j72) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        String str = this.a0;
        switch (i) {
            case 0:
                j72 j72Var = new j72(str, rp1Var, 0);
                j72Var.Z = obj;
                return j72Var;
            default:
                j72 j72Var2 = new j72(str, rp1Var, 1);
                j72Var2.Z = obj;
                return j72Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x01c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x01e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x017d A[Catch: all -> 0x012f, TryCatch #4 {all -> 0x012f, blocks: (B:41:0x00ce, B:44:0x00e6, B:49:0x00fe, B:51:0x0106, B:53:0x0113, B:60:0x0151, B:62:0x0157, B:63:0x0177, B:65:0x017d, B:68:0x0188, B:70:0x018c, B:72:0x01a7, B:78:0x01c0, B:56:0x0133, B:86:0x01ef, B:87:0x0205), top: B:118:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0187  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [g66] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [float[]] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        ?? g66Var;
        float[] fArr;
        Object g66Var2;
        Object next;
        int i;
        float f;
        int iDequeueOutputBuffer;
        ShortBuffer shortBufferAsShortBuffer;
        int iAbs;
        int i2;
        int integer;
        int i3 = this.Y;
        String str = this.a0;
        Object obj2 = this.Z;
        switch (i3) {
            case 0:
                fy9.e(obj);
                ((dy4) obj2).e(n72.c, str);
                return mm7.a;
            default:
                fy9.e(obj);
                float[] fArr2 = (float[]) sv7.a.get(str);
                if (fArr2 == null) {
                    File file = new File(str);
                    File fileA = sv7.a(file);
                    MediaCodec mediaCodec = null;
                    if (!fileA.exists()) {
                        fileA = null;
                    }
                    int i4 = 0;
                    if (fileA != null) {
                        try {
                            byte[] bArrH = ty9.h(fileA);
                            int length = bArrH.length;
                            g66Var = new float[length];
                            for (int i5 = 0; i5 < length; i5++) {
                                g66Var[i5] = (bArrH[i5] & 255) / 255.0f;
                            }
                        } catch (Throwable th) {
                            g66Var = new g66(th);
                        }
                        boolean z = g66Var instanceof g66;
                        ?? r6 = g66Var;
                        if (z) {
                            r6 = 0;
                        }
                        fArr = (float[]) r6;
                    } else {
                        fArr = null;
                    }
                    if (fArr == null) {
                        LruCache lruCache = sv7.a;
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        try {
                            mediaExtractor.setDataSource(file.getPath());
                            Iterator it = xu9.i(0, mediaExtractor.getTrackCount()).iterator();
                            while (true) {
                                if (((nx3) it).X) {
                                    next = ((m91) it).next();
                                    String string = mediaExtractor.getTrackFormat(((Number) next).intValue()).getString("mime");
                                    if (string == null || !y27.t(string, "audio/", false)) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            Integer num = (Integer) next;
                            if (num != null) {
                                int iIntValue = num.intValue();
                                mediaExtractor.selectTrack(iIntValue);
                                MediaFormat trackFormat = mediaExtractor.getTrackFormat(iIntValue);
                                trackFormat.getClass();
                                int integer2 = trackFormat.getInteger("sample-rate");
                                int integer3 = trackFormat.getInteger("channel-count");
                                String string2 = trackFormat.getString("mime");
                                string2.getClass();
                                MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string2);
                                mediaCodecCreateDecoderByType.getClass();
                                try {
                                    mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
                                    mediaCodecCreateDecoderByType.start();
                                    ArrayList arrayList = new ArrayList();
                                    long j = 80;
                                    int i6 = (int) ((((long) (integer2 * integer3)) * 80) / 1000);
                                    if (i6 < 1) {
                                        i6 = 1;
                                    }
                                    MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                    int i7 = 0;
                                    boolean z2 = false;
                                    int i8 = 0;
                                    boolean z3 = false;
                                    while (true) {
                                        float f2 = 0.0f;
                                        if (z2) {
                                            int i9 = i7;
                                            if (i8 > 0) {
                                                arrayList.add(Float.valueOf(xu9.b((float) Math.sqrt(i9 / 32767.0f), 0.0f, 1.0f)));
                                            }
                                            g66Var2 = df1.k0(arrayList);
                                            mediaCodec = mediaCodecCreateDecoderByType;
                                        } else {
                                            long j2 = j;
                                            if (z3) {
                                                i = i7;
                                            } else {
                                                int i10 = i7;
                                                int iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(10000L);
                                                if (iDequeueInputBuffer >= 0) {
                                                    ByteBuffer inputBuffer = mediaCodecCreateDecoderByType.getInputBuffer(iDequeueInputBuffer);
                                                    inputBuffer.getClass();
                                                    int sampleData = mediaExtractor.readSampleData(inputBuffer, i4);
                                                    if (sampleData < 0) {
                                                        i = i10;
                                                        f = 1.0f;
                                                        f2 = 0.0f;
                                                        mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                                        z3 = true;
                                                    } else {
                                                        f2 = 0.0f;
                                                        i = i10;
                                                        f = 1.0f;
                                                        mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, mediaExtractor.getSampleTime(), 0);
                                                        mediaExtractor.advance();
                                                    }
                                                } else {
                                                    i = i10;
                                                }
                                                iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, 10000L);
                                                if (iDequeueOutputBuffer >= 0) {
                                                    ByteBuffer outputBuffer = mediaCodecCreateDecoderByType.getOutputBuffer(iDequeueOutputBuffer);
                                                    outputBuffer.getClass();
                                                    ByteBuffer byteBufferOrder = outputBuffer.order(ByteOrder.LITTLE_ENDIAN);
                                                    byteBufferOrder.position(bufferInfo.offset);
                                                    byteBufferOrder.limit(bufferInfo.offset + bufferInfo.size);
                                                    shortBufferAsShortBuffer = byteBufferOrder.asShortBuffer();
                                                    i7 = i;
                                                    while (shortBufferAsShortBuffer.hasRemaining()) {
                                                        iAbs = Math.abs((int) shortBufferAsShortBuffer.get());
                                                        if (iAbs > i7) {
                                                            i7 = iAbs;
                                                        }
                                                        i2 = i8 + 1;
                                                        if (i2 >= i6) {
                                                            arrayList.add(Float.valueOf(xu9.b((float) Math.sqrt(i7 / 32767.0f), f2, f)));
                                                            i7 = 0;
                                                            i8 = 0;
                                                        } else {
                                                            i8 = i2;
                                                        }
                                                    }
                                                    mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                                    j = j2;
                                                    if ((bufferInfo.flags & 4) != 0) {
                                                        i4 = 0;
                                                        z2 = true;
                                                    } else {
                                                        i4 = 0;
                                                    }
                                                } else if (iDequeueOutputBuffer == -2) {
                                                    MediaFormat outputFormat = mediaCodecCreateDecoderByType.getOutputFormat();
                                                    outputFormat.getClass();
                                                    integer = (int) ((((long) (outputFormat.getInteger("sample-rate") * outputFormat.getInteger("channel-count"))) * j2) / 1000);
                                                    if (integer < 1) {
                                                        i6 = 1;
                                                    } else {
                                                        i6 = integer;
                                                    }
                                                    j = j2;
                                                    i7 = i;
                                                    i4 = 0;
                                                } else {
                                                    j = j2;
                                                    i7 = i;
                                                    i4 = 0;
                                                }
                                            }
                                            f = 1.0f;
                                            iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, 10000L);
                                            if (iDequeueOutputBuffer >= 0) {
                                                ByteBuffer outputBuffer2 = mediaCodecCreateDecoderByType.getOutputBuffer(iDequeueOutputBuffer);
                                                outputBuffer2.getClass();
                                                ByteBuffer byteBufferOrder2 = outputBuffer2.order(ByteOrder.LITTLE_ENDIAN);
                                                byteBufferOrder2.position(bufferInfo.offset);
                                                byteBufferOrder2.limit(bufferInfo.offset + bufferInfo.size);
                                                shortBufferAsShortBuffer = byteBufferOrder2.asShortBuffer();
                                                i7 = i;
                                                while (shortBufferAsShortBuffer.hasRemaining()) {
                                                    iAbs = Math.abs((int) shortBufferAsShortBuffer.get());
                                                    if (iAbs > i7) {
                                                        i7 = iAbs;
                                                    }
                                                    i2 = i8 + 1;
                                                    if (i2 >= i6) {
                                                        arrayList.add(Float.valueOf(xu9.b((float) Math.sqrt(i7 / 32767.0f), f2, f)));
                                                        i7 = 0;
                                                        i8 = 0;
                                                    } else {
                                                        i8 = i2;
                                                    }
                                                }
                                                mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                                                j = j2;
                                                if ((bufferInfo.flags & 4) != 0) {
                                                    i4 = 0;
                                                    z2 = true;
                                                } else {
                                                    i4 = 0;
                                                }
                                            } else if (iDequeueOutputBuffer == -2) {
                                                MediaFormat outputFormat2 = mediaCodecCreateDecoderByType.getOutputFormat();
                                                outputFormat2.getClass();
                                                integer = (int) ((((long) (outputFormat2.getInteger("sample-rate") * outputFormat2.getInteger("channel-count"))) * j2) / 1000);
                                                if (integer < 1) {
                                                    i6 = 1;
                                                } else {
                                                    i6 = integer;
                                                }
                                                j = j2;
                                                i7 = i;
                                                i4 = 0;
                                            } else {
                                                j = j2;
                                                i7 = i;
                                                i4 = 0;
                                            }
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    mediaCodec = mediaCodecCreateDecoderByType;
                                    g66Var2 = new g66(th);
                                }
                            } else {
                                g66Var2 = new float[0];
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        float[] fArr3 = new float[0];
                        if (g66Var2 instanceof g66) {
                            g66Var2 = fArr3;
                        }
                        fArr2 = (float[]) g66Var2;
                        if (mediaCodec != null) {
                            try {
                                mediaCodec.stop();
                                break;
                            } catch (Throwable unused) {
                            }
                        }
                        if (mediaCodec != null) {
                            try {
                                mediaCodec.release();
                                break;
                            } catch (Throwable unused2) {
                            }
                        }
                        mediaExtractor.release();
                        if (fArr2.length != 0) {
                            sv7.b(file, fArr2);
                        }
                    } else {
                        fArr2 = fArr;
                    }
                    sv7.a.put(str, fArr2);
                }
                return fArr2;
        }
    }
}
