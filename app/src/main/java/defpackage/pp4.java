package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.SystemClock;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.model.room.MIRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pp4 {
    public final Context a;
    public final MIRepository b;
    public final int c;
    public zq d;
    public final xe2 e;
    public final String f;
    public volatile String g;
    public volatile Bitmap h;

    public pp4(Context context, MIRepository mIRepository) {
        this.a = context;
        this.b = mIRepository;
        int i = st6.a;
        this.c = xq7.h(48.0f, context);
        this.e = new xe2();
        this.f = "com.spotify.music.extra.ART_HTTPS_URI";
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f5 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ff A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0204  */
    /* JADX WARN: Code duplicated, block: B:108:0x0207 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x020c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0212 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x021c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0227  */
    /* JADX WARN: Code duplicated, block: B:119:0x0229  */
    /* JADX WARN: Code duplicated, block: B:122:0x0234  */
    /* JADX WARN: Code duplicated, block: B:123:0x0236  */
    /* JADX WARN: Code duplicated, block: B:126:0x023b  */
    /* JADX WARN: Code duplicated, block: B:128:0x023e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0241  */
    /* JADX WARN: Code duplicated, block: B:133:0x0248 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x024b A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x028a A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x028f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0292 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x029f A[Catch: Exception -> 0x014d, TRY_LEAVE, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:153:0x02bc A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x02d1 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:159:0x02f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:161:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:163:0x02fc A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0306 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x031b A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x032a  */
    /* JADX WARN: Code duplicated, block: B:172:0x033a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:174:0x0343  */
    /* JADX WARN: Code duplicated, block: B:176:0x0347 A[Catch: Exception -> 0x014d, TRY_LEAVE, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0150  */
    /* JADX WARN: Code duplicated, block: B:69:0x0153 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0156  */
    /* JADX WARN: Code duplicated, block: B:72:0x0159 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0176 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0192 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0196 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a2 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01b9 A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01cf A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01db  */
    /* JADX WARN: Code duplicated, block: B:94:0x01de A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:65:0x0143, B:69:0x0153, B:72:0x0159, B:74:0x0161, B:76:0x017d, B:78:0x0192, B:89:0x01c1, B:91:0x01cf, B:94:0x01de, B:98:0x01ec, B:99:0x01ee, B:101:0x01f5, B:105:0x01ff, B:108:0x0207, B:112:0x0212, B:116:0x021d, B:120:0x022a, B:124:0x0237, B:133:0x0248, B:134:0x024b, B:135:0x024e, B:137:0x028a, B:140:0x0292, B:141:0x0294, B:143:0x029f, B:148:0x02ad, B:151:0x02b2, B:153:0x02bc, B:155:0x02d1, B:157:0x02e1, B:160:0x02f2, B:162:0x02f9, B:164:0x02fe, B:166:0x0306, B:168:0x031b, B:170:0x032b, B:173:0x033c, B:175:0x0344, B:176:0x0347, B:163:0x02fc, B:147:0x02a7, B:79:0x0196, B:80:0x019c, B:82:0x01a2, B:86:0x01b5, B:88:0x01b9, B:75:0x0176, B:144:0x02a1), top: B:184:0x0143, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:97:0x01eb  */
    public static final Object a(final pp4 pp4Var, MediaController mediaController, ps1 ps1Var, sp1 sp1Var) throws Throwable {
        ho4 ho4Var;
        Bitmap bitmap;
        ps1 ps1Var2;
        MediaController.TransportControls transportControls;
        MediaMetadata metadata;
        String string;
        String string2;
        String string3;
        ps1 ps1Var3;
        ps1 ps1Var4;
        MediaController mediaController2;
        Bitmap bitmap2;
        ps1 ps1Var5;
        MediaController mediaController3;
        ps1 ps1Var6;
        String str;
        String str2;
        final ps1 ps1Var7;
        Integer num;
        Bitmap bitmap3;
        xe2 xe2Var;
        String str3;
        int iIntValue;
        Iterator it;
        Object next;
        ch5 ch5Var;
        Long l;
        PlaybackState playbackState;
        int state;
        long actions;
        long jLongValue;
        boolean z;
        boolean z2;
        boolean z3;
        final MediaController mediaController4;
        PlaybackState playbackState2;
        List<PlaybackState.CustomAction> customActions;
        List<PlaybackState.CustomAction> list;
        Object g66Var;
        Context context;
        final PlaybackState.CustomAction customAction;
        final PlaybackState.CustomAction customAction2;
        String string4;
        Integer num2;
        Drawable drawable;
        an5 an5Var;
        String string5;
        Integer num3;
        Drawable drawable2;
        an5 an5Var2;
        boolean z4;
        Context context2 = pp4Var.a;
        if (sp1Var instanceof ho4) {
            ho4Var = (ho4) sp1Var;
            int i = ho4Var.i0;
            if ((i & Integer.MIN_VALUE) != 0) {
                ho4Var.i0 = i - Integer.MIN_VALUE;
            } else {
                ho4Var = new ho4(pp4Var, sp1Var);
            }
        } else {
            ho4Var = new ho4(pp4Var, sp1Var);
        }
        Object obj = ho4Var.g0;
        int i2 = ho4Var.i0;
        mz4 mz4Var = mz4.V;
        final int i3 = 0;
        final int i4 = 1;
        if (i2 != 0) {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str4 = ho4Var.f0;
            str2 = ho4Var.e0;
            str = ho4Var.d0;
            transportControls = ho4Var.c0;
            metadata = ho4Var.b0;
            ps1 ps1Var8 = ho4Var.a0;
            ps1Var6 = ho4Var.Z;
            ps1 ps1Var9 = ho4Var.Y;
            mediaController2 = ho4Var.X;
            try {
                fy9.e(obj);
                string3 = str4;
                bitmap = null;
                ps1Var2 = ps1Var8;
                ps1Var4 = ps1Var6;
                ps1Var3 = ps1Var9;
                try {
                    ps1 ps1Var10 = ps1Var2;
                    bitmap2 = (Bitmap) obj;
                    string = str;
                    string2 = str2;
                    ps1Var5 = ps1Var10;
                    ps1 ps1Var11 = ps1Var5;
                    mediaController3 = mediaController2;
                    ps1Var7 = ps1Var11;
                } catch (CancellationException e) {
                    e = e;
                    ps1Var6 = ps1Var4;
                    try {
                        throw e;
                    } catch (Exception unused) {
                        ps1Var2 = ps1Var6;
                    }
                } catch (Exception unused2) {
                    string = str;
                    string2 = str2;
                    mediaController3 = mediaController2;
                    ps1Var7 = ps1Var2;
                    bitmap2 = bitmap;
                }
            } catch (CancellationException e2) {
                e = e2;
                throw e;
            } catch (Exception unused3) {
                string3 = str4;
                bitmap = null;
                ps1Var2 = ps1Var8;
                ps1Var4 = ps1Var6;
                ps1Var3 = ps1Var9;
                string = str;
                string2 = str2;
                mediaController3 = mediaController2;
                ps1Var7 = ps1Var2;
                bitmap2 = bitmap;
                if (bitmap2 != null) {
                    try {
                        num = new Integer(xq7.u(bitmap2));
                    } catch (Exception unused4) {
                        ps1Var2 = ps1Var4;
                    }
                } else {
                    num = null;
                }
                if (ps1Var3 != null) {
                    bitmap3 = ps1Var3.f;
                } else {
                    bitmap3 = null;
                }
                if (bitmap3 == null) {
                    ps1Var7.h = num;
                    ps1Var7.b(bitmap2, pp4Var.c);
                } else {
                    ps1Var7.h = num;
                    ps1Var7.b(bitmap2, pp4Var.c);
                }
                ps1Var7.d = string;
                string2.getClass();
                ps1Var7.b = string2;
                string3.getClass();
                ps1Var7.c = string3;
                xe2Var = pp4Var.e;
                str3 = ps1Var7.a;
                iIntValue = R.drawable.ic_small_other;
                if (str3 == null) {
                    xe2Var.getClass();
                } else {
                    it = xe2Var.a.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!r27.w((CharSequence) ((ch5) next).U, str3, false));
                    ch5Var = (ch5) next;
                    if (ch5Var != null) {
                        iIntValue = ((Number) ch5Var.V).intValue();
                    }
                }
                ps1Var7.e = iIntValue;
                ps1Var7.k = oz3.d(ps1Var7.a, "com.google.android.youtube");
                if (metadata != null) {
                    l = new Long(metadata.getLong("android.media.metadata.DURATION"));
                } else {
                    l = null;
                }
                if (l != null) {
                    if (l.longValue() > 900000) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ps1Var7.m = z4;
                }
                playbackState = mediaController3.getPlaybackState();
                if (playbackState != null) {
                    state = playbackState.getState();
                } else {
                    state = 2;
                }
                if (playbackState != null) {
                    actions = playbackState.getActions();
                } else {
                    actions = 0;
                }
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                if (jLongValue > 0) {
                    z = false;
                } else {
                    z = false;
                }
                ps1Var7.l = z;
                if ((actions & 32) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ps1Var7.n = z2;
                if ((actions & 16) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ps1Var7.o = z3;
                if (state != 2) {
                    if (state == 3) {
                        mz4Var = mz4.U;
                    } else if (state != 6) {
                        mz4Var = mz4.W;
                    } else {
                        mz4Var = mz4.W;
                    }
                }
                ps1Var7.v = mz4Var;
                ps1Var7.q = new zy2(19, mediaController3, transportControls);
                final int i5 = 0;
                mediaController4 = mediaController3;
                final MediaController.TransportControls transportControls2 = transportControls;
                ps1Var7.r = new x83() { // from class: eo4
                    @Override // defpackage.x83
                    public final Object c() {
                        switch (i5) {
                            case 0:
                                ps1 ps1Var12 = ps1Var7;
                                pp4 pp4Var2 = pp4Var;
                                MediaController mediaController5 = mediaController4;
                                MediaController.TransportControls transportControls3 = transportControls2;
                                if (ps1Var12.m) {
                                    pp4Var2.getClass();
                                    pp4.f(mediaController5, 30000L);
                                } else {
                                    do4.c = false;
                                    do4.d = SystemClock.elapsedRealtime();
                                    transportControls3.skipToNext();
                                }
                                break;
                            default:
                                ps1 ps1Var13 = ps1Var7;
                                pp4 pp4Var3 = pp4Var;
                                MediaController mediaController6 = mediaController4;
                                MediaController.TransportControls transportControls4 = transportControls2;
                                if (ps1Var13.m) {
                                    pp4Var3.getClass();
                                    pp4.f(mediaController6, -15000L);
                                } else {
                                    do4.c = true;
                                    do4.d = SystemClock.elapsedRealtime();
                                    transportControls4.skipToPrevious();
                                }
                                break;
                        }
                        return mm7.a;
                    }
                };
                final int i6 = 1;
                ps1Var7.s = new x83() { // from class: eo4
                    @Override // defpackage.x83
                    public final Object c() {
                        switch (i6) {
                            case 0:
                                ps1 ps1Var12 = ps1Var7;
                                pp4 pp4Var2 = pp4Var;
                                MediaController mediaController5 = mediaController4;
                                MediaController.TransportControls transportControls3 = transportControls2;
                                if (ps1Var12.m) {
                                    pp4Var2.getClass();
                                    pp4.f(mediaController5, 30000L);
                                } else {
                                    do4.c = false;
                                    do4.d = SystemClock.elapsedRealtime();
                                    transportControls3.skipToNext();
                                }
                                break;
                            default:
                                ps1 ps1Var13 = ps1Var7;
                                pp4 pp4Var3 = pp4Var;
                                MediaController mediaController6 = mediaController4;
                                MediaController.TransportControls transportControls4 = transportControls2;
                                if (ps1Var13.m) {
                                    pp4Var3.getClass();
                                    pp4.f(mediaController6, -15000L);
                                } else {
                                    do4.c = true;
                                    do4.d = SystemClock.elapsedRealtime();
                                    transportControls4.skipToPrevious();
                                }
                                break;
                        }
                        return mm7.a;
                    }
                };
                ps1Var7.t = new zy2(20, mediaController4, pp4Var);
                ps1Var7.u = new h84(10, mediaController4);
                playbackState2 = mediaController4.getPlaybackState();
                if (playbackState2 != null) {
                    customActions = playbackState2.getCustomActions();
                } else {
                    customActions = null;
                }
                if (customActions == null) {
                    customActions = kr2.U;
                }
                list = customActions;
                if (oz3.d(ps1Var7.a, "com.apple.android.music")) {
                    return ps1Var4;
                }
                try {
                    g66Var = context2.createPackageContext(ps1Var7.a, 2);
                } catch (Throwable th) {
                    g66Var = new g66(th);
                }
                if (g66Var instanceof g66) {
                    g66Var = null;
                }
                context = (Context) g66Var;
                customAction = (PlaybackState.CustomAction) df1.I(0, list);
                if (customAction != null) {
                    string5 = customAction.getAction().toString();
                    num3 = new Integer(customAction.getIcon());
                    i07 i07Var = xq7.a;
                    if (context != null) {
                        int iIntValue2 = num3.intValue();
                        Resources resources = context.getResources();
                        ThreadLocal threadLocal = t56.a;
                        drawable2 = resources.getDrawable(iIntValue2, null);
                    } else {
                        drawable2 = null;
                    }
                    int icon = customAction.getIcon();
                    x83 x83Var = new x83() { // from class: fo4
                        @Override // defpackage.x83
                        public final Object c() {
                            int i7 = i3;
                            mm7 mm7Var = mm7.a;
                            PlaybackState.CustomAction customAction3 = customAction;
                            MediaController mediaController5 = mediaController4;
                            switch (i7) {
                                case 0:
                                    mediaController5.getTransportControls().sendCustomAction(customAction3.getAction(), customAction3.getExtras());
                                    break;
                                default:
                                    mediaController5.getTransportControls().sendCustomAction(customAction3.getAction(), customAction3.getExtras());
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    if (string5.length() > 0) {
                        an5Var2 = null;
                    } else {
                        an5Var2 = null;
                    }
                    ps1Var7.w = an5Var2;
                } else {
                    ps1Var7.w = null;
                }
                customAction2 = (PlaybackState.CustomAction) df1.I(1, list);
                if (customAction2 == null) {
                    ps1Var7.x = null;
                    return ps1Var4;
                }
                string4 = customAction2.getAction().toString();
                num2 = new Integer(customAction2.getIcon());
                i07 i07Var2 = xq7.a;
                if (context != null) {
                    int iIntValue3 = num2.intValue();
                    Resources resources2 = context.getResources();
                    ThreadLocal threadLocal2 = t56.a;
                    drawable = resources2.getDrawable(iIntValue3, null);
                } else {
                    drawable = null;
                }
                int icon2 = customAction2.getIcon();
                x83 x83Var2 = new x83() { // from class: fo4
                    @Override // defpackage.x83
                    public final Object c() {
                        int i7 = i4;
                        mm7 mm7Var = mm7.a;
                        PlaybackState.CustomAction customAction3 = customAction2;
                        MediaController mediaController5 = mediaController4;
                        switch (i7) {
                            case 0:
                                mediaController5.getTransportControls().sendCustomAction(customAction3.getAction(), customAction3.getExtras());
                                break;
                            default:
                                mediaController5.getTransportControls().sendCustomAction(customAction3.getAction(), customAction3.getExtras());
                                break;
                        }
                        return mm7Var;
                    }
                };
                if (string4.length() > 0) {
                    an5Var = null;
                } else {
                    an5Var = null;
                }
                ps1Var7.x = an5Var;
                return ps1Var4;
            }
            if (bitmap2 != null) {
                num = new Integer(xq7.u(bitmap2));
            } else {
                num = null;
            }
            if (ps1Var3 != null) {
                bitmap3 = ps1Var3.f;
            } else {
                bitmap3 = null;
            }
            if (bitmap3 == null && oz3.d(ps1Var3.h, num)) {
                ps1Var7.f = ps1Var3.f;
                ps1Var7.g = ps1Var3.g;
                ps1Var7.i = ps1Var3.i;
                ps1Var7.j = ps1Var3.j;
                ps1Var7.h = ps1Var3.h;
            } else {
                ps1Var7.h = num;
                ps1Var7.b(bitmap2, pp4Var.c);
            }
            ps1Var7.d = string;
            string2.getClass();
            ps1Var7.b = string2;
            string3.getClass();
            ps1Var7.c = string3;
            xe2Var = pp4Var.e;
            str3 = ps1Var7.a;
            iIntValue = R.drawable.ic_small_other;
            if (str3 == null) {
                xe2Var.getClass();
            } else {
                it = xe2Var.a.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!r27.w((CharSequence) ((ch5) next).U, str3, false));
                ch5Var = (ch5) next;
                if (ch5Var != null) {
                    iIntValue = ((Number) ch5Var.V).intValue();
                }
            }
            ps1Var7.e = iIntValue;
            ps1Var7.k = oz3.d(ps1Var7.a, "com.google.android.youtube");
            if (metadata != null) {
                l = new Long(metadata.getLong("android.media.metadata.DURATION"));
            } else {
                l = null;
            }
            if (l != null) {
                if (l.longValue() > 900000) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ps1Var7.m = z4;
            }
            playbackState = mediaController3.getPlaybackState();
            if (playbackState != null) {
                state = playbackState.getState();
            } else {
                state = 2;
            }
            if (playbackState != null) {
                actions = playbackState.getActions();
            } else {
                actions = 0;
            }
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (jLongValue > 0 || (actions & 256) == 0) {
                z = false;
            } else {
                z = true;
            }
            ps1Var7.l = z;
            if ((actions & 32) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ps1Var7.n = z2;
            if ((actions & 16) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ps1Var7.o = z3;
            if (state != 2) {
                if (state == 3) {
                    mz4Var = mz4.U;
                } else if (state != 6 || state == 8) {
                    mz4Var = mz4.W;
                }
            }
            ps1Var7.v = mz4Var;
            ps1Var7.q = new zy2(19, mediaController3, transportControls);
            final int i7 = 0;
            mediaController4 = mediaController3;
            final MediaController.TransportControls transportControls3 = transportControls;
            ps1Var7.r = new x83() { // from class: eo4
                @Override // defpackage.x83
                public final Object c() {
                    switch (i7) {
                        case 0:
                            ps1 ps1Var12 = ps1Var7;
                            pp4 pp4Var2 = pp4Var;
                            MediaController mediaController5 = mediaController4;
                            MediaController.TransportControls transportControls4 = transportControls3;
                            if (ps1Var12.m) {
                                pp4Var2.getClass();
                                pp4.f(mediaController5, 30000L);
                            } else {
                                do4.c = false;
                                do4.d = SystemClock.elapsedRealtime();
                                transportControls4.skipToNext();
                            }
                            break;
                        default:
                            ps1 ps1Var13 = ps1Var7;
                            pp4 pp4Var3 = pp4Var;
                            MediaController mediaController6 = mediaController4;
                            MediaController.TransportControls transportControls5 = transportControls3;
                            if (ps1Var13.m) {
                                pp4Var3.getClass();
                                pp4.f(mediaController6, -15000L);
                            } else {
                                do4.c = true;
                                do4.d = SystemClock.elapsedRealtime();
                                transportControls5.skipToPrevious();
                            }
                            break;
                    }
                    return mm7.a;
                }
            };
            final int i8 = 1;
            ps1Var7.s = new x83() { // from class: eo4
                @Override // defpackage.x83
                public final Object c() {
                    switch (i8) {
                        case 0:
                            ps1 ps1Var12 = ps1Var7;
                            pp4 pp4Var2 = pp4Var;
                            MediaController mediaController5 = mediaController4;
                            MediaController.TransportControls transportControls4 = transportControls3;
                            if (ps1Var12.m) {
                                pp4Var2.getClass();
                                pp4.f(mediaController5, 30000L);
                            } else {
                                do4.c = false;
                                do4.d = SystemClock.elapsedRealtime();
                                transportControls4.skipToNext();
                            }
                            break;
                        default:
                            ps1 ps1Var13 = ps1Var7;
                            pp4 pp4Var3 = pp4Var;
                            MediaController mediaController6 = mediaController4;
                            MediaController.TransportControls transportControls5 = transportControls3;
                            if (ps1Var13.m) {
                                pp4Var3.getClass();
                                pp4.f(mediaController6, -15000L);
                            } else {
                                do4.c = true;
                                do4.d = SystemClock.elapsedRealtime();
                                transportControls5.skipToPrevious();
                            }
                            break;
                    }
                    return mm7.a;
                }
            };
            ps1Var7.t = new zy2(20, mediaController4, pp4Var);
            ps1Var7.u = new h84(10, mediaController4);
            playbackState2 = mediaController4.getPlaybackState();
            if (playbackState2 != null) {
                customActions = playbackState2.getCustomActions();
            } else {
                customActions = null;
            }
            if (customActions == null) {
                customActions = kr2.U;
            }
            list = customActions;
            if (oz3.d(ps1Var7.a, "com.apple.android.music")) {
                return ps1Var4;
            }
            g66Var = context2.createPackageContext(ps1Var7.a, 2);
            if (g66Var instanceof g66) {
                g66Var = null;
            }
            context = (Context) g66Var;
            customAction = (PlaybackState.CustomAction) df1.I(0, list);
            if (customAction != null) {
                string5 = customAction.getAction().toString();
                num3 = new Integer(customAction.getIcon());
                i07 i07Var3 = xq7.a;
                if (context != null) {
                    int iIntValue4 = num3.intValue();
                    Resources resources3 = context.getResources();
                    ThreadLocal threadLocal3 = t56.a;
                    drawable2 = resources3.getDrawable(iIntValue4, null);
                } else {
                    drawable2 = null;
                }
                int icon3 = customAction.getIcon();
                x83 x83Var3 = new x83() { // from class: fo4
                    @Override // defpackage.x83
                    public final Object c() {
                        int i9 = i3;
                        mm7 mm7Var = mm7.a;
                        PlaybackState.CustomAction customAction3 = customAction;
                        MediaController mediaController5 = mediaController4;
                        switch (i9) {
                            case 0:
                                mediaController5.getTransportControls().sendCustomAction(customAction3.getAction(), customAction3.getExtras());
                                break;
                            default:
                                mediaController5.getTransportControls().sendCustomAction(customAction3.getAction(), customAction3.getExtras());
                                break;
                        }
                        return mm7Var;
                    }
                };
                if (string5.length() > 0 || drawable2 == null) {
                    an5Var2 = null;
                } else {
                    an5Var2 = new an5(string5, icon3, drawable2, x83Var3);
                }
                ps1Var7.w = an5Var2;
            } else {
                ps1Var7.w = null;
            }
            customAction2 = (PlaybackState.CustomAction) df1.I(1, list);
            if (customAction2 == null) {
                ps1Var7.x = null;
                return ps1Var4;
            }
            string4 = customAction2.getAction().toString();
            num2 = new Integer(customAction2.getIcon());
            i07 i07Var4 = xq7.a;
            if (context != null) {
                int iIntValue5 = num2.intValue();
                Resources resources4 = context.getResources();
                ThreadLocal threadLocal4 = t56.a;
                drawable = resources4.getDrawable(iIntValue5, null);
            } else {
                drawable = null;
            }
            int icon4 = customAction2.getIcon();
            x83 x83Var4 = new x83() { // from class: fo4
                @Override // defpackage.x83
                public final Object c() {
                    int i9 = i4;
                    mm7 mm7Var = mm7.a;
                    PlaybackState.CustomAction customAction3 = customAction2;
                    MediaController mediaController5 = mediaController4;
                    switch (i9) {
                        case 0:
                            mediaController5.getTransportControls().sendCustomAction(customAction3.getAction(), customAction3.getExtras());
                            break;
                        default:
                            mediaController5.getTransportControls().sendCustomAction(customAction3.getAction(), customAction3.getExtras());
                            break;
                    }
                    return mm7Var;
                }
            };
            if (string4.length() > 0 || drawable == null) {
                an5Var = null;
            } else {
                an5Var = new an5(string4, icon4, drawable, x83Var4);
            }
            ps1Var7.x = an5Var;
            return ps1Var4;
        }
        fy9.e(obj);
        bitmap = null;
        ps1Var2 = new ps1("", "", "", null, R.drawable.ic_small_other, null, null, null, null, null, false, false, false, false, false, "", null, null, null, null, null, mz4Var, null, null);
        try {
            transportControls = mediaController.getTransportControls();
            transportControls.getClass();
            metadata = mediaController.getMetadata();
            String packageName = mediaController.getPackageName();
            if (packageName == null) {
                packageName = "";
            }
            ps1Var2.a = packageName;
            PackageManager packageManager = context2.getPackageManager();
            packageManager.getClass();
            String string6 = ps1Var2.a;
            string6.getClass();
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(string6, 0);
                applicationInfo.getClass();
                string6 = packageManager.getApplicationLabel(applicationInfo).toString();
            } catch (PackageManager.NameNotFoundException unused5) {
            }
            string6.getClass();
            ps1Var2.p = string6;
            string = metadata != null ? metadata.getString("android.media.metadata.MEDIA_ID") : null;
            string2 = metadata != null ? metadata.getString("android.media.metadata.TITLE") : null;
            if (string2 == null) {
                string2 = "";
            }
            string3 = metadata != null ? metadata.getString("android.media.metadata.ARTIST") : null;
            if (string3 == null) {
                string3 = "";
            }
            if (metadata != null) {
                mediaController3 = mediaController;
                try {
                    try {
                        ho4Var.X = mediaController3;
                        ps1Var3 = ps1Var;
                        try {
                            ho4Var.Y = ps1Var3;
                            ho4Var.Z = ps1Var2;
                            ho4Var.a0 = ps1Var2;
                            ho4Var.b0 = metadata;
                            ho4Var.c0 = transportControls;
                            ho4Var.d0 = string;
                            ho4Var.e0 = string2;
                            ho4Var.f0 = string3;
                            ho4Var.i0 = 1;
                            Object objD = pp4Var.d(metadata, ho4Var);
                            Object obj2 = hr1.U;
                            if (objD == obj2) {
                                return obj2;
                            }
                            String str5 = string2;
                            str = string;
                            obj = objD;
                            mediaController2 = mediaController3;
                            str2 = str5;
                            ps1Var4 = ps1Var2;
                            ps1 ps1Var12 = ps1Var2;
                            bitmap2 = (Bitmap) obj;
                            string = str;
                            string2 = str2;
                            ps1Var5 = ps1Var12;
                        } catch (Exception unused6) {
                            ps1Var4 = ps1Var2;
                            ps1Var7 = ps1Var2;
                            bitmap2 = bitmap;
                        }
                    } catch (Exception unused7) {
                        ps1Var3 = ps1Var;
                    }
                } catch (CancellationException e3) {
                    e = e3;
                    ps1Var6 = ps1Var2;
                    throw e;
                }
            } else {
                ps1Var3 = ps1Var;
                ps1Var4 = ps1Var2;
                mediaController2 = mediaController;
                bitmap2 = null;
                ps1Var5 = ps1Var4;
            }
            ps1 ps1Var13 = ps1Var5;
            mediaController3 = mediaController2;
            ps1Var7 = ps1Var13;
            if (bitmap2 != null) {
                num = new Integer(xq7.u(bitmap2));
            } else {
                num = null;
            }
            if (ps1Var3 != null) {
                bitmap3 = ps1Var3.f;
            } else {
                bitmap3 = null;
            }
            if (bitmap3 == null) {
                ps1Var7.h = num;
                ps1Var7.b(bitmap2, pp4Var.c);
            } else {
                ps1Var7.h = num;
                ps1Var7.b(bitmap2, pp4Var.c);
            }
            ps1Var7.d = string;
            string2.getClass();
            ps1Var7.b = string2;
            string3.getClass();
            ps1Var7.c = string3;
            xe2Var = pp4Var.e;
            str3 = ps1Var7.a;
            iIntValue = R.drawable.ic_small_other;
            if (str3 == null) {
                xe2Var.getClass();
            } else {
                it = xe2Var.a.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!r27.w((CharSequence) ((ch5) next).U, str3, false));
                ch5Var = (ch5) next;
                if (ch5Var != null) {
                    iIntValue = ((Number) ch5Var.V).intValue();
                }
            }
            ps1Var7.e = iIntValue;
            ps1Var7.k = oz3.d(ps1Var7.a, "com.google.android.youtube");
            if (metadata != null) {
                l = new Long(metadata.getLong("android.media.metadata.DURATION"));
            } else {
                l = null;
            }
            if (l != null) {
                if (l.longValue() > 900000) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ps1Var7.m = z4;
            }
            playbackState = mediaController3.getPlaybackState();
            if (playbackState != null) {
                state = playbackState.getState();
            } else {
                state = 2;
            }
            if (playbackState != null) {
                actions = playbackState.getActions();
            } else {
                actions = 0;
            }
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (jLongValue > 0) {
                z = false;
            } else {
                z = false;
            }
            ps1Var7.l = z;
            if ((actions & 32) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ps1Var7.n = z2;
            if ((actions & 16) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ps1Var7.o = z3;
            if (state != 2) {
                if (state == 3) {
                    mz4Var = mz4.U;
                } else if (state != 6) {
                    mz4Var = mz4.W;
                } else {
                    mz4Var = mz4.W;
                }
            }
            ps1Var7.v = mz4Var;
            ps1Var7.q = new zy2(19, mediaController3, transportControls);
            final int i9 = 0;
            mediaController4 = mediaController3;
            final MediaController.TransportControls transportControls4 = transportControls;
            ps1Var7.r = new x83() { // from class: eo4
                @Override // defpackage.x83
                public final Object c() {
                    switch (i9) {
                        case 0:
                            ps1 ps1Var14 = ps1Var7;
                            pp4 pp4Var2 = pp4Var;
                            MediaController mediaController5 = mediaController4;
                            MediaController.TransportControls transportControls5 = transportControls4;
                            if (ps1Var14.m) {
                                pp4Var2.getClass();
                                pp4.f(mediaController5, 30000L);
                            } else {
                                do4.c = false;
                                do4.d = SystemClock.elapsedRealtime();
                                transportControls5.skipToNext();
                            }
                            break;
                        default:
                            ps1 ps1Var15 = ps1Var7;
                            pp4 pp4Var3 = pp4Var;
                            MediaController mediaController6 = mediaController4;
                            MediaController.TransportControls transportControls6 = transportControls4;
                            if (ps1Var15.m) {
                                pp4Var3.getClass();
                                pp4.f(mediaController6, -15000L);
                            } else {
                                do4.c = true;
                                do4.d = SystemClock.elapsedRealtime();
                                transportControls6.skipToPrevious();
                            }
                            break;
                    }
                    return mm7.a;
                }
            };
            final int i10 = 1;
            ps1Var7.s = new x83() { // from class: eo4
                @Override // defpackage.x83
                public final Object c() {
                    switch (i10) {
                        case 0:
                            ps1 ps1Var14 = ps1Var7;
                            pp4 pp4Var2 = pp4Var;
                            MediaController mediaController5 = mediaController4;
                            MediaController.TransportControls transportControls5 = transportControls4;
                            if (ps1Var14.m) {
                                pp4Var2.getClass();
                                pp4.f(mediaController5, 30000L);
                            } else {
                                do4.c = false;
                                do4.d = SystemClock.elapsedRealtime();
                                transportControls5.skipToNext();
                            }
                            break;
                        default:
                            ps1 ps1Var15 = ps1Var7;
                            pp4 pp4Var3 = pp4Var;
                            MediaController mediaController6 = mediaController4;
                            MediaController.TransportControls transportControls6 = transportControls4;
                            if (ps1Var15.m) {
                                pp4Var3.getClass();
                                pp4.f(mediaController6, -15000L);
                            } else {
                                do4.c = true;
                                do4.d = SystemClock.elapsedRealtime();
                                transportControls6.skipToPrevious();
                            }
                            break;
                    }
                    return mm7.a;
                }
            };
            ps1Var7.t = new zy2(20, mediaController4, pp4Var);
            ps1Var7.u = new h84(10, mediaController4);
            playbackState2 = mediaController4.getPlaybackState();
            if (playbackState2 != null) {
                customActions = playbackState2.getCustomActions();
            } else {
                customActions = null;
            }
            if (customActions == null) {
                customActions = kr2.U;
            }
            list = customActions;
            if (oz3.d(ps1Var7.a, "com.apple.android.music")) {
                return ps1Var4;
            }
            g66Var = context2.createPackageContext(ps1Var7.a, 2);
            if (g66Var instanceof g66) {
                g66Var = null;
            }
            context = (Context) g66Var;
            customAction = (PlaybackState.CustomAction) df1.I(0, list);
            if (customAction != null) {
                string5 = customAction.getAction().toString();
                num3 = new Integer(customAction.getIcon());
                i07 i07Var5 = xq7.a;
                if (context != null) {
                    int iIntValue6 = num3.intValue();
                    Resources resources5 = context.getResources();
                    ThreadLocal threadLocal5 = t56.a;
                    drawable2 = resources5.getDrawable(iIntValue6, null);
                } else {
                    drawable2 = null;
                }
                int icon5 = customAction.getIcon();
                x83 x83Var5 = new x83() { // from class: fo4
                    @Override // defpackage.x83
                    public final Object c() {
                        int i11 = i3;
                        mm7 mm7Var = mm7.a;
                        PlaybackState.CustomAction customAction3 = customAction;
                        MediaController mediaController5 = mediaController4;
                        switch (i11) {
                            case 0:
                                mediaController5.getTransportControls().sendCustomAction(customAction3.getAction(), customAction3.getExtras());
                                break;
                            default:
                                mediaController5.getTransportControls().sendCustomAction(customAction3.getAction(), customAction3.getExtras());
                                break;
                        }
                        return mm7Var;
                    }
                };
                if (string5.length() > 0) {
                    an5Var2 = null;
                } else {
                    an5Var2 = null;
                }
                ps1Var7.w = an5Var2;
            } else {
                ps1Var7.w = null;
            }
            customAction2 = (PlaybackState.CustomAction) df1.I(1, list);
            if (customAction2 == null) {
                ps1Var7.x = null;
                return ps1Var4;
            }
            string4 = customAction2.getAction().toString();
            num2 = new Integer(customAction2.getIcon());
            i07 i07Var6 = xq7.a;
            if (context != null) {
                int iIntValue7 = num2.intValue();
                Resources resources6 = context.getResources();
                ThreadLocal threadLocal6 = t56.a;
                drawable = resources6.getDrawable(iIntValue7, null);
            } else {
                drawable = null;
            }
            int icon6 = customAction2.getIcon();
            x83 x83Var6 = new x83() { // from class: fo4
                @Override // defpackage.x83
                public final Object c() {
                    int i11 = i4;
                    mm7 mm7Var = mm7.a;
                    PlaybackState.CustomAction customAction3 = customAction2;
                    MediaController mediaController5 = mediaController4;
                    switch (i11) {
                        case 0:
                            mediaController5.getTransportControls().sendCustomAction(customAction3.getAction(), customAction3.getExtras());
                            break;
                        default:
                            mediaController5.getTransportControls().sendCustomAction(customAction3.getAction(), customAction3.getExtras());
                            break;
                    }
                    return mm7Var;
                }
            };
            if (string4.length() > 0) {
                an5Var = null;
            } else {
                an5Var = null;
            }
            ps1Var7.x = an5Var;
            return ps1Var4;
        } catch (Exception unused8) {
        }
        return ps1Var2;
    }

    public static final MediaController b(pp4 pp4Var, List list, MediaController mediaController) {
        Object next;
        pp4Var.getClass();
        Object obj = null;
        if (list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            PlaybackState playbackState = ((MediaController) next).getPlaybackState();
            if (playbackState != null && playbackState.getState() == 3) {
                break;
            }
        }
        MediaController mediaController2 = (MediaController) next;
        if (mediaController2 != null) {
            return mediaController2;
        }
        for (Object obj2 : list) {
            if (oz3.d(((MediaController) obj2).getSessionToken(), mediaController != null ? mediaController.getSessionToken() : null)) {
                obj = obj2;
                break;
            }
        }
        MediaController mediaController3 = (MediaController) obj;
        return mediaController3 == null ? (MediaController) df1.F(list) : mediaController3;
    }

    public static ArrayList c(MediaSessionManager mediaSessionManager, ComponentName componentName, List list) {
        mediaSessionManager.getClass();
        list.getClass();
        List<MediaController> activeSessions = mediaSessionManager.getActiveSessions(componentName);
        activeSessions.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : activeSessions) {
            MediaController mediaController = (MediaController) obj;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!oz3.d(((wn7) it.next()).b, mediaController.getPackageName()));
            }
            arrayList.add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (!oz3.d(((MediaController) obj2).getPackageName(), "com.nothing.hearthstone")) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public static void f(MediaController mediaController, long j) {
        PlaybackState playbackState = mediaController.getPlaybackState();
        long position = playbackState != null ? playbackState.getPosition() : 0L;
        MediaMetadata metadata = mediaController.getMetadata();
        long j2 = metadata != null ? metadata.getLong("android.media.metadata.DURATION") : Long.MAX_VALUE;
        long j3 = position + j;
        long j4 = j3 >= 0 ? j3 : 0L;
        if (j4 <= j2) {
            j2 = j4;
        }
        mediaController.getTransportControls().seekTo(j2);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009e  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00d5 -> B:46:0x00d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object d(android.media.MediaMetadata r11, defpackage.sp1 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp4.d(android.media.MediaMetadata, sp1):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Context context, String str, sp1 sp1Var) {
        jo4 jo4Var;
        xx2 xx2Var;
        if (sp1Var instanceof jo4) {
            jo4Var = (jo4) sp1Var;
            int i = jo4Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                jo4Var.Z = i - Integer.MIN_VALUE;
            } else {
                jo4Var = new jo4(this, sp1Var);
            }
        } else {
            jo4Var = new jo4(this, sp1Var);
        }
        Object objB = jo4Var.X;
        int i2 = jo4Var.Z;
        if (i2 == 0) {
            fy9.e(objB);
            zs3 zs3Var = new zs3(context);
            zs3Var.c = str;
            yx2 yx2Var = ft3.a;
            Object obj = zs3Var.o;
            if (obj instanceof xx2) {
                xx2Var = (xx2) obj;
            } else {
                if (!(obj instanceof zx2)) {
                    throw new AssertionError();
                }
                xx2 xx2Var2 = new xx2((zx2) obj);
                zs3Var.o = xx2Var2;
                xx2Var = xx2Var2;
            }
            xx2Var.a.put(ft3.g, Boolean.FALSE);
            int i3 = this.c * 4;
            pb9.a(i3);
            fe2 fe2Var = new fe2(i3);
            pb9.a(i3);
            zs3Var.l = new e16(new gt6(fe2Var, new fe2(i3)));
            ct3 ct3VarA = zs3Var.a();
            w06 w06VarA = ct6.a(context);
            jo4Var.Z = 1;
            objB = w06VarA.b(ct3VarA, jo4Var);
            hr1 hr1Var = hr1.U;
            if (objB == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objB);
        }
        v37 v37Var = objB instanceof v37 ? (v37) objB : null;
        if (v37Var == null) {
            return null;
        }
        lr3 lr3Var = v37Var.a;
        int iC = lr3Var.c();
        int iB = lr3Var.b();
        boolean z = lr3Var instanceof j40;
        Bitmap.Config config = z ? ((j40) lr3Var).a.getConfig() : null;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        if (z) {
            Bitmap bitmap = ((j40) lr3Var).a;
            if (bitmap.getWidth() == iC && bitmap.getHeight() == iB && bitmap.getConfig() == config) {
                return bitmap;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iC, iB, config);
        lr3Var.e(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }
}
