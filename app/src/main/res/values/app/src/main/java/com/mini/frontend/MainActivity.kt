包含 com.mini.frontend

导入 android.Manifest
导入 android.content.Intent
导入 android.net.Uri
导入 android.os.Build
导入 android.os.Bundle
导入 android.widget.*
导入 androidx.appcompat.app.AppCompatActivity
导入 androidx.core.app.ActivityCompat
导入 java.io.File

班级 MainActivity : AppCompatActivity() {

私有值 emus = linkedMapOf(
        "PSP"至Emu(org.ppsspp.ppsspp,
“NDS” 致Emu（“me.magnum.melonds”， me.magnum.melonds.ui.emulation.EmulationActivity, nds），
“GBA” 至 Emu(org.mgba.mgba, 空, “gba”),
        “FC” 至Emu(com.retroarch, 空, nes),
“SFC” 至 Emu（com.retroarch、空、smc、sfc），
“MD” 至鸸鹋（空, md,smd,bin),
        “DC” 至鸸鹋（空, iso,chd,gdi）
    )
私有值 romRoot ="/sdcard/ROMs"

    数据类 Emu（价值 pkg: String，价值 act: String?，价值 ext: String）

覆盖 有趣 onCreate(b: Bundle?) {
超级.onCreate(b)
        价值 root = ScrollView(这个)
        valueBox = LinearLayout(这个).apply {
方向 = LinearLayout.VERTICAL
设置内边距(36, 36, 36, 36)
        }
root.addView(box)
        setContentView(root)

值 perm = 如果 (Build.VERSION.SDK_INT >=33)
Manifest.permission.READ_MEDIA_IMAGES
否则 Manifest.permission.READ_EXTERNAL_STORAGE
        ActivityCompat.requestPermissions(这个, arrayOf(perm),1)

box.addView(TextView(这个).apply {
            文本 ="迷你前端"; 字体大小 =22f; 设置内边距(0,0,0,8)
        })
box.addView(TextView(这个).apply {
text = getString(R.string.scan_hint); textSize =12f
设置内边距(0,0,0,24)
        })

        是 任何 = 错误
对于 ((folder, emu) 在 emus) {
value dir = File(romRoot, folder)
如果 (!dir.exists()) 则继续执行
有价值的文件列表 = dir.listFiles { f -> f.isFile && f.extension.lowercase() 属于 emu.ext.split(",") }
                ?: 继续
如果 (files.isEmpty()) 则继续
            任何 = 正确
            box.addView(TextView(这个).apply {
文本 = “== $folder (${files.size}) ==”；字体大小 =15f
setPadding(0, 24, 0, 8)
            })
对于 (rom 在 files.sortedBy { it.name }) {
value btn = Button(这个).apply { text = rom.name; allCaps = 错误 }
btn.setOnClickListener { launch(emu, rom) }
box.addView(btn)
            }
        }
如果 (!any) box.addView(TextView(这个).apply { text = getString(R.string.scan_hint) })
    }

私有的有趣启动(emu: Emu, rom: 文件) {
        尝试 {
值 i = Intent(Intent.ACTION_VIEW).apply {
如果 (emu.act != 空) 则 setClassName(emu.pkg, emu.act) 否则 setPackage(emu.pkg)
setDataAndType(Uri.fromFile(rom),"*/*")
addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
启动活动i
} 捕获 (e：异常）{
Toast.makeText(这个, getString(R.string.no_emu)+(${emu.pkg}), Toast.LENGTH_SHORT).show()
        }
    }
}
